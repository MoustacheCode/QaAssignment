# ZIP Processing Test Automation

## Overview

This project is an automated test suite for a ZIP file-processing application.

The application accepts ZIP files containing supported file types, processes the contents, and produces the expected output files.

The automated tests verify both the API responses and the resulting filesystem changes.

## What the Application Does

The ZIP-processing application:

1. Receives a ZIP file placed in the configured input folder.
2. Processes the ZIP through the processing API.
3. Accepts supported file types such as:
    - PDF
    - JPEG / JPG
4. Successfully processed ZIP files are moved to the processed folder.
5. An encoded/Base64 output file is created in the encoded folder.
6. ZIP files containing unsupported or invalid content are rejected and handled according to the application's error behaviour, including use of the error folder where applicable.

## What the Automated Tests Verify

The automated tests verify:

- HTTP response codes returned by the processing API.
- Response values including:
    - `status`
    - `sourceFile`
    - `processedFile`
    - `encodedFile`
- ZIP files are removed from the input folder following successful processing.
- ZIP files are moved to the expected processed or error folder.
- Processed ZIP files are successfully created.
- Encoded/Base64 output files are successfully created.
- Supported and unsupported file-processing scenarios.
- Empty or invalid ZIP behaviour.
- Asynchronous filesystem operations using Awaitility.

## Technologies Used

- Java
- Maven
- Cucumber / Gherkin
- REST Assured
- JUnit
- Awaitility
- Spring configuration
- YAML

## Configuration

Shared configuration is stored in:

`application.yml`

This includes:

- API base URL
- Processing API path
- Input folder
- Processing folder
- Encoded folder
- Error folder

The configuration supports environment-variable overrides, including:

- `API_BASE_URL`
- `API_PROCESS_PATH`
- `INPUT_FOLDER`
- `PROCESS_FOLDER`
- `ENCODED_FOLDER`
- `ERROR_FOLDER`

### Local Configuration

Developer-specific configuration can be stored in:

`application-local.yml`

The `local` Spring profile can be used to load these local overrides.

For example, this can contain paths to the locally running file-processing application.

## Running the Tests

### Prerequisites

Before running the tests, ensure:

- A compatible Java Development Kit (JDK) is installed.
- Maven is available.
- The ZIP-processing application is running.
- The application is reachable using the configured API base URL.
- The required input, processing, encoded and error folders are available.

For local execution, ensure the `local` Spring profile is active and the expected machine-specific configuration is available.

### Run the Full Test Suite

From the project root, where `pom.xml` is located, run:

    mvn test

This will execute the configured Maven test suite.

### Run Tests from IntelliJ IDEA

Tests can also be executed directly from IntelliJ IDEA.

1. Open the project in IntelliJ IDEA.
2. Allow Maven dependencies to load.
3. Ensure the ZIP-processing application is running.
4. Ensure the appropriate Spring profile is active.
5. Run the required Cucumber runner or Maven test configuration.

For local development, use the `local` Spring profile where required.

## Running Specific Test Groups

The project contains separate Cucumber runners for tagged scenarios.

These include runners for:

- `@positive`
- `@negative`

Use the appropriate runner when only a specific group of scenarios is required.

The original runner can still be used to execute the complete test suite.

## Test Reports

Cucumber generates both HTML and JSON reports after test execution.

Reports are generated under:

    target/cucumber-reports

The HTML report can be opened in a browser to review individual scenarios and their results.

The JSON report can also be consumed by other reporting or CI tools.

## Typical Test Flow

A typical automated scenario follows this process:

1. Prepare the required ZIP test data.
2. Place or create the ZIP in the configured input folder.
3. Request ZIP processing through the API.
4. Verify the API response.
5. Wait for asynchronous filesystem changes where required.
6. Verify that the source ZIP was moved or rejected as expected.
7. Verify that processed output files were created when appropriate.
8. Verify that encoded/Base64 output was created when appropriate.
9. Review the generated Cucumber report for the final result.

## Wait Handling

Some filesystem operations may complete asynchronously.

Awaitility is used to poll for expected filesystem changes.

The tests currently allow up to 5 seconds for applicable filesystem operations, polling at 200 millisecond intervals.

This allows the test to continue as soon as the expected condition is met while still failing if the application does not reach the expected state within the configured timeout.

## Project Notes

The file-processing application and the automated test framework use separate filesystem locations depending on the environment.

Shared configuration should remain portable.