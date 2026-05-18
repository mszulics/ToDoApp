# Java 17 környezet
FROM eclipse-temurin:17-jdk

# Munkamappa a konténerben
WORKDIR /app

# A lefordított jar fájl bemásolása
COPY target/*.jar app.jar

# Port megnyitása
EXPOSE 8080

# App indítása
ENTRYPOINT ["java", "-jar", "app.jar"]