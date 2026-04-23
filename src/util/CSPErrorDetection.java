package util;

import java.util.List;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.logging.LogEntries;
import org.openqa.selenium.logging.LogEntry;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.remote.RemoteWebDriver;

public class CSPErrorDetection {

	public static boolean detectCSPError(RemoteWebDriver driver)
	{
		// inject JavaScript into the webpage
				((JavascriptExecutor) driver).executeScript("var script = document.createElement('script');"
						+ "script.innerHTML = \"console.log('Injected!')\";" + "document.body.appendChild(script);");

				// 3. Analyze Browser Logs
				LogEntries entry = driver.manage().logs().get(LogType.BROWSER);
				List<LogEntry> logs = entry.getAll();

				// System.out.println("The log: "+logs);
				boolean cspViolationFound = false;
				for (LogEntry log : logs) {
					if (log.getMessage().contains("Content Security Policy")) {
						System.out.println("Detected CSP Violation: " + log.getMessage());
						cspViolationFound = true;
					}
				}
				return cspViolationFound;

				
	}

}
