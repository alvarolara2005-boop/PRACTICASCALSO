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
| Workflow GitHub Actions | [Enlace a GitHub Actions](https://github.com/alvarolara2005-boop/PRACTICASCALSO/actions/runs/50375071354) |
| SonarQube / Quality Gate CalSo | [Proyecto en SonarQube](https://sast.inf.um.es/dashboard?id=PRACTICASCALSO_ALL_PGP) \| Estado: [![Quality Gate Status](https://sast.inf.um.es/api/project_badges/measure?project=PRACTICASCALSO_ALL_PGP&metric=alert_status&token=sqb_4e9e2d0861d8bf51e367061a3b9218edb52c1d35)](https://sast.inf.um.es/dashboard?id=PRACTICASCALSO_ALL_PGP) |

### Resumen de lo entregado

Implementación completa de las HU-01, HU-02 y HU-03. El Alumno 2 desarrolló la integración con el proveedor de IA (parseo JSON, manejo de errores externos) y la validación del nuevo ejercicio COMBINED, extrayendo la regla de equilibrio 40-60% al dominio (`CombinedExercise`). La suite completa cuenta con 111 pruebas JUnit y 21 escenarios Cucumber, superando con éxito la Quality Gate de SonarQube tras refactorizar los *code smells*.

## 2. Plan de trabajo y dependencias

| Incremento / HU / escenario | Responsable | Revisor | Dependencia | Rama / PR | Estado |
|---|---|---|---|---|---|
| **Etapa 1: HU-01 y HU-02 hasta BDD-05d** | Pablo García Pérez | Álvaro Lara Lara | Proyecto base compila | main | GREEN + UML HU-02 |
| **Etapa 2: HU-03 BDD-06–09, 10–12 y 13d** | Álvaro Lara Lara | Pablo García Pérez | Commit GREEN integrado de etapa 1 | main | GREEN + UML HU-03 |
| **HU-03: límites 15/15, 12/18, 18/12, 11/19 y 19/11 en JUnit** | Álvaro Lara Lara | Pablo García Pérez | Dominio combinado | main | GREEN (7 tests) |

- **Commit obligatorio de relevo de la etapa 1:** [`0793f12`](https://github.com/alvarolara2005-boop/PRACTICASCALSO/commit/0793f12).
- **Ejecución de regresión en ese commit:** [Reporte del commit en GitHub Actions](https://github.com/alvarolara2005-boop/PRACTICASCALSO/actions/runs/45428266018).
- **UML de HU-02:** [enlace](./docs/uml/hu02.md).
- **Incidencias de coordinación:** Ninguna. La transición entre la etapa 1 y la etapa 2 se realizó sin conflictos gracias a la separación de responsabilidades.

## 3. Política de commits y técnica elegida de auditoría

**Técnica elegida:** Historial de hitos por escenario + tabla de hashes.

| HU / escenario | Fase y resultado observado | Mensaje de commit | Hash | Prueba o ejecución vinculada |
| -- | -- | -- | -- | -- |
| HU-02 / BDD-05a | ATDD: escenario `undefined` | ATDD-TEST HU-02 BDD-04+BDD-05+BDD-05a+BDD-05b+BDD-05c+BDD-05d: especificar ejercicios y rechazos | [`6ebe795`](https://github.com/alvarolara2005-boop/PRACTICASCALSO/commit/6ebe795) | Cucumber log |
| HU-02 / BDD-05a | TDD: RED por ausencia de contrato | TDD-TEST HU-02 BDD-05a: exigir aceptación de una propuesta con una lista de ejercicios | [`bd6b1df`](https://github.com/alvarolara2005-boop/PRACTICASCALSO/commit/bd6b1df) | JUnit log |
| HU-02 / BDD-05a | TDD: GREEN mínimo | TDD-FEAT HU-02 BDD-05a: aceptar una propuesta con una lista de ejercicios | [`a1e8901`](https://github.com/alvarolara2005-boop/PRACTICASCALSO/commit/a1e8901) | JUnit log |
| HU-02 / BDD-05b | TDD: RED (aserción, contrato y verificación) | TDD-TEST HU-02 BDD-05b: exigir rechazo de propuesta con duración no coincidente con la suma de sus ejercicios | [`d318fc7`](https://github.com/alvarolara2005-boop/PRACTICASCALSO/commit/d318fc7) | JUnit log |
| HU-02 / BDD-05b | TDD: GREEN mínimo | TDD-FEAT HU-02 BDD-05b: rechazar propuesta con duración no coincidente con la suma de sus ejercicios | [`6d38141`](https://github.com/alvarolara2005-boop/PRACTICASCALSO/commit/6d38141) | JUnit log |
| HU-02 / BDD-04+…+BDD-05d | REFACTOR: reducir complejidad (`java:S3776`) | TDD-REFACTOR HU-02 BDD-04+BDD-05+BDD-05a+BDD-05b+BDD-05c+BDD-05d: reducir complejidad del método register() | [`baab586`](https://github.com/alvarolara2005-boop/PRACTICASCALSO/commit/baab586) | Actions (GREEN) |
| HU-02 / BDD-05a | ATDD: escenario GREEN | ATDD-FEAT HU-02 BDD-05a: automatizar registro de propuesta con ejercicios | [`b867672`](https://github.com/alvarolara2005-boop/PRACTICASCALSO/commit/b867672) | Maven / Actions |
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
| RG-01 Duración admisible | HU-01 | BDD-01a, 01b, 01c, 01d | SES-001 (máx. 60): 45, 59, 60 y 1 | Aceptada; recuperable con `dojoId = DOJO-01` y `sessionId = SES-001` | GREEN |
| RG-02 Exceso de duración | HU-01 | BDD-02, 02b | 75 y 61 (con máx. 60) | `PROPOSAL_EXCEEDS_AVAILABLE_DURATION`; no registrada | GREEN |
| RG-03 Duración nula | HU-01 | BDD-03 | 0 | `INVALID_PROPOSAL_DURATION`; no registrada | GREEN |
| RG-04 Armas disponibles | HU-02 | BDD-04 | TECHNICAL 45 con NUNCHAKU; el dojo tiene BO y KATANA | `REQUIRED_WEAPON_UNAVAILABLE`; no registrada | GREEN |
| RG-05 Intensidad por nivel | HU-02 | BDD-05 | PHYSICAL 45 HIGH en sesión BEGINNER | `INTENSITY_NOT_ALLOWED`; no registrada | GREEN |
| RG-06 Propuesta mixta válida | HU-02 | BDD-05a | TECHNICAL 25 BO + PHYSICAL 20 LOW = 45 | Aceptada; recuperable con ambos ejercicios y sus IDs de destino | GREEN |
| RG-07 Suma de duraciones | HU-02 | BDD-05b | Declara 50; ejercicios suman 45 | `EXERCISE_DURATION_MISMATCH`; no registrada | GREEN |
| RG-08 Lista no vacía | HU-02 | BDD-05c | Declara 45; lista vacía | `EXERCISES_REQUIRED`; no registrada | GREEN |
| RG-09 Duración individual positiva | HU-02 | BDD-05d | TECHNICAL 0 + PHYSICAL 45 (suma 45) | `INVALID_EXERCISE_DURATION`; no registrada | GREEN |
| RG-IA1 | HU-03 | BDD-08 | JSON malformado | `EXTERNAL_RESPONSE_INVALID` | GREEN |
| RG-IA2 | HU-03 | BDD-09 | Error del proveedor | `AI_SERVICE_UNAVAILABLE` | GREEN |
| RG-COMB1 | HU-03 | BDD-13d | 11 min técnico / 19 min físico | `COMBINED_EXERCISE_UNBALANCED` | GREEN |

**Acuerdos y dudas:** Se respetó la prioridad del contrato (duración global -> estructura -> equilibrio -> intensidad -> armas). Los límites de equilibrio (15/15, 12/18, 18/12, 11/19, 19/11) se protegieron en JUnit.

## 5. Auditoría del escenario intermedio de cada participante

### Participante A — Pablo García Pérez

- **HU, escenario y regla:** HU-02, BDD-05b (suma incorrecta de ejercicios), junto con los microciclos vecinos BDD-05c (lista vacía) y BDD-05d (ejercicio de duración cero). Regla: la duración declarada de la propuesta debe coincidir con la suma de las duraciones de sus ejercicios.
- **Por qué es intermedio y significativo:** No es una variante de valores límite que pase sin desarrollo. Obligó a introducir una abstracción nueva (la interfaz `Exercise` con `TechnicalExercise` y `PhysicalExercise`), una segunda forma de registro con lista de ejercicios que convive con la de HU-01 (método `register()`), y una cadena de validaciones cuyo orden es parte del contrato.
- **Vídeo individual:** [Enlace YouTube](https://youtu.be/jWyUUe5Nhpw)
- **Rama, PR y revisión:** `main` / [`a1c83ca`](https://github.com/alvarolara2005-boop/PRACTICASCALSO/commit/a1c83ca), revisado por Álvaro Lara Lara.

| Hito | Commit/URL permanente | Test o archivo | Ejecución y resultado observable |
|---|---|---|---|
| ATDD-TEST HU-02 BDD-04+BDD-05+BDD-05a+BDD-05b+BDD-05c+BDD-05d: especificar ejercicios y rechazos | [`6ebe795`](https://github.com/alvarolara2005-boop/PRACTICASCALSO/commit/6ebe795) | `hu02-exercises.feature` | undefined (cucumber) |
| ATDD-TEST HU-02 BDD-04+BDD-05+BDD-05a+BDD-05b+BDD-05c+BDD-05d: preparar glue pendiente de implementación | [`7483038`](https://github.com/alvarolara2005-boop/PRACTICASCALSO/commit/7483038) | `Hu02ExerciseSteps.java` | pending |
| TDD-TEST HU-02 BDD-05a: exigir aceptación de una propuesta con una lista de ejercicios | [`bd6b1df`](https://github.com/alvarolara2005-boop/PRACTICASCALSO/commit/bd6b1df) | `RegisterProposalExercisesUseCaseTest.java` | 4 REDs por ausencia de contrato |
| TDD-FEAT HU-02 BDD-05a: aceptar una propuesta con una lista de ejercicios | [`a1e8901`](https://github.com/alvarolara2005-boop/PRACTICASCALSO/commit/a1e8901) | `RegisterProposalUseCase.java`, `Exercise.java`, `Intensity.java`, `PhysicalExercise.java`, `TechnicalExercise.java`, `RegisterProposalExercisesUseCaseTest.java` | GREEN |
| TDD-TEST HU-02 BDD-05a: exigir recuperación de ejercicios de una propuesta | [`9111dd5`](https://github.com/alvarolara2005-boop/PRACTICASCALSO/commit/9111dd5) | `RegisterProposalExercisesUseCaseTest.java` | 1 RED por ausencia de contrato |
| TDD-FEAT HU-02 BDD-05a: retornar lista de ejercicios de una propuesta | [`6812e0d`](https://github.com/alvarolara2005-boop/PRACTICASCALSO/commit/6812e0d) | `RegisterProposalUseCase.java`, `TrainingProposal.java` | GREEN |
| TDD-REFACTOR HU-02 BDD-05a: convertir ejercicios en records inmutables | [`4d3efc5`](https://github.com/alvarolara2005-boop/PRACTICASCALSO/commit/4d3efc5) | `PhysicalExercise.java`, `TechnicalExercise.java` | GREEN |
| ATDD-FEAT HU-02 BDD-05a: automatizar registro de propuesta con ejercicios | [`b867672`](https://github.com/alvarolara2005-boop/PRACTICASCALSO/commit/b867672) | `AcceptanceSuiteTest.java`, `Hu01Steps.java`, `Hu02ExerciseSteps.java`, `ProposalSteps.java` | GREEN |
| TDD-TEST HU-02 BDD-04: exigir rechazo de propuesta con ejercicios con armas no disponibles en un dojo | [`9f5a809`](https://github.com/alvarolara2005-boop/PRACTICASCALSO/commit/9f5a809) | `RegisterProposalExercisesUseCaseTest.java` | 2 REDs por aserción fallida, 1 RED por ausencia de contrato, 1 RED por verificacion fallida |
| TDD-FEAT HU-02 BDD-04: rechazar propuestas con ejercicios con armas no disponibles en un dojo | [`8ecab58`](https://github.com/alvarolara2005-boop/PRACTICASCALSO/commit/8ecab58) | `RegisterProposalUseCase.java`, `RejectionReason.java` | GREEN |
| TDD-TEST HU-02 BDD-05: exigir rechazo de propuesta con ejercicios físicos de mayor nivel que el permitido en el dojo | [`a78faaa`](https://github.com/alvarolara2005-boop/PRACTICASCALSO/commit/a78faaa) | `RegisterProposalUseCaseTest.java` | 2 REDs por aserción fallida, 1 RED por ausencia de contrato |
| TDD-FEAT HU-02 BDD-05: rechazar propuestas con ejercicios físicos de mayor nivel que el permitido en el dojo | [`5e98801`](https://github.com/alvarolara2005-boop/PRACTICASCALSO/commit/5e98801) | `RegisterProposalUseCase.java`, `Intensity.java`, `RejectionReason.java`, `TrainingLevel.java` | GREEN |
| TDD-REFACTOR HU-02 BDD-04+BDD-05+BDD-05a: separar pruebas unitarias aisladas y de integración | [`bd83249`](https://github.com/alvarolara2005-boop/PRACTICASCALSO/commit/bd83249) | `RegisterProposalExercisesIntegrationTest.java`, `RegisterProposalExercisesUseCaseTest.java` | GREEN |
| TDD-TEST HU-02 BDD-05b: exigir rechazo de propuesta con duración no coincidente con la suma de sus ejercicios | [`d318fc7`](https://github.com/alvarolara2005-boop/PRACTICASCALSO/commit/d318fc7) | `RegisterProposalExercisesUseCaseTest.java` | 1 RED por aserción fallida, 1 RED por ausencia de contrato, 1 RED por verificación fallida |
| TDD-FEAT HU-02 BDD-05b: rechazar propuesta con duración que no coincidente con la suma de la duración de sus ejercicios | [`6d38141`](https://github.com/alvarolara2005-boop/PRACTICASCALSO/commit/6d38141) | `RegisterProposalUseCase.java`, `RejectionReason.java` | GREEN |
| TDD-TEST HU-02 BDD-05c: exigir rechazo de propuesta con lista vacía de ejercicios | [`74e0abd`](https://github.com/alvarolara2005-boop/PRACTICASCALSO/commit/74e0abd) | `RegisterProposalExercisesUseCaseTest.java` | 1 RED por ausencia de contrato |
| TDD-FEAT HU-02 BDD-05c: rechazar propuesta con lista vacía de ejercicios | [`64d1317`](https://github.com/alvarolara2005-boop/PRACTICASCALSO/commit/64d1317) | `RegisterProposalUseCase.java`, `RejectionReason.java` | GREEN |
| TDD-TEST HU-02 BDD-05d: exigir rechazo de una propuesta con un ejercicio con duración no válida | [`a7f63e0`](https://github.com/alvarolara2005-boop/PRACTICASCALSO/commit/a7f63e0) | `RegisterProposalExercisesUseCaseTest.java` | 1 RED por aserción fallida, 1 RED por ausencia de contrato, 1 RED por verificación fallida |
| TDD-FEAT HU-02 BDD-05d: rechazar una propuesta con un ejercicio con duración no válida | [`8d97e94 `](https://github.com/alvarolara2005-boop/PRACTICASCALSO/commit/8d97e94 ) | `RegisterProposalUseCase.java`, `RejectionReason.java` | GREEN |
| TDD-REFACTOR HU-02 BDD-04+BDD-05+BDD-05a+BDD-05b+BDD-05c+BDD-05d: reducir complejidad del métido register() por regla java:S3776 | [`baab586`](https://github.com/alvarolara2005-boop/PRACTICASCALSO/commit/baab586) | `RegisterProposalUseCase.java` | GREEN |
| TDD-REFACTOR HU-02 BDD-04+BDD-05+BDD-05a+BDD-05b+BDD-05c+BDD-05d: quitar modificador public a clase de pruebas RegisterProposalExercisesIntegrationTest por regla java:S5786 | [`55b0b63`](https://github.com/alvarolara2005-boop/PRACTICASCALSO/commit/55b0b63) | `RegisterProposalExercisesIntegrationTest.java` | GREEN |
| TDD-TEST HU-02 BDD-04+BDD-05+BDD-05a+BDD-05b+BDD-05c+BDD-05d: cambios de nombre de tests y exigir recuperaciones con repositorio fake para pruebas de integración | [`de67ccf`](https://github.com/alvarolara2005-boop/PRACTICASCALSO/commit/de67ccf) | `RegisterProposalExercisesIntegrationTest.java` | GREEN |
| Commit de relevo HU-02 → HU-03 | [`a1c83ca`](https://github.com/alvarolara2005-boop/PRACTICASCALSO/commit/a1c83ca) | [`docs/uml/hu02.md`](/PRACTICASCALSO/P4/docs/uml/hu02.md) | GREEN |

**Qué hizo emerger el diseño:**

- **`Exercise` y sus especializaciones:** Los tests de BDD-04, BDD-05 y BDD-05a obligaron a representar ejercicios técnicos (con armas) y físicos (con intensidad) mediante clases de java, dando lugar a la interfaz `Exercise` y los records `TechnicalExercise` y `PhysicalExercise`.
- **Sobrecarga del método `register()`:** El registro básico de HU-01 (sin ejercicios) debía seguir válido, y una lista explícita vacía (BDD-05c) debía rechazarse.
- **Orden de validación:** El contrato fija el orden de motivos de rechazo al registrar una propuesta.
- **`TrainingLevel` e `Intensity`.** Para BDD-05 (HIGH en BEGINNER) se modificó la clase entregada `TrainingLevel`, que ahora expone `allows(Intensity)` apoyándose en `Intensity.isHigherThan`. La regla de intensidad por nivel queda en el dominio.
- **Dobles utilizados:** En `RegisterProposalExercisesUseCaseTest` se usan mocks de `DojoRepository` y `ProposalRepository`, porque el objetivo es comprobar la interacción. Esto por sí solo no demuestra que la propuesta pueda recuperarse, así que `RegisterProposalExercisesIntegrationTest` usa el fake implementado `InMemoryProposalRepository` y las reglas reales del dominio para comprobar la recuperación.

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