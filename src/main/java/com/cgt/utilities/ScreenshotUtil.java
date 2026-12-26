package com.cgt.utilities;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public final class ScreenshotUtil {
    private static final DateTimeFormatter FILE_TIME = DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss");

    private ScreenshotUtil() {
    }

    public static Path capture(WebDriver driver, String name) {
        Path screenshot = Path.of("screenshots", name + "-" + LocalDateTime.now().format(FILE_TIME) + ".png");
        try {
            Files.createDirectories(screenshot.getParent());
            Files.copy(((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE).toPath(), screenshot);
            return screenshot;
        } catch (IOException e) {
            throw new IllegalStateException("Unable to save screenshot to " + screenshot.toAbsolutePath(), e);
        }
    }
}