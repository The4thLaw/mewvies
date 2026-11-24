#!/bin/bash
cd $(dirname $0)/..

version=$(grep '<version>' mewvies-backend/pom.xml | head -n 1 | grep -oP '(?<=>)[^RDock<]+')

podman login docker.io

if [[ $version == *-SNAPSHOT  ]]; then
	podman push docker.io/the4thlaw/mewvies:nightly
else
	podman push the4thlaw/mewvies:latest
	podman push the4thlaw/mewvies:nightly
	podman push the4thlaw/mewvies:$version
fi
