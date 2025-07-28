package com.illustrate.sonarqube_demo;

import junit.framework.Test;
import junit.framework.TestCase;
import junit.framework.TestSuite;

/**
 * Unit test for simple App.
 */
public class AppTest {

	@Test
	public void testGreetWithName() {
		assertEquals("Hello, Parthiban!", HelloApp.greet("Parthiban"));
	}

	@Test
	public void testGreetWithNull() {
		assertEquals("Hello, Guest!", HelloApp.greet(null));
	}

	@Test
	public void testGreetWithBlank() {
		assertEquals("Hello, Guest!", HelloApp.greet(" "));
	}
}
