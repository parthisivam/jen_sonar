package com.illustrate.sonarqube_demo;

/**
 * Hello world Project for testing!
 *
 */
public class App 
{
	public static String greet(String presenterName) {
        if (presenterName == null || presenterName.isBlank()) {
            return "Hello, Guest! " + "Welcome to AWS Jenkins-SonarQube";
        }
        return "Hello, " + presenterName + "!" + " Welcome to AWS Jenkins-SonarQube";
    }
	//Added for actual login user
 
    public static void main(String[] args) {
        System.out.println(greet("Parthiban"));
    }
}

