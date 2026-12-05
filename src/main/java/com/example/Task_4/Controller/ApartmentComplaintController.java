package com.example.Task_4.Controller;

import java.util.List;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.Task_4.Model.ApartmentComplaint;
import com.example.Task_4.Service.ApartmentComplaintServices;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/apartment-complaints")
public class ApartmentComplaintController {
    public final ApartmentComplaintServices services;

    ApartmentComplaintController(ApartmentComplaintServices services) {
        this.services = services;
    }

    @PostMapping
    public ApartmentComplaint addComplaint(@RequestBody ApartmentComplaint complaint) {
        return services.saveComp(complaint);
    }

    @GetMapping
    public List<ApartmentComplaint> getAllComplaints() {
        return services.getAllComp();
    }

    @GetMapping("/{id}")
    public ApartmentComplaint getComplaintById(@PathVariable("id") Long id) {
        return services.getCompById(id);
    }

    @PutMapping("/{id}")
    public ApartmentComplaint updateComplaint(@PathVariable("id") Long id, @RequestBody ApartmentComplaint complaint) {
        return services.updateCompl(id, complaint);
    }

    @DeleteMapping("/{id}")
    public void deleteComplaint(@PathVariable("id") Long id) {
        services.deleteCompById(id);
    }
}