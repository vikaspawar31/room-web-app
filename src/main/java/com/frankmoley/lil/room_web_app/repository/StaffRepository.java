package com.frankmoley.lil.room_web_app.repository;

import com.frankmoley.lil.room_web_app.data.entity.StaffMember;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StaffRepository extends JpaRepository<StaffMember, String> {
}
