/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package task02;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/**
 *
 * @author nyan lin htun p2329594
 */
public class Messages {

    private static Properties messages = new Properties();

    static {
        try {
            String filename = "messages.properties";
            InputStream inputStream = Messages.class.getResourceAsStream(filename);

            if (inputStream != null) {
                messages.load(inputStream);

                inputStream.close();
            } else {
                throw new IllegalStateException(
                        String.format("Properties file '%s' not found in the class path", filename)
                );
            }
        } catch (IOException e) {
            throw new ExceptionInInitializerError(e);
        }
    }

    public static String get(String key) {
        String value = messages.getProperty(key);

        if (value == null) {
            throw new IllegalArgumentException(
                    String.format("Key '%s' not found in properties file ", key)
            );
        }
        return value;
    }
}
