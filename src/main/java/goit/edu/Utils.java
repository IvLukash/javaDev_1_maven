package goit.edu;

import com.google.gson.Gson;
import java.util.Scanner;

public class Utils {

    public static String convertToJson(User user) {
        return new Gson().toJson(user);
    }
}
