package com.example.Task_4.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.Task_4.Model.ApartmentComplaint;

public interface ApartmentComplaintRepository extends JpaRepository<ApartmentComplaint, Long> {
}