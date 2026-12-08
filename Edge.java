package es.ua.dlsi.prog3.p6.graph;

public class Edge extends GraphObject {
	private Node source;
	private Node target;
	Edge(int id, Node source, String label, Node target) {
		super(id, label);
		if (source == null) {
			throw new IllegalArgumentException("Missing source");
		}
		this.source = source;
		if (target == null) {
			throw new IllegalArgumentException("Missing target");
		}
		this.target = target;
	}
	Edge(Edge edge) {
		super(edge);
		this.source = edge.source;
		this.target = edge.target;
	}
	public Node getSource() {
		return source;
	}

	public Node getTarget() {
		return target;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Edge other = (Edge) obj;
		if (source == null) {
			if (other.source != null)
				return false;
		} else if (!source.equals(other.source))
			return false;
		if (target == null) {
			if (other.target != null)
				return false;
		} else if (!target.equals(other.target))
			return false;
		return true;
	}

	@Override
	public String toString() {
		return source.toString() + " [" + (label != null ? label : "") + "] " + target.toString();
	}
}
