# student-gradle-app

A small Java web app for practising Gradle: compile, test, package as a WAR,
and deploy to Apache Tomcat. Enter a mark in the browser and it shows the grade.

## Project structure

```
student-gradle-app/
├── build.gradle        plugins, dependencies and tasks
├── settings.gradle     project name
└── src/
    ├── main/
    │   ├── java/com/example/
    │   │   ├── GradeCalculator.java    the logic
    │   │   └── GradeServlet.java       handles /grade
    │   └── webapp/
    │       └── index.html              landing page
    └── test/java/com/example/
        └── GradeCalculatorTest.java    unit tests
```

## Requirements

- JDK 17 or newer (check with `java -version`)
- Gradle 9 (check with `gradle --version`)
- Apache Tomcat 11, for the deploy step

## 1. Generate the Gradle Wrapper

The wrapper is not included, so generating it is the first exercise:

```bash
cd student-gradle-app
gradle wrapper
./gradlew --version
```

On Windows, use `gradlew.bat` in place of `./gradlew`.

## 2. Run the build one step at a time

| Command | What it does | Where to look |
|---|---|---|
| `./gradlew tasks` | Lists the available tasks | terminal |
| `./gradlew projectInfo` | Runs the custom task in `build.gradle` | terminal |
| `./gradlew compileJava` | Compiles the source code | `build/classes/` |
| `./gradlew test` | Runs the unit tests | `build/reports/tests/test/index.html` |
| `./gradlew war` | Packages the app | `build/libs/student-gradle-app.war` |
| `./gradlew dependencies` | Shows the dependency tree | terminal |
| `./gradlew clean` | Deletes the `build/` folder | |

Or do everything at once:

```bash
./gradlew clean build
```

## 3. Deploy to Tomcat

```bash
sudo cp build/libs/student-gradle-app.war /opt/tomcat/webapps/
```

Then open `http://SERVER-IP:8080/student-gradle-app/`

## 4. Exercises

1. Run `./gradlew build` twice. Why do tasks say `UP-TO-DATE` the second time?
2. In `GradeCalculator.java`, change `80` to `85` and run `./gradlew build`.
   Which task fails, and is a new WAR created? Change it back afterwards.
3. Change `version` in `build.gradle`, then run `./gradlew projectInfo`.
4. Remove `archiveFileName` from the `war` task and rebuild. What is the WAR called now?
5. Change `compileOnly` to `implementation` for the servlet API and rebuild.
   Run `jar tf` on the WAR. What was added to `WEB-INF/lib`, and why is that wrong for Tomcat?
6. Add a grade `A+` for marks of 90 and above, with a test for it.

## Optional: SonarQube

With a SonarQube server running and a token created in it:

```bash
./gradlew sonar -Dsonar.host.url=http://SERVER-IP:9000 -Dsonar.token=YOUR_TOKEN
```
