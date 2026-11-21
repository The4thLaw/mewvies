#!/bin/bash
cd $(dirname $0)/..

docker pull maven:3.9-eclipse-temurin-17
docker pull eclipse-temurin:17-jre-alpine

source docker/.secrets
export GITHUB_PKG_TOKEN
version=$(grep '<version>' mewvies-backend/pom.xml | head -n 1 | grep -oP '(?<=>)[^RDock<]+')

if [[ $version == *-SNAPSHOT  ]]; then
	docker build --secret id=GITHUB_PKG_TOKEN,env=GITHUB_PKG_TOKEN -t the4thlaw/mewvies:alpha -f docker/Dockerfile .
else
	docker build --secret id=GITHUB_PKG_TOKEN,env=GITHUB_PKG_TOKEN -t the4thlaw/mewvies:latest -t the4thlaw/mewvies:$version -f docker/Dockerfile .
fi
