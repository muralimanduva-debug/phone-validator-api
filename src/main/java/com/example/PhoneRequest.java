package com.example;

public class PhoneRequest {

    private String phoneNumber;
    private String defaultRegion="IN";   // optional — e.g. "IN", "US"

    // Default constructor — required by Spring
    public PhoneRequest() {}

    public String getPhoneNumber()    { return phoneNumber; }
    public String getDefaultRegion()  { return defaultRegion; }

    public void setPhoneNumber(String phoneNumber)       { this.phoneNumber = phoneNumber; }
    public void setDefaultRegion(String defaultRegion)   { this.defaultRegion = defaultRegion; }
}