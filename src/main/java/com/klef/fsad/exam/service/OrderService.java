package com.klef.fsad.exam.service;

import com.klef.fsad.exam.entity.Order;

public interface OrderService
{
    public Order addOrder(Order or);
    public Order getOrder(int id);
}