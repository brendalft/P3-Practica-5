package es.ua.dlsi.prog3.p5.model;

import es.ua.dlsi.prog3.p5.modifiers.ITextCaseModifiable; // MODIFICADO (Tarea 4): import nuevo
import es.ua.dlsi.prog3.p5.modifiers.ITextCaseModifier; // MODIFICADO (Tarea 4): import nuevo

public abstract class AbstractTextContent implements ITextCaseModifiable { // MODIFICADO (Tarea 4): ahora implementa ITextCaseModifiable
    protected String text;

    protected AbstractTextContent(String text) {
        this.text = text;
    }

    public String getText() {
        return text;
    }

    // MODIFICADO (Tarea 4): metodo nuevo. Se implementa aqui (y no en Text, InlineCode...) para no repetir codigo
    @Override
    public void changeCase(ITextCaseModifier modifier) {
        this.text = modifier.changeCase(this.text);
    }

}
