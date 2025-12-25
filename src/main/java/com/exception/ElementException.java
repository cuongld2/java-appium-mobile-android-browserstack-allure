
package com.exception;

import org.openqa.selenium.ElementNotInteractableException;

public class ElementException extends ElementNotInteractableException {
    /**
     * Element exception
     *
     * @param message exception message
     */
    public ElementException(String message) {
        super(message);
    }
}
