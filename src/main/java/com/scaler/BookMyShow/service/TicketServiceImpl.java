package com.scaler.BookMyShow.service;

import com.scaler.BookMyShow.enumm.ShowSeatStatus;
import com.scaler.BookMyShow.exception.ShowSeatAlreadyBookedException;
import com.scaler.BookMyShow.model.ShowSeat;
import com.scaler.BookMyShow.model.Ticket;
import com.scaler.BookMyShow.repository.ShowSeatRepository;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
@Service
public class TicketServiceImpl implements TicketService{

    @Autowired
    private ShowSeatRepository showSeatRepository;

    @Override
    @Transactional(isolation= Isolation.SERIALIZABLE)
    public Ticket bookTicket(List<Integer> showSeatIds, int userId) throws ShowSeatAlreadyBookedException  // if i make mthod syncronized everybody going thorugh this method irrespective would have been blocked, but blocking not required here bcs if the person booking in PVR and somebody booking in INOX should you stop them ?? not needed that's why we did not use syncronized in this case we went db level isolate
    {
        //TODO - optimise the DB calls
        //check the status of all the seats -> if anyone of them is not available, throw exception
        for(Integer showSeatId : showSeatIds){
            ShowSeat seat = showSeatRepository.findById(showSeatId).get(); // todo : bulk fetch the showSeats to optimise
            if(!seat.getShowSeatStatus().equals(ShowSeatStatus.AVAILABLE)){
                throw new ShowSeatAlreadyBookedException("Show Seat is booked by someone else");
            }
        }
        //locked the seats
        for(Integer showSeatId : showSeatIds){
            ShowSeat seat = showSeatRepository.findById(showSeatId).get();
            seat.setShowSeatStatus(ShowSeatStatus.LOCKED);
            showSeatRepository.save(seat);
        }

        return new Ticket();
    }

    public List<Ticket> getAllTicket(){
        return null;
    }
}