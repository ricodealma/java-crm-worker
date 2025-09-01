# Etapa 1: Construção com Gradle
FROM gradle:8.3-jdk-alpine AS build

WORKDIR /app

# Copia os arquivos de configuração do Gradle
COPY build.gradle settings.gradle ./

# Baixa as dependências do Gradle
RUN gradle --no-daemon dependencies

# Copia o código-fonte
COPY . .

# Compila o aplicativo
RUN gradle --no-daemon build

# Etapa 2: Construção da imagem final
FROM eclipse-temurin:21-jdk-alpine

WORKDIR /app

# Copia o JAR compilado da etapa anterior
COPY --from=build /app/build/libs/worker-app.jar app.jar

# Define o comando de inicialização
ENTRYPOINT ["java", "-jar", "app.jar"]
