package setup;

import org.testng.annotations.BeforeSuite;
import utils.ExcelWriter;

import java.io.IOException;

public class TestSetup {

    @BeforeSuite
    public void generateExcelFile() throws IOException {
        ExcelWriter.writeLoginData(); // This will create the Excel only if it doesn't already exist
        System.out.println("✅ Excel created (if needed) before tests.");
    }
}
