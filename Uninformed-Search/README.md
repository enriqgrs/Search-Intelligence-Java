# Uninformed-Search-EightPuzzle

Extensión de la librería AIMA-Java (v1.8.1) para el estudio de algoritmos de búsqueda. Implementación del problema de misioneros y caníbales, con nuevas métricas de rendimiento.

Este proyecto implementa soluciones a problemas de búsqueda clásica mediante la extensión de la librería **[AIMA-Java (v1.8.1 - Release aima3e)](https://github.com/aimacode/aima-java/releases/tag/aima3e-v1.8.1)**. 

[![AIMA Version](https://img.shields.io/badge/AIMA--Java-v1.8.1--3e-blue?style=flat-square&logo=github)](https://github.com/aimacode/aima-java/releases/tag/aima3e-v1.8.1)

### Contribuciones y Evolución:

En este proyecto realicé las siguientes mejoras técnicas sobre la librería base:

- **Implementación desde cero**: Proframando íntegramente el problema de "Misioneros y Caníbales" siguiendo el framework de AIMA. Esto incluyó la definición de estados (clase `canibalesBoard`), con la implementación de funciones de transición y el test de objetivo.
- **Extensión de la Librería Core**: Modifiqué la clase `NodeExpander` para añadir una métrica personalizada: Nodos Generados (`nodesGenerated`), para poder medir la eficiencia real de los algoritmos más allá de los nodos expandidos.
- **Optimización de Métricas**: Ajustando el algoritmo de Búsqueda en Profundidad Iterativa (IDS) para que acumule correctamente el total de nodos generados en cada iteración de profundidad.

El proyecto incluye un estudio comparativo (recogido en la memoria técnica) sobre el comportamiento de BFS, DFS, DLS, IDS y UCS en los problemas 8-Puzzle y misioneros y caníbales.

### Donde se analiza:

- **BFS/UCS**: Hallan la solución óptima pero con un alto coste de memoria al crecer la profundidad.
- **DFS**: Muy eficiente en memoria pero propenso a explorar profundidades absurdas o entrar en ciclos si no se gestionan repetidos (búsqueda en árbol o en grafo).
- **DLS/IDS**: Soluciones de compromiso que demuestran ser óptimas en memoria con un coste adicional en tiempo por re-exploración.

**Uso de tecnologías**: Java (JDK 8+), AIMA-Java Framework y algoritmos de búsqueda (Breadth-First, Depth-First, Depth-Limited, Iterative Deepening, Uniform Cost Search).
