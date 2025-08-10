# Test Execution Guide

This document provides comprehensive instructions for executing the automated test suite for the Waracle Online Shop.

## Prerequisites

- Java 11 or higher
- Maven 3.6+
- Chrome/Firefox/Edge browsers installed
- Internet connection (for WebDriverManager to download drivers)

## Quick Start

### Run All Tests (Default Chrome)
```bash
mvn clean test
```

### Run Tests with Specific Browser

#### Chrome
```bash
mvn clean test -Dbrowser=chrome
```

#### Firefox
```bash
mvn clean test -Dbrowser=firefox
```

#### Edge
```bash
mvn clean test -Dbrowser=edge
```

#### Headless Chrome (for CI/CD)
```bash
mvn clean test -Dbrowser=chrome -Dheadless=true
```

## Parallel Execution

### Run Tests in Parallel (Multiple Threads)
```bash
mvn clean test -Dparallel=true -DthreadCount=3
```

### Parallel Execution with Specific Browser
```bash
mvn clean test -Dbrowser=chrome -Dparallel=true -DthreadCount=4
```

### Environment-Specific Execution
```bash
# Run against different environments
mvn clean test -Denv=staging
mvn clean test -Denv=production
```

## Advanced Maven Commands

### Clean and Run with Verbose Output
```bash
mvn clean test -X
```

### Run Specific Feature Files
```bash
mvn clean test -Dcucumber.features="src/test/resources/features/authentication.feature"
```

### Run Tests with Tags
```bash
mvn clean test -Dcucumber.filter.tags="@smoke"
mvn clean test -Dcucumber.filter.tags="@regression"
mvn clean test -Dcucumber.filter.tags="not @slow"
```

### Generate Reports Only
```bash
mvn verify
```

## System Properties Reference

| Property | Description | Default | Examples |
|----------|-------------|---------|----------|
| `browser` | Browser type | chrome | chrome, firefox, edge |
| `headless` | Run in headless mode | false | true, false |
| `parallel` | Enable parallel execution | false | true, false |
| `threadCount` | Number of parallel threads | 1 | 2, 3, 4, 5 |
| `env` | Target environment | local | staging, production |
| `cucumber.filter.tags` | Run specific tagged scenarios | - | @smoke, @regression |

## Test Reports

### HTML Reports Location
After test execution, reports are generated in the following locations:

#### Primary Cucumber Report
```
target/cucumber-reports/report.html
```
**Description**: Main HTML report with detailed test results, steps, and screenshots

#### Enhanced Cucumber Report
```
target/cucumber-reports/html/index.html
```
**Description**: Comprehensive HTML report with charts, statistics, and detailed analysis

#### XML Reports (for CI/CD Integration)
```
target/cucumber-reports/junit/Cucumber.xml
target/surefire-reports/TEST-com.waracle.runners.TestRunner.xml
```

#### JSON Report (for Custom Processing)
```
target/cucumber-reports/json/Cucumber.json
```

### Opening Reports

#### macOS
```bash
open target/cucumber-reports/report.html
```

#### Windows
```bash
start target/cucumber-reports/report.html
```

#### Linux
```bash
xdg-open target/cucumber-reports/report.html
```

## Test Execution Examples

### Complete Test Suite Execution
```bash
# Full regression with Chrome
mvn clean test -Dbrowser=chrome

# Quick smoke tests
mvn clean test -Dcucumber.filter.tags="@smoke"

# Parallel execution for faster feedback
mvn clean test -Dparallel=true -DthreadCount=3 -Dbrowser=chrome
```

### Cross-Browser Testing
```bash
# Sequential browser testing
mvn clean test -Dbrowser=chrome && \
mvn clean test -Dbrowser=firefox && \
mvn clean test -Dbrowser=edge
```

### CI/CD Pipeline Commands
```bash
# Headless execution for CI/CD
mvn clean test -Dbrowser=chrome -Dheadless=true -Dparallel=true -DthreadCount=2

# Generate comprehensive reports
mvn clean verify -Dbrowser=chrome -Dheadless=true
```

## Troubleshooting

### Common Issues and Solutions

#### WebDriver Issues
```bash
# Force WebDriverManager to download latest drivers
mvn clean test -DwebDriverManager.clearCache=true
```

#### Memory Issues with Parallel Execution
```bash
# Increase Maven memory
export MAVEN_OPTS="-Xmx2g -XX:MaxPermSize=512m"
mvn clean test -Dparallel=true
```

#### Browser Not Found
```bash
# Verify browser installation and run with specific browser
which chrome
mvn clean test -Dbrowser=chrome
```

## Performance Recommendations

### Optimal Thread Count
- **Local Development**: 2-3 threads
- **CI/CD Pipeline**: 3-4 threads
- **Powerful Machines**: 4-5 threads

### Browser Selection for Different Scenarios
- **Development**: Chrome (fastest feedback)
- **Regression**: Chrome + Firefox
- **CI/CD**: Headless Chrome
- **Cross-browser**: Chrome + Firefox + Edge

## Report Analysis

### Understanding Report Contents

#### Test Results Summary
- **Passed**: ✅ Green scenarios
- **Failed**: ❌ Red scenarios with error details
- **Skipped**: ⏭️ Yellow scenarios (if any)

#### Key Metrics to Monitor
- **Execution Time**: Overall and per scenario
- **Pass Rate**: Percentage of successful tests
- **Error Patterns**: Common failure points
- **Browser Performance**: Timing differences

#### Screenshots
- **Location**: `target/cucumber-reports/` (embedded in HTML reports)
- **Captured**: On test failures and key steps
- **Format**: PNG images with timestamps

## Integration with IDEs

### IntelliJ IDEA
1. Install Cucumber for Java plugin
2. Right-click on feature files to run individual scenarios
3. Use Maven tool window for command execution

### Eclipse
1. Install Cucumber Eclipse plugin
2. Import as Maven project
3. Use Run Configurations for custom Maven commands

### Visual Studio Code
1. Install Cucumber extension
2. Use integrated terminal for Maven commands
3. View reports in built-in browser

---

## Support

For issues or questions regarding test execution:
1. Check the logs in `target/logs/test-execution.log`
2. Review the HTML reports for detailed error information
3. Verify browser and Java versions meet requirements
4. Ensure all Maven dependencies are correctly installed

**Last Updated**: August 2025
