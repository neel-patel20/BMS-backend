package com.neel.opl.auth_service.service.implementation;

import com.neel.opl.auth_service.entity.Users;
import com.neel.opl.auth_service.repository.UsersRepo;
import com.neel.opl.auth_service.service.ApprovalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ApprovalServiceImpl implements ApprovalService {


    @Autowired
    private UsersRepo usersRepo;

    @Override
    public String donorApprove(Long id) {
        Optional<Users> byId = usersRepo.findById(id);

        if(byId.isEmpty())
            return "No donor found";

        Users donor = byId.get();
        donor.setIs_approved(true);

        usersRepo.save(donor);

        return "Donor approved Successfully";
    }

    @Override
    public String hospitalApprove(Long id) {
        Optional<Users> byId = usersRepo.findById(id);

        if (byId.isEmpty())
            return "No Hospital found";

        Users hospital = byId.get();
        hospital.setIs_approved(true);

        usersRepo.save(hospital);

        return "Hospital approved Successfully";
    }
 }
