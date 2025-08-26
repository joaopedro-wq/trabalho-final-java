# Circular Marketplace (Java 17, Maven, Swing, MVP)

## Como rodar
```bash
mvn clean package
java -jar target/circular-marketplace-1.0.0.jar
```
Ou rode a classe `br.ufes.circularmarketplace.app.App` pela sua IDE.

## O que já tem
- Estrutura MVP com Swing (MDI simples).
- Entidade `Item`, serviços de **indicadores ambientais** e **precificação**.
- **Repository** em memória (troque por H2/SQLite quando quiser).
- **Command**, **Observer**, **State** e **Adapter** (log CSV/JSON) prontos para evoluir.
