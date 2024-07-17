FROM dockerhub.camara.leg.br/infra/openjdk:21.0.2_13-jre-jammy-1

LABEL br.leg.camara.secao=SEAPL

WORKDIR /app

VOLUME ['/app/config']

ENV JAVA_OPTS=""
ENV TZ="America/Sao_Paulo"

COPY target/verificador-ortografico.jar .

# lista conteúdo do diretório
RUN ls -la

# exibe diretório atual
RUN pwd

ENTRYPOINT exec java $JAVA_OPTS -Djava.security.egd=file:/dev/./urandom -jar /app/verificador-ortografico.jar
