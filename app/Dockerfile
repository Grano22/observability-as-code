ARG MAVEN_VERSION=4.0.0-rc-4
ARG JAVA_VERSION=25

FROM maven:${MAVEN_VERSION}-eclipse-temurin-${JAVA_VERSION} AS build
WORKDIR /app
COPY ./app/pom.xml ./
COPY ./app/src ./src
RUN mvn clean install package -DskipTests

FROM build AS dev
WORKDIR /app
COPY . .
CMD ["mvn", "clean", "spring-boot:run", "-Dspring-boot.run.profiles=dev", "-Dspring.devtools.livereload.enabled=true", "-Dspring.devtools.restart.enabled=true"]