package com.example.bookeasy.exception;

import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.ModelAndView;

@ControllerAdvice(basePackages = "com.example.bookeasy.controller.ui")
public class UiGlobalExceptionHandler {

    @ExceptionHandler(Exception.class)
    public ModelAndView handleException(Exception ex) {
       return new ModelAndView("error");
    }


    @ExceptionHandler(UiException.class)
    public ModelAndView handleUiException(UiException ex) {

        ModelAndView mav = new ModelAndView("error");

        mav.addObject(
            "errorMessageHeading",
            ex.getErrorHeading()
        );

        mav.addObject(
            "errorMessage",
            ex.getMessage() != null
                ? ex.getMessage()
                : "Something went wrong. Please try again."
        );

        return mav;
    }
    
}
