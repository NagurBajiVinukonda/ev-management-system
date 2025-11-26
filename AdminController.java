package com.ev_centers.project.controller;

import com.ev_centers.project.entity.EvOwner;
import com.ev_centers.project.service.AdminService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@CrossOrigin
@RestController
@RequestMapping("/api/admin")
public class AdminController {

    @Autowired
    private AdminService adminService;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody HashMap<String,String> loginRequest){
        HashMap<String, Object> response = new HashMap<>();
        try{
            String username = loginRequest.get("username");
            String password = loginRequest.get("password");

            if(username == null || password ==null || username.isEmpty() || password.isEmpty()){
                response.put("msg","Enter the required fields");
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
            }

            if("Admin".equals(username) && "admin123".equals(password)){
                response.put("msg","Login successful");
                response.put("username",username);
                return ResponseEntity.ok(response);
            }
            else{
                response.put("msg","Invalid username and password");
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
            }
        }
        catch (Exception e){
            response.put("msg","An error occur during login");
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    @PostMapping("/add-ev-owner")
    public ResponseEntity<?> addEvowner(@RequestBody EvOwner evOwner){
        HashMap<String,Object> response = new HashMap<>();
        try{
            EvOwner addedOwner = adminService.addEvowner(evOwner);
            response.put("msg","EVOwner added successfully");
            response.put("OwnerId",addedOwner.getId());
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        }
        catch (RuntimeException e){
            response.put("msg",e.getMessage());
            return ResponseEntity.status(HttpStatus.CONFLICT).body(response);
        }
        catch (Exception e){
            response.put("msg","An error occured while adding owner");
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    @PostMapping("/logout")
    public ResponseEntity<?> logout(HttpServletRequest request) {
        try {
            HttpSession session = request.getSession(false);
            if (session != null) {
                session.invalidate();
            }
            return new ResponseEntity<>(Map.of("msg","Logout successful"), HttpStatus.OK);

        } catch (Exception e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }


}
