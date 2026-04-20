package com.neel.opl.donor_service.service.implementaion;

import com.neel.opl.donor_service.Utility.MapperUtils;
import com.neel.opl.donor_service.entity.Donor;
import com.neel.opl.donor_service.proxy.DonorReqProxy;
import com.neel.opl.donor_service.proxy.PageResponse;
import com.neel.opl.donor_service.repository.DonorRepo;
import com.neel.opl.donor_service.service.DonorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DonorServiceImpl implements DonorService{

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
    public PageResponse<DonorReqProxy> getAllDonor(int page, int size) {
        return PageResponse.from(
                donorRepo.findAll(PageRequest.of(page, size))
                         .map(mapperUtils::getDonorProxy)
        );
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
    public DonorReqProxy getDonorByUserId(Long id) {
        Donor donor = donorRepo.findByUserId(id).get();
        return mapperUtils.getDonorProxy(donor);
    }

    @Override
    public DonorReqProxy getDonorByEmail(String email) {
        Donor donor = donorRepo.findByEmail(email).get();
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

    @Override
    public String deleteDonor(Long id) {
        donorRepo.deleteById(id);
        return "Delete successfully";
    }
}
