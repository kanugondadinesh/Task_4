package com.example.Task_4.DAO;

import java.util.List;
import org.springframework.stereotype.Component;
import com.example.Task_4.Model.ApartmentComplaint;
import com.example.Task_4.Repository.ApartmentComplaintRepository;

@Component
public class ApartmentComplaintDAO {
    private final ApartmentComplaintRepository repository;

    ApartmentComplaintDAO(ApartmentComplaintRepository repository) {
        this.repository = repository;
    }

    public ApartmentComplaint saveComplaint(ApartmentComplaint complaint) {
        return repository.save(complaint);
    }

    public List<ApartmentComplaint> getAllComplaints() {
        return repository.findAll();
    }

    public ApartmentComplaint getComplaintById(Long id) {
        return repository.findById(id).get();
    }

    public ApartmentComplaint updateComplaint(Long id, ApartmentComplaint complaint) {
        ApartmentComplaint oldData = repository.findById(id).orElseThrow();
        oldData.setResidentName(complaint.getResidentName());
        oldData.setApartmentNumber(complaint.getApartmentNumber());
        oldData.setComplaintCategory(complaint.getComplaintCategory());
        oldData.setComplaintDescription(complaint.getComplaintDescription());
        oldData.setPriorityLevel(complaint.getPriorityLevel());
        oldData.setAssignedStaff(complaint.getAssignedStaff());
        oldData.setComplaintDate(complaint.getComplaintDate());
        oldData.setComplaintStatus(complaint.getComplaintStatus());
        return repository.save(oldData);
    }

    public void deleteComplaintById(Long id) {
        repository.deleteById(id);
    }
}