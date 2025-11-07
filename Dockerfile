FROM openjdk:17-alpine
WORKDIR /app
COPY . /app
RUN javac HelloWeb.java
CMD ["java", "HelloWeb"]
