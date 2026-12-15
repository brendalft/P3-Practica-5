package es.ua.dlsi.prog3.p5.model;

import es.ua.dlsi.prog3.p5.modifiers.ITextCaseModifiable; // MODIFICADO (Tarea 4): import nuevo
import es.ua.dlsi.prog3.p5.modifiers.ITextCaseModifier; // MODIFICADO (Tarea 4): import nuevo

/**
 * It is used as a base class for all elements that contain text
 * @author David Rizo - drizo@dlsi.ua.es
 * @created 25/10/22
 */
public abstract class AbstractTextContent implements ITextCaseModifiable { // MODIFICADO (Tarea 4): ahora implementa ITextCaseModifiable
    /**
     * Text
     */
    protected String text;

    /**
     * Constructor
     * @param text Textual content
     */
    protected AbstractTextContent(String text) {
        this.text = text;
    }

    /**
     * Getter
     * @return The text
     */
    public String getText() {
        return text;
    }

    // MODIFICADO (Tarea 4): metodo nuevo. Se implementa aqui (y no en Text, InlineCode...) para no repetir codigo
    /**
     * It applies the text modifying strategy to the text
     * @param modifier Modifier object
     */
    @Override
    public void changeCase(ITextCaseModifier modifier) {
        this.text = modifier.changeCase(this.text);
    }

}
