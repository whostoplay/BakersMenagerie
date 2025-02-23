# Original build used JVM 21.0.3
# Gradle version 8.10.2
FROM gradle:8.10.2-jdk21 AS cache
RUN mkdir -p /src
ENV GRADLE_USER_HOME=/home/gradle/cache_home
COPY . /src/.
WORKDIR /src
RUN gradle clean

FROM gradle:8.10.2-jdk21 AS build
WORKDIR /src
COPY --from=cache /home/gradle/cache_home /home/gradle/.
COPY --chown=gradle:gradle . /src/.
RUN gradle clean
RUN gradle wasmJsBrowserDistribution

FROM nginx:latest
COPY --from=build /src/webApp/build/dist/wasmJs/productionExecutable/* /usr/share/nginx/html

