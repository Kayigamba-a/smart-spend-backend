package auca.example.smartspend.controller;

import java.util.*;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import auca.example.smartspend.service.*;

@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {

    private final DashboardService dashboardservice;

    public DashboardController(DashboardService service){
        this.dashboardservice = service;
    }

    @GetMapping("/summary")
    public ResponseEntity<Map<String, Long>> getDashboardSummary(){
        return new ResponseEntity<>(
            dashboardservice.getDashboardSummary(),
            HttpStatus.OK
        );
    }

}