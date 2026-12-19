# P4 — Entrega de ATDD, TDD y pruebas orientadas a objetos

## 1. Grupo, repositorio y estado

| Campo | Información |
|---|---|
| Integrantes | Pablo García Pérez ([@pablogp28](https://github.com/pablogp28)) \| Álvaro Lara Lara ([@alvarolara2005-boop](https://github.com/alvarolara2005-boop)) |
| Repositorio | [Repositorio en GitHub](https://github.com/alvarolara2005-boop/PRACTICASCALSO) |
| Rama de integración / commit final | `main` / [`57546f1`](https://github.com/alvarolara2005-boop/PRACTICASCALSO/commit/57546f1) |
| Ruta de proyecto Maven | `P4/P4_ALLPGP/` |
| Fecha y versión de entrega | 14/12/2026, [`57546f1`](https://github.com/alvarolara2005-boop/PRACTICASCALSO/commit/57546f1) |
| Resultados de ejecución final | Tests JUnit: 111; Escenarios Cucumber: 21; Fallos: 0; Omitidos: 0 |
| Workflow GitHub Actions | [Enlace a tu Action final en verde] |
| SonarQube / Quality Gate CalSo | [Proyecto en SonarQube](https://sast.inf.um.es/dashboard?id=PRACTICASCALSO_ALL_PGP) \| Estado: [![Quality Gate Status](https://sast.inf.um.es/api/project_badges/measure?project=PRACTICASCALSO_ALL_PGP&metric=alert_status&token=sqb_4e9e2d0861d8bf51e367061a3b9218edb52c1d35)](https://sast.inf.um.es/dashboard?id=PRACTICASCALSO_ALL_PGP) |

### Resumen de lo entregado

Implementación completa de las HU-01, HU-02 y HU-03. El Alumno 2 desarrolló la integración con el proveedor de IA (parseo JSON, manejo de errores externos) y la validación del nuevo ejercicio COMBINED, extrayendo la regla de equilibrio 40-60% al dominio (`CombinedExercise`). La suite completa cuenta con 111 pruebas JUnit y 21 escenarios Cucumber, superando con éxito la Quality Gate de SonarQube tras refactorizar los *code smells*.

## 2. Plan de trabajo y dependencias

| Incremento / HU / escenario | Responsable | Revisor | Dependencia | Rama / PR | Estado |
|---|---|---|---|---|---|
| **Etapa 1: HU-01 y HU-02 hasta BDD-05d** | Pablo García Pérez | Álvaro Lara Lara | Proyecto base compila | `[PR de relevo]` | GREEN + UML HU-02 |
| **Etapa 2: HU-03 BDD-06–09, 10–12 y 13d** | Álvaro Lara Lara | Pablo García Pérez | Commit GREEN integrado de etapa 1 | `[PR final]` | GREEN + UML HU-03 |
| **HU-03: límites 15/15, 12/18, 18/12, 11/19 y 19/11 en JUnit** | Álvaro Lara Lara | Pablo García Pérez | Dominio combinado | `[tests/commits]` | GREEN (7 tests) |

- **Commit obligatorio de relevo de la etapa 1:** `[HASH_RELEVO]`.
- **Ejecución de regresión en ese commit:** `[URL/reporte]`.
- **UML de HU-02:** [enlace](./docs/uml/hu02.md).
- **Incidencias de coordinación:** Ninguna. La transición entre la etapa 1 y la etapa 2 se realizó sin conflictos gracias a la separación de responsabilidades.

## 3. Política de commits y técnica elegida de auditoría

**Técnica elegida:** Historial de hitos por escenario + tabla de hashes.

| HU / escenario | Fase y resultado observado | Mensaje de commit | Hash | Prueba o ejecución vinculada |
| -- | -- | -- | -- | -- |
| HU-03 / BDD-06 | ATDD: escenario `undefined` | ATDD-TEST HU-03 BDD-06: definir escenario de propuesta IA válida | [`174cb90`](https://github.com/alvarolara2005-boop/PRACTICASCALSO/commit/174cb90) | Cucumber log |
| HU-03 / BDD-06 | TDD: RED por API inexistente | TDD-TEST HU-03 BDD-06: exigir extracción de ejercicios desde JSON válido | [`59994fd`](https://github.com/alvarolara2005-boop/PRACTICASCALSO/commit/59994fd) | JUnit log |
| HU-03 / BDD-06 | TDD: GREEN mínimo | TDD-FEAT HU-03 BDD-06: propuesta de registrador IA válida para la sesión | [`e5ebc01`](https://github.com/alvarolara2005-boop/PRACTICASCALSO/commit/e5ebc01) | JUnit log |
| HU-03 / BDD-13d | TDD: RED de aserción | TDD-TEST HU-03 BDD-13a+BDD-13b+BDD-13c+BDD-13d+BDD-13e: exigen equilibrio 40-60% | [`b8a4a44`](https://github.com/alvarolara2005-boop/PRACTICASCALSO/commit/b8a4a44) | JUnit log |
| HU-03 / BDD-13d | TDD: GREEN mínimo | TDD-FEAT HU-03 BDD-13d: comprobar equilibrio de componentes en dominio | [`dec434b`](https://github.com/alvarolara2005-boop/PRACTICASCALSO/commit/dec434b) | JUnit log |
| HU-03 / BDD-13d | REFACTOR: limpiar Sonar | TDD-REFACTOR HU-03 BDD-13d: renombrar pruebas para cumplir la convención Given-When-Then de Sonar | [`8296e0b`](https://github.com/alvarolara2005-boop/PRACTICASCALSO/commit/8296e0b) | Actions (GREEN) |

**Política adoptada antes del trabajo:**

1. **Granularidad:** Un commit para el test (RED), uno para la implementación (GREEN) y uno para refactorización (REFACTOR).
2. **Mensajes:** TIPO HU-XX BDD-YY: descripción en español.
3. **RED auténtico:** Se comprueba que falla por aserción o API inexistente antes de codificar.
4. **GREEN mínimo:** Se implementa lo justo para pasar el test y se hace regresión.
5. **REFACTOR:** Se aplicó para resolver *code smells* de SonarQube sin alterar comportamiento.
6. **ATDD exterior:** Flujo desde Cucumber `undefined` hasta GREEN real.
7. **Conservación:** Historial intacto en `main`, sin squash.
8. **Excepciones:** Ninguna.

## 4. Reglas de negocio y especificación ATDD

| Regla | HU | Escenario BDD y feature | Datos representativos/límites | Resultado observable acordado | Estado |
|---|---|---|---|---|---|
| RG-IA1 | HU-03 | BDD-08 | JSON malformado | `EXTERNAL_RESPONSE_INVALID` | GREEN |
| RG-IA2 | HU-03 | BDD-09 | Error del proveedor | `AI_SERVICE_UNAVAILABLE` | GREEN |
| RG-COMB1 | HU-03 | BDD-13d | 11 min técnico / 19 min físico | `COMBINED_EXERCISE_UNBALANCED` | GREEN |

**Acuerdos y dudas:** Se respetó la prioridad del contrato (duración global -> estructura -> equilibrio -> intensidad -> armas). Los límites de equilibrio (15/15, 12/18, 18/12, 11/19, 19/11) se protegieron en JUnit.

## 5. Auditoría del escenario intermedio de cada participante

### Participante A — Pablo García Pérez

- **Vídeo individual:** [Enlace YouTube]()

### Participante B — Álvaro Lara Lara

- **HU, escenario y regla:** HU-03, BDD-13d (Combinado desequilibrado 11/19). Regla 40-60%.
- **Por qué es intermedio:** Requiere extraer una regla matemática al dominio (`CombinedExercise`) e integrar lógica polimórfica.
- **Vídeo individual:** [Enlace a YouTube](https://youtu.be/reWTON0QwH8)
- **Rama, PR y revisión:** `main` / `[PR final]`

| Hito | Commit/URL permanente | Test o archivo | Ejecución y resultado observable |
|---|---|---|---|
| ATDD-TEST | `174cb90` | `hu03-ai-proposals.feature` | Undefined (Cucumber) |
| TDD-TEST | `b8a4a44` | `CombinedExerciseTest` | RED (falta regla 40-60) |
| TDD-FEAT | `dec434b` | `CombinedExercise.java` | GREEN (isBalanced) |
| TDD-REFACTOR | `8296e0b` | `CombinedExerciseTest.java` | GREEN (refactor nombres) |
| ATDD-FEAT | `aa157bc` | `AiProposalSteps.java` | 111 tests GREEN |

**Qué hizo emerger el diseño:** El test de límites (11/19) obligó a crear el record `CombinedExercise` con la lógica `isBalanced()` en el dominio. El uso del **Stub** (`FixedResponseAiProposalProvider`) permitió simular la IA sin depender de la red.

## 6. UML: evolución real y decisiones OO

**Fuente de los diagramas:** Archivos Markdown con Mermaid en el directorio [docs/uml/](/PRACTICASCALSO/P4/docs/uml/) del repositorio.

| Corte UML | Ruta del diagrama | Hash real | Nuevas clases y relaciones relevantes | Test(s) motivo de cambio |
|---|---|---|---|---|
| Tras HU-01 | [hu01.md](./docs/uml/hu01.md) | [`de77c7e`](https://github.com/alvarolara2005-boop/PRACTICASCALSO/commit/de77c7e) | `TrainingProposal`, `ProposalRepository` | BDD-01a |
| Tras HU-02 | [hu02.md](./docs/uml/hu02.md) | [`de67ccf`](https://github.com/alvarolara2005-boop/PRACTICASCALSO/commit/de67ccf) | `Exercise`, `TechnicalExercise`, `PhysicalExercise` | BDD-05a |
| Tras HU-03 | [hu03.md](./docs/uml/hu03.md) | [`dec434b`](https://github.com/alvarolara2005-boop/PRACTICASCALSO/commit/dec434b) | `CombinedExercise`, `AiProposalProvider`, `AiProposalJsonParser` | BDD-06 y BDD-13d |

**Decisiones sobre herencia/composición:** `CombinedExercise` usa **composición** (contiene un técnico y un físico) porque no es una especialización de ellos, sino una agregación con reglas de equilibrio propias.

## 7. Dobles de prueba y colaboración

| Dependencia | Puerto | Prueba y objetivo | Doble usado | Qué garantiza / qué NO demuestra |
|---|---|---|---|---|
| Persistencia | `ProposalRepository` | Guardar y recuperar | **Fake** (`InMemoryProposalRepository`) | Garantiza el guardado del objeto en memoria. NO demuestra transacciones reales (para eso se implementa el fake). |
| Proveedor IA | `AiProposalProvider` | Evaluar JSON | **Stub** (`FixedResponseAiProposalProvider`) | Garantiza el parseo. NO demuestra integración real con la IA. |

**Aceptación integrada:** El escenario BDD-13d verifica que una propuesta rechazada NO se guarda. Se comprueba la colaboración real entre el caso de uso y el dominio.

## 8. Ejecución y evaluación de calidad final

**Cómo reproducir los resultados de los tests implementados:** Para esto, usar el siguiente comando por terminal:

```powershell
mvn -f P4/P4_ALLPGP/pom.xml clean verify
```