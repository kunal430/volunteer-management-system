package com.vims.service;

import com.vims.model.Volunteer;
import com.vims.repository.VolunteerRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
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
    public List<Volunteer> getAllVolunteers(){
        return volunteerRepository.getAllVolunteers();
    }
    public Volunteer getVolunteerById(int id){
        return volunteerRepository.findVolunteerById(id);
    }
    public boolean updateVolunteer(int id , Volunteer updateVolunteer){
        return volunteerRepository.updateVolunteer(id , updateVolunteer);
    }

    public boolean deleteVolunteer(int id){
        return volunteerRepository.deleteVolunteer(id);
    }
}
