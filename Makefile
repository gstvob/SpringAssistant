#!make
include .env

_DOCKER_COMPOSE_FILE=docker-compose.yml
DOCKER_COMPOSE=docker compose -f $(_DOCKER_COMPOSE_FILE)

help:
	grep '^[^#[:space:]].*:' Makefile | awk -F ":" '{print $$1}'

clean:
	@${DOCKER_COMPOSE} down --remove-orphans
	@$( $(shell docker ps -q --filter="name=$(PROJECT_NAME)") | docker stop )
	@$( $(shell docker ps -a -q --filter="name=$(PROJECT_NAME)") | docker rm )
	@$( $(shell docker images -q --filter="reference=*$(PROJECT_NAME)*") | docker rmi )

run-db:
	@${DOCKER_COMPOSE} build
	@${DOCKER_COMPOSE} up -d

logs:
	@${DOCKER_COMPOSE} logs -f -t

rl:
	$(MAKE) run-db
	$(MAKE) logs