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

import com.assertthat.selenium_shutterbug.core.Shutterbug;
import dataunity.core.base.exception.Exceptions;
import lombok.extern.slf4j.Slf4j;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.awt.image.BufferedImage;
import java.io.File;

import static com.assertthat.selenium_shutterbug.core.Capture.FULL;
import static dataunity.core.common.WebUtils.createWebDriver;
import static dataunity.core.common.WebUtils.getTimeout;


@Slf4j
public class ScreenShotUtils {

    //效果：缺下半部分，此路不通
    public static File screenShotBody(String url, String savePath)
        throws Exception {
        WebDriver webDriver = createWebDriver();
        File image = null;
        try {
            webDriver.get(url);
            Thread.sleep(getTimeout() * 10000L);
            WebElement el = webDriver.findElement(By.tagName("body"));
            image = el.getScreenshotAs(OutputType.FILE);
            return image;
        } finally {
            webDriver.quit();
        }
    }

    //效果：只有1920*600，此路不通
    public static <T> T screenShotWindow(String url, OutputType<T> outputType)
        throws Exception {
        WebDriver webDriver = createWebDriver();
        T output = null;
        try {
            try {
                webDriver.get(url);
            } catch (Exception e) {
                Exceptions.e(e);
            }

            try {
                Thread.sleep(1500);
                // scale the window again
                webDriver.manage().window()
                    .setSize(new Dimension(1920, 600));
                Thread.sleep(5000);

                TakesScreenshot screenshot = (TakesScreenshot) webDriver;
                output = screenshot.getScreenshotAs(outputType);
                return output;
            } catch (Exception e) {
                Exceptions.e(e);
            }


        } finally {
            webDriver.quit();
        }
        return output;
    }

    //效果：只有3840*8640，但是图片不是在最上面
    public static <T> T screenShotWindow2(String url, OutputType<T> outputType)
        throws Exception {
        WebDriver webDriver = createWebDriver();
        T output = null;
        try {
            try {
                webDriver.get(url);
            } catch (Exception e) {
                Exceptions.e(e);
            }

            try {
                Thread.sleep(15000);
                // scale the window again
                webDriver.manage().window()
                    .setSize(new Dimension(3840, 8640));
                Thread.sleep(5000);

                TakesScreenshot screenshot = (TakesScreenshot) webDriver;
                output = screenshot.getScreenshotAs(outputType);
                return output;
            } catch (Exception e) {
                Exceptions.e(e);
            }


        } finally {
            webDriver.quit();
        }
        return output;
    }

    //JS获取body父节点大小
    public static <T> T screenShotWindow3(String url, OutputType<T> outputType)
        throws Exception {
        WebDriver webDriver = createWebDriver();
        T output = null;
        try {
            try {
                webDriver.get(url);
            } catch (Exception e) {
                Exceptions.e(e);
            }

            try {
                Thread.sleep(15000);
//                // scale the window again
//                webDriver.manage().window()
//                    .setSize(new Dimension(3840, 8640));
//                Thread.sleep(5000);

                JavascriptExecutor javascriptExecutor = (JavascriptExecutor) webDriver;

                String width = javascriptExecutor.executeScript(
                    "return document.body.parentNode.scrollWidth").toString();
                String height = javascriptExecutor.executeScript(
                    "return document.body.parentNode.scrollHeight").toString();

                log.info("width {}", width);
                log.info("height {}", height);

                webDriver.manage().window()
                    .setSize(new Dimension(Integer.valueOf(width), Integer.valueOf(height)));
                Thread.sleep(5000);

                TakesScreenshot screenshot = (TakesScreenshot) webDriver;
                output = screenshot.getScreenshotAs(outputType);
                return output;
            } catch (Exception e) {
                Exceptions.e(e);
            }


        } finally {
            webDriver.quit();
        }
        return output;
    }

    public static BufferedImage screenShot(String url, String savePath)
        throws Exception {
        WebDriver webDriver = createWebDriver();
        BufferedImage image = null;
        try {
            webDriver.get(url);
            Thread.sleep(getTimeout() * 1000L);
            image = Shutterbug.shootPage(webDriver, FULL).getImage();
            return image;
        } finally {
            webDriver.quit();
        }
    }



}
