package com.automacao.front.utils;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ConfigReader {

    private static Properties properties = new Properties();

    static {
        try (InputStream input = ConfigReader.class.getClassLoader()
                .getResourceAsStream("config/config.properties")) {

            if (input == null) {
                throw new RuntimeException("Não foi possível encontrar config/config.properties no classpath");
            }

            properties.load(input);

        } catch (IOException e) {
            e.printStackTrace();
            throw new RuntimeException("Falha ao carregar config/config.properties", e);
        }
    }

    public static String get(String key) {
        return properties.getProperty(key);
    }
}
