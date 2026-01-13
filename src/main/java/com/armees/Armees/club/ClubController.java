package com.armees.Armees.club;


import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api")
public class ClubController {
    private final ClubRepository clubRepository;
    public ClubController(ClubRepository clubRepository)
    {
        this.clubRepository = clubRepository;
    }
    @GetMapping("/clubs")
    public List<Club> getAllClubs(@RequestParam(required =
            false) String title) {
        List<Club> clubs = new ArrayList<Club>();
        if (title == null) {
            clubRepository.findAll().forEach(clubs::add); } else {

            clubRepository.findByTitleContaining(title).forEach(clubs::add);
        }
        return clubs;
    }
    @GetMapping("/clubs/{id}")
    public Club getTutorialById(@PathVariable("id") long id) {
        Optional<Club> tutorialData =
                clubRepository.findById(id);
        if (tutorialData.isPresent()) {
            return tutorialData.get();
        } else {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
    }
    @PostMapping("/clubs")
    public Club createClub(@RequestBody Club club) {
        return clubRepository
                .save(new Club(club.getTitle(),
                        club.getDescription()));
    }
    @PutMapping("/clubs/{id}")
    public Club updateClub(@PathVariable("id") long id,
                                   @RequestBody Club club) {
        Optional<Club> clubData =
                clubRepository.findById(id);
        if (clubData.isPresent()) {
            Club _club = clubData.get();
            _club.setTitle(club.getTitle());
            _club.setDescription(club.getDescription());
            return clubRepository.save(_club);
        } else {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
    }
    @DeleteMapping("/clubs/{id}")
    public HttpStatus deleteTutorial(@PathVariable("id") long id) {
        clubRepository.deleteById(id);
        return HttpStatus.NO_CONTENT;
    }
    @DeleteMapping("/clubs")
    public HttpStatus deleteAllTutorials() {
        clubRepository.deleteAll();
        return HttpStatus.NO_CONTENT;
    }
    @GetMapping("/clubs/published")
    public List<Club> findByPublished() {
        return clubRepository.findByPublished(true);
    }
}
