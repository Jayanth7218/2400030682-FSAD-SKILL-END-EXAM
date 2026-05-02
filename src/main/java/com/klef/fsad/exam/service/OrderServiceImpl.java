package com.klef.fsad.exam.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.klef.fsad.exam.entity.Order;
import com.klef.fsad.exam.repository.OrderRepository;
@Service
public class OrderServiceImpl implements OrderService
{
    @Autowired
    private OrderRepository orderRepository;
    @Override
    public Order addOrder(Order or){
        return orderRepository.save(or);
    }
    @Override
    public Order getOrder(int id)
    {
        Optional<Order> or = orderRepository.findById(id);
        if(or.isPresent())
        {
            return or.get();
        }
        return null;
    }
}