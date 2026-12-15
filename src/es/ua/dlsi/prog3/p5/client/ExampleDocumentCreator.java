package es.ua.dlsi.prog3.p5.client;

import es.ua.dlsi.prog3.p5.model.*;

import java.util.ArrayList; // MODIFICADO (Tarea 5): import nuevo (para la lista de items)
import java.util.List; // MODIFICADO (Tarea 5): import nuevo

/**
 * This class is used for the evaluation of the assignment
 * @author David Rizo - drizo@dlsi.ua.es
 * @created 31/10/22
 */
public class ExampleDocumentCreator  {
    /**
     * --- IMPLEMENT this method ---
     *
     * @return Document object
     */
    public Document createExample() {
        Document document = new Document();
        // MODIFICADO (Tarea 5): antes solo habia un //TO-DO. Ahora se construye el documento de example_document.md/.html
        // Heading lanza EditorException (checked) -> se relanza como RuntimeException (no deberia pasar nunca)
        try {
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
        } catch (EditorException e) {
            throw new RuntimeException(e);
        }
        return document;
    }
}
