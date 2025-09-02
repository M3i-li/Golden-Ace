#!/bin/bash

# Compile et joue au jeu

javac -d bin src/main/Roulette.java
java -cp bin:src/* main.Roulette 