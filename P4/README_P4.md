# P4 — Entrega de ATDD, TDD y pruebas orientadas a objetos

## 1. Grupo, repositorio y estado

| Campo | Información |
|---|---|
| Integrantes | Pablo García Pérez ([@pablogp28](https://github.com/pablogp28)) \| Álvaro Lara Lara ([@alvarolara2005-boop](https://github.com/alvarolara2005-boop)) |
| Repositorio | [Repositorio en GitHub](https://github.com/alvarolara2005-boop/PRACTICASCALSO) |
| Rama de integración / commit final | `main` / `[HASH_FINAL]` |
| Ruta de proyecto Maven | `P4/P4_ALLPGP/` |
| Fecha y versión de entrega | [Fecha de hoy], `[HASH_FINAL]` |
| Resultados de ejecución final | Tests JUnit: 111; Escenarios Cucumber: 21; Fallos: 0; Omitidos: 0 |
| Workflow GitHub Actions | [Enlace a tu Action final en verde] |
| SonarQube / Quality Gate CalSo | [Proyecto en SonarQube](https://sast.inf.um.es/dashboard?id=PRACTICASCALSO_ALL_PGP) \| Estado: **PASSED** |

**Enlaces a los vídeos:**
- Vídeo de la HU02 (Pablo): [Enlace YouTube]
- Vídeo de la HU03 (Álvaro): [Enlace YouTube]

**Resumen de lo entregado:** Implementación completa de las HU-01, HU-02 y HU-03. Como Alumno 2, he desarrollado la integración con el proveedor de IA (JSON parsing, manejo de errores externos) y la validación del nuevo ejercicio COMBINED, aplicando la regla de equilibrio 40-60% extraída al dominio. El flujo principal y los casos límite están protegidos con 111 pruebas JUnit y 21 escenarios Cucumber, con una Quality Gate de SonarQube en verde.

## 2. Plan de trabajo y dependencias

| Incremento / HU / escenario | Responsable | Revisor | Dependencia | Rama / PR | Estado |
|---|---|---|---|---|---|
| **Etapa 1: HU-01 y HU-02 hasta BDD-05d** | Pablo García Pérez | Álvaro Lara Lara | Proyecto base compila | `[PR de relevo]` | GREEN + UML HU-02 |
| **Etapa 2: HU-03 BDD-06–09, 10–12 y 13d** | Álvaro Lara Lara | Pablo García Pérez | Commit GREEN integrado de etapa 1 | `[PR final]` | GREEN + UML HU-03 |
| **HU-03: límites 15/15, 12/18, 18/12, 11/19 y 19/11 en JUnit** | Álvaro Lara Lara | Pablo García Pérez | Dominio combinado | `[tests/commits]` | GREEN (7 tests) |

**Commit obligatorio de relevo de la etapa 1:** `[HASH_RELEVO]`.
**Ejecución de regresión en ese commit:** `[URL/reporte]`.
**UML de HU-02:** [enlace](./docs/uml/hu02.md). La etapa 2 comienza después; no se exige alternancia continua ni implementación simultánea.

**Incidencias de coordinación:** Ninguna relevante. La transición entre la etapa 1 y la etapa 2 se realizó sin conflictos gracias a la separación de responsabilidades (el alumno 1 no tocó las clases de IA y el alumno 2 no modificó las reglas de ejercicios básicos).

## 3. Política de commits y técnica elegida de auditoría

**Técnica elegida:** Historial de hitos por escenario + tabla de hashes.

| HU / escenario | Fase y resultado observado | Mensaje de commit | Hash | Prueba o ejecución vinculada |
| -- | -- | -- | -- | -- |
| HU-03 / BDD-06 | ATDD: escenario `undefined` | `ATDD-TEST HU-03 BDD-06: definir escenario de propuesta IA válida` | `[HASH_1]` | Cucumber log |
| HU-03 / BDD-06 | TDD: RED por API inexistente | `TDD-TEST HU-03 BDD-06: exigir extracción de ejercicios desde JSON válido` | `[HASH_2]` | JUnit log |
| HU-03 / BDD-06 | TDD: GREEN mínimo | `TDD-FEAT HU-03 BDD-06: extraer propuesta IA desde JSON` | `[HASH_3]` | JUnit log |
| HU-03 / BDD-13d | TDD: RED de aserción | `TDD-TEST HU-03 BDD-13d: exigir equilibrio 40-60%` | `[HASH_4]` | JUnit log |
| HU-03 / BDD-13d | TDD: GREEN mínimo | `TDD-FEAT HU-03 BDD-13d: comprobar equilibrio de componentes en dominio` | `[HASH_5]` | JUnit log |
| HU-03 / BDD-13d | ATDD: escenario GREEN | `ATDD-FEAT HU-03 BDD-13d: verificar rechazo y ausencia de registro` | `[HASH_6]` | Maven / Actions |

**Política adoptada antes del trabajo:**

1. **Granularidad:** Un commit para el test (RED), uno para la implementación (GREEN) y uno para refactorización (REFACTOR).
2. **Mensajes:** `TIPO HU-XX BDD-YY: descripción en español`. Tipos: `ATDD-TEST`, `ATDD-FEAT`, `TDD-TEST`, `TDD-FEAT`, `TDD-REFACTOR`.
3. **RED auténtico:** Se registra el test que falla por aserción o por compilación. 
4. **GREEN mínimo:** Se implementa justo lo necesario y se ejecuta la regresión.
5. **REFACTOR:** Se realizó un refactor para eliminar *code smells* de SonarQube sin alterar el comportamiento.
6. **ATDD exterior:** Se pasa de `undefined` a GREEN en Cucumber.
7. **Conservación y auditoría:** No se ha hecho squash. Todo el historial es visible en `main`.
8. **Excepciones:** Ninguna.

**Ejemplo real explicado:** En `[HASH_5]`, se ve cómo la regla de equilibrio se extrajo al dominio mediante `isBalanced()`, demostrando un ciclo TDD genuino.

## 4. Reglas de negocio y especificación ATDD

| Regla | HU | Escenario BDD y feature | Datos representativos/límites | Resultado observable acordado | Estado |
|---|---|---|---|---|---|
| RG-IA1 | HU-03 | BDD-08 | JSON malformado | `EXTERNAL_RESPONSE_INVALID` | GREEN |
| RG-IA2 | HU-03 | BDD-09 | Error del proveedor | `AI_SERVICE_UNAVAILABLE` | GREEN |
| RG-COMB1 | HU-03 | BDD-13d | 11 min técnico / 19 min físico | `COMBINED_EXERCISE_UNBALANCED` | GREEN |

**Acuerdos y dudas:** La prioridad de validación (duración global → estructura → equilibrio → intensidad → armas) se implementó según el contrato. Los límites 15/15, 12/18, 18/12, 11/19 y 19/11 se han probado exhaustivamente en JUnit.

## 5. Auditoría del escenario intermedio de cada participante

### Participante A — Pablo García Pérez

- **HU, escenario y regla:** HU-02, BDD-05b (suma incorrecta de ejercicios).
- **Por qué es intermedio:** Requiere comprobar que la suma de duraciones coincide con la duración global.
- **Vídeo individual:** [Enlace YouTube]
- **Rama, PR y revisión:** `[PR de relevo]`

| Hito | Commit/URL permanente | Test o archivo | Ejecución y resultado observable | Minuto del vídeo |
|---|---|---|---|---|
| ATDD-TEST | `[HASH_P1]` | `features/hu02...` | undefined | 0:45 |
| TDD-TEST | `[HASH_P2]` | `RegisterProposalExercisesUseCaseTest` | RED (assert) | 1:30 |
| TDD-FEAT | `[HASH_P3]` | `RegisterProposalUseCase.java` | GREEN | 3:00 |

**Qué hizo emerger el diseño:** El test de suma obligó a extraer la comprobación `durationMinutes != totalDuration` al caso de uso.

### Participante B — Álvaro Lara Lara

- **HU, escenario y regla:** HU-03, BDD-13d (Combinado desequilibrado 11/19). Regla 40-60%.
- **Por qué es intermedio y significativo:** Requiere extraer una regla matemática al dominio (`CombinedExercise`) y obliga a integrar lógica polimórfica en el caso de uso.
- **Vídeo individual:** [Enlace YouTube]
- **Rama, PR y revisión:** `feature/hu03-ai-proposals` / `[PR final]`

| Hito | Commit/URL permanente | Test o archivo | Ejecución y resultado observable | Minuto del vídeo |
|---|---|---|---|---|
| ATDD-TEST: feature + Cucumber inicial | `[HASH_A]` | `hu03-ai-proposals.feature` | Undefined (Cucumber) | 0:45 |
| TDD-TEST: primer JUnit RED | `[HASH_B]` | `CombinedExerciseTest` | RED (falta regla 40-60) | 1:35 |
| TDD-FEAT: GREEN mínimo | `[HASH_C]` | `CombinedExercise.java` | GREEN (isBalanced) | 3:00 |
| TDD-REFACTOR (resolver Smells) | `[HASH_D]` | `CombinedExerciseTest.java` | GREEN (refactor nombres) | 4:15 |
| ATDD-FEAT: Cucumber final y regresión | `[HASH_E]` | `AiProposalSteps.java` | 111 tests GREEN | 5:30 |
| CI final | `[HASH_F]` | GitHub Actions | Todo en verde | 6:00 |

**Qué hizo emerger el diseño:** El test de límites (11/19) nos obligó a crear el record `CombinedExercise` y extraer la lógica `isBalanced()` al dominio. Los tests también exigieron usar un `Stub` (`FixedResponseAiProposalProvider`) para simular las respuestas del proveedor.

## 6. UML: evolución real y decisiones OO

**Fuente de los diagramas:** Archivos Mermaid en `docs/uml/`.

| Corte UML | Ruta del diagrama | Hash real del estado representado | Nuevas clases y relaciones relevantes | Test/escenario que motivó el cambio |
|---|---|---|---|---|
| Tras HU-01 | [hu01.md](./docs/uml/hu01.md) | de77c7e... | `TrainingProposal`, `ProposalRepository` | BDD-01a |
| Tras HU-02 | [hu02.md](./docs/uml/hu02.md) | de67ccf... | `Exercise`, `TechnicalExercise`, `PhysicalExercise` | BDD-05b |
| Tras HU-03 | [hu03.md](./docs/uml/hu03.md) | `[HASH_FINAL]` | `CombinedExercise`, `AiProposalProvider`, `AiProposalJsonParser` | BDD-13d |

**Cambio explicado en el vídeo:** Se explica cómo `CombinedExercise` surge de la necesidad de validar la regla del 40-60% y cómo se relaciona por **composición** con `TechnicalExercise` y `PhysicalExercise`.

**Decisiones sobre herencia/composición:** `Exercise` es una interfaz implementada por `TechnicalExercise`, `PhysicalExercise` y `CombinedExercise`. `CombinedExercise` usa **composición** (contiene un técnico y un físico) porque no es una especialización, sino una agregación con reglas propias.

## 7. Dobles de prueba y colaboración

| Dependencia | Puerto / límite | Prueba y objetivo | Doble usado | Qué garantiza / qué NO demuestra |
|---|---|---|---|---|
| Persistencia | `ProposalRepository` | Guardar y recuperar propuestas | **Fake** (`InMemoryProposalRepository`) | Garantiza el estado en memoria. NO demuestra transacciones en BD real. |
| Proveedor IA | `AiProposalProvider` | Test del caso de uso con JSON controlado | **Stub** (`FixedResponseAiProposalProvider`) | Garantiza que procesamos JSON válido/inválido. NO demuestra integración con el servicio real. |

**Aceptación integrada:** El escenario Cucumber BDD-13d prueba el flujo completo (stub de IA → parseo → validación de dominio → rechazo). Comprobamos que `result.accepted()` es falso y que la propuesta no está en el repositorio.

## 8. Ejecución y evaluación de calidad final

**Cómo reproducir la entrega**, desde raíz del repositorio:

```powershell
mvn -f P4/P4_ALLPGP/pom.xml clean verify