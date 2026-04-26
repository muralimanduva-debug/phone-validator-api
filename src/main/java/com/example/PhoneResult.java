package com.example;

public class PhoneResult {

    private boolean valid;
    private String originalInput;
    private String countryCode;
    private String nationalNumber;
    private String e164Format;
    private String internationalFormat;
    private String regionCode;
    private String numberType;
    private String errorMessage;

    // Default constructor — required by Spring for JSON serialization
    public PhoneResult() {}

    private PhoneResult(boolean valid, String originalInput, String countryCode,
            String nationalNumber, String e164Format, String internationalFormat,
            String regionCode, String numberType, String errorMessage) {
        this.valid = valid;
        this.originalInput = originalInput;
        this.countryCode = countryCode;
        this.nationalNumber = nationalNumber;
        this.e164Format = e164Format;
        this.internationalFormat = internationalFormat;
        this.regionCode = regionCode;
        this.numberType = numberType;
        this.errorMessage = errorMessage;
    }

    public static PhoneResult valid(String input, String countryCode, String national,
            String e164, String international, String region, String type) {
        return new PhoneResult(true, input, countryCode, national,
                e164, international, region, type, null);
    }

    public static PhoneResult invalid(String input, String reason) {
        return new PhoneResult(false, input, null, null,
                null, null, null, null, reason);
    }

    // Getters — Spring uses these to build the JSON response
    public boolean isValid()               { return valid; }
    public String getOriginalInput()       { return originalInput; }
    public String getCountryCode()         { return countryCode; }
    public String getNationalNumber()      { return nationalNumber; }
    public String getE164Format()          { return e164Format; }
    public String getInternationalFormat() { return internationalFormat; }
    public String getRegionCode()          { return regionCode; }
    public String getNumberType()          { return numberType; }
    public String getErrorMessage()        { return errorMessage; }
}