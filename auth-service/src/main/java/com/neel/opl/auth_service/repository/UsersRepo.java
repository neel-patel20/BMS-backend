package com.neel.opl.auth_service.repository;


import com.neel.opl.auth_service.entity.Users;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UsersRepo extends JpaRepository<Users,Long> {
    Optional<Users> findByEmail(String username);


}
