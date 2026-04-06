package org.example.utils;

import java.io.*;
import java.util.Properties;

public class ConfigUtils {

    private static Properties properties;

    private static ConfigUtils configUtils;

    private ConfigUtils(String path)
    {
        properties=new Properties();
        setupProperties(path);
    }

    private void setupProperties(String path) {

        try(InputStream input=ConfigUtils.class.getClassLoader().getResourceAsStream(path)){
           if(input==null)
           {
               System.out.println("File not found");
               return;
           }
            properties.load(input);
        }
        catch(Exception e)
        {
            System.out.println(e.getMessage());
        }
    }

    public static ConfigUtils getConfig(String path)
    {
        if(configUtils==null)
        {
            synchronized (ConfigUtils.class)
            {
                if(configUtils==null)
                {
                    configUtils= new ConfigUtils(path);
                }
            }
        }
        return configUtils;
    }

    public String getKeyValue(String key)
    {
        return properties.getProperty(key,"Default value");
    }
}
