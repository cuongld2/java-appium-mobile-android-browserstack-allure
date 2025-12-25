
package com.core;

import com.config.AppConfig;
import com.typesafe.config.ConfigFactory;

public interface Access {

    AppConfig appConfig = new AppConfig(ConfigFactory.load());

    int APPIUM_Port = appConfig.getAppiumPort();
    int PROXY_Port = appConfig.getProxyPort();
    String JOY4 = "Donald Le";
    String NEXUS = "emulator-5554";
    String APP_PACKAGE = "com.ncbc.geofence.attendance";
    String APP_ACTIVITY = "com.example.ncbc_attend_flutter.MainActivity";
    String ANDROID_PLATFORM_VERSION_JOY4 = "11";
    String AUTOMATION_NAME = "UiAutomator2";
    String ANDROID_APP = "";
    String AWS_KEY = "";
    String AWS_SECRET = "";
    String AWS_BUCKET = "";
    String AWS_BUCKET_KEY = "";
    String APK_PATH = "";

}
