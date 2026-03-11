package com.panha.sr_homework001.controller;

import com.panha.sr_homework001.model.entity.Ticket;
import com.panha.sr_homework001.model.request.TicketRequest;
import com.panha.sr_homework001.model.request.TicketStatus;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/tickets")

public class TicketController {

    private final AtomicLong ID = new AtomicLong(1);
        private final List<Ticket> TICKETS = new ArrayList<>(
                List.of(
                        new Ticket(ID.getAndIncrement(),"Panha",LocalDate.now(),"HRD Station","Takeo Station",100.0,true,TicketStatus.BOOKED,"SR-001"),
                        new Ticket(ID.getAndIncrement(),"JiIn",LocalDate.parse("2020-01-19"),"HRD Station","KVR Station",150.0,false,TicketStatus.COMPLETED,"KVR-001")
                )
        );


        @PostMapping
        public List<Ticket> createTicket(@RequestBody List<TicketRequest> requests){
            for (TicketRequest request : requests){

                Ticket ticket = new Ticket(
                        ID.incrementAndGet(),
                        request.getPassengerName(),
                        request.getTravelDate(),
                        request.getSourceStation(),
                        request.getDestinationStation(),
                        request.getPrice(),
                        request.getPaymentStatus(),
                        request.getTicketStatus(),
                        request.getSeatNumber()
                );
                TICKETS.add(ticket);
            }
            return TICKETS;
        }

        @GetMapping
        public List<Ticket> getAllTickets(){
            return TICKETS;
        }


        @GetMapping("/{ticket-id}")
        public Ticket getTicketById(@PathVariable("ticket-id") Long id){

            return TICKETS.stream()
                    .filter(t -> t.getTicketId().equals(id))
                    .findFirst()
                    .orElse(null);


        }

    @GetMapping("/search")
    public List<Ticket> searchByPassenger(@RequestParam String passengerName){

        List<Ticket> findPassengerName = new ArrayList<>();

        for(Ticket t : TICKETS){
            if(t.getPassengerName().toUpperCase().contains(passengerName.toUpperCase())){
                findPassengerName.add(t);
            }
        }

        return findPassengerName;
    }


    @GetMapping("/filter")
    public List<Ticket> filterTickets(@RequestParam TicketStatus status, @RequestParam LocalDate travelDate){

        return TICKETS.stream()
                .filter(t -> t.getTicketStatus() == status
                        && t.getTravelDate().equals(travelDate))
                .collect(Collectors.toList());
    }

        @PutMapping("/{id}")
        public Ticket updateTicket(@PathVariable Long id, @RequestBody TicketRequest request){

            for(Ticket t : TICKETS){
                if(t.getTicketId().equals(id)){
                    t.setPassengerName(request.getPassengerName());
                    t.setTravelDate(request.getTravelDate());
                    t.setSourceStation(request.getSourceStation());
                    t.setDestinationStation(request.getDestinationStation());
                    t.setPrice(request.getPrice());
                    t.setPaymentStatus(request.getPaymentStatus());
                    t.setTicketStatus(request.getTicketStatus());
                    t.setSeatNumber(request.getSeatNumber());

                    return t;
                }
            }

            return null;
        }

        @DeleteMapping("/{id}")
        public void deleteTicket(@PathVariable Long id){
            TICKETS.removeIf(t -> t.getTicketId().equals(id));

        }
    }
