#!/bin/bash
cd $(dirname $0)/..

podman pull docker.io/maven:3.10-eclipse-temurin-25
podman pull docker.io/eclipse-temurin:25-jre-alpine

source docker/.secrets
export GITHUB_PKG_TOKEN
version=$(grep '<version>' mewvies-backend/pom.xml | head -n 1 | grep -oP '(?<=>)[^RDock<]+')

if [[ $version == *-SNAPSHOT  ]]; then
	podman build --secret id=GITHUB_PKG_TOKEN,env=GITHUB_PKG_TOKEN -t docker.io/the4thlaw/mewvies:nightly -f docker/Dockerfile .
else
	podman build --secret id=GITHUB_PKG_TOKEN,env=GITHUB_PKG_TOKEN -t docker.io/the4thlaw/mewvies:latest -t docker.io/the4thlaw/mewvies:$version -f docker/Dockerfile .
fi
