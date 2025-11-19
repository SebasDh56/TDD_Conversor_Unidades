# TDD Conversor de Unidades

Proyecto Java mínimo para practicar TDD con JUnit 5.

Estructura relevante:
- `pom.xml` : configuración de Maven y dependencias (JUnit 5).
- `src/main/java/ConversorUnidades.java` : implementación mínima para las pruebas.
- `src/test/java/ConverUnittest.java` : pruebas unitarias con JUnit 5.

Comandos útiles (ejecutar desde la raíz del proyecto):

```bash
# Ejecutar pruebas
mvn test

# Limpiar, compilar y empaquetar (ejecuta tests por defecto)
mvn clean package

# Compilar sin ejecutar tests
mvn -DskipTests=true package

# Ejecutar una prueba concreta (por clase o método)
mvn -Dtest=ConverUnittest test
```

Requisitos:
- Java 17 (OpenJDK 17)
- Maven

Instalación en Ubuntu (si falta):

```bash
sudo apt update
sudo apt install -y openjdk-17-jdk maven
```

Si encuentras errores de compilación o tests fallidos, pega aquí la salida del comando y te ayudo a diagnosticarla.
