/**
 * This Source Code Form is subject to the terms of the Mozilla Public License,
 * v. 2.0. If a copy of the MPL was not distributed with this file, You can
 * obtain one at http://mozilla.org/MPL/2.0/. OpenMRS is also distributed under
 * the terms of the Healthcare Disclaimer located at http://openmrs.org/license.
 *
 * Copyright (C) OpenMRS Inc. OpenMRS is a registered trademark and the OpenMRS
 * graphic logo is a trademark of OpenMRS Inc.
 */
package org.openmrs.util;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.lang.reflect.Method;

import org.junit.jupiter.api.Test;
import org.openmrs.api.APIException;

public class JavaVersionTest {
	
	@Test
	public void validateJavaVersion_shouldPassIfTheCurrentJVMVersionIsJava24OrAbove() {
		assertDoesNotThrow(() -> OpenmrsUtil.validateJavaVersion());
	}
	
	@Test
	public void parseJavaMajorVersion_shouldHandleLegacyJava8Format() throws Exception {
		Method method = OpenmrsUtil.class.getDeclaredMethod("parseJavaMajorVersion", String.class);
		method.setAccessible(true);
		
		int version = (Integer) method.invoke(null, "1.8.0_391");
		assertTrue(version == 8, "Should parse Java 8 from legacy format");
	}
	
	@Test
	public void parseJavaMajorVersion_shouldHandleLegacyJava7Format() throws Exception {
		Method method = OpenmrsUtil.class.getDeclaredMethod("parseJavaMajorVersion", String.class);
		method.setAccessible(true);
		
		int version = (Integer) method.invoke(null, "1.7.0_80");
		assertTrue(version == 7, "Should parse Java 7 from legacy format");
	}
	
	@Test
	public void parseJavaMajorVersion_shouldHandleModernJava11Format() throws Exception {
		Method method = OpenmrsUtil.class.getDeclaredMethod("parseJavaMajorVersion", String.class);
		method.setAccessible(true);
		
		int version = (Integer) method.invoke(null, "11.0.20");
		assertTrue(version == 11, "Should parse Java 11 from modern format");
	}
	
	@Test
	public void parseJavaMajorVersion_shouldHandleModernJava17Format() throws Exception {
		Method method = OpenmrsUtil.class.getDeclaredMethod("parseJavaMajorVersion", String.class);
		method.setAccessible(true);
		
		int version = (Integer) method.invoke(null, "17.0.8");
		assertTrue(version == 17, "Should parse Java 17 from modern format");
	}
	
	@Test
	public void parseJavaMajorVersion_shouldHandleModernJava21Format() throws Exception {
		Method method = OpenmrsUtil.class.getDeclaredMethod("parseJavaMajorVersion", String.class);
		method.setAccessible(true);
		
		int version = (Integer) method.invoke(null, "21.0.8");
		assertTrue(version == 21, "Should parse Java 21 from modern format");
	}
	
	@Test
	public void parseJavaMajorVersion_shouldHandleModernJava24Format() throws Exception {
		Method method = OpenmrsUtil.class.getDeclaredMethod("parseJavaMajorVersion", String.class);
		method.setAccessible(true);
		
		int version = (Integer) method.invoke(null, "24.0.1");
		assertTrue(version == 24, "Should parse Java 24 from modern format");
	}
	
	@Test
	public void parseJavaMajorVersion_shouldHandleEarlyAccessVersions() throws Exception {
		Method method = OpenmrsUtil.class.getDeclaredMethod("parseJavaMajorVersion", String.class);
		method.setAccessible(true);
		
		int version = (Integer) method.invoke(null, "25-ea");
		assertTrue(version == 25, "Should parse Java 25 early access version");
	}
	
	@Test
	public void parseJavaMajorVersion_shouldHandleVersionsWithBuildNumbers() throws Exception {
		Method method = OpenmrsUtil.class.getDeclaredMethod("parseJavaMajorVersion", String.class);
		method.setAccessible(true);
		
		int version = (Integer) method.invoke(null, "24.0.1+8");
		assertTrue(version == 24, "Should parse Java 24 with build number");
	}
	
	@Test
	public void parseJavaMajorVersion_shouldHandleVersionsWithUnderscores() throws Exception {
		Method method = OpenmrsUtil.class.getDeclaredMethod("parseJavaMajorVersion", String.class);
		method.setAccessible(true);
		
		int version = (Integer) method.invoke(null, "24_0_1");
		assertTrue(version == 24, "Should parse Java 24 with underscores");
	}
	
	@Test
	public void parseJavaMajorVersion_shouldReturnZeroForNullInput() throws Exception {
		Method method = OpenmrsUtil.class.getDeclaredMethod("parseJavaMajorVersion", String.class);
		method.setAccessible(true);
		
		int version = (Integer) method.invoke(null, (String) null);
		assertTrue(version == 0, "Should return 0 for null input");
	}
	
	@Test
	public void parseJavaMajorVersion_shouldReturnZeroForEmptyInput() throws Exception {
		Method method = OpenmrsUtil.class.getDeclaredMethod("parseJavaMajorVersion", String.class);
		method.setAccessible(true);
		
		int version = (Integer) method.invoke(null, "");
		assertTrue(version == 0, "Should return 0 for empty input");
	}
	
	@Test
	public void parseJavaMajorVersion_shouldReturnZeroForInvalidInput() throws Exception {
		Method method = OpenmrsUtil.class.getDeclaredMethod("parseJavaMajorVersion", String.class);
		method.setAccessible(true);
		
		int version = (Integer) method.invoke(null, "invalid.version");
		assertTrue(version == 0, "Should return 0 for invalid input");
	}
}
