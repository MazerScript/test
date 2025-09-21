#!/bin/bash

# Vérifie si un argument est fourni
if [ -z "$1" ]; then
  echo "Usage: ./create_java.sh NomClasse"
  exit 1
fi

CLASS_NAME=$1
FILE_NAME="${CLASS_NAME}.java"

# Génération du fichier
cat <<EOF > $FILE_NAME
public class Main {
    public static void main(String[] args) {
        System.out.println("Hello from ${CLASS_NAME}!");
    }
}
EOF

echo "Fichier ${FILE_NAME} créé ✅"
