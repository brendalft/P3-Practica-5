package es.ua.dlsi.prog3.p5.client;

import es.ua.dlsi.prog3.p5.model.IDocumentElement;
import es.ua.dlsi.prog3.p5.modifiers.ITextCaseModifiable;
import es.ua.dlsi.prog3.p5.modifiers.ITextCaseModifier;

public class TextsToUpperCase {

    public void changeTexts(IDocumentElement documentElement) {
        if (documentElement instanceof ITextCaseModifiable) {
            ((ITextCaseModifiable)documentElement).changeCase(createTextModifier());
        }
    }
    ITextCaseModifier createTextModifier() {
    	// MODIFICADO (Tarea 4): antes 'return null'. Ahora devuelve una CLASE ANONIMA que pasa el texto a mayusculas
    	return new ITextCaseModifier() {
            @Override
            public String changeCase(String text) {
                return text.toUpperCase();
            }
        };
    }
}
