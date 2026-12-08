package es.ua.dlsi.prog3.p6.algorithms;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.PrintStream;

import es.ua.dlsi.prog3.p6.graph.Edge;
import es.ua.dlsi.prog3.p6.graph.Graph;
import es.ua.dlsi.prog3.p6.graph.IIdentifiable;
import es.ua.dlsi.prog3.p6.graph.Node;

class DotExporter {
	private static final String EMPTY_STRING = "";

	private String generateDotID(IIdentifiable uniqueID) {
		return "s" + uniqueID.getUniqueID();
	}

	private String escapeLabel(String label) {
		if (label == null) {
			return EMPTY_STRING;
		} else {
			return label.replaceAll("\"","\\\"");
		}
	}

    private void printNodes(PrintStream os, Graph graph) {
    	for (Node node: graph.getNodes()) {
    		if (node.getLabel() == null) {
    			os.println(generateDotID(node) + "[shape=circle];");
    		} else {
    			String escapedLabel = escapeLabel(node.getLabel().toString());
    			os.println(generateDotID(node) + "[label=\"" +escapedLabel + "\", shape=circle];");
    		}
    	}
    }

    private void printEdges(PrintStream os, Graph graph) {
    	for (Edge edge: graph.getEdges()) {
    		String label = EMPTY_STRING;
    		if (edge.getLabel() != null) {
    			String escapedEdgeLabel = escapeLabel(edge.getLabel().toString());
    			label = "[label=\"" + escapedEdgeLabel + "\"]";
    		}
    		os.println(generateDotID(edge.getSource())
    				+ "->"
    				+ generateDotID(edge.getTarget())
    				+ label);
    	}
    }

    public void export(File file, Graph graph) throws FileNotFoundException {
        PrintStream os = new PrintStream(new FileOutputStream(file));
        os.println("digraph prog3 {");

        printNodes(os, graph);
        printEdges(os, graph);
        os.println("}");

        if (os != null) {
            os.close();
        }
    }
}
