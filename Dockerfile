# Estágio 1: Build da aplicação
FROM eclipse-temurin:21-jdk-alpine AS build
WORKDIR /app

# Copia os arquivos do Gradle Wrapper e configurações
COPY gradlew .
COPY gradle gradle
COPY build.gradle .
COPY settings.gradle .

# Dá permissão de execução para o wrapper (necessário no Linux/Alpine)
RUN chmod +x ./gradlew

# Baixa as dependências do projeto (cria uma camada de cache no Docker)
RUN ./gradlew dependencies --no-daemon || true

# Copia o código-fonte da aplicação
COPY src src

# Executa o build gerando o .jar (pulando os testes na construção da imagem)
RUN ./gradlew build -x test --no-daemon

# Estágio 2: Imagem final de execução (mais leve, apenas com o JRE)
FROM eclipse-temurin:21-jre-alpine
WORKDIR /app

# No Gradle, o .jar compilado fica na pasta build/libs/ (diferente do Maven que é target/)
COPY --from=build /app/build/libs/*.jar app.jar

# Expõe a porta padrão do Spring Boot
EXPOSE 8080

# Comando que inicia a aplicação
# Deploy no render com limitação de RAM
ENTRYPOINT ["java", "-Xmx300m", "-jar", "app.jar"]
