package com.runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
features="src/test/resources/Features",
glue="com.stepdefinitions",
plugin={"pretty"}
)
public class TestRunner extends AbstractTestNGCucumberTests {

}