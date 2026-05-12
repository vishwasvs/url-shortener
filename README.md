# URL Shortener

A scalable URL shortener built using:
- Spring Boot
- PostgreSQL
- Redis
- Nginx
- Docker

## Features

- URL shortening
- Redirect handling
- Redis caching
- Load balancing
- Multiple app instances

## Architecture

Client
→ Nginx
→ Spring Boot Instances
→ Redis
→ PostgreSQL