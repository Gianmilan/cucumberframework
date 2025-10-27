package utils;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ScreenshotHelper {
    public static void takeScreenshot(WebDriver driver, String screenshotName) {
        String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        String fileName = screenshotName + "_" + timestamp + ".png";

        TakesScreenshot screenshot = (TakesScreenshot) driver;
        File srcFile = screenshot.getScreenshotAs(OutputType.FILE);

        String destPath = System.getProperty("user.dir") + "/target/screenshots/" + fileName;
        File destFile = new File(destPath);

        try {
            if (destFile.getParentFile().mkdirs()) {
                IO.println("Created screenshot directory: " + destFile.getParentFile().getAbsolutePath());
            } else if (destFile.getParentFile().exists()) {
                IO.println("Screenshot directory already exists: " + destFile.getParentFile().getAbsolutePath());
            } else {
                throw new IOException("Failed to create screenshot directory: " + destFile.getParentFile().getAbsolutePath());
            }

            FileUtils.copyFile(srcFile, destFile);
            System.out.println("Screenshot saved: " + destPath);
        } catch (IOException e) {
            System.out.println("Failed to save screenshot: " + e.getMessage());
        }

    }

    public static String takeScreenshotAsBase64(WebDriver driver) {
        TakesScreenshot screenshot = (TakesScreenshot) driver;
        return screenshot.getScreenshotAs(OutputType.BASE64);
    }
}
