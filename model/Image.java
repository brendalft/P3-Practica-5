package es.ua.dlsi.prog3.p5.model;

import es.ua.dlsi.prog3.p5.export.IExporter;
import es.ua.dlsi.prog3.p5.modifiers.ITextCaseModifiable; // MODIFICADO (Tarea 4): import nuevo
import es.ua.dlsi.prog3.p5.modifiers.ITextCaseModifier; // MODIFICADO (Tarea 4): import nuevo

public class Image implements IParagraphContent, ITextCaseModifiable { // MODIFICADO (Tarea 4): ahora implementa ITextCaseModifiable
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

    // MODIFICADO (Tarea 4): metodo nuevo. Aqui se modifica el atributo alt (en AbstractTextContent se modifica text)
    @Override
    public void changeCase(ITextCaseModifier modifier) {
        this.alt = modifier.changeCase(this.alt);
    }

    @Override
    public String export(IExporter exporter) {
        return exporter.export(this);
    }
}
