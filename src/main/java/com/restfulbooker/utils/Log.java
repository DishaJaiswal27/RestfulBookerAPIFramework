package com.restfulbooker.utils;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Log {

    private Log() {

    }

    public static Logger logger =
            LogManager.getLogger(Log.class);

}