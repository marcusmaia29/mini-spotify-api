# Mini Spotify API

API REST desenvolvida com Spring Boot para simular funcionalidades básicas de uma plataforma de streaming de música, inspirada no Spotify.

Projeto da APS de Arquitetura de Objetos — Insper.

## Tecnologias

- Java 25
- Spring Boot 4.0.4
- Maven 3.9.14
- Armazenamento em memória (HashMap) — sem banco de dados

## Como rodar

### Pré-requisitos

- JDK 25 instalado
- `JAVA_HOME` configurado apontando para o JDK

### Executar a aplicação

```bash
./mvnw spring-boot:run
```

A aplicação inicia em `http://localhost:8080`.

### Compilar

```bash
./mvnw clean compile
```

### Rodar testes

```bash
./mvnw test
```

## Estrutura do projeto

```
insper.edu.aps/
├── model/        → Entidades (Usuario, Artista, Album, Musica, Playlist, HistoricoReproducao)
├── service/      → Regras de negócio e armazenamento em HashMap
├── controller/   → Endpoints REST
├── dto/          → Objetos de transferência (MusicaTopDTO)
└── exception/    → Tratamento global de erros (GlobalExceptionHandler)
```

## Entidades

| Entidade | Campos principais |
|---|---|
| **Usuario** | id, nome, email, tipoPlano (FREE/PREMIUM), ativo, dataCriacao |
| **Artista** | id, nome, generoMusical, paisOrigem, ativo |
| **Album** | id, titulo, dataLancamento, artistaId, ativo |
| **Musica** | id, titulo, duracaoSegundos, numeroFaixa, albumId, artistaId, totalReproducoes, ativo |
| **Playlist** | id, nome, publica, dataCriacao, usuarioId, musicaIds, ativo |
| **HistoricoReproducao** | id, usuarioId, musicaId, dataReproducao |

## Endpoints

### Usuarios — `/usuarios`
| Método | Rota | Descrição |
|---|---|---|
| GET | `/usuarios` | Listar todos os ativos |
| GET | `/usuarios/{id}` | Buscar por ID |
| POST | `/usuarios` | Criar usuario |
| PUT | `/usuarios/{id}` | Atualizar usuario |
| DELETE | `/usuarios/{id}` | Deletar (soft delete) |

### Artistas — `/artistas`
| Método | Rota | Descrição |
|---|---|---|
| GET | `/artistas` | Listar todos os ativos |
| GET | `/artistas/{id}` | Buscar por ID |
| POST | `/artistas` | Criar artista |
| PUT | `/artistas/{id}` | Atualizar artista |
| DELETE | `/artistas/{id}` | Deletar (soft delete) |

### Albuns — `/albuns`
| Método | Rota | Descrição |
|---|---|---|
| GET | `/albuns` | Listar todos os ativos |
| GET | `/albuns/{id}` | Buscar por ID |
| POST | `/albuns` | Criar álbum |
| PUT | `/albuns/{id}` | Atualizar álbum |
| DELETE | `/albuns/{id}` | Deletar (soft delete) |

### Musicas — `/musicas`
| Método | Rota | Descrição |
|---|---|---|
| GET | `/musicas` | Listar todas as ativas |
| GET | `/musicas/{id}` | Buscar por ID |
| POST | `/musicas` | Criar música |
| PUT | `/musicas/{id}` | Atualizar música |
| DELETE | `/musicas/{id}` | Deletar (soft delete) |
| POST | `/musicas/{id}/reproduzir` | Reproduzir música (header `X-USER-ID`) |

### Playlists — `/playlists`
| Método | Rota | Descrição |
|---|---|---|
| GET | `/playlists` | Listar todas as ativas |
| GET | `/playlists/{id}` | Buscar por ID |
| POST | `/playlists` | Criar playlist |
| PUT | `/playlists/{id}` | Atualizar playlist |
| DELETE | `/playlists/{id}` | Deletar (soft delete) |
| POST | `/playlists/{playlistId}/musicas/{musicaId}` | Adicionar música (header `X-USER-ID`) |

### Historicos — `/historicos`
| Método | Rota | Descrição |
|---|---|---|
| GET | `/historicos` | Listar todos |
| GET | `/historicos/{id}` | Buscar por ID |
| GET | `/historicos/usuario/{usuarioId}` | Buscar por usuário |
| GET | `/historicos/musica/{musicaId}` | Buscar por música |
| DELETE | `/historicos/{id}` | Deletar registro |

### Relatorios — `/relatorios`
| Método | Rota | Descrição |
|---|---|---|
| GET | `/relatorios/top-musicas` | Top 10 músicas mais reproduzidas |

## Regras de negócio

1. **Delete lógico** — todas as entidades principais usam `ativo = false` em vez de remoção real.
2. **Entidades inativas são bloqueadas** — não podem ser usadas em operações de negócio.
3. **Reproduzir música** (`POST /musicas/{id}/reproduzir`):
   - Requer header `X-USER-ID` com um usuário ativo.
   - Incrementa `totalReproducoes` da música.
   - Registra a reprodução no `HistoricoReproducao`.
4. **Adicionar música à playlist** (`POST /playlists/{playlistId}/musicas/{musicaId}`):
   - Apenas o dono da playlist (validado via `X-USER-ID`) pode adicionar.
   - Não permite música duplicada na mesma playlist.
5. **Top 10** (`GET /relatorios/top-musicas`):
   - Retorna título da música, nome do artista e total de reproduções.
   - Ordenado do maior para o menor.

## Exemplos de uso (curl)

```bash
# Criar usuario
curl -X POST http://localhost:8080/usuarios \
  -H "Content-Type: application/json" \
  -d '{"nome": "João Silva", "email": "joao@email.com"}'

# Criar artista
curl -X POST http://localhost:8080/artistas \
  -H "Content-Type: application/json" \
  -d '{"nome": "The Weeknd", "generoMusical": "R&B", "paisOrigem": "Canadá"}'

# Criar album
curl -X POST http://localhost:8080/albuns \
  -H "Content-Type: application/json" \
  -d '{"titulo": "After Hours", "dataLancamento": "2020-03-20", "artistaId": 1}'

# Criar musica
curl -X POST http://localhost:8080/musicas \
  -H "Content-Type: application/json" \
  -d '{"titulo": "Blinding Lights", "duracaoSegundos": 200, "numeroFaixa": 1, "albumId": 1, "artistaId": 1}'

# Reproduzir musica
curl -X POST http://localhost:8080/musicas/1/reproduzir \
  -H "X-USER-ID: 1"

# Top 10
curl http://localhost:8080/relatorios/top-musicas
```

## Postman

Importe o arquivo `mini-spotify-postman.json` no Postman para testar todas as rotas.
