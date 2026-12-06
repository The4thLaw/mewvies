# Mewvies

[![Build Status](https://github.com/The4thLaw/mewvies/workflows/Java%20and%20node%20build/badge.svg)](https://github.com/The4thLaw/mewvies/actions)
[![Quality Gate Status](https://sonarcloud.io/api/project_badges/measure?project=The4thLaw_mewvies&metric=alert_status)](https://sonarcloud.io/dashboard?id=The4thLaw_mewvies) [![Maintainability Rating](https://sonarcloud.io/api/project_badges/measure?project=The4thLaw_mewvies&metric=sqale_rating)](https://sonarcloud.io/dashboard?id=The4thLaw_mewvies) [![Reliability Rating](https://sonarcloud.io/api/project_badges/measure?project=The4thLaw_mewvies&metric=reliability_rating)](https://sonarcloud.io/dashboard?id=The4thLaw_mewvies) [![Security Rating](https://sonarcloud.io/api/project_badges/measure?project=The4thLaw_mewvies&metric=security_rating)](https://sonarcloud.io/dashboard?id=The4thLaw_mewvies)
[![No AI](https://www.aihonestybadge.com/badges/no-ai-small.svg)](https://www.aihonestybadge.com)
[![Docker / OCI image](https://img.shields.io/docker/pulls/the4thlaw/mewvies.svg)](https://hub.docker.com/r/the4thlaw/mewvies)

Mewvies is a collection manager for movies primarily stored on physical media. Think of it as an inventory system. If you only have digital media, there are better alternatives, such as [Jellyfin](https://github.com/jellyfin/jellyfin).

## Installing

The only supported way of installing Mewvies at the moment is through its OCI image, either with Docker or Podman. A sample [docker-compose](./container/docker-compose.yml) file is provided.

You can also build the application from source (Maven 3.10 and Java 25 are recommended, a dev container is provided) and run the generated fat JAR.

The nicest features require registering for a free API key on TMDB.

## License

See [LICENSE](LICENSE).

## No AI

This software was made entirely without AI. All code and assets owned by the project members are authored by humans without AI assistance. No AI-based code completion was used either.
