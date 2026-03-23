package com.neel.opl.donor_service.service.implementaion;

import com.neel.opl.donor_service.Utility.MapperUtils;
import com.neel.opl.donor_service.entity.Donor;
import com.neel.opl.donor_service.proxy.DonorReqProxy;
import com.neel.opl.donor_service.repository.DonorRepo;
import com.neel.opl.donor_service.service.DonorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DonorServiceImpl implements DonorService {
    @Autowired
    private DonorRepo donorRepo;

    @Autowired
    private MapperUtils mapperUtils;

    @Override
    public String addDonor(DonorReqProxy donorReqProxy) {
        Donor donorEntity = mapperUtils.getDonorEntity(donorReqProxy);
        donorRepo.save(donorEntity);
        return "Donor addded successfuuly";

    }

    @Override
    public List<DonorReqProxy> getAllDonor() {
        List<Donor> allDonor = donorRepo.findAll();

        List<DonorReqProxy> donorList = allDonor.stream().map(d -> mapperUtils.getDonorProxy(d)).toList();
        return donorList;
    }

    @Override
    public DonorReqProxy getDonorById(Long id) {
        Optional<Donor> byId = donorRepo.findById(id);

        if(byId.isEmpty())
            return null;

        Donor donor = byId.get();

        return mapperUtils.getDonorProxy(donor);
    }

    @Override
    public String updateDonor(DonorReqProxy donorReqProxy) {

        Optional<Donor> donorOptional = donorRepo.findById(donorReqProxy.getId());

        if (donorOptional.isEmpty()) {
            return "No donor found";
        }

        Donor donor = donorOptional.get();

        if (donorReqProxy.getName() != null) {
            donor.setName(donorReqProxy.getName());
        }

        if (donorReqProxy.getAddress() != null) {
            donor.setAddress(donorReqProxy.getAddress());
        }

        if (donorReqProxy.getBloodGroup() != null) {
            donor.setBloodGroup(donorReqProxy.getBloodGroup());
        }

        if (donorReqProxy.getWeight() != null) {
            donor.setWeight(donorReqProxy.getWeight());
        }

        if (donorReqProxy.getHeight() != null) {
            donor.setHeight(donorReqProxy.getHeight());
        }

        donorRepo.save(donor);

        return "Updated successfully";
    }



//    @Override
//    public List<DonorProxy> getDonationHistory(Long donor_id) {
//
////        List<Donation> donationHistory = donorRepo.getDonationHistory(donor_id).get();
////
////        List<DonationResponseProxy> listofDonation = donationHistory.stream().map(d -> mapperUtils.getDonationResponse(d)).toList();
////
////        System.out.println("DONATIONs: " + listofDonation);
//
//        return "";
//    }


}
