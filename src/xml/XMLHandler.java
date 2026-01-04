package xml;

import org.w3c.dom.*;
import javax.xml.parsers.*;
import javax.xml.transform.*;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class XMLHandler {
    private String filePath;

    public XMLHandler(String filePath) {
        this.filePath = filePath;
    }

    // Generic method to save list of objects to XML
    public void saveToXML(List<String[]> data, String rootElement, String[] childElements)
            throws Exception {
        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        DocumentBuilder builder = factory.newDocumentBuilder();
        Document doc = builder.newDocument();

        Element root = doc.createElement(rootElement);
        doc.appendChild(root);

        for (String[] record : data) {
            Element child = doc.createElement(childElements[0]);
            for (int i = 0; i < childElements.length; i++) {
                if (i < record.length) {
                    Element field = doc.createElement(childElements[i + 1]);
                    field.appendChild(doc.createTextNode(record[i]));
                    child.appendChild(field);
                }
            }
            root.appendChild(child);
        }

        // Write to file
        TransformerFactory transformerFactory = TransformerFactory.newInstance();
        Transformer transformer = transformerFactory.newTransformer();
        transformer.setOutputProperty(OutputKeys.INDENT, "yes");
        DOMSource source = new DOMSource(doc);
        StreamResult result = new StreamResult(new File(filePath));
        transformer.transform(source, result);
    }

    // Generic method to load data from XML
    public List<String[]> loadFromXML(String childElement) throws Exception {
        List<String[]> data = new ArrayList<>();

        File file = new File(filePath);
        if (!file.exists()) return data;

        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        DocumentBuilder builder = factory.newDocumentBuilder();
        Document doc = builder.parse(file);

        NodeList nodeList = doc.getElementsByTagName(childElement);

        for (int i = 0; i < nodeList.getLength(); i++) {
            Node node = nodeList.item(i);
            if (node.getNodeType() == Node.ELEMENT_NODE) {
                Element element = (Element) node;
                NodeList children = element.getChildNodes();
                List<String> record = new ArrayList<>();

                for (int j = 0; j < children.getLength(); j++) {
                    Node child = children.item(j);
                    if (child.getNodeType() == Node.ELEMENT_NODE) {
                        record.add(child.getTextContent());
                    }
                }
                data.add(record.toArray(new String[0]));
            }
        }
        return data;
    }

    // Update specific element in XML
    public void updateElement(String elementId, String elementName, String newValue)
            throws Exception {
        File file = new File(filePath);
        if (!file.exists()) return;

        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        DocumentBuilder builder = factory.newDocumentBuilder();
        Document doc = builder.parse(file);

        NodeList nodeList = doc.getElementsByTagName(elementName);
        for (int i = 0; i < nodeList.getLength(); i++) {
            Element element = (Element) nodeList.item(i);
            if (element.getElementsByTagName("id").item(0).getTextContent().equals(elementId)) {
                element.getElementsByTagName("status").item(0).setTextContent(newValue);
                break;
            }
        }

        // Save changes
        TransformerFactory transformerFactory = TransformerFactory.newInstance();
        Transformer transformer = transformerFactory.newTransformer();
        DOMSource source = new DOMSource(doc);
        StreamResult result = new StreamResult(new File(filePath));
        transformer.transform(source, result);
    }
}