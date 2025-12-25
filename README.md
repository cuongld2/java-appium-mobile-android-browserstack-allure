# Java Appium Mobile Application Testing for Android and iOS applications using TestNG and Browserstack


## Types of Testing

The project supports 3 types of testing
- Integration Testing (HTTP APIs testing using RestAssured). The APIs under test are the [PetStore APIs](https://www.postman.com/hire-profiles-qa/petstore/overview)
- Local Device Testing : Using local device for Android/iOS Testing
- BrowserStack Testing : Using BrowserStack cloud devices for Android app testing

## Project structure
The project build tool is Gradle with Allure Report support as testing report.
- `src/main` : provide core functions for working with APIs, reporting, page object models
- `src/test` : provide test classes and methods for integration, local device and browserstack testing

## Integration test
To run the integration test, run the below command

```bash
.\gradlew clean task Integration
```

You should be able to see the following info in the console.

```bash
Integration Tests > Integration Tests > com.ServiceLayer.API_Test > CreateNewPet PASSED
Running test: Test method FindPetById[0](18934561245)(com.ServiceLayer.API_Test)

...

Integration Tests > Integration Tests > com.ServiceLayer.API_Test > FindPetById[0](18934561245) PASSED
```

To see the Allure Report, run the following command

```bash
./gradlew task allureReport
```
The Allure Report looks like below

![img.png](img.png)

## Local Device Test

To run the local device testing, first you need to plug your device to the machine.
Then update the device name, Android version.. for your device for the `_caps` variable.

```bash
case "JOY4" -> {
                    log.info("Selected device is JOY4");               }
                    _caps.setCapability("platformName", "android");
                    _caps.setCapability(UiAutomator2Options.APP_PACKAGE_OPTION, APP_PACKAGE);
                    _caps.setCapability(UiAutomator2Options.APP_ACTIVITY_OPTION, APP_ACTIVITY);
                    _caps.setCapability(UiAutomator2Options.DEVICE_NAME_OPTION, JOY4);
                    _caps.setCapability(UiAutomator2Options.AUTOMATION_NAME_OPTION, AUTOMATION_NAME);
                    _caps.setCapability(UiAutomator2Options.PLATFORM_VERSION_OPTION, ANDROID_PLATFORM_VERSION_JOY4);
                    }
```

Then bring up the appium server in the background

```bash
appium &
```

Run the test

```bash
.\gradlew clean task E2E
```

You should be able to see the following content in the console.

```bash
End To End Testing > E2E Tests > com.TestDefinitionLayer.TestRecords > E2E_Test_Records PASSED
...
End To End Testing > E2E Tests > com.TestDefinitionLayer.TestStats > Test_Stats PASSED
```

To run the Allure Report, run the below command:

```bash
./gradlew task allureReport
```

The Allure Report looks like below.

![img_1.png](img_1.png)

## Browserstack Testing.

First, you need to set the environment variables for the Browserstack credentials.

```bash
export BROWSERSTACK_USERNAME="your_username"
export BROWSERSTACK_ACCESS_KEY="your_access_key"
```

Then push your apk file (since we're testing the apk) to the Browserstack using the following curl command:

```bash
curl -u "${BROWSERSTACK_USERNAME}:${BROWSERSTACK_ACCESS_KEY}" \
-X POST "https://api-cloud.browserstack.com/app-automate/upload" \
-F "file=@/relative/path/to/apk/file"
```

You should be able to get the browserstack id value for the uploaded file.

```bash
caps.setCapability("app", "bs://${bsId}");
```

To run the test, run the following command:

```bash
.\gradlew clean task Browserstack
```

You should be able to see the following content in the console.

```bash
End To End Testing > Browserstack Local App Tests > com.browserstack.FirstTest > test PASSED
```

In the Browserstack project dashboard, you should see the test running and is marked as PASS.

![img_2.png](img_2.png)

## Jenkins Jobs
First, install Jenkins using the `.msi` file using [Jenkins download link](https://www.jenkins.io/download/).

Then create the credentials for Browserstack using the Credentials Plugin.

![img_3.png](img_3.png)

### Integration Job

Configuration for the job

![img_4.png](img_4.png)

The job result

![img_5.png](img_5.png)

### Local Device Test

Configuration for the job

![img_7.png](img_7.png)

The job result

![img_8.png](img_8.png)

### Browserstack Test

Configuration for the job

The secret credential usage
![img_9.png](img_9.png)

The test commands

![img_10.png](img_10.png)

### Test Report

To show the Allure Report in Jenkins, we use the html publisher plugin

![img_11.png](img_11.png)

Then set the cors script in order to show css and images for the html from Jenkins

```bash
System.setProperty("hudson.model.DirectoryBrowserSupport.CSP", "")
```

![img_12.png](img_12.png)

Then after the test job is done, we should be able to see it. 

![img_13.png](img_13.png)

## Auto create bugs to Jira

First, need to create a Jira application, then grab the email and access key in order to authenticate for the Jira APIs
Refer to [this Jira support page](https://support.atlassian.com/atlassian-account/docs/manage-api-tokens-for-your-atlassian-account/) for how to do just that.
In short, go to [API token link](https://id.atlassian.com/manage-profile/security/api-tokens) to do it.

Then install the Atlassian MCP server (local server instead of Atlassian MCP cloud server to save some cost).
This is the [GitHub repo MCP server](https://github.com/phuc-nt/mcp-atlassian-server) made by @phuc-nt. A big shoutout to phuc-nt for doing this for the community.

```bash
npm install -g @phuc-nt/mcp-atlassian-server
```

To bring the server up, run the following command

```bash
export ATLASSIAN_SITE_NAME="your_site_name"
export ATLASSIAN_USER_EMAIL="your_email_site"
export ATLASSIAN_API_TOKEN="your_Atlassian_token"
node "$(npm root -g)/@phuc-nt/mcp-atlassian-server/dist/index.js"
```

You should be able to see the following content in the console.

![img_14.png](img_14.png)

We will use Cline as a plugin to IntelliJ IDEA for sending tasks to Jira.
To register the local Atlassian MCP server to Cline, config the `cline_mcp_settings.json` file as followed:

```json
{
  "mcpServers": {
    "phuc-nt/mcp-atlassian-server": {
      "disabled": false,
      "timeout": 60,
      "type": "stdio",
      "command": "node",
      "args": [
        "C:\\Program Files\\nodejs\\node_modules/@phuc-nt/mcp-atlassian-server/dist/index.js"
      ],
      "env": {
        "ATLASSIAN_SITE_NAME": "your_site_name",
        "ATLASSIAN_USER_EMAIL": "your_email",
        "ATLASSIAN_API_TOKEN": "your_token"
      }
    }
  }
}
```

Open Cline and given the task to the AI agent that use local Atlassian MCP server to work with the Atlassian APIs.

You can use the prompt as follow:

```bash
Create a new bug or a list of bugs for the project with id is "your-project-id" with the bug title as "your-bug-tile" and include the test name to the title as well.
In the description of the bug, provide all the stack trace of the failed tests.
For getting the failed test, please check the allure report at ./build/reports/allure-report/allureReport/index.html
```

Then you should be able to see the AI agent doing the work

![img_15.png](img_15.png)

And the actual bug got created in Jira.

![img_16.png](img_16.png)