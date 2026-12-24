# QA Automation DemoBlaze

UI automation framework for DemoBlaze using Java 11, Gradle, Serenity BDD 4.0.12, Cucumber 7.14.0 and Screenplay.

## Architecture

- Features describe business behavior; Step Definitions orchestrate actions and assertions.
- Tasks perform business operations; Interactions encapsulate technical actions.
- Questions read observable UI state. Targets are centralized in StorePage.
- Hooks create and close the actor stage for each scenario.
- UserData creates disposable synthetic accounts. PurchaseData holds per-scenario synthetic data.

## Prerequisites

Install JDK 11, Git and Chrome. The first Gradle execution requires access to the official distribution and Maven Central. Configure JAVA_HOME to point at JDK 11. Do not use real credentials or payment cards against the demo.

## Execution

Windows PowerShell, from the repository root:

    .\gradlew.bat --version
    .\gradlew.bat unitTest
    .\gradlew.bat test aggregate
    .\gradlew.bat '-Dcucumber.filter.tags=@Smoke' test aggregate
    .\gradlew.bat '-Dcucumber.filter.tags=@authentication' test aggregate

Linux/macOS:

    bash gradlew unitTest
    bash gradlew -Dcucumber.filter.tags=@Smoke test aggregate

Only run end-to-end tests on authorized demo or test environments. The public demo can change or be unavailable; tests create disposable user accounts and simulated purchases. No supported deletion endpoint was established, so accounts may persist. Avoid load testing or unrestricted parallel runs against the public environment.

## Reproduce generated purchase data

Each purchase logs a synthetic seed and clock instant. Reuse both:

    .\gradlew.bat '-Dqa.seed=1234' '-Dqa.instant=2026-12-21T00:00:00Z' test

The seed reproduces synthetic purchase data and expiration; unique accounts deliberately remain independent. Do not include real credentials or payment details in reports.

## Configuration

The default environment is declared in src/test/resources/serenity.conf. Add approved environments with their own app.base.url (HTTPS). Select using -Denvironment=NAME. The default is Chrome; headless execution is configured through -Dheadless.mode=true. WebDriver element wait is 15 seconds.

## Reports and CI

Serenity reports: target/site/serenity/index.html. Gradle unit results: build/test-results/unitTest/. GitHub Actions runs unit tests on pushes/PRs, and browser tests only on manual workflow dispatch. Results are uploaded with limited retention. Browser and CI execution require external network access.

## Troubleshooting

- If Java is incompatible, check JAVA_HOME and Gradle Wrapper version.
- If downloads fail, review approved DNS/proxy configuration; do not disable dependency verification.
- If Chrome cannot launch, verify the Chrome version and compatible WebDriver availability.
- If an assertion fails, inspect its expected/actual values and the Serenity screenshot.
- If the demo changes, validate selectors against the actual DOM rather than adding arbitrary sleeps.
- If a purchase fails with generated data, replay its seed and instant.
- For authentication, fresh UUID accounts are created for each affected scenario; no static shared credentials are required.

## Dependency maintenance and security

**Warning:** the original lock graph contains known vulnerable transitive versions, pending a controlled migration.

On Windows, use `gradlew.bat`.

- **Updates:** monthly, and as soon as possible for critical/high issues. Fixed stable versions only.
- **Vulnerability scan:** `osv-scanner scan source -r .` (installed separately).
- **Compatibility:** Java 11 (Serenity 4.x requires 17); keep Serenity, Selenium and Cucumber compatible.
- **Wrapper:** `./gradlew wrapper --gradle-version <version> --gradle-distribution-sha256-sum <sha256>`, run `./gradlew wrapper` again, and verify the [official checksums](https://gradle.org/release-checksums/).
- **Lockfile:** `./gradlew dependencies --write-locks` (never edit manually).
- **Checksums:** `./gradlew --write-verification-metadata sha256 help`; verify new entries against an official source.
- **Exceptions:** record CVE, reason, mitigation, approver and expiry date here.
- **Validation:** `./gradlew clean test aggregate`; review the report and diffs.


## Verification status

The refactored project was edited in an isolated copy. JVM dependency resolution, browser execution, selector verification and CI execution require a network-enabled JDK 11 environment. The supplied source is not a claim of a successful full regression.

