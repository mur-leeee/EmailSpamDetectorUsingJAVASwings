FROM eclipse-temurin:17

WORKDIR /app

COPY . .

RUN javac SpamDetectorUI.java

CMD ["java", "SpamDetectorUI"]
