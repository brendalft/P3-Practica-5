package es.ua.dlsi.prog3.p5.model;

import es.ua.dlsi.prog3.p5.export.IExporter;
import es.ua.dlsi.prog3.p5.modifiers.ITextCaseModifiable; // MODIFICADO (Tarea 4): import nuevo
import es.ua.dlsi.prog3.p5.modifiers.ITextCaseModifier; // MODIFICADO (Tarea 4): import nuevo

/**
 * Image paragraph contents
 * @author David Rizo - drizo@dlsi.ua.es
 * @created 18/10/22
 */
public class Image implements IParagraphContent, ITextCaseModifiable { // MODIFICADO (Tarea 4): ahora implementa ITextCaseModifiable
    /**
     * Path or URL of the image
     */
    private String imagePath;
    /**
     * Alternative text for broken images
     */
    private String alt;

    /**
     * Constructor
     * @param imagePath Path or URL of the image
     * @param alt Alternative text for broken images
     */
    public Image(String imagePath, String alt) {
        this.imagePath = imagePath;
        this.alt = alt;
    }

    /**
     * Getter
     * @return The image path
     */
    public String getImagePath() {
        return imagePath;
    }

    /**
     * Checks the availability of the alternative content
     * @return True if alt property is not null
     */
    public boolean hasAlt() {
        return alt != null;
    }
    /**
     * Getter
     * @return The alternative content
     */
    public String getAlt() {
        return alt;
    }

    // MODIFICADO (Tarea 4): metodo nuevo. Aqui se modifica el atributo alt (en AbstractTextContent se modifica text)
    /**
     * It applies the text modifying strategy to the alternative text
     * @param modifier Modifier object
     */
    @Override
    public void changeCase(ITextCaseModifier modifier) {
        this.alt = modifier.changeCase(this.alt);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String export(IExporter exporter) {
        return exporter.export(this);
    }
}
