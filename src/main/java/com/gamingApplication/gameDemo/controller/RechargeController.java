package com.gamingApplication.gameDemo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.gamingApplication.gameDemo.model.Recharge;
import com.gamingApplication.gameDemo.repository.RechargeRepository;

@RestController
@RequestMapping("/api/recharges")
public class RechargeController {

    @Autowired
    private RechargeRepository rechargeRepository;

    @GetMapping
    public List<Recharge> getAllRecharges() {
        return rechargeRepository.findAll();
    }

    @PostMapping
    public Recharge createRecharge(@RequestBody Recharge recharge) {
        return rechargeRepository.save(recharge);
    }

    @GetMapping("/{id}")
    public Recharge getRechargeById(@PathVariable String id) {
        return rechargeRepository.findById(id).orElse(null);
    }

    @PutMapping("/{id}")
    public Recharge updateRecharge(@PathVariable String id, @RequestBody Recharge recharge) {
        recharge.setId(id);
        return rechargeRepository.save(recharge);
    }

    @DeleteMapping("/{id}")
    public void deleteRecharge(@PathVariable String id) {
        rechargeRepository.deleteById(id);
    }
}

