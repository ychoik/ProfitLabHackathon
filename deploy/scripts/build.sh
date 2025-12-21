#!/bin/bash
set -e

IMAGE_NAME=backend-baseline
TAG=latest

echo "▶ Building jar..."
#./gradlew clean bootJar

echo "▶ Building docker image..."
sudo docker build -t ${IMAGE_NAME}:${TAG} .

echo "✅ Build completed: ${IMAGE_NAME}:${TAG}"
