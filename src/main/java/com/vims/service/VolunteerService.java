package com.vims.service;

import com.vims.model.Volunteer;
import com.vims.repository.VolunteerRepository;

public class VolunteerService {
    private VolunteerRepository volunteerRepository ;

    public VolunteerService(VolunteerRepository volunteerRepository){
        this.volunteerRepository = volunteerRepository ;
    }

    public boolean addVolunteer(Volunteer volunteer){
        if (volunteerRepository.findVolunteerById(volunteer.getId()) != null){
            return false ;
        }else if (volunteer.getEmail() == null){
            return false ;
        } else if (volunteer.getPhone() == null){
            return false ;
        }else {
            volunteerRepository.saveVolunteer(volunteer);
        }
        return true ;


    }

}
