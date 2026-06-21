package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.Workers;
import com.example.demo.service.WorkerService;

@RestController
public class WorkerController {

	@Autowired
	private WorkerService ws;
	
  @GetMapping("display")
  public List<Workers> displayWorkers(){
	  return ws.display();
  }
  
  @PostMapping("add")
  public void addworkers(Workers w) {
	  ws.add(w);
  }
}
