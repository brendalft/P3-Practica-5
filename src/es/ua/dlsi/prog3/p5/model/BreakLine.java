package es.ua.dlsi.prog3.p5.model;

// ===== NUEVO (Tarea 1): clase BreakLine nueva =====
// IMark -> se comporta como bloque sin contenido (igual que HorizontalRule)
// IParagraphContent -> ademas se puede meter dentro de un Paragraph (inline)

import es.ua.dlsi.prog3.p5.export.IExporter;

/**
 * It produces a line break. It can be used as an isolated block or inside a paragraph
 */
public class BreakLine implements IMark, IParagraphContent {
    /**
     * {@inheritDoc}
     */
    @Override
    public String export(IExporter exporter) {
        return exporter.export(this);
    }
}
