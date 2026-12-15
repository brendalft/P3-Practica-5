package es.ua.dlsi.prog3.p5.model;

// ===== NUEVO (Tarea 3): clase Quote nueva =====
// Hereda de Paragraph (herencia de implementacion): NO lo decora, solo se exporta distinto.
// Por eso sobrescribe export() y llama a exporter.export(Quote) (metodo nuevo en IExporter).

import es.ua.dlsi.prog3.p5.export.IExporter;

import java.util.List;

public class Quote extends Paragraph {
    public Quote(List<IParagraphContent> paragraphContentList) {
        super(paragraphContentList);
    }

    public Quote(IParagraphContent ... paragraphContents) {
        super(paragraphContents);
    }

    @Override
    public String export(IExporter exporter) {
        return exporter.export(this);
    }
}
