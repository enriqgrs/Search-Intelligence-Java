# Informed-Search-EightPuzzle

Optimización de la búsqueda en el espacio de estados del 8-Puzzle mediante algoritmos informados. El proyecto evalúa el impacto de distintas funciones heurísticas en la eficiencia del algoritmo A* y calcula el factor de ramificación efectivo (b*).

Este proyecto implementa soluciones a problemas de búsqueda clásica mediante la extensión de la librería **[AIMA-Java (v1.8.1 - Release aima3e)](https://github.com/aimacode/aima-java/releases/tag/aima3e-v1.8.1)**. 
[![AIMA Version](https://img.shields.io/badge/AIMA--Java-v1.8.1--3e-blue?style=flat-square&logo=github)](https://github.com/aimacode/aima-java/releases/tag/aima3e-v1.8.1)

### Contribuciones y Evolución:

En esta fase del proyecto implementé soluciones de búsqueda heurística para mitigar la explosión combinatoria de los métodos ciegos:

- **Desarrollo de Heurísticas Admisibles**: Programación de `ManhattanHeuristicFunction` (distancia de Manhattan) y `MisplacedTilleHeuristicFunction` (fichas descolocadas) para guiar la exploración hacia el estado meta.
- **Entornos de Prueba Dinámicos**: Adaptación del test de objetivo (`EightPuzzleGoalTest`) para soportar estados meta aleatorios, permitiendo validar la robustez de los algoritmos en 100 experimentos por nivel de profundidad.
- **Cálculo de b***: Integración de un algoritmo de bisección para determinar el factor de ramificación efectivo basado en los nodos generados, proporcionando una medida cuantitativa de la calidad de cada heurística.

El proyecto incluye un análisis comparativo detallado entre BFS, IDS y A* (h1 y h2) en profundidades de hasta d=24.

### Donde se analiza:

- **Búsqueda Ciega vs. Informada**: Se constata que mientras IDS y BFS se vuelven computacionalmente inviables para d > 10, A* mantiene la eficiencia en profundidades mucho mayores.
- **Penetrancia de Heurísticas**: El análisis demuestra la superioridad de la distancia de Manhattan (h2) sobre las fichas descolocadas (h1), logrando un factor b* significativamente menor al proporcionar una información más precisa sobre el entorno.

**Uso de tecnologías**: Java (JDK 8+), AIMA-Java Framework, Búsqueda A*, Análisis Numérico (Bisección) y Heurísticas Admisibles.
