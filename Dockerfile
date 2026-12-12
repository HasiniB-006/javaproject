FROM tomcat:10.1-jdk21-temurin

ENV CATALINA_HOME=/usr/local/tomcat

RUN rm -rf $CATALINA_HOME/webapps/*

COPY src/main/webapp/ $CATALINA_HOME/webapps/ROOT/
COPY src/main/java/ /tmp/autozen-src/

RUN mkdir -p $CATALINA_HOME/webapps/ROOT/WEB-INF/classes && \
    find /tmp/autozen-src -name "*.java" > /tmp/sources.txt && \
    javac --release 21 \
    -cp "$CATALINA_HOME/lib/servlet-api.jar:$CATALINA_HOME/webapps/ROOT/WEB-INF/lib/mysql-connector-j-9.5.0.jar:$CATALINA_HOME/webapps/ROOT/WEB-INF/lib/sqlite-jdbc-3.55.0.0.jar" \
    -d $CATALINA_HOME/webapps/ROOT/WEB-INF/classes \
    @/tmp/sources.txt && \
    rm -rf /tmp/autozen-src /tmp/sources.txt

EXPOSE 8080

CMD ["sh", "-c", "sed -i \"s/port=\\\"8080\\\"/port=\\\"${PORT:-8080}\\\"/\" \"$CATALINA_HOME/conf/server.xml\" && catalina.sh run"]
