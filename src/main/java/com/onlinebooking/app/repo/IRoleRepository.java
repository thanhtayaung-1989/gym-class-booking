package com.onlinebooking.app.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.onlinebooking.app.entity.Roles;
import com.onlinebooking.app.enums.RolesEnum;

@Repository
public interface IRoleRepository extends JpaRepository<Roles, Integer> {

	Optional<Roles> findByRolesname(RolesEnum rolesname);
}
