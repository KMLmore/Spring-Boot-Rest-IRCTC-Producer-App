package com.cjc.app.service;

import java.util.Random;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cjc.app.entity.Passenger;
import com.cjc.app.entity.Ticket;
import com.cjc.app.repository.TicketRepository;

@Service
public class TicketServiceImpl implements TicketService {

	private TicketRepository ticketRepository;

	private ModelMapper modelMapper;

	@Autowired
	public void setTicketRepository(TicketRepository ticketRepository) {
		this.ticketRepository = ticketRepository;
	}

	@Autowired
	public void setModelMapper(ModelMapper modelMapper) {
		this.modelMapper = modelMapper;
	}

	@Override
	public String saveTicket(Passenger passenger)
	{
		Ticket ticket = modelMapper.map(passenger, Ticket.class);
		
//		Ticket ticket = new Ticket();
//		
//		ticket.setPassengerrName(passenger.getPassengerrName());
//		ticket.setMobileNo(passenger.getMobileNo());
//		ticket.setAddress(passenger.getAddress());
//		ticket.setAge(passenger.getAge());
//		ticket.setDestination(passenger.getDestination());
//		ticket.setSource(passenger.getSource());
//		ticket.setEmailId(passenger.getEmailId());
//		ticket.setGender(passenger.getGender());
//		ticket.setJourneyDate(passenger.getJourneyDate());
//		ticket.setTrainNo(passenger.getTrainNo());
//		ticket.setTrainName(passenger.getTrainName());

		ticket.setTicketStatus("CONFIRMED...");
		ticket.setCost(generateCost());
		ticket.setPnr(generatePnr());

		Ticket ticket2 = ticketRepository.save(ticket);
		return ticket2.getPnr();
	}

	private int generateCost() {
		Random r = new Random();
		int min = 500, max = 1000;
		int cost = r.nextInt(max - min + 1) + min;
		return cost;
	}

	private String generatePnr() {
		int leftLimit = 97;// letter 'a'
		int rightLimit = 122;// letter 'z'
		int targetStringLength = 10;
		Random r = new Random();

		StringBuilder buffer = new StringBuilder(targetStringLength);
		for (int i = 0; i < targetStringLength; i++) {
			int randomLimitedInt = leftLimit + (int) ((r.nextFloat()) * (rightLimit - leftLimit + 1));
			buffer.append((char) randomLimitedInt);
		}
		String pnr = buffer.toString();

		return pnr;

	}

	@Override
	public Ticket getTicket(String pnr) {
		return ticketRepository.findByPnr(pnr);
	}

}
