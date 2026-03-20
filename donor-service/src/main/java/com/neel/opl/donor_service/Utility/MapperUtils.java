package com.neel.opl.donor_service.Utility;

import com.neel.opl.donor_service.entity.Donor;
import com.neel.opl.donor_service.proxy.DonorReqProxy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import tools.jackson.databind.ObjectMapper;

@Component
public class MapperUtils {

    @Autowired
    private ObjectMapper objectMapper;

    public Donor getDonorEntity(DonorReqProxy donorProxy)
    {
        return objectMapper.convertValue(donorProxy, Donor.class);
    }

    public DonorReqProxy getDonorProxy(Donor donor)
    {
        return objectMapper.convertValue(donor, DonorReqProxy.class);
    }

}
