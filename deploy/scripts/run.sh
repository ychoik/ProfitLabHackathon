#!/bin/bash
set -e

IMAGE_NAME=backend-baseline
CONTAINER_NAME=backend-baseline
ENV_FILE=./deploy/env/env.deploy

echo "▶ Stopping existing container (if any)..."
sudo docker stop ${CONTAINER_NAME} 2>/dev/null || true
sudo docker rm ${CONTAINER_NAME} 2>/dev/null || true

echo "▶ Running container..."
sudo docker run -d \
  --name ${CONTAINER_NAME} \
  --env-file ${ENV_FILE} \
  -v /home/ubuntu/logs/app:/var/log/backend-baseline \
  --add-host host.docker.internal:host-gateway \
  -p 8080:8080 \
  --restart unless-stopped \
  ${IMAGE_NAME}:latest

echo "✅ Server is running on port 8080"
