#!/bin/sh
# ./run.sh        abre o DLA
# ./run.sh gol    abre o Game of Life
# ./run.sh test   corre os testes
cd "$(dirname "$0")" || exit 1
mkdir -p out
javac -encoding UTF-8 -cp src/Pro/core.jar -d out $(find src test -name '*.java') || exit 1
mkdir -p out/GameOfLife && cp src/GameOfLife/teste.txt out/GameOfLife/

if [ "$1" = "test" ]; then
    java -Djava.awt.headless=true -cp out:src/Pro/core.jar SimulacoesTest
else
    java -cp out:src/Pro/core.jar Pro.ProcessingSetup "$1"
fi
