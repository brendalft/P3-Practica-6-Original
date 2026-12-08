package es.ua.dlsi.prog3.p6.graph;

public class Node extends GraphObject {
	Node(int id, String label) {
		super(id, label);
	}
	public Node(Node node) {
		super(node);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Node other = (Node) obj;
		if (label == null) {
			if (other.label != null)
				return false;
		} else if (!label.equals(other.label))
			return false;
		if (uniqueID != other.uniqueID)
			return false;
		return true;
	}

	@Override
	public String toString() {
		return "node " + (label != null ? label : "") + "), ID = " + this.uniqueID;
	}

}
