package com.vims.controller;

import com.vims.model.Volunteer;
import com.vims.service.VolunteerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/volunteer")
public class VolunteerController {
    private final VolunteerService volunteerService ;

    @Autowired
    public VolunteerController( VolunteerService volunteerService){
        this.volunteerService = volunteerService ;
    }
    @PostMapping("/add")
    public ResponseEntity<String> addVolunteer(@RequestBody Volunteer volunteer) {
        boolean saved = volunteerService.addVolunteer(volunteer);

        if (saved) {
            return ResponseEntity.ok("Volunteer added successfully");
        } else {
            return ResponseEntity.badRequest().body("Volunteer not added");
        }
    }
    @GetMapping("/all")
    public ResponseEntity<List<Volunteer>> getAllVolunteer(){
        List<Volunteer> volunteers = volunteerService.getAllVolunteers();
        return ResponseEntity.ok(volunteers);
    }
    @GetMapping("/{id}")
    public ResponseEntity<Object> getVolunteerById(@PathVariable int id){
        Volunteer volunteer = volunteerService.getVolunteerById(id);

        if(volunteer != null){
            return ResponseEntity.ok(volunteer);
        }else {
            return ResponseEntity.status(404).body("Volunteer not found with is : "+id);
        }
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<String> updateVolunteer(@PathVariable int id , @RequestBody Volunteer updateVolunteer){
        boolean update = volunteerService.updateVolunteer(id , updateVolunteer);
        if(update){
            return ResponseEntity.ok("Volunteer updated successfully");
        }else {
            return ResponseEntity.status(404).body("Volunteer not found with id : "+ id);
        }
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteVolunteer(@PathVariable int id){
        boolean deleted = volunteerService.deleteVolunteer(id);

        if(deleted){
            return ResponseEntity.ok("Vlunteer deleted successfully");
        }else{
            return ResponseEntity.status(404).body("Volunteer not found with id : "+id);
        }
    }
}
