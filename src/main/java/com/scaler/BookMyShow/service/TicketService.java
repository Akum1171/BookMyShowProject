package com.scaler.BookMyShow.service;

import com.scaler.BookMyShow.exception.ShowSeatAlreadyBookedException;

import com.scaler.BookMyShow.model.Ticket;


import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public interface TicketService {

    @Transactional(isolation = Isolation.SERIALIZABLE)
    Ticket bookTicket(List<Integer> showSeatIds, int userId) throws ShowSeatAlreadyBookedException;
}