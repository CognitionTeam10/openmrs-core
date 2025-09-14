/**
 * This Source Code Form is subject to the terms of the Mozilla Public License,
 * v. 2.0. If a copy of the MPL was not distributed with this file, You can
 * obtain one at http://mozilla.org/MPL/2.0/. OpenMRS is also distributed under
 * the terms of the Healthcare Disclaimer located at http://openmrs.org/license.
 *
 * Copyright (C) OpenMRS Inc. OpenMRS is a registered trademark and the OpenMRS
 * graphic logo is a trademark of OpenMRS Inc.
 */
package org.openmrs.web.util;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

import org.openmrs.api.context.Context;
import org.springframework.validation.Errors;
import org.springframework.validation.FieldError;
import org.springframework.validation.ObjectError;

/**
 * Utility class for handling validation errors in OpenMRS web layer.
 * Provides standardized methods for UI modules to access and display validation errors.
 * 
 * @since 2.7.0
 */
public class ValidationErrorUtil {
	
	/**
	 * Gets all validation error messages for a given field, properly localized.
	 * 
	 * @param errors the Spring Errors object containing validation errors
	 * @param fieldName the name of the field to get errors for
	 * @return list of localized error messages for the field
	 */
	public static List<String> getFieldErrorMessages(Errors errors, String fieldName) {
		List<String> messages = new ArrayList<>();
		if (errors != null && errors.hasFieldErrors(fieldName)) {
			Locale locale = Context.getLocale();
			for (FieldError error : errors.getFieldErrors(fieldName)) {
				String message = Context.getMessageSourceService().getMessage(error.getCode(), 
				    error.getArguments(), error.getDefaultMessage(), locale);
				messages.add(message);
			}
		}
		return messages;
	}
	
	/**
	 * Gets all global validation error messages, properly localized.
	 * 
	 * @param errors the Spring Errors object containing validation errors
	 * @return list of localized global error messages
	 */
	public static List<String> getGlobalErrorMessages(Errors errors) {
		List<String> messages = new ArrayList<>();
		if (errors != null && errors.hasGlobalErrors()) {
			Locale locale = Context.getLocale();
			for (ObjectError error : errors.getGlobalErrors()) {
				String message = Context.getMessageSourceService().getMessage(error.getCode(), 
				    error.getArguments(), error.getDefaultMessage(), locale);
				messages.add(message);
			}
		}
		return messages;
	}
	
	/**
	 * Checks if there are any validation errors for a specific field.
	 * 
	 * @param errors the Spring Errors object containing validation errors
	 * @param fieldName the name of the field to check
	 * @return true if there are errors for the field, false otherwise
	 */
	public static boolean hasFieldErrors(Errors errors, String fieldName) {
		return errors != null && errors.hasFieldErrors(fieldName);
	}
	
	/**
	 * Gets the first error message for a field, properly localized.
	 * Useful for UI components that only want to display one error per field.
	 * 
	 * @param errors the Spring Errors object containing validation errors
	 * @param fieldName the name of the field to get the first error for
	 * @return the first localized error message for the field, or null if no errors
	 */
	public static String getFirstFieldErrorMessage(Errors errors, String fieldName) {
		List<String> messages = getFieldErrorMessages(errors, fieldName);
		return messages.isEmpty() ? null : messages.get(0);
	}
}
