#!/usr/bin/env bash
set -eu
cd "$(dirname "$0")/.."
out=$(mktemp -d)
trap 'rm -rf "$out"' EXIT
javac -encoding UTF-8 -d "$out" app/src/main/java/app/buddy/assistant/ComputerApproval.java tools/ComputerApprovalTest.java
java -cp "$out" app.buddy.assistant.ComputerApprovalTest
