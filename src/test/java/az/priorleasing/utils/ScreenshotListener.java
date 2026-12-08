package az.priorleasing.utils;

import az.priorleasing.base.BaseTest;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.Arrays;

/** Test uğursuz olanda ekran şəklini target/screenshots qovluğuna yazır. */
public class ScreenshotListener implements ITestListener {

    @Override
    public void onTestFailure(ITestResult result) {
        WebDriver driver = BaseTest.getDriver();
        if (!(driver instanceof TakesScreenshot ts)) return;
        try {
            String params = Arrays.toString(result.getParameters()).replaceAll("[^a-zA-Z0-9._-]", "_");
            String name = result.getMethod().getMethodName() + "_" + params + "_" + System.currentTimeMillis() + ".png";
            Path dir = Path.of("target", "screenshots");
            Files.createDirectories(dir);
            File src = ts.getScreenshotAs(OutputType.FILE);
            Path dest = dir.resolve(name.length() > 180 ? name.substring(0, 180) + ".png" : name);
            Files.copy(src.toPath(), dest, StandardCopyOption.REPLACE_EXISTING);
            System.out.println("[SCREENSHOT] " + dest.toAbsolutePath());
        } catch (IOException | RuntimeException e) {
            System.out.println("[SCREENSHOT] alınmadı: " + e.getMessage());
        }
    }
}
