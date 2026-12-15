package es.ua.dlsi.prog3.p5.model;

// ===== NUEVO (Tarea 2): clase StrikeThroughDecorator nueva =====
// Igual que BoldTextDecorator / ItalicsTextDecorator: hereda de AbstractTextDecorator.
// Markdown: ~~texto~~   HTML: <del>texto</del>

import es.ua.dlsi.prog3.p5.export.IExporter;

/**
 * It adds a strike through to the text
 */
public class StrikeThroughDecorator extends AbstractTextDecorator {
    /**
     * Constructor
     *
     * @param text Text contents
     */
    public StrikeThroughDecorator(IText text) {
        super(text);
    }

    /**
     * Exports the text with strike through
     * @return String in the output format
     */
    @Override
    public String export(IExporter exporter) {
        return exporter.export(this);
    }
}
