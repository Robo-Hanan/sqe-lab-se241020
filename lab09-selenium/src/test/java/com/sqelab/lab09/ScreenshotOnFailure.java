package com.sqelab.lab09;

import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.extension.AfterTestExecutionCallback;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

public class ScreenshotOnFailure implements AfterTestExecutionCallback {

    @Override
    public void afterTestExecution(ExtensionContext context) throws Exception {
        if (context.getExecutionException().isEmpty()) {
            return; // the test passed
        }
        BaseTest test = (BaseTest) context.getRequiredTestInstance();
        byte[] image = ((TakesScreenshot) test.driver)
                .getScreenshotAs(OutputType.BYTES);
        Path folder = Path.of("target", "screenshots");
        Files.createDirectories(folder);
        String name = context.getRequiredTestMethod().getName()
                + "-" + System.currentTimeMillis() + ".png";
        Files.write(folder.resolve(name), image);
    }
}
