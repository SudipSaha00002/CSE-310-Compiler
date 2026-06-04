#!/usr/bin/env bash
set -e

mkdir -p output
./mvnw clean compile
./mvnw exec:java -Dexec.mainClass="Main"
echo "Files written to ./output/"