package com.jpmc.midascore.controller;

import com.jpmc.midascore.entity.UserRecord;
import com.jpmc.midascore.foundation.Balance;
import com.jpmc.midascore.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class RestContoller {

    @Autowired
    private UserRepository user;
    @GetMapping("/balance")
    public Balance getbalance(@RequestParam("userId") Long id){
        UserRecord userrecord=user.findById(id).orElse(null);
        float amount= userrecord!=null?userrecord.getBalance():0;
        return new Balance(amount);
    }
}
