package com.example.assignmentbackend;

import org.springframework.web.bind.annotation.*;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;

@RestController
@RequestMapping("/api/assignments")
@CrossOrigin("*")
public class AssignmentController {

    @Autowired
    private AssignmentRepository repo;

    @GetMapping
    public List<Assignment> getAll() {
        return repo.findAll();
    }

    @PostMapping
    public Assignment create(@RequestBody Assignment a) {
        return repo.save(a);
    }
}
