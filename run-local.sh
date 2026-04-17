#!/bin/bash
set -e

cd frontend && npm install && npm run build
cd ..
./mvnw package -DskipTests
docker build -t task-management:latest .
docker compose up