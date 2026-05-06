package MyBharat.Utils;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentsReports {

    private static ExtentReports extent;

    public static ExtentReports getExtentReport() {

        if (extent == null) {

            String timeStamp = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss")
                    .format(new Date());

            String reportDir = System.getProperty("user.dir") + "/reports";
            new File(reportDir).mkdirs();

            String reportPath = reportDir + "/ExtentReport_" + timeStamp + ".html";

            ExtentSparkReporter spark = new ExtentSparkReporter(reportPath);
            spark.config().setReportName("MyBharat Automation Report");
            spark.config().setDocumentTitle("Test Results");
            spark.config().setTheme(Theme.STANDARD);

            extent = new ExtentReports();
            extent.attachReporter(spark);

            extent.setSystemInfo("Project", "MY Bharat");
            extent.setSystemInfo("Tester", "Manoj Kumar");
            extent.setSystemInfo("Environment", "QA/Production");
            extent.setSystemInfo("Browser", "Chrome");
            
        }

        return extent;
    }
}
