package es.ua.dlsi.prog3.p6.graph;

public class NodeNotFoundException extends Exception {
	private static final long serialVersionUID = -1565977518844974853L;
	private final Node node;

	public NodeNotFoundException(Node node) {
		super("Node " + node + " not found");
		this.node = node;
	}

	public Node getNode() {
		return node;
	}
}
