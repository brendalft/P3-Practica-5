package es.ua.dlsi.prog3.p5.model;

// ===== NUEVO (Tarea 2): clase StrikeThroughDecorator nueva =====
// Igual que BoldTextDecorator / ItalicsTextDecorator: hereda de AbstractTextDecorator.
// Markdown: ~~texto~~   HTML: <del>texto</del>

import es.ua.dlsi.prog3.p5.export.IExporter;

public class StrikeThroughDecorator extends AbstractTextDecorator {
    public StrikeThroughDecorator(IText text) {
        super(text);
    }

    @Override
    public String export(IExporter exporter) {
        return exporter.export(this);
    }
}
