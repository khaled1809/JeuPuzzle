#!/bin/bash


SRC_DIR="src/packProjet"
BUILD_DIR="build"
PACKAGE_DIR="$BUILD_DIR/packProjet"

# Compiler les fichiers Java
echo "Compilation des fichiers Java..."
javac -d $BUILD_DIR $SRC_DIR/*.java $SRC_DIR/Controlleur/*.java $SRC_DIR/Modele/*.java $SRC_DIR/Vue/*.java


if [ $? -ne 0 ]; then
  echo "Erreur de compilation."
  exit 1
fi


if [ ! -f "$PACKAGE_DIR/DemoInterface.class" ]; then
  echo "La classe DemoInterface.class n'a pas été trouvée dans $PACKAGE_DIR."
  exit 1
fi


echo "Exécution de DemoInterface..."
java -cp $BUILD_DIR packProjet.DemoInterface


if [ $? -eq 0 ]; then
  echo "Le programme s'est exécuté avec succès."
else
  echo "Erreur lors de l'exécution."
fi

