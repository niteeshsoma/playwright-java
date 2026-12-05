package tests;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Type;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.List;

public class DataProviderDemoTest {

    @DataProvider(name = "basicData")
    public Object[][] getData() {
        return new Object[][]{
                {"user1@gmail.com" ,"Password1"}, {"user2@gmail.com" ,"Password2"}};
    }

    @Test(dataProvider = "basicData")
    public void testFillForm(String email, String password) {
        System.out.println("Email: " + email);
        System.out.println("Password: " + password);
    }

    @DataProvider(name = "hashmap")
    public Object[][] getHashMapData() {
        HashMap<String, String> user1 = new HashMap<>();
        user1.put("email", "user1@gmail.com");
        user1.put("Password", "Password1");

        HashMap<String, String> user2 = new HashMap<>();
        user2.put("email", "user2@gmail.com");
        user2.put("Password", "Password2");

        return new Object[][]{{user1}, {user2}};
    }

    @Test(dataProvider = "hashmap")
    public void hashMapProvider(HashMap<String, String> userData) {

        System.out.println("Email: " + userData.get("email"));
        System.out.println("Password: " + userData.get("Password"));
    }

    @DataProvider(name ="jsonDataRead")
    public Object[][] getJsonData() throws IOException {
        String jsonContent = new String(Files.readAllBytes(
                Paths.get(System.getProperty("user.dir") +"/src/main/resources/testData_TC1.json")));
        Type type = new TypeToken<List<HashMap<String, String>>>(){}.getType();
        //Gson will convert javaobject to json and vice versa
        List<HashMap<String, String>> list = new Gson().fromJson(jsonContent, type);
        Object [][] table = new Object[list.size()][1];
        for (int i = 0; i < list.size(); i++) {
            table[i][0] = list.get(i);
        }
        return table;

    }

    @Test(dataProvider = "jsonDataRead")
    public void jsonDataProvider(HashMap<String, String> userData) {
        System.out.println("Email: " + userData.get("email"));
        System.out.println("Password: " + userData.get("Password"));
    }


}