package com.restfulbooker.config;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import com.restfulbooker.exceptions.ConfigException;
import com.restfulbooker.utils.Log;

public final class ConfigReader {

	private static final Properties properties = new Properties();

	static {
		String env = System.getProperty("env");

		if (env == null)
			env = "qa";

		try (FileInputStream fis = new FileInputStream("src/test/resources/config/" + env + ".properties")) {

			properties.load(fis);
			Log.logger.info("Environment Selected : {}", env);

		} catch (IOException e) {

			throw new ConfigException("Environment file not found : " + env, e);
		}
	}

	private ConfigReader() {

	}

	public static String getProperty(String key) {

		return properties.getProperty(key);

	}

}