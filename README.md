
# Game of Life — Java 17 / Tomcat 10 / Jenkins

Minimal Conway's Game of Life webapp built for **Java 17**, **Tomcat 10.1+**, and a **modern Jenkins** pipeline.

## Quick start

- Build: `mvn clean package`
- Result: `target/game-of-life-1.0.0.war`
- Deploy: Drop the WAR into your Tomcat `webapps/` or configure a context.
- Run locally (Tomcat): start Tomcat and browse to `http://localhost:8080/game-of-life/`
    - Home page: `/index.jsp`
    - Simulation: `/simulate?rows=20&cols=30&steps=10&seed=42`

## Jenkins

- Pipeline is in `Jenkinsfile` (Declarative).
- Configure tools in Jenkins (Manage Jenkins → Tools):
    - **JDK** named `jdk17` (point it to JDK 17)
    - **Maven** named `maven3` (Maven 3.9+ recommended)
- The pipeline: checkout → build & test → package WAR → archive artifacts.

## Notes

- Uses Jakarta Servlet **6.0** API (Tomcat 10.1+).
- Code intentionally simple so you can extend it.
- If you're migrating from Servlet 4.x, ensure packages are updated from `javax.*` to `jakarta.*`.
