package es.ua.dlsi.prog3.p6.graph;

public abstract class GraphObject implements IIdentifiable {
	protected  final int uniqueID;

	protected String label;

	protected GraphObject(int uniqueID, String label) {
		super();
		this.uniqueID = uniqueID;
		this.label = label;
	}

	protected GraphObject(GraphObject other) {
		this.uniqueID = other.uniqueID;
		this.label = other.label;
	}

	protected GraphObject(int uniqueID) {
		this(uniqueID, null);
	}

	@Override
	public int getUniqueID() {
		return uniqueID;
	}

	public String getLabel() {
		return label;
	}

	public void setLabel(String label) {
		this.label = label;
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + uniqueID;
		return result;
	}
}
