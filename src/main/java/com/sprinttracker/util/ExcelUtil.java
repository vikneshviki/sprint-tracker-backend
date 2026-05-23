package com.sprinttracker.util;

import com.sprinttracker.model.Story;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Font;

import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import java.util.ArrayList;
import java.util.List;

public class ExcelUtil {

    private static final String FILE_NAME =
            "sprint_tracker.xlsx";

    // CREATE WORKBOOK
    private static Workbook getWorkbook()
            throws IOException {

        File file = new File(FILE_NAME);

        // Create workbook if file not exists
        if (!file.exists()) {

            Workbook workbook = new XSSFWorkbook();

            FileOutputStream fos =
                    new FileOutputStream(FILE_NAME);

            workbook.write(fos);

            fos.close();
            workbook.close();
        }

        FileInputStream fis =
                new FileInputStream(FILE_NAME);

        return new XSSFWorkbook(fis);
    }

    // CREATE TEAM SHEET
    // CREATE TEAM SHEET
    public static void createTeamSheet(
            String teamName)
            throws IOException {

        Workbook workbook = getWorkbook();

        Sheet sheet = workbook.getSheet(teamName);

        if (sheet == null) {

            sheet = workbook.createSheet(teamName);

            // HEADER STYLE
            CellStyle headerStyle =
                    workbook.createCellStyle();

            Font font = workbook.createFont();

            font.setBold(true);

            headerStyle.setFont(font);

            // CREATE HEADER ROW
            Row header = sheet.createRow(0);

            String[] headers = {
                    "SPRINT NAME",
                    "FROM DATE",
                    "TO DATE",
                    "STORY NUMBER",
                    "STORY NAME",
                    "FEATURE NUMBER",
                    "FEATURE OVERVIEW",
                    "STORY POINTS",
                    "ASSIGNEE"
            };

            // ADD HEADER CELLS
            for (int i = 0; i < headers.length; i++) {

                Cell cell = header.createCell(i);

                cell.setCellValue(headers[i]);

                cell.setCellStyle(headerStyle);

                // AUTO SIZE COLUMN
                sheet.autoSizeColumn(i);
            }
        }

        FileOutputStream fos =
                new FileOutputStream(FILE_NAME);

        workbook.write(fos);

        fos.close();
        workbook.close();
    }

    // WRITE STORY
    public static void writeStory(Story story)
            throws IOException {

        createTeamSheet(story.getTeamName());

        Workbook workbook = getWorkbook();

        Sheet sheet =
                workbook.getSheet(
                        story.getTeamName());

        int rowNum =
                sheet.getLastRowNum() + 1;

        Row row = sheet.createRow(rowNum);

        row.createCell(0)
                .setCellValue(story.getSprintName());

        row.createCell(1)
                .setCellValue(story.getFromDate());

        row.createCell(2)
                .setCellValue(story.getToDate());

        row.createCell(3)
                .setCellValue(story.getStoryNumber());

        row.createCell(4)
                .setCellValue(story.getStoryName());

        row.createCell(5)
                .setCellValue(story.getFeatureNumber());

        row.createCell(6)
                .setCellValue(story.getFeatureOverview());

        row.createCell(7)
                .setCellValue(story.getStoryPoints());

        row.createCell(8)
                .setCellValue(story.getAssignee());

        FileOutputStream fos =
                new FileOutputStream(FILE_NAME);

        workbook.write(fos);

        fos.close();
        workbook.close();
    }

    // READ STORIES
    public static List<Story> readStoriesByTeam(
            String teamName)
            throws IOException {

        List<Story> stories =
                new ArrayList<>();

        Workbook workbook = getWorkbook();

        Sheet sheet =
                workbook.getSheet(teamName);

        if (sheet == null) {
            return stories;
        }

        for (Row row : sheet) {

            // Skip header row
            if (row.getRowNum() == 0) {
                continue;
            }

            Story story = new Story();

            story.setTeamName(teamName);

            story.setSprintName(
                    row.getCell(0).getStringCellValue());

            story.setFromDate(
                    row.getCell(1).getStringCellValue());

            story.setToDate(
                    row.getCell(2).getStringCellValue());

            story.setStoryNumber(
                    row.getCell(3).getStringCellValue());

            story.setStoryName(
                    row.getCell(4).getStringCellValue());

            story.setFeatureNumber(
                    row.getCell(5).getStringCellValue());

            story.setFeatureOverview(
                    row.getCell(6).getStringCellValue());

            story.setStoryPoints(
                    (int) row.getCell(7)
                            .getNumericCellValue());

            story.setAssignee(
                    row.getCell(8).getStringCellValue());

            stories.add(story);
        }

        workbook.close();

        return stories;
    }

    // UPDATE STORY
    public static void updateStory(
            String teamName,
            String storyNo,
            Story updatedStory)
            throws IOException {

        Workbook workbook = getWorkbook();

        Sheet sheet =
                workbook.getSheet(teamName);

        if (sheet == null) {
            return;
        }

        for (Row row : sheet) {

            // Skip header row
            if (row.getRowNum() == 0) {
                continue;
            }

            String existingStoryNo =
                    row.getCell(3)
                            .getStringCellValue();

            // Match story number
            if (existingStoryNo.equals(storyNo)) {

                row.getCell(0)
                        .setCellValue(
                                updatedStory.getSprintName());

                row.getCell(1)
                        .setCellValue(
                                updatedStory.getFromDate());

                row.getCell(2)
                        .setCellValue(
                                updatedStory.getToDate());

                row.getCell(4)
                        .setCellValue(
                                updatedStory.getStoryName());

                row.getCell(5)
                        .setCellValue(
                                updatedStory.getFeatureNumber());

                row.getCell(6)
                        .setCellValue(
                                updatedStory.getFeatureOverview());

                row.getCell(7)
                        .setCellValue(
                                updatedStory.getStoryPoints());

                row.getCell(8)
                        .setCellValue(
                                updatedStory.getAssignee());

                break;
            }
        }

        FileOutputStream fos =
                new FileOutputStream(FILE_NAME);

        workbook.write(fos);

        fos.close();
        workbook.close();
    }

    // DELETE STORY
    public static void deleteStory(
            String teamName,
            String storyNo)
            throws IOException {

        Workbook workbook = getWorkbook();

        Sheet sheet =
                workbook.getSheet(teamName);

        if (sheet == null) {
            return;
        }

        int rowIndex = -1;

        for (Row row : sheet) {

            // Skip header row
            if (row.getRowNum() == 0) {
                continue;
            }

            String existingStoryNo =
                    row.getCell(3)
                            .getStringCellValue();

            if (existingStoryNo.equals(storyNo)) {

                rowIndex = row.getRowNum();
                break;
            }
        }

        // Delete row
        if (rowIndex != -1) {

            int lastRow =
                    sheet.getLastRowNum();

            if (rowIndex < lastRow) {

                sheet.shiftRows(
                        rowIndex + 1,
                        lastRow,
                        -1
                );
            }
        }

        FileOutputStream fos =
                new FileOutputStream(FILE_NAME);

        workbook.write(fos);

        fos.close();
        workbook.close();
    }
}
