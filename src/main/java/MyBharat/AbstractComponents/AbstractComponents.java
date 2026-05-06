package MyBharat.AbstractComponents;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.File;
import java.nio.file.Paths;
import java.time.Duration;
import java.util.Random;
import java.io.InputStream;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.github.javafaker.Faker;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;




public class AbstractComponents {

    protected WebDriver driver;   // Protected so child classes can use it

    // 🔥 Constructor to initialize driver
    public AbstractComponents(WebDriver driver) {
        this.driver = driver;
    }

    // ================= Properties Loader =================

    private static Properties properties;

    static {
        try {
            properties = new Properties();

            String path = System.getProperty("user.dir")
                    + "/src/main/java/MyBharat/Resources/GlobalData.properties";

            InputStream input = new FileInputStream(path);
            properties.load(input);

            System.out.println("Loaded from: " + path);

        } catch (Exception e) {
            throw new RuntimeException("Failed to load properties file", e);
        }
    }

    public static String getProperty(String key) {
        String value = properties.getProperty(key);

        if (value == null || value.trim().isEmpty()) {
            throw new RuntimeException(
                    "Property '" + key + "' is missing in GlobalData.properties");
        }

        return value.trim();
    }

    // ================= Scroll Methods =================

    public void scrollToElement(WebElement element) {
        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollIntoView(true);", element);
    }

    public void scrollByPixel(int x, int y) {
        ((JavascriptExecutor) driver)
                .executeScript("window.scrollBy(arguments[0], arguments[1]);", x, y);
    }
    
   
    // Get Random Image from Existing Path

        public static String getRandomImagePath() {

            // Get project root directory
            String projectRoot = System.getProperty("user.dir");

            // Path: C:\Users\hp\eclipse-workspace\MyBharatProject\UploadImages
            File imagesDir = Paths.get(projectRoot, "UploadImages").toFile();

            // Validate folder exists
            if (!imagesDir.exists()) {
                throw new RuntimeException(
                        "UploadImages folder not found at: "
                                + imagesDir.getAbsolutePath());
            }

            // Filter only image files
            File[] files = imagesDir.listFiles((dir, name) ->
                    name.toLowerCase().matches(".*\\.(jpg|png|jpeg)")
            );

            // Validate images exist
            if (files == null || files.length == 0) {
                throw new RuntimeException(
                        "No images found in: "
                                + imagesDir.getAbsolutePath());
            }

            // Pick random image
            
            File randomFile = files[new Random().nextInt(files.length)];

            System.out.println("Selected Image: " + randomFile.getAbsolutePath());

            return randomFile.getAbsolutePath();
        }
        
       public boolean waitForDownload(String extension, int timeout) {

    File dir = new File(System.getProperty("user.dir") + "\\DownLoad");

    for (int i = 0; i < timeout; i++) {

        for (File file : dir.listFiles()) {
            if (file.getName().endsWith(extension)
                    && !file.getName().contains(".crdownload")) {
                return true;
            }
        }

        try { Thread.sleep(1000); } catch (Exception ignored) {}
    }

    return false;
}
       // Wait for Element and Click 
       
       public void globalWaitForClick(WebElement element) {

    	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

    	    // Wait until element is clickable (visible + enabled)
    	    wait.until(ExpectedConditions.elementToBeClickable(element));

    	    // Scroll into view
    	    ((JavascriptExecutor) driver)
    	            .executeScript("arguments[0].scrollIntoView({block:'center'});", element);

    	    // Click element
    	    element.click();
    	}

       // Static method to write an email into Excel file
      public static void writeEmailinExcel(String email) {

    try {

        // ✅ Save file outside src folder (BEST PRACTICE)
        String path = System.getProperty("user.dir")
                + "\\resources\\UserDetails.xlsx";

        File file = new File(path);

        Workbook workbook;
        Sheet sheet;

        // ✅ If file exists AND has data
        if (file.exists() && file.length() > 0) {

            FileInputStream fis = new FileInputStream(file);
            workbook = new XSSFWorkbook(fis);
            fis.close();

        } else {
            // Create new workbook if file empty or not exists
            workbook = new XSSFWorkbook();
        }

        // ✅ Get or create sheet
        sheet = workbook.getSheet("UserData");
        if (sheet == null) {
            sheet = workbook.createSheet("UserData");

            Row header = sheet.createRow(0);
            header.createCell(0).setCellValue("Email");
        }

        // ✅ Find next row safely
        int nextRow = sheet.getLastRowNum() + 1;

        Row row = sheet.createRow(nextRow);
        row.createCell(0).setCellValue(email);

        // ✅ Write file
        FileOutputStream fos = new FileOutputStream(file);
        workbook.write(fos);
        fos.close();

        workbook.close();

        System.out.println("Email written successfully at: " + path);

    } catch (Exception e) {
        e.printStackTrace();
    }
}
      
      // Getting Last Saved Email from Excel File
      
      public static String getLastSavedEmailFromExcel() {

    	    String path = System.getProperty("user.dir")
    	            + "\\resources\\UserDetails.xlsx";

    	    try (FileInputStream fis = new FileInputStream(path);
    	         Workbook workbook = new XSSFWorkbook(fis)) {

    	        Sheet sheet = workbook.getSheet("UserData");

    	        int lastRow = sheet.getLastRowNum();

    	        Row row = sheet.getRow(lastRow);

    	        Cell cell = row.getCell(0);

    	        String email = cell.toString().trim();

    	        System.out.println("Email Read From Excel: " + email);

    	        return email;

    	    } catch (Exception e) {
    	        throw new RuntimeException("Unable to read email from Excel", e);
    	    }
    	}

      
      public static String getRandomEmailFromExcelUsingFaker() {

    	    String path = System.getProperty("user.dir")
    	            + "\\resources\\UserDetails.xlsx";

    	    List<String> validEmails = new ArrayList<>();

    	    try (FileInputStream fis = new FileInputStream(path);
    	         Workbook workbook = new XSSFWorkbook(fis)) {

    	        Sheet sheet = workbook.getSheet("UserData");

    	        if (sheet == null) {
    	            throw new RuntimeException("Sheet 'UserData' not found");
    	        }

    	        for (int i = 1; i <= sheet.getLastRowNum(); i++) {

    	            Row row = sheet.getRow(i);
    	            if (row == null) continue;

    	            Cell cell = row.getCell(0);
    	            if (cell == null) continue;

    	            String email = cell.toString().trim();
    	            if (!email.isEmpty()) {
    	                validEmails.add(email);
    	            }
    	        }

    	        if (validEmails.isEmpty()) {
    	            throw new RuntimeException("No valid email found in Excel sheet");
    	        }

    	        Faker faker = new Faker();
    	        int index = faker.number().numberBetween(0, validEmails.size());

    	        return validEmails.get(index);

    	    } catch (Exception e) {
    	        throw new RuntimeException("Error reading email from Excel", e);
    	    }
    	}



    }
