package com.waracle.runners;

import org.junit.platform.suite.api.ConfigurationParameter;
import org.junit.platform.suite.api.IncludeEngines;
import org.junit.platform.suite.api.SelectClasspathResource;
import org.junit.platform.suite.api.Suite;

import static io.cucumber.junit.platform.engine.Constants.PLUGIN_PROPERTY_NAME;
import static io.cucumber.junit.platform.engine.Constants.GLUE_PROPERTY_NAME;
import static io.cucumber.junit.platform.engine.Constants.FEATURES_PROPERTY_NAME;

/**
 * Cucumber Test Runner for executing all test scenarios
 * Configured with comprehensive reporting and parallel execution support
 */
@Suite
@IncludeEngines("cucumber")
@SelectClasspathResource("features")
@ConfigurationParameter(key = PLUGIN_PROPERTY_NAME,
    value = "pretty,html:target/cucumber-reports/report.html,json:target/cucumber-reports/json/Cucumber.json,junit:target/cucumber-reports/junit/Cucumber.xml")
@ConfigurationParameter(key = GLUE_PROPERTY_NAME, value = "com.waracle.stepdefinitions,com.waracle.hooks")
@ConfigurationParameter(key = FEATURES_PROPERTY_NAME, value = "src/test/resources/features")
public class TestRunner {
    // This class serves as the entry point for running all Cucumber tests
}
