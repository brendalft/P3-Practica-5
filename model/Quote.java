package es.ua.dlsi.prog3.p5.model;

// ===== NUEVO (Tarea 3): clase Quote nueva =====
// Hereda de Paragraph (herencia de implementacion): NO lo decora, solo se exporta distinto.
// Por eso sobrescribe export() y llama a exporter.export(Quote) (metodo nuevo en IExporter).

import es.ua.dlsi.prog3.p5.export.IExporter;

import java.util.List;

/**
 * Quote paragraph. It is a paragraph that is exported in a different way
 */
public class Quote extends Paragraph {
    /**
     * Constructor
     * @param paragraphContentList Contents of the quote
     */
    public Quote(List<IParagraphContent> paragraphContentList) {
        super(paragraphContentList);
    }

    /**
     * Constructor
     * @param paragraphContents None or several paragraph contents
     */
    public Quote(IParagraphContent ... paragraphContents) {
        super(paragraphContents);
    }

    /**
     * It delegates the quote export to the IExporter
     * @param exporter Object that implement the specific exporting strategy
     * @return Exported string
     */
    @Override
    public String export(IExporter exporter) {
        return exporter.export(this);
    }
}
