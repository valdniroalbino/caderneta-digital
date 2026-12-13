# ---------- Etapa 1: compilar (imagem com Maven e JDK 17) ----------
FROM maven:3.9-eclipse-temurin-17 AS build
WORKDIR /app

# Primeiro só o pom.xml: as dependências ficam em cache entre builds
COPY pom.xml .
RUN mvn -q -B dependency:go-offline

# Depois o código, e gera o .jar (os testes já correm localmente)
COPY src ./src
RUN mvn -q -B -DskipTests package

# ---------- Etapa 2: correr (imagem só com o JRE, mais pequena) ----------
FROM eclipse-temurin:17-jre
WORKDIR /app
COPY --from=build /app/target/*.jar app.jar

# Utilizador sem privilégios de administrador (boa prática de segurança)
RUN useradd --system --no-create-home appuser
USER appuser

# O Render indica a porta na variável PORT; localmente usa 8080
EXPOSE 8080
ENTRYPOINT ["sh", "-c", "java -Xmx350m -Dserver.port=${PORT:-8080} -jar app.jar"]
