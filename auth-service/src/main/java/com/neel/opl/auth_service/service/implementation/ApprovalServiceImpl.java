package com.neel.opl.auth_service.service.implementation;

import com.neel.opl.auth_service.entity.ApprovalStatus;
import com.neel.opl.auth_service.entity.Users;
import com.neel.opl.auth_service.myexceptions.NotFoundException;
import com.neel.opl.auth_service.proxy.UserResponseProxy;
import com.neel.opl.auth_service.repository.UsersRepo;
import com.neel.opl.auth_service.service.ApprovalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ApprovalServiceImpl implements ApprovalService {

    @Autowired
    private UsersRepo usersRepo;

    // ── Donor ──────────────────────────────────────────────────────────────

    @Override
    public String donorApprove(Long id) {
        return updateStatus(id, ApprovalStatus.APPROVED, "Donor");
    }

    @Override
    public String donorReject(Long id) {
        return updateStatus(id, ApprovalStatus.REJECTED, "Donor");
    }

    // ── Hospital ───────────────────────────────────────────────────────────

    @Override
    public String hospitalApprove(Long id) {
        return updateStatus(id, ApprovalStatus.APPROVED, "Hospital");
    }

    @Override
    public String hospitalReject(Long id) {
        return updateStatus(id, ApprovalStatus.REJECTED, "Hospital");
    }

    // ── Pending lists ──────────────────────────────────────────────────────

    @Override
    public List<UserResponseProxy> getAllPendingDonor() {
        return toProxyList(usersRepo.findByApprovalStatusAndRoles(ApprovalStatus.PENDING, "DONOR"));
    }

    @Override
    public List<UserResponseProxy> getAllPendingHospital() {
        return toProxyList(usersRepo.findByApprovalStatusAndRoles(ApprovalStatus.PENDING, "HOSPITAL"));
    }

    // ── Helpers ────────────────────────────────────────────────────────────

    private String updateStatus(Long id, ApprovalStatus status, String entityName) {
        Users user = usersRepo.findById(id)
                .orElseThrow(() -> new NotFoundException(entityName + " not found with id: " + id, HttpStatus.NOT_FOUND));

        user.setApprovalStatus(status);
        usersRepo.save(user);

        return entityName + " " + status.name().toLowerCase() + " successfully";
    }

    private List<UserResponseProxy> toProxyList(List<Users> users) {
        return users.stream()
                .map(u -> new UserResponseProxy(u.getId(), u.getEmail(), u.getRoles(), u.getApprovalStatus()))
                .toList();
    }
}
