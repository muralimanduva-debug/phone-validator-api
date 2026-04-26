package com.example;

import com.google.i18n.phonenumbers.NumberParseException;
import com.google.i18n.phonenumbers.PhoneNumberUtil;
import com.google.i18n.phonenumbers.PhoneNumberUtil.PhoneNumberFormat;
import com.google.i18n.phonenumbers.PhoneNumberUtil.PhoneNumberType;
import com.google.i18n.phonenumbers.Phonenumber.PhoneNumber;

public class PhoneNumberValidator {

    private static final PhoneNumberUtil phoneUtil = PhoneNumberUtil.getInstance();

    public static PhoneResult validate(String phoneNumber) {
        return validate(phoneNumber, null);
    }

    public static PhoneResult validate(String phoneNumber, String defaultRegion) {
        if (phoneNumber == null || phoneNumber.isEmpty()) {
            return PhoneResult.invalid(phoneNumber, "Input is null or empty");
        }

        String cleaned = phoneNumber.trim();

        try {
            PhoneNumber parsed = phoneUtil.parse(cleaned, defaultRegion);

            if (!phoneUtil.isValidNumber(parsed)) {
                return PhoneResult.invalid(cleaned,
                    "Number is structurally invalid for region " +
                    phoneUtil.getRegionCodeForNumber(parsed));
            }

            String region      = phoneUtil.getRegionCodeForNumber(parsed);
            String countryCode = "+" + parsed.getCountryCode();
            String national    = String.valueOf(parsed.getNationalNumber());
            String e164        = phoneUtil.format(parsed, PhoneNumberFormat.E164);
            String intl        = phoneUtil.format(parsed, PhoneNumberFormat.INTERNATIONAL);
            String type        = resolveType(phoneUtil.getNumberType(parsed));

            return PhoneResult.valid(cleaned, countryCode, national, e164, intl, region, type);

        } catch (NumberParseException e) {
            return PhoneResult.invalid(cleaned, "Parse error: " + e.getErrorType());
        }
    }

    private static String resolveType(PhoneNumberType type) {
    return switch (type) {
        case MOBILE               -> "MOBILE";
        case FIXED_LINE           -> "FIXED_LINE";
        case FIXED_LINE_OR_MOBILE -> "FIXED_LINE_OR_MOBILE";
        case TOLL_FREE            -> "TOLL_FREE";
        case PREMIUM_RATE         -> "PREMIUM_RATE";
        case VOIP                 -> "VOIP";
        case PERSONAL_NUMBER      -> "PERSONAL_NUMBER";
        case PAGER                -> "PAGER";
        case UAN                  -> "UAN";
        default                   -> "UNKNOWN";
		};
	}
}