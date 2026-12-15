# Programación 3 - Práctica 5 (Herencia de interfaz)

Solo se suben los archivos que **se crean o se modifican** respecto al proyecto base. Dentro de cada archivo, las líneas con `// NUEVO` o `// MODIFICADO` indican qué se ha tocado.

## Archivos NUEVOS
| Archivo | Paquete | Qué hace |
|---|---|---|
| `BreakLine` | `model` | Salto de línea. Implementa `IMark` (bloque) e `IParagraphContent` (dentro de párrafo). MD: `\n\n`, HTML: `<br>` |
| `StrikeThroughDecorator` | `model` | Texto tachado. Hereda de `AbstractTextDecorator`. MD: `~~x~~`, HTML: `<del>x</del>` |
| `Quote` | `model` | Cita. Hereda de `Paragraph` y sobrescribe `export`. MD: `>`, HTML: `<blockquote>` |

## Archivos MODIFICADOS
| Archivo | Paquete | Cambio |
|---|---|---|
| `IExporter` | `export` | 3 métodos nuevos: `export(BreakLine)`, `export(StrikeThroughDecorator)`, `export(Quote)` |
| `HTMLExporter` | `export.html` | Implementa los 3 métodos nuevos |
| `MarkdownExporter` | `export.markdown` | Implementa los 3 métodos nuevos |
| `AbstractTextContent` | `model` | Implementa `ITextCaseModifiable` (`changeCase` modifica `text`) |
| `Image` | `model` | Implementa `ITextCaseModifiable` (`changeCase` modifica `alt`) |
| `TextsToUpperCase` | `client` | `createTextModifier()` devuelve una **clase anónima** que pasa a mayúsculas |
| `ExampleDocumentCreator` | `client` | `createExample()` construye el documento de `example_document.md/.html` |

## Idea clave
Cada clase nueva del modelo => un método nuevo en `IExporter` => hay que implementarlo en todos los exportadores (HTML y Markdown).
