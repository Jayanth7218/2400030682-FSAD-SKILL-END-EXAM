package com.klef.fsad.exam.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.klef.fsad.exam.entity.Order;
import com.klef.fsad.exam.service.OrderService;

@RestController
@RequestMapping("/orderapi")
public class OrderController
{
    @Autowired
    private OrderService orderService;
    @PostMapping("/addOrder")
    public Order addOrder(@RequestBody Order or){
        return orderService.addOrder(or);
    }
    @GetMapping("/getOrder/{id}")
    public Order getOrder(@PathVariable int id){
        return orderService.getOrder(id);
    }
}