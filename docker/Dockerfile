FROM maven:3.10-eclipse-temurin-25 AS mvn-build
# Generate m2 settings with a secret and access to the GitHub packages
RUN mkdir ~/.m2
RUN --mount=type=secret,id=GITHUB_PKG_TOKEN \
	export GITHUB_PKG_TOKEN=$(cat /run/secrets/GITHUB_PKG_TOKEN) && \
	echo "<settings><servers><server><id>github-the4thlaw</id><username>The4thLaw</username><password>$GITHUB_PKG_TOKEN</password></server></servers></settings>" > ~/.m2/settings.xml
# Copy the sources
WORKDIR /mvn-app
COPY . .
# Run the build
RUN mvn clean install -DskipTests -U

FROM eclipse-temurin:25-jre-alpine
RUN adduser -D mewvies
USER mewvies
WORKDIR /home/mewvies
COPY --from=mvn-build /mvn-app/mewvies-backend/target/mewvies-backend-*.war ./
COPY --from=mvn-build /mvn-app/mewvies-backend/target/legacy-h2-versions/* legacy-h2-versions/
RUN mkdir data

HEALTHCHECK --interval=60s --timeout=5s --start-period=45s --retries=3 \
	CMD wget -q -O - http://localhost:8080/ |  grep '<title>Mewvies</title>2' > /dev/null 2>&1

ENV LOG_LEVEL_CORE "INFO"
ENV LOG_LEVEL_3RD_PARTY "WARN"
ENV JAVA_HEAP_SIZE "1024m"
CMD java -Xmx${JAVA_HEAP_SIZE} \
	-Dmewvies.data.directory=/home/mewvies/data \
	-Dmewvies.logging.level.core=${LOG_LEVEL_CORE} \
	-Dmewvies.logging.level.3rdParty=${LOG_LEVEL_3RD_PARTY} \
	-jar mewvies-backend-*.war --server.port=8080

EXPOSE 8080
