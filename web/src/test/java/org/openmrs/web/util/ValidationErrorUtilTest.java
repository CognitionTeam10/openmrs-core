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

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.openmrs.DrugOrder;
import org.openmrs.api.context.Context;
import org.openmrs.test.jupiter.BaseContextSensitiveTest;
import org.openmrs.validator.DrugOrderValidator;
import org.springframework.validation.BindException;
import org.springframework.validation.Errors;

/**
 * Tests for ValidationErrorUtil class.
 */
public class ValidationErrorUtilTest extends BaseContextSensitiveTest {
	
	@Test
	public void getFieldErrorMessages_shouldReturnLocalizedErrorMessages() {
		DrugOrder order = new DrugOrder();
		order.setAsNeeded(null);
		
		Errors errors = new BindException(order, "order");
		new DrugOrderValidator().validate(order, errors);
		
		List<String> messages = ValidationErrorUtil.getFieldErrorMessages(errors, "asNeeded");
		assertFalse(messages.isEmpty(), "Should have error messages for asNeeded field");
		
		String message = messages.get(0);
		assertNotNull(message, "Error message should not be null");
		assertFalse(message.startsWith("error."), "Message should be localized, not just the error code");
	}
	
	@Test
	public void hasFieldErrors_shouldReturnTrueWhenFieldHasErrors() {
		DrugOrder order = new DrugOrder();
		order.setAsNeeded(null);
		
		Errors errors = new BindException(order, "order");
		new DrugOrderValidator().validate(order, errors);
		
		assertTrue(ValidationErrorUtil.hasFieldErrors(errors, "asNeeded"));
		assertFalse(ValidationErrorUtil.hasFieldErrors(errors, "nonExistentField"));
	}
	
	@Test
	public void getFirstFieldErrorMessage_shouldReturnFirstErrorMessage() {
		DrugOrder order = new DrugOrder();
		order.setAsNeeded(null);
		order.setDosingType(null);
		
		Errors errors = new BindException(order, "order");
		new DrugOrderValidator().validate(order, errors);
		
		String message = ValidationErrorUtil.getFirstFieldErrorMessage(errors, "asNeeded");
		assertNotNull(message, "Should return first error message");
		assertFalse(message.startsWith("error."), "Message should be localized");
	}
	
	@Test
	public void getGlobalErrorMessages_shouldReturnGlobalErrors() {
		DrugOrder order = new DrugOrder();
		
		Errors errors = new BindException(order, "order");
		errors.reject("global.error.test", "Test global error");
		
		List<String> messages = ValidationErrorUtil.getGlobalErrorMessages(errors);
		assertFalse(messages.isEmpty(), "Should have global error messages");
	}
	
	@Test
	public void shouldHandleDrugOrderValidationErrors() {
		DrugOrder order = new DrugOrder();
		order.setCareSetting(Context.getOrderService().getCareSetting(1));
		order.setQuantity(null);
		
		Errors errors = new BindException(order, "order");
		new DrugOrderValidator().validate(order, errors);
		
		assertTrue(ValidationErrorUtil.hasFieldErrors(errors, "quantity"));
		
		List<String> messages = ValidationErrorUtil.getFieldErrorMessages(errors, "quantity");
		assertFalse(messages.isEmpty(), "Should have quantity validation error");
		
		String message = messages.get(0);
		assertTrue(message.toLowerCase().contains("quantity") || 
		          message.toLowerCase().contains("required") ||
		          message.toLowerCase().contains("outpatient"), 
		          "Error message should be relevant to quantity validation: " + message);
	}
}
