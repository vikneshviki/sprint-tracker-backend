package com.sprinttracker.service;

import com.sprinttracker.model.Story;
import com.sprinttracker.util.ExcelUtil;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.List;

@Service
public class StoryService {

    public void addStory(Story story) throws IOException {
        ExcelUtil.writeStory(story);
    }

    public List<Story> getStories(String teamName)
            throws IOException {

        return ExcelUtil.readStoriesByTeam(teamName);
    }

    public void updateStory(String teamName,
                            String storyNo,
                            Story story) throws IOException {

        ExcelUtil.updateStory(teamName, storyNo, story);
    }

    public void deleteStory(String teamName,
                            String storyNo) throws IOException {

        ExcelUtil.deleteStory(teamName, storyNo);
    }
}