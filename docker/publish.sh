#!/bin/bash
cd $(dirname $0)/..

version=$(grep '<version>' mewvies-backend/pom.xml | head -n 1 | grep -oP '(?<=>)[^RDock<]+')

if [[ $version == *-SNAPSHOT  ]]; then
	docker push the4thlaw/mewvies:alpha
	docker push the4thlaw/mewvies:$version
else
	docker push the4thlaw/mewvies:latest
	docker push the4thlaw/mewvies:$version
fi
