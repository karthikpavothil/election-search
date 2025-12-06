package com.example.votersearch.controller;

import com.example.votersearch.model.Voter;
import com.example.votersearch.repository.VoterRepository;
import org.springframework.core.io.ClassPathResource;
import org.springframework.web.bind.annotation.*;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/voters")
@CrossOrigin
public class VoterController {

    private final VoterRepository repo;

    public VoterController(VoterRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<Voter> search(@RequestParam(value = "search", required = false) String search) {
        if (search == null || search.trim().isEmpty()) {
            return repo.findAllByOrderBySerialno();
        }
        return repo.search(search.trim(), search.trim().toLowerCase());
    }

}
