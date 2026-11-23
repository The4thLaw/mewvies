#!/bin/bash

mkdir -p /home/ubuntu/.m2
cp /opt/m2/settings.xml /home/ubuntu/.m2/
chown -R ubuntu:ubuntu /home/ubuntu/.m2/
