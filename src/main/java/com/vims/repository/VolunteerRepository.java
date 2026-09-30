package com.vims.repository;

import com.vims.model.Volunteer;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository

public class VolunteerRepository {

    private List<Volunteer> volunteers = new ArrayList<>() ;

    public void saveVolunteer(Volunteer volunteer){
        volunteers.add(volunteer) ;
    }

    public List<Volunteer> getAllVolunteers(){
        return volunteers ;
    }

    public Volunteer findVolunteerById(int id){
        for(Volunteer volunteers: volunteers){
            if(volunteers.getId() == id ){
                return volunteers ;
            }
        }
        return  null ;
    }

    public boolean deleteVolunteer(int id){
        for (Volunteer volunteer : volunteers){
            if(volunteer.getId() == id ){
                volunteers.remove(volunteer) ;
                return true ;
            }
        }
        return false;
    }

    public boolean  updateVolunteer(int id, Volunteer updatedVolunteer){
        for (Volunteer volunteer : volunteers){
            if(volunteer.getId() == id){
                volunteer.setName(updatedVolunteer.getName());
                volunteer.setEmail(updatedVolunteer.getEmail());
                return true;
            }
        }
        return false;
    }
}
