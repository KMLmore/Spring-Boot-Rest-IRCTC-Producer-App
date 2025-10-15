package com.cjc.app.rest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.cjc.app.entity.Passenger;
import com.cjc.app.entity.Ticket;
import com.cjc.app.service.TicketService;

@RestController
public class TicketController {
	private TicketService ticketservice;

	@Autowired
	public void setTicketservice(TicketService ticketservice) {
		this.ticketservice = ticketservice;
	}

	@PostMapping(value = "/tickets")
	public ResponseEntity<String> bookTicket(@RequestBody Passenger passenger) {
		String pnr = ticketservice.saveTicket(passenger);

		String msg = "Ticket booked sucessfully..." + " PNR Number: " + pnr;
		return new ResponseEntity<String>(msg, HttpStatus.CREATED);
	}

	@GetMapping(value = "/tickets/{pnr}")
	public ResponseEntity<Ticket> getTicket(@PathVariable String pnr)

	{
		Ticket ticket = ticketservice.getTicket(pnr);
		if(ticket != null)
		{
			return new ResponseEntity<Ticket>(ticket , HttpStatus.OK);
			
		}
		return new ResponseEntity<Ticket>(ticket , HttpStatus.NO_CONTENT);


	}

}
