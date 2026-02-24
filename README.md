# Search-Intelligence-Java

Implementación de sistemas de búsqueda y agentes inteligentes orientados a la resolución eficiente de espacios de estados complejos. Este repositorio consolida el desarrollo de motores de búsqueda algorítmica, desde estrategias ciegas hasta técnicas avanzadas de búsqueda heurística y competitiva en entorno Java.

### Contribuciones y Evolución:

En este repositorio se detallan los desarrollos técnicos y el análisis experimental en las siguientes áreas de la IA clásica:

- **Búsqueda Informada (Heurística)**: Diseño y evaluación de agentes basados en el algoritmo **A***. Implementación de funciones heurísticas avanzadas, como la **Distancia de Manhattan**, para optimizar la resolución del juego del **8-Puzzle**.
- **Búsqueda No Informada (Ciega)**: Implementación de estrategias de exploración sistemática incluyendo **Breadth-First Search (BFS)**, **Depth-First Search (DFS)** y **Iterative Deepening Search (IDS)**, aplicadas a problemas clásicos de cruce de ríos (Misioneros y Caníbales).
- **Búsqueda Local y Optimización**: Aplicación de algoritmos de mejora iterativa como **Hill Climbing** y **Simulated Annealing** para la resolución de problemas de satisfacción de restricciones, específicamente el problema de las **N-Reinas**.
- **Búsqueda Adversaria (Teoría de Juegos)**: Desarrollo de agentes para entornos competitivos mediante el uso de **Minimax** y la optimización de **Poda Alfa-Beta**, maximizando la eficiencia en la exploración de árboles de decisión.

### Donde se analiza:

- **Algoritmia y Eficiencia**: Evaluación crítica de la complejidad temporal y espacial ($O(b^d)$, factor de ramificación efectiva) para garantizar la escalabilidad de los agentes en entornos con estados masivos.
- **Análisis de Heurísticas**: Estudio comparativo sobre la **admisibilidad y consistencia** de diferentes funciones heurísticas, determinando su impacto en la reducción de nodos expandidos y el tiempo de cómputo.
- **Optimización de Búsqueda**: Análisis del rendimiento de la Poda Alfa-Beta frente a Minimax estándar, cuantificando la mejora en la profundidad de búsqueda alcanzada bajo las mismas restricciones de tiempo.

**Uso de tecnologías**: Java, AIMA-Java Framework, Algoritmos de Búsqueda (A*, IDS, Minimax), Teoría de Grafos, Heurísticas de Optimización y Análisis de Complejidad.

---

## 📁 Estructura de la Suite

* **`/informed-search`**: Implementación de A* y comparativa de heurísticas (Manhattan vs Misplaced Tiles).
* **`/uninformed-search`**: Motores BFS/DFS e Iterative Deepening para resolución de puzzles lógicos.
* **`/local-search`**: Algoritmos de búsqueda local (N-Reinas) y árboles de juego (Poda Alfa-Beta).

---
Enrique - Ingeniero de IA & ML  
[GitHub](https://github.com/enriqgrs)
