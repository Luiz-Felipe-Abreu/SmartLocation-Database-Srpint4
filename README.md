# SmartLocation – Gestão de Frotas (Oracle + JSON + MongoDB)

> Projeto desenvolvido na Sprint 4: integração Oracle → JSON → API Java → MongoDB, com modelagem revisada e importação automática.

## 👥 Participantes

- Luiz Felipe Abreu da Conceição – RM555197
- Matheus Munuera – RM557812
- Pedro Gomes – RM553907

## Descrição do Projeto

A Mottu, empresa líder em mobilidade urbana, enfrenta desafios crescentes no gerenciamento eficiente de sua frota de veículos elétricos: falta de visibilidade em tempo real, dificuldade na otimização e redistribuição da frota, ausência de dados históricos para análises e perda de receita por posicionamento inadequado.

Nossa solução — SmartLocation — é uma plataforma integrada que coleta dados do banco relacional Oracle (procedures/PLSQL), gera JSON padronizado, expõe endpoints via API Java Spring Boot e importa automaticamente os dados para uma base documental no MongoDB para análises e consultas rápidas.

### Problema técnico específico tratado nesta entrega

Durante os testes de exportação/importação identificamos que números decimais (latitude/longitude) vindos do Oracle eram formatados com vírgula (padrão pt_BR), por exemplo `-23,5611`, o que produz JSON inválido e causava erros no parser (MalformedJsonException). Para resolver, normalizamos os valores no backend Java ao gerar o JSON, convertendo vírgula para ponto antes de fazer o parse para Double.

> Implementação: no serviço de exportação (`OracleService`) substituímos a leitura direta por algo como:

```java
// Normaliza valores que eventualmente venham com vírgula (locale pt_BR) para ponto (locale JSON/US)
json.addProperty("latitude", Double.parseDouble(rs.getString("latitude").replace(",", ".")));
json.addProperty("longitude", Double.parseDouble(rs.getString("longitude").replace(",", ".")));
```

Isso garante que o JSON gerado seja válido e importável pelo MongoDB.

## 🎯 Objetivos da Sprint 4 (resumido)

- Modelagem relacional revisada (lógico + físico)
- Empacotamento das funções, procedures e triggers no Oracle
- Geração de JSON via banco Oracle
- API Java para exportar/importar dados
- Importação automática no MongoDB
- Demonstração completa em vídeo

## Endpoints da API

1. Exportar JSON do Oracle

GET http://localhost:8080/export-json

- Executa o pacote PL/SQL, gera JSON e salva localmente (ex.: `motos.json`).

2. Importar JSON no MongoDB

GET http://localhost:8080/import-mongo

- Lê o arquivo JSON local e insere os documentos na coleção `motos` do MongoDB.

3. Pipeline completo (Exportar → Importar)

GET http://localhost:8080/processar-tudo

- Executa os passos de exportação e importação sequencialmente.

## ⚙️ Requisitos

- Java 17
- Maven
- Oracle (acessível pela aplicação)
- MongoDB rodando em `localhost:27017`

## ⚙️ Como executar

No terminal (na raiz do projeto):

```powershell
mvn clean install
mvn spring-boot:run
```

A aplicação sobe em: `http://localhost:8080`

## 🧪 Como testar

- Abra o navegador ou Postman e acesse:
  - `/export-json`
  - `/import-mongo`
  - `/processar-tudo`

- No MongoDB Compass (opcional):
  - URI: `mongodb://localhost:27017`
  - Banco: `smarlocation`
  - Coleção: `motos`
  - Verifique os documentos importados.

## 🧩 Modelo Lógico

> A imagem do modelo lógico está dentro da pasta `image/` com o nome `image.png`.

![Modelo Lógico](image/image.png)

## 🎬 Demonstração em vídeo

Assista à demonstração no YouTube:

https://youtu.be/csb0dhQefzU?si=yYEy1VY7JczM8DAD

## 🚀 Funcionalidades e Benefícios (Resumo Comercial)

- Dashboard em tempo real com visualização da frota
- Geolocalização inteligente com histórico de movimentações
- Interface web simples (Thymeleaf + Bootstrap)
- API RESTful para integrações externas
- Melhoria da eficiência operacional e suporte à decisão com dados históricos

## ⚠️ Observações técnicas

- O `pom.xml` deve ter as versões do Spring Boot configuradas (recomenda-se herdar `spring-boot-starter-parent` ou declarar versões explicitamente) para evitar erros de build sobre dependências sem versão.
- Adicione `.gitignore` na raiz para ignorar `target/` e artefatos locais (já incluso no repositório).

## 📁 Estrutura principal do repositório

- `pom.xml` - configuração Maven
- `src/main/java/...` - código fonte Java (controllers, services, db)
- `src/main/resources/application.properties` - configurações de conexão
- `motos.json` - exemplo de saída gerada pelo endpoint `/export-json` (arquivo de amostra)
- `modelo-logico-smarlocation.png` - imagem do modelo lógico (inserir manualmente)

## 📽 Demonstração

- Vídeo de demonstração e instruções de replicação (incluir link se disponível).

---

Se quiser, eu posso:

- ajustar/commit/commitar o `README.md` e empurrar para o remoto;
- aplicar a correção sugerida no `pom.xml` (adicionar `spring-boot-starter-parent`) e rodar `mvn clean install` aqui para validar a build;
- gerar um exemplo de `motos.json` válido (com pontos nas lat/long) a partir dos dados de amostra.

Diga o que prefere que eu faça a seguir.