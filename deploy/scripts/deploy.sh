#!/usr/bin/env bash
set -e

sudo ./deploy/scripts/stop.sh
sudo ./deploy/scripts/build.sh
sudo ./deploy/scripts/run.sh

echo "Deployment completed successfully."
