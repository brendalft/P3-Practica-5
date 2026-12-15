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
    	return new ITextCaseModifier() {   // ← CAMBIO: antes "return null;" → ahora "return new ITextCaseModifier() {...}" (clase anónima que pasa a mayúsculas, 6 líneas)
            @Override
            public String changeCase(String text) {
                return text.toUpperCase();
            }
        };
    }
}
