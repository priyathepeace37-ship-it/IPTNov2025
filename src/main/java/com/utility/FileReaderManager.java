package com.utility;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

import org.junit.Assert;

public class FileReaderManager {
	
	private static FileInputStream fileInputStream;
    private static Properties property;

    private static void setUpProperty() throws IOException {
        File file = new File("C:\\Users\\P Priyadharshini\\eclipse-workspace\\Maven_Project1\\src\\main\\resources\\TestData.properties");
        try {
            fileInputStream = new FileInputStream(file);
            property = new Properties();
            property.load(fileInputStream);
        } catch (FileNotFoundException e) {
            Assert.fail("ERROR : OCCURED DURING FILE LOADING");
        } catch (Exception e) {
            Assert.fail("ERROR : OCCURED DURING FILE READING");
        }
    }

    public static String getDataProperty(String dataValue) throws IOException {
        setUpProperty();
        String data = property.getProperty(dataValue);
        return data;
    }

    public static void main(String[] args) throws IOException {
        System.out.println(getDataProperty("url"));
    }
}
