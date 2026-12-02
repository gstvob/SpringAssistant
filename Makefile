#!make
include .env
.EXPORT_ALL_VARIABLES:
RED=\033[0;31m
YELLOW=\033[1;33m
GREEN=\033[0;32m
NC=\033[0m # No Color

# Declare all non-file targets as phony (commands that are not files)
.PHONY: help clean run rl logs

_DOCKER_COMPOSE_FILE=docker-compose.yml
DOCKER_COMPOSE=docker compose -f $(_DOCKER_COMPOSE_FILE)

help:
	grep '^[^#[:space:]].*:' Makefile | awk -F ":" '{print $$1}'

clean:
	@${DOCKER_COMPOSE} down --remove-orphans
	@$( $(shell docker ps -q --filter="name=$(PROJECT_NAME)") | docker stop )
	@$( $(shell docker ps -a -q --filter="name=$(PROJECT_NAME)") | docker rm )
	@$( $(shell docker images -q --filter="reference=*$(PROJECT_NAME)*") | docker rmi )

run:
	@${DOCKER_COMPOSE} build
	@${DOCKER_COMPOSE} up -d

logs:
	@${DOCKER_COMPOSE} logs -f -t

rl:
	$(MAKE) run
	$(MAKE) logs