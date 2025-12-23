package com.example.first_project.controller;


import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.security.crypto.password.PasswordEncoder;


import com.example.first_project.model.User;
import com.example.first_project.repository.UserRepository;

@Controller
public class SecurityController {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public SecurityController(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // @GetMapping("/")
    // public String index() {
    //     return "index";  // your index.html
    // }

    @GetMapping("/login")
    public String login() {
        return "login";  // your login.html
    }
    
    // @GetMapping("/login")
    // public String login(Authentication auth) {
    //     if(auth.isAuthenticated()){            
    //         return "redirect:/";    // redirect logged-in users to home page
    //     }
    //     return "login";  // your login.html
    // }

    @GetMapping("/signup")
    public String registerForm() {
        return "signup";  // your register.html
    }

    @PostMapping("/signup")
public String registerUser(@RequestParam String username,
                           @RequestParam String password) {

    System.out.println("SIGNUP CALLED"); // debug

    User user = new User();
    user.setUsername(username);
    user.setPassword(passwordEncoder.encode(password));
    user.setRole("USER");

    userRepository.save(user);

    return "redirect:/login?success";
}


    @GetMapping("/admin")
    public String admin(){
        return "admin/admin";
    }

    

}