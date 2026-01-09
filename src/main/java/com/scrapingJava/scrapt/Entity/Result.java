
package com.scrapingJava.scrapt.Entity;

import com.fasterxml.jackson.annotation.JsonIgnore;


public class Result {

    @JsonIgnore
    public int status;
    public Object object;
    public String message;
}
