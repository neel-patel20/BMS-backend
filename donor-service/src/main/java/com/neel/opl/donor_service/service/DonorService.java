package com.neel.opl.donor_service.service;

import com.neel.opl.donor_service.proxy.DonorReqProxy;
import com.neel.opl.donor_service.proxy.PageResponse;
import org.springframework.data.domain.Page;

import java.util.List;

public interface DonorService {

    public String addDonor(DonorReqProxy donorReqProxy);

    public PageResponse<DonorReqProxy> getAllDonor(int page, int size);

    public DonorReqProxy getDonorById(Long id);

    public DonorReqProxy getDonorByUserId(Long id);

    public DonorReqProxy getDonorByEmail(String email);

    public String updateDonor(DonorReqProxy donorReqProxy);

    public  String deleteDonor(Long id);
}
