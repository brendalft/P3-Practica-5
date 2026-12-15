package es.ua.dlsi.prog3.p5.model;

import es.ua.dlsi.prog3.p5.modifiers.ITextCaseModifiable;
import es.ua.dlsi.prog3.p5.modifiers.ITextCaseModifier;

public abstract class AbstractTextContent implements ITextCaseModifiable {   // ← CAMBIO: antes "AbstractTextContent" → ahora "AbstractTextContent implements ITextCaseModifiable"
    protected String text;

    protected AbstractTextContent(String text) {
        this.text = text;
    }

    public String getText() {
        return text;
    }

    @Override
    public void changeCase(ITextCaseModifier modifier) {   // ← CAMBIO: MÉTODO NUEVO (3 líneas con el código)
        this.text = modifier.changeCase(this.text);
    }

}
