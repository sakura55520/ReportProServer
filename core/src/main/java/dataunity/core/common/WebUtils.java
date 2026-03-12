/*
 * ReportX
 * <p>
 * Copyright 2021
 * <p>
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 * <p>
 * http://www.apache.org/licenses/LICENSE-2.0
 * <p>
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package dataunity.core.common;

import dataunity.core.base.exception.Exceptions;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.springframework.util.FileCopyUtils;

import java.io.File;
import java.io.IOException;
import java.net.URL;


@Slf4j
public class WebUtils {

    private static final Integer DEFAULT_TIMEOUT = 60;

    public static WebDriver createWebDriver() throws Exception {

        String driverPath = Application.getProperty("dataunity.screenshot.webdriver-path");

        if (StringUtils.isEmpty(driverPath)) {
            Exceptions.msg("message.not.found.webdriver");
        }

        String driverType = Application.getProperty("dataunity.screenshot.webdriver-type");

        switch (driverType) {
            case "CHROME":
                return createChromeWebDriver(driverPath);
            default:
                Exceptions.msg("message.unsupported.webdriver", driverType);
        }
        return null;
    }

    private static String fileName(File path) throws IOException {
        File f = File.createTempFile("导出图片-", ".png", path);
        String filename = f.getName();
        f.delete();
        return filename;
    }

    public static <T> T screenShot(String url, OutputType<T> outputType, int imageWidth)
        throws Exception {
        WebDriver webDriver = createWebDriver();
        T output = null;
        try {
            try {
                webDriver.get(url);
                webDriver.manage().window()
                    .setSize(new Dimension(3840, 2160));
            } catch (Exception e) {
                Exceptions.e(e);
            }

            try {
//            WebDriverWait wait = new WebDriverWait(webDriver, Duration.ofSeconds(getTimeout()));
                WebDriverWait wait = new WebDriverWait(webDriver, getTimeout());


                ExpectedCondition<WebElement> ConditionOfSign = ExpectedConditions.presenceOfElementLocated(
                    By.id("headlessBrowserRenderSign"));
                ExpectedCondition<WebElement> ConditionOfWidth = ExpectedConditions.presenceOfElementLocated(
                    By.id("width"));
                ExpectedCondition<WebElement> ConditionOfHeight = ExpectedConditions.presenceOfElementLocated(
                    By.id("height"));
                wait.until(
                    ExpectedConditions.and(ConditionOfSign, ConditionOfWidth, ConditionOfHeight));

//                wait.until(
//                    ExpectedConditions.and(ConditionOfWidth, ConditionOfHeight));

                Double contentWidth = Double.parseDouble(
                    webDriver.findElement(By.id("width")).getAttribute("value"));

                Double contentHeight = Double.parseDouble(
                    webDriver.findElement(By.id("height")).getAttribute("value"));

                if (imageWidth > 0 && imageWidth != contentWidth) {
                    // scale the window
                    webDriver.manage().window()
                        .setSize(new Dimension(imageWidth, contentHeight.intValue()));
                }
                Thread.sleep(1500);
                // scale the window again
                contentWidth = Double.parseDouble(
                    webDriver.findElement(By.id("width")).getAttribute("value"));
                contentWidth = contentWidth > 0 ? contentWidth : 3840;
                contentHeight = Double.parseDouble(
                    webDriver.findElement(By.id("height")).getAttribute("value"));
                contentHeight = contentHeight > 0 ? contentHeight : 2160;
                webDriver.manage().window()
                    .setSize(new Dimension(contentWidth.intValue(), contentHeight.intValue()));
                Thread.sleep(10000);

                TakesScreenshot screenshot = (TakesScreenshot) webDriver;
                output = screenshot.getScreenshotAs(outputType);
                return output;
            } catch (Exception e) {
//                Exceptions.e(e);

                Double contentWidth = Double.parseDouble(
                    webDriver.findElement(By.id("width")).getAttribute("value"));

                Double contentHeight = Double.parseDouble(
                    webDriver.findElement(By.id("height")).getAttribute("value"));

                if (imageWidth > 0 && imageWidth != contentWidth) {
                    // scale the window
                    webDriver.manage().window()
                        .setSize(new Dimension(imageWidth, contentHeight.intValue()));
                }
                Thread.sleep(1500);
                // scale the window again
                contentWidth = Double.parseDouble(
                    webDriver.findElement(By.id("width")).getAttribute("value"));
                contentWidth = contentWidth > 0 ? contentWidth : 3840;
                contentHeight = Double.parseDouble(
                    webDriver.findElement(By.id("height")).getAttribute("value"));
                contentHeight = contentHeight > 0 ? contentHeight : 2160;
                webDriver.manage().window()
                    .setSize(new Dimension(contentWidth.intValue(), contentHeight.intValue()));
                Thread.sleep(10);

                TakesScreenshot screenshot = (TakesScreenshot) webDriver;
                output = screenshot.getScreenshotAs(outputType);
                return output;
            }
        } finally {
            webDriver.quit();
        }
//        return output;
    }

    public static void main(String[] args) throws Exception {
        screenShot2File(
            "http://10.10.16.203:8010/shareDashboard/0a3e4807315a43d0a863945c1e410af9?type=NONE",
            ".", 1920);
    }

    public static File screenShot2File(String url, String path, int imageWidth)
        throws Exception {
        if (imageWidth <= 1920) {
            imageWidth = 1920;
        }

        File temp = screenShot(url, OutputType.FILE, imageWidth);
        path = FileUtils.concatPath(path, temp.getName());
        File file = new File(path);

        FileUtils.delete(file);

        FileUtils.mkdirParentIfNotExist(path);

        FileCopyUtils.copy(temp, file);

        FileUtils.delete(temp);

        return file;
    }

    public static Integer getTimeout() {
        return Integer.parseInt(Application.getProperty("dataunity.screenshot.timeout-seconds",
            DEFAULT_TIMEOUT.toString()));
    }

    private static WebDriver createChromeWebDriver(String driverPath) throws Exception {

        ChromeOptions options = new ChromeOptions();
        options.addArguments("headless");
        options.addArguments("no-sandbox");
        options.addArguments("disable-gpu");
        options.addArguments("disable-features=NetworkService");
        options.addArguments("ignore-certificate-errors");
        options.addArguments("silent-launch");
        options.addArguments("disable-application-cache");
        options.addArguments("disable-web-security");
        options.addArguments("no-proxy-server");
        options.addArguments("disable-dev-shm-usage");
        options.addArguments("window-size=2048,1536");

        if (isRemoteDriver(driverPath)) {
            return new RemoteWebDriver(new URL(driverPath), options);
        }

        System.setProperty(ChromeDriverService.CHROME_DRIVER_EXE_PROPERTY, driverPath);

        return new ChromeDriver(options);
    }

    private static boolean isRemoteDriver(String driverPath) {
        return driverPath.startsWith("http");
    }
}
