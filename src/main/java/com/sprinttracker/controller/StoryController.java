package com.sprinttracker.controller;

import com.sprinttracker.model.Story;
import com.sprinttracker.service.StoryService;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api/stories")
@CrossOrigin(origins = "*")
public class StoryController {

    private final StoryService storyService;

    // Constructor Injection
    public StoryController(StoryService storyService) {
        this.storyService = storyService;
    }

    @GetMapping("/test")
    public String test() {
        return "Backend Working";
    }

    // GET
    @GetMapping("/{teamName}")
    public List<Story> getStories(
            @PathVariable String teamName)
            throws IOException {

        return storyService.getStories(teamName);
    }

    // POST
    @PostMapping
    public String addStory(
            @RequestBody Story story)
            throws IOException {

        storyService.addStory(story);

        return "Story Added Successfully";
    }

    // PUT
    @PutMapping("/{teamName}/{storyNo}")
    public String updateStory(
            @PathVariable String teamName,
            @PathVariable String storyNo,
            @RequestBody Story story)
            throws IOException {

        storyService.updateStory(
                teamName,
                storyNo,
                story
        );

        return "Story Updated Successfully";
    }

    // DELETE
    @DeleteMapping("/{teamName}/{storyNo}")
    public String deleteStory(
            @PathVariable String teamName,
            @PathVariable String storyNo)
            throws IOException {

        storyService.deleteStory(
                teamName,
                storyNo
        );

        return "Story Deleted Successfully";
    }
}