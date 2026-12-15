package es.ua.dlsi.prog3.p5.client;

import es.ua.dlsi.prog3.p5.model.*;

import java.util.ArrayList;
import java.util.List;

public class ExampleDocumentCreator  {
    public Document createExample() {
        Document document = new Document();
        try {   // ← CAMBIO: antes solo había "//TO-DO" → ahora se construye el documento dentro de un try (Heading lanza EditorException)
            document.add(new Heading("Heading", 1));
            document.add(new Paragraph(new Text("Some text to introduce the article")));
            document.add(new Quote(new Text("Something someone said:"),
                    new LinkParagraphContentDecorator(new Text("original cite site"), "https://www.somesite.edu")));
            document.add(new Heading("First section", 2));
            document.add(new Paragraph(new Text("Example of text decorators:")));

            List<IBlock> items = new ArrayList<>();
            items.add(new Text("Raw text"));
            items.add(new ItalicsTextDecorator(new Text("Italics")));
            items.add(new BoldTextDecorator(new Text("Bold")));
            items.add(new StrikeThroughDecorator(new Text("Strike through")));
            items.add(new ItalicsTextDecorator(new BoldTextDecorator(new StrikeThroughDecorator(new Text("The three above")))));
            items.add(new Paragraph(new Text("Raw text inside a paragraph")));
            document.add(new OrderedListBlock(items));

            document.add(new Heading("Code block", 3));
            document.add(new CodeBlock("class PROG3 {}", "java"));
            document.add(new HorizontalRule());
            document.add(new Paragraph(new Image("https://web.ua.es/secciones-ua/images/layout/logo-ua.jpg", "UA logo")));
        } catch (EditorException e) {   // ← CAMBIO: LÍNEA NUEVA: relanzar como RuntimeException (no debería ocurrir nunca)
            throw new RuntimeException(e);
        }
        return document;
    }
}
