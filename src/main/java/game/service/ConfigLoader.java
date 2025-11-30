package game.service;

import game.service.GameSettings;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ConfigLoader {

    public static GameSettings loadSettings() {
        Properties properties = new Properties();

        try (InputStream input = ConfigLoader.class.getClassLoader()
                .getResourceAsStream("config.properties")) {

            if (input == null) {
                System.out.println("Config file not found, using default settings.");
                return new GameSettings(0, 100);
            }

            properties.load(input);

            int min = Integer.parseInt(properties.getProperty("number.min", "0"));
            int max = Integer.parseInt(properties.getProperty("number.max", "100"));

            return new GameSettings(min, max);

        } catch (IOException e) {
            e.printStackTrace();
            return new GameSettings(0, 100);
        }
    }
}
