package com.jpmc.midascore.Service;

import com.jpmc.midascore.entity.TransactionRecord;
import com.jpmc.midascore.entity.UserRecord;
import com.jpmc.midascore.foundation.Transaction;
import com.jpmc.midascore.incentive.IncentiveClient;
import com.jpmc.midascore.repository.Transactionrepo;
import com.jpmc.midascore.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
public class TransactionService {
    @Autowired
    private  UserRepository user;
    @Autowired
    private  Transactionrepo transactionrepo;
    @Autowired
    private IncentiveClient incentiveClient;
    @KafkaListener(topics = "${general.kafka-topic}", groupId = "midas-group")
    @Transactional
    public void processtransaction(Transaction transaction){
         UserRecord sen =user.findById(transaction.getSenderId());
         UserRecord receiver=user.findById(transaction.getRecipientId());
         if((sen!=null && receiver!=null) && (sen.getBalance()>=transaction.getAmount())){
             float incentive=0;
             try {
                 incentive = incentiveClient.getincentiveamount(transaction);
             } catch (Exception e) {
                 e.printStackTrace();
             }
                float receiverbalance=receiver.getBalance()+transaction.getAmount()+incentive;
                receiver.setBalance(receiverbalance);
                float senremainingbalance=sen.getBalance()-transaction.getAmount();
                sen.setBalance(senremainingbalance);
             sen.setIncentiveamount(incentive);
             receiver.setIncentiveamount(incentive);


             user.save(sen);
                user.save(receiver);
             System.out.println("you saved in Transaction Table123");

             TransactionRecord record=new TransactionRecord();
                record.setAmount(transaction.getAmount());
                record.setSender(sen);
                record.setReceipent(receiver);
             record.setDatetime(LocalDateTime.now());
             System.out.println("you saved in Transaction Table");
             transactionrepo.save(record);


         }else{
             System.out.println("Hey  you aree not saved");
         }
     }


}
