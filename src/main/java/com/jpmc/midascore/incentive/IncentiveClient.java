package com.jpmc.midascore.incentive;

import com.jpmc.midascore.foundation.Transaction;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class IncentiveClient {
    private final RestTemplate rt=new RestTemplate();
    private final String Incentiveurl="http://localhost:8080/incentive";
    public float getincentiveamount(Transaction transaction){
        IncentiveResponse incentive=rt.postForObject(Incentiveurl,transaction, IncentiveResponse.class);
        return incentive!=null?incentive.getAmount():0f;
    }
    public static class IncentiveResponse {
        private float amount;
        public float getAmount() { return amount; }
        public void setAmount(float amount) { this.amount = amount; }
    }
}
