# Kutlin

Starter Kotlin project with three endpoints: REST, GraphQL, and gRPC.

## Requirements
- JDK 17
- Gradle (or Gradle wrapper, if you add it later)

## Run
```bash
gradle bootRun
```

## Endpoints

### REST
- `GET /rest/hello`

```bash
curl http://localhost:8080/rest/hello
```

### GraphQL
- Endpoint: `POST /graphql`
- GraphiQL: `http://localhost:8080/graphiql`

```bash
curl -X POST http://localhost:8080/graphql \
  -H "Content-Type: application/json" \
  -d '{"query":"{ hello }"}'
```

### gRPC
- Service: `hello.Greeter`
- Method: `SayHello`
- Port: `9090`

```bash
grpcurl -plaintext -d '{"name":"World"}' localhost:9090 hello.Greeter/SayHello
```

## Project Structure
- `src/main/kotlin/com/example/kutlin` Kotlin sources
- `src/main/resources/graphql/schema.graphqls` GraphQL schema
- `src/main/proto/hello.proto` gRPC definitions
