package es.ua.dlsi.prog3.p5.model;

import es.ua.dlsi.prog3.p5.export.IExporter;
import es.ua.dlsi.prog3.p5.modifiers.ITextCaseModifiable;
import es.ua.dlsi.prog3.p5.modifiers.ITextCaseModifier;

public class Image implements IParagraphContent, ITextCaseModifiable {   // ← CAMBIO: antes "Image implements IParagraphContent" → ahora "Image implements IParagraphContent, ITextCaseModifiable"
    private String imagePath;
    private String alt;

    public Image(String imagePath, String alt) {
        this.imagePath = imagePath;
        this.alt = alt;
    }

    public String getImagePath() {
        return imagePath;
    }

    public boolean hasAlt() {
        return alt != null;
    }
    public String getAlt() {
        return alt;
    }

    @Override
    public void changeCase(ITextCaseModifier modifier) {   // ← CAMBIO: MÉTODO NUEVO (3 líneas con el código)
        this.alt = modifier.changeCase(this.alt);
    }

    @Override
    public String export(IExporter exporter) {
        return exporter.export(this);
    }
}
