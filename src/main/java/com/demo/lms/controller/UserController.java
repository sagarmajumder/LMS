package com.demo.lms.controller;


import com.demo.lms.persistence.entity.User;
import com.demo.lms.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;


    @PostMapping("/login")
    public String login(@RequestParam String userid, @RequestParam String password) {
        boolean success = userService.login(userid, password);
        if (success) {
            return "Login Successful";
        } else {
            return "Invalid userid or password";
        }
}
    @PostMapping("/add")
    public String addUser(@RequestBody User user) {

        boolean added = userService.addUser(user);
        return added ? "User added successfully" : "Username already exists";

    }
    @PutMapping("/update")
    public ResponseEntity<String> updateUser(@RequestBody User user) {

        boolean updated = userService.updateUser(user);

        if (updated) {
            return ResponseEntity.ok("User updated successfully");
        } else {
            return ResponseEntity.badRequest().body("User update failed");
        }
    }

    @DeleteMapping("/delete/{userid}")
    public ResponseEntity<String> deleteUser(@PathVariable String userid){

        boolean deleted = userService.deleteUser(userid);

        if (deleted) {
            return ResponseEntity.ok("User deleted successfully");
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("User not found");
        }
    }

}




