package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.Workers;
import com.example.demo.repository.WorkerRepository;

@Service
public class WorkerServiceImpl implements WorkerService {

	
	@Autowired
	private WorkerRepository wr;
	
	
	@Override
	public void add(Workers w) {
		// TODO Auto-generated method stub
		wr.save(w);
		
		
	}

	@Override
	public List<Workers> display() {
		// TODO Auto-generated method stub
		return wr.findAll();
	}

}
