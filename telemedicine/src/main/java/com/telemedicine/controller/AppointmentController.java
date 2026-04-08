package com.telemedicine.controller;

import com.telemedicine.model.Appointment;
import com.telemedicine.service.AppointmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:5173")  // 👈 ADD THIS LINE
@RestController
@RequestMapping("/appointment")
public class AppointmentController {

    @Autowired
    private AppointmentService service;

    @PostMapping("/book")
    public Appointment book(@RequestBody Appointment a) {
        return service.book(a);
    }

    @GetMapping("/all")
    public List<Appointment> getAll() {
        return service.getAll();
    }
}