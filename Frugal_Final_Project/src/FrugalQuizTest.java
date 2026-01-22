import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import java.io.File;
import java.io.FileWriter;
import java.time.Duration;
import org.openqa.selenium.io.FileHandler;

public class FrugalQuizTest {

    static WebDriver driver;
    static FileWriter log;

    public static void main(String[] args) throws Exception {

        log = new FileWriter("execution_log.txt", true);
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        logStep("Browser Launched");

        driver.get("file:///C:/YOUR_PATH/quiz.html");
        logStep("Opened Application");
        takeScreenshot("01_Landing.png");

        driver.findElement(By.id("goToStart")).click();
        logStep("Clicked Start Test");
        Thread.sleep(1000);
        takeScreenshot("02_Customize.png");

        driver.findElement(By.id("startBtn")).click();
        logStep("Quiz Started");
        Thread.sleep(1000);
        takeScreenshot("03_First_Question.png");

        int totalQuestions = driver.findElements(By.className("nav-btn")).size();

        for(int i = 1; i <= totalQuestions; i++) {
            String question = driver.findElement(By.id("question")).getText();
            logStep("Question " + i + ": " + question);
            driver.findElements(By.className("option")).get(0).click();
            takeScreenshot("Q" + i + ".png");
            driver.findElement(By.id("nextBtn")).click();
            Thread.sleep(1000);
        }

        String score = driver.findElement(By.id("percent")).getText();
        logStep("Final Score: " + score);
        takeScreenshot("Final_Result.png");

        driver.quit();
        logStep("Browser Closed");
        log.close();
    }

    public static void takeScreenshot(String fileName) throws Exception {
        File src = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
        FileHandler.copy(src, new File("screenshots/" + fileName));
    }

    public static void logStep(String message) throws Exception {
        log.write(message + "\n");
        log.flush();
        System.out.println(message);
    }
}
