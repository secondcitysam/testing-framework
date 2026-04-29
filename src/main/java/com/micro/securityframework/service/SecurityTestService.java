package com.micro.securityframework.service;

import com.micro.securityframework.entity.ScanTarget;
import com.micro.securityframework.entity.TestResult;
import com.micro.securityframework.repository.ScanTargetRepository;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.time.Duration;
import java.util.List;

@Service
public class SecurityTestService {

    @Autowired
    private ScanTargetRepository scanTargetRepository;

    @Autowired
    private ResultService resultService;

    public void runDummyScan(Long id) {

        ScanTarget target = scanTargetRepository.findById(id).orElse(null);

        if (target == null) {
            return;
        }

        WebDriver driver = null;

        try {

            WebDriverManager.chromedriver().setup();

            ChromeOptions options = new ChromeOptions();

            options.addArguments("--remote-allow-origins=*");
            options.addArguments("--start-maximized");

            driver = new ChromeDriver(options);

            driver.manage()
                    .timeouts()
                    .implicitlyWait(Duration.ofSeconds(5));

            driver.get(target.getUrl());

            runTitleTest(driver, target);
            runXssFieldTest(driver, target);
            runLoginValidationTest(driver, target);

        } catch (Exception e) {

            String shot = null;

            if (driver != null) {
                shot = takeScreenshot(driver, "browser_error");
            }

            saveResult(
                    target.getName(),
                    "Browser Execution",
                    "FAIL",
                    "HIGH",
                    shot
            );

        } finally {

            if (driver != null) {
                driver.quit();
            }
        }
    }

    private void runTitleTest(WebDriver driver,
                              ScanTarget target) {

        try {

            String title = driver.getTitle();

            if (title != null &&
                    !title.trim().isEmpty()) {

                saveResult(
                        target.getName(),
                        "Page Load Test",
                        "PASS",
                        "LOW",
                        null
                );

            } else {

                String shot =
                        takeScreenshot(driver,
                                "page_load_fail");

                saveResult(
                        target.getName(),
                        "Page Load Test",
                        "FAIL",
                        "MEDIUM",
                        shot
                );
            }

        } catch (Exception e) {

            String shot =
                    takeScreenshot(driver,
                            "page_load_error");

            saveResult(
                    target.getName(),
                    "Page Load Test",
                    "FAIL",
                    "MEDIUM",
                    shot
            );
        }
    }

    private void runXssFieldTest(WebDriver driver,
                                 ScanTarget target) {

        try {

            WebElement input =
                    driver.findElement(By.tagName("input"));

            input.clear();
            input.sendKeys("<script>alert(1)</script>");

            saveResult(
                    target.getName(),
                    "XSS Input Test",
                    "PASS",
                    "MEDIUM",
                    null
            );

        } catch (Exception e) {

            String shot =
                    takeScreenshot(driver,
                            "xss_skipped");

            saveResult(
                    target.getName(),
                    "XSS Input Test",
                    "SKIPPED",
                    "LOW",
                    shot
            );
        }
    }

    private void runLoginValidationTest(WebDriver driver,
                                        ScanTarget target) {

        try {

            List<WebElement> inputs =
                    driver.findElements(By.tagName("input"));

            if (inputs.size() >= 2) {

                inputs.get(0).clear();
                inputs.get(0).sendKeys("wronguser");

                inputs.get(1).clear();
                inputs.get(1).sendKeys("wrong123");

                saveResult(
                        target.getName(),
                        "Invalid Login Test",
                        "PASS",
                        "LOW",
                        null
                );

            } else {

                String shot =
                        takeScreenshot(driver,
                                "login_skipped");

                saveResult(
                        target.getName(),
                        "Invalid Login Test",
                        "SKIPPED",
                        "LOW",
                        shot
                );
            }

        } catch (Exception e) {

            String shot =
                    takeScreenshot(driver,
                            "login_error");

            saveResult(
                    target.getName(),
                    "Invalid Login Test",
                    "FAIL",
                    "MEDIUM",
                    shot
            );
        }
    }

    private void saveResult(String target,
                            String type,
                            String result,
                            String severity,
                            String screenshotPath) {

        TestResult tr = new TestResult();

        tr.setTargetName(target);
        tr.setTestType(type);
        tr.setResult(result);
        tr.setSeverity(severity);
        tr.setScreenshotPath(screenshotPath);

        resultService.saveResult(tr);
    }

    private String takeScreenshot(WebDriver driver,
                                  String name) {

        try {

            File src =
                    ((TakesScreenshot) driver)
                            .getScreenshotAs(OutputType.FILE);

            String dir =
                    "src/main/resources/static/screenshots/";

            Files.createDirectories(Path.of(dir));

            String fileName =
                    dir + name + "_"
                            + System.currentTimeMillis()
                            + ".png";

            Files.copy(
                    src.toPath(),
                    Path.of(fileName),
                    StandardCopyOption.REPLACE_EXISTING
            );

            return fileName.replace(
                    "src/main/resources/static/",
                    ""
            );

        } catch (Exception e) {
            return null;
        }
    }
}