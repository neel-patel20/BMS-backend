package com.neel.opl.donor_service.service;

import com.neel.opl.donor_service.proxy.DonorReqProxy;

import java.util.List;

public interface DonorService {

    public String addDonor(DonorReqProxy donorReqProxy);

    public List<DonorReqProxy> getAllDonor();

    public DonorReqProxy getDonorById(Long id);
////    public List<DonorProxy> getDonationHistory(Long id);
//
    public String updateDonor(DonorReqProxy donorReqProxy);


}
