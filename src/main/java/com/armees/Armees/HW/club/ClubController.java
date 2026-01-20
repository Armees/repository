package com.armees.Armees.HW.club;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/clubs")
public class ClubController {
    private final ClubRepository clubRepository;

    public ClubController(ClubRepository clubRepository)
    {
        this.clubRepository = clubRepository;
    }

    @PostMapping
    public Club create(@RequestBody Club club) {
        return clubRepository.save(club);
    }

    @GetMapping
    public List<Club> all() {
        return clubRepository.findAll();
    }

    @GetMapping("/{id}")
    public Club one(@PathVariable Long id) {
        return clubRepository.findById(id).orElseThrow();
    }

    @PutMapping("/{id}")
    public Club update(@PathVariable Long id, @RequestBody Club club) {
        club.setId(id);
        return clubRepository.save(club);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        clubRepository.deleteById(id);
    }
}
