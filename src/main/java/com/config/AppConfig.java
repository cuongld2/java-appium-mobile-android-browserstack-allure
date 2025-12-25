
package com.config;

import com.typesafe.config.Config;
import lombok.Getter;

@Getter
public class AppConfig {
    private final String applicationName;
    private final int appiumPort;
    private final int proxyPort;
    private final String appiumVersion;
    private final boolean debug;
    private final boolean deviceLogs;
    private final boolean networkLogs;
    private final boolean acceptInsecureCerts;
    private final boolean appiumLogs;
    private final boolean video;
    private final String gpsLocation;
    private final boolean disableAnimations;

    public AppConfig(Config config) {
        this.applicationName = config.getString("application.name");
        this.appiumPort = config.getInt("appium.appiumport");
        this.proxyPort = config.getInt("appium.proxyport");
        this.appiumVersion = config.getString("browserStack.appium_version");
        this.debug = config.getBoolean("browserStack.debug");
        this.deviceLogs = config.getBoolean("browserStack.devicelogs");
        this.networkLogs = config.getBoolean("browserStack.networkLogs");
        this.acceptInsecureCerts = config.getBoolean("browserStack.acceptInsecureCerts");
        this.appiumLogs = config.getBoolean("browserStack.appiumLogs");
        this.video = config.getBoolean("browserStack.video");
        this.gpsLocation = config.getString("browserStack.gpsLocation");
        this.disableAnimations = config.getBoolean("browserStack.disableAnimations");
    }

}
