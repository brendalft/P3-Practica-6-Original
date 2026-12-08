package es.ua.dlsi.prog3.p6.graph;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class Graph {
	private Set<Node> nodes;

	private Map<Node, Set<Edge>> edges;

	public Graph() {
		this.nodes = new HashSet<>();
		this.edges = new HashMap<>();
	}

	public Node addNode(String nodeLabel) {
		Node node = new Node(IDGenerator.getInstance().getNextID(), nodeLabel);
		nodes.add(node);
		edges.put(node, new HashSet<>());
		return node;
	}

	public Edge addEdge(Node source, String edgeLabel, Node target) throws NodeNotFoundException {
		if (!this.edges.containsKey(source)) {
			throw new NodeNotFoundException(source);
		}

		if (!this.nodes.contains(target)) {
			throw new NodeNotFoundException(target);
		}

		Edge edge = new Edge(IDGenerator.getInstance().getNextID(), source, edgeLabel, target);
		Set<Edge> nodeOutEdges = this.edges.get(source);
		nodeOutEdges.add(edge);
		return edge;
	}

	public Edge addEdge(Node source, Node target) throws NodeNotFoundException{
		return addEdge(source, null, target);
	}
	public Set<Node> getNodes() {
		HashSet<Node> result = new HashSet<>();
		for (Node node: nodes) {
			result.add(new Node(node));
		}
		return result;
	}

	public Set<Edge> getEdges() {
		HashSet<Edge> result = new HashSet<>();
		for (Set<Edge> nodeEdges: edges.values()) {
			result.addAll(deepCopy(nodeEdges));
		}
		return result;
	}

	private Set<Edge> deepCopy(Set<Edge> set) {
		HashSet<Edge> result = new HashSet<>();
		for (Edge edge: set) {
			result.add(new Edge(edge));
		}
		return result;
	}

	public Set<Edge> getEdgesConnectedTo(Node node) throws NodeNotFoundException {
		if (!nodes.contains(node)) {
			throw new NodeNotFoundException(node);
		}
		HashSet<Edge> result = new HashSet<>();
		Set<Edge> allEdges = this.getEdges();
		for (Edge edge: allEdges) {
			if (edge.getSource().getUniqueID() == node.getUniqueID()
					|| edge.getTarget().getUniqueID() == node.getUniqueID()) {
				result.add(new Edge(edge));
			}
		}
		return result;
	}

	public Set<Edge> getOutEdges(Node node) throws NodeNotFoundException {
		if (!edges.containsKey(node)) {
			throw new NodeNotFoundException(node);
		}

		return deepCopy(edges.get(node));
	}

	public int getSize() {
		return nodes.size();
	}

	public boolean contains(Node fromNode) {
		return nodes.contains(fromNode);
	}

	public boolean hasEdges() {
		return !edges.isEmpty();
	}

}
