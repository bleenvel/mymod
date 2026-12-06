#!/usr/bin/env bash
set -e
if [ ! -f ./gradlew ]; then
  echo "[ERROR] Нет gradlew. Скачай Forge MDK 1.21.1 и скопируй сюда"
  echo "        gradlew, gradlew.bat и папку gradle/wrapper/, либо выполни:"
  echo "        gradle wrapper --gradle-version 8.8"
  exit 1
fi
./gradlew build
