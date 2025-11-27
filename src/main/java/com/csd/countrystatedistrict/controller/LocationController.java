package com.csd.countrystatedistrict.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@RestController
@RequestMapping("/api/location")
public class LocationController {
    //get countries
    @GetMapping("/countries")
    public List<String> getCountries(){
        return List.of("USA", "Canada", "India");

    }

//get states by country
    @GetMapping("/states/{country}")
    public List<String> getStates(@PathVariable String country){

        if(country.equals("India")){
          return List.of("Andhra Pradesh", "Telengana","Karnataka");
        } else{
            if(country.equals("USA")){
                return List.of("California", "Texas","Florida");
            } else{
                return List.of("Ontario", "Quebec","British Columbia"); 
            }
        }
        }
        
    //get districts by state
    @GetMapping("/districts/{state}")
    public List<String> getDestricts(@PathVariable String state){
        if(state.equals("Andhra Pradesh")){
            return List.of("Guntur", "Nellore","Chittoor","Kakinada","Vijayawada");
        }else if(state.equals("Telangana")){
            return List.of("Hyderabad", "Warangal","Nizamabad","Karimnagar","Khammam");
        }
        else if(state.equals("Karnataka")){
            return List.of("Bangalore", "Mysore","Mangalore","Hubli","Belgaum");
    }
    else{
        return List.of("");
    }
  }
}
