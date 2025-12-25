
package com.exception;

public class AppiumException extends Exception {

    /**
     * Appium server exception
     *
     * @param message exception message
     */
    public AppiumException(String message) {
        super(message);
    }
}
