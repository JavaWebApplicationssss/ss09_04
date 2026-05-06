package com.example.ss09_04.controller;

import com.example.ss09_04.model.SellerRegistrationForm;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.SessionAttributes;
import org.springframework.web.bind.support.SessionStatus;

@Controller
@RequestMapping("/register-seller")
@SessionAttributes("sellerRegistrationForm") // Store this model attribute in session
public class SellerRegistrationController {

    // Initialize the form object in the session
    @ModelAttribute("sellerRegistrationForm")
    public SellerRegistrationForm setUpForm() {
        return new SellerRegistrationForm();
    }

    // Step 1: Personal Information
    @GetMapping("/step1")
    public String step1(Model model) {
        // The form object is automatically added to the model by @ModelAttribute
        return "step1";
    }

    @PostMapping("/step1")
    public String processStep1(@ModelAttribute("sellerRegistrationForm") SellerRegistrationForm form) {
        // Process and validate step 1 data if needed
        System.out.println("Step 1 Data: " + form);
        return "redirect:/register-seller/step2";
    }

    // Step 2: Shop Information
    @GetMapping("/step2")
    public String step2(Model model) {
        // The form object is automatically added to the model by @ModelAttribute
        return "step2";
    }

    @PostMapping("/step2")
    public String processStep2(@ModelAttribute("sellerRegistrationForm") SellerRegistrationForm form) {
        // Process and validate step 2 data if needed
        System.out.println("Step 2 Data: " + form);
        return "redirect:/register-seller/step3";
    }

    // Step 3: Confirmation
    @GetMapping("/step3")
    public String step3(Model model) {
        // The form object is automatically added to the model by @ModelAttribute
        return "step3";
    }

    @PostMapping("/complete")
    public String completeRegistration(@ModelAttribute("sellerRegistrationForm") SellerRegistrationForm form,
                                       SessionStatus status) {
        // This is where you would save the complete form data to the database
        System.out.println("Final Data to save to DB: " + form);

        // Simulate saving to DB
        // databaseService.save(form);

        // IMPORTANT: Clean up the session attribute to prevent memory leaks
        status.setComplete();

        return "success"; // Redirect to a success page
    }
}
