#!/bin/bash
version=$(grep '<version>' mewvies-backend/pom.xml | head -n 1 | grep -oP '(?<=>)[^RDock<]+')
if 
if [[ $version == *-SNAPSHOT  ]]; then
	docker build --secret id=GITHUB_PKG_TOKEN,env=GITHUB_PKG_TOKEN -t the4thlaw/mewvies:alpha -f docker/Dockerfile .
	docker trust sign the4thlaw/mewvies:alpha
else
	docker trust sign the4thlaw/mewvies:latest
	docker trust sign the4thlaw/mewvies:$version
fi
