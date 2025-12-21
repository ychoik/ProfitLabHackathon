#!/bin/bash

CONTAINER_NAME=backend-baseline

docker stop ${CONTAINER_NAME}
docker rm ${CONTAINER_NAME}

echo "🛑 ${CONTAINER_NAME} stopped"
