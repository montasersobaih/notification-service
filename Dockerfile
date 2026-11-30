ARG JAVA_VERSION

# Stage 1: build the module
FROM montasserjamal/jdk-headless:$JAVA_VERSION AS building

ARG TRUST_STORE_PASSWORD

WORKDIR /root

COPY required/dependency/           ./.m2/repository/com/mj/spring/boot/
COPY required/certs/rabbitmq.crt    ./certs/rabbitmq.crt

RUN keytool -importcert \
            -alias rabbitmq-crt \
            -file certs/rabbitmq.crt \
            -keystore truststore.p12 \
            -storetype PKCS12 \
            -storepass $TRUST_STORE_PASSWORD  \
            -noprompt

WORKDIR /root/workspace

COPY . .

RUN chmod +x gradlew
RUN --mount=type=cache,target=../.gradle ./gradlew --no-daemon :bootJar -x test
RUN cp build/libs/*.jar ./application.jar


# Stage 2: jar layers extraction
FROM montasserjamal/jre-headless:$JAVA_VERSION AS extraction

ARG APPLICATION_FILE_NAME

WORKDIR /root

COPY --from=building /root/workspace/application.jar ./$APPLICATION_FILE_NAME.jar

RUN java -Djarmode=tools -jar $APPLICATION_FILE_NAME.jar extract --layers --destination ./extracted

# Stage 3: runtime
FROM montasserjamal/jre-headless:$JAVA_VERSION AS runtime

ENV APPLICATION_FILE_NAME=${APPLICATION_FILE_NAME}

LABEL author="montasser"

COPY --from=building   /root/truststore.p12      /etc/service/truststore/truststore.p12

WORKDIR /var/app

COPY --from=extraction /root/extracted/dependencies/            .
COPY --from=extraction /root/extracted/spring-boot-loader/      .
COPY --from=extraction /root/extracted/snapshot-dependencies/   .
COPY --from=extraction /root/extracted/application/             .

RUN groupadd --system app && useradd --system --gid app --no-create-home app
USER app

EXPOSE 8010

ENTRYPOINT ["sh", "-c", "exec java -jar ./$APPLICATION_FILE_NAME.jar"]
