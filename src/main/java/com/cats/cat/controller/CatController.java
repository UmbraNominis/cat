package com.cats.cat.controller;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.security.Principal;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;

import com.cats.cat.entity.Cat;
import com.cats.cat.entity.User;
import com.cats.cat.repository.CatRepository;
import com.cats.cat.repository.UserRepository;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class CatController {

    private final CatRepository repoCat;
    private final UserRepository repoUser;

    public CatController(CatRepository repoCat, UserRepository repoUser) {
        super();

        this.repoCat = repoCat;
        this.repoUser = repoUser;
    }
    
    @GetMapping("/cats")
    public String cats(@RequestParam(required = false) String name,
        @RequestParam(required = false) Boolean mine,
        Principal principal,
        Model model) {

        // If there is Mine value and it is True and a User is Logged In...
        if (mine != null && mine && principal != null) {
            // Get the Users Cats
            model.addAttribute("cats", repoCat.findByOwnerUsername(principal.getName()));
        }
        // If there is a Name in the Filter Box...
        else if (name != null && !name.isBlank()) {
            // Get the Cats with Containing Text
            model.addAttribute("cats", repoCat.findByNameContainingIgnoreCase(name));
        }
        else {
            // Add All Cats to the Model
            model.addAttribute("cats", repoCat.findAll());
        }
        
        model.addAttribute("name", name);
        model.addAttribute("mine", mine);

        return "cats";
    }

    @GetMapping("/cats/add")
    public String showAddCatForm() {
        return "addCat";
    }

    @PostMapping("/cats/add")
    public String addCat(
        @RequestParam("name") String name,
        @RequestParam("age") int age,
        @RequestParam("imageFile") MultipartFile imageFile,
        Principal principal) throws IOException {
        
        // Create new Cat
        Cat cat = new Cat();
        // Set its Name
        cat.setName(name);
        // Set its Age
        cat.setAge(age);

        // If there is an Image File...
        if (!imageFile.isEmpty()) {
            // Set a File name that also adds a Time for Uniqueness
            String fileName = imageFile.getOriginalFilename() + "_" +System.currentTimeMillis();
            // Set the File Path that is Routed to a File System Path
            Path uploadPath = Paths.get("uploads/cats"); 
            // If the Directory of the Upload Path Doesnt Exist...  
            if (!Files.exists(uploadPath)) {
                // ...Create it
                Files.createDirectories(uploadPath);
            }
            // Get the Full Path
            Path filePath = uploadPath.resolve(fileName);
            // Copy the File
            Files.copy(imageFile.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);
            // Set the Cats Image Url
            cat.setImageUrl("/images/cats/" + fileName);
        }

        // Try to Find the User
        User user = repoUser.findByUsername(principal.getName())
            .orElseThrow(() -> new RuntimeException("User not Found"));
        
        // Set the Owner as the User
        cat.setOwner(user);

        // Save the Cat to the DB
        repoCat.save(cat);
        // Return to Cats Page
        return "redirect:/cats";
    }
    
    @GetMapping("/cats/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model, Principal principal) {
        // Try to Find the Cat to Edit
        Cat cat = repoCat.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Invalid cat ID"));
    
        // Is the Person trying to Edit the Owner?
        if (!cat.getOwner().getUsername().equals(principal.getName())) {
            return "redirect:/cats";
        }
        
        // Update Cat
        model.addAttribute("cat", cat);
        return "editCat";
    }
    
    @PostMapping("/cats/edit")
    public String editCat(@RequestParam Long id,
        @RequestParam String name,
        @RequestParam int age,
        @RequestParam("imageFile") MultipartFile imageFile,
        Principal principal) throws IOException {
        // Try to Find the Cat to Edit
        Cat cat = repoCat.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Invalid cat ID"));
                        
        // Is the Person trying to Edit the Owner?
        if (!cat.getOwner().getUsername().equals(principal.getName())) {
            return "redirect:/cats";
        }
    
        // Set Its Name and Age
        cat.setName(name);
        cat.setAge(age);
    
        // If there is a New Image provided...
        if (!imageFile.isEmpty()) {
            // Set a File name that also adds a Time for Uniqueness
            String fileName = imageFile.getOriginalFilename() + "_" +System.currentTimeMillis();
            // Set the File Path that is Routed to a File System Path
            Path uploadPath = Paths.get("uploads/cats"); 
            // If the Directory of the Upload Path Doesnt Exist...  
            if (!Files.exists(uploadPath)) {
                // ...Create it
                Files.createDirectories(uploadPath);
            }
            // Get the Full Path
            Path filePath = uploadPath.resolve(fileName);
            // Copy the File
            Files.copy(imageFile.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);
            // Set the Cats Image Url
            cat.setImageUrl("/images/cats/" + fileName);
        }
    
        // Save the Cat
        repoCat.save(cat);
        // Redirect to the Cats Page
        return "redirect:/cats";
    }

    @PostMapping("/cats/delete/{id}")
    public String deleteCat(@PathVariable Long id, Principal principal) {
        // Try to Find the Cat to Edit
        Cat cat = repoCat.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Invalid cat ID"));

        // Is the Person trying to Edit the Owner?
        if (!cat.getOwner().getUsername().equals(principal.getName())) {
            return "redirect:/cats";
        }

        // Delete the Cat
        repoCat.delete(cat);
        // Redirect to the Cats Page
        return "redirect:/cats";
    }
}
