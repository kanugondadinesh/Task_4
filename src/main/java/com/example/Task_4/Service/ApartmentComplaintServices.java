package com.example.Task_4.Service;

import java.util.List;
import org.springframework.stereotype.Service;
import com.example.Task_4.DAO.ApartmentComplaintDAO;
import com.example.Task_4.Model.ApartmentComplaint;

@Service
public class ApartmentComplaintServices {
    public final ApartmentComplaintDAO dao;

    ApartmentComplaintServices(ApartmentComplaintDAO dao) {
        this.dao = dao;
    }

    public ApartmentComplaint saveComp(ApartmentComplaint complaint) {
        return dao.saveComplaint(complaint);
    }

    public List<ApartmentComplaint> getAllComp() {
        return dao.getAllComplaints();
    }

    public ApartmentComplaint getCompById(Long id) {
        return dao.getComplaintById(id);
    }

    public ApartmentComplaint updateCompl(Long id, ApartmentComplaint complaint) {
        return dao.updateComplaint(id, complaint);
    }

    public void deleteCompById(Long id) {
        dao.deleteComplaintById(id);
    }
}