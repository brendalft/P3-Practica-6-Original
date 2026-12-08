package es.ua.dlsi.prog3.p6.algorithms;

import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;

import es.ua.dlsi.prog3.p6.graph.Edge;
import es.ua.dlsi.prog3.p6.graph.Graph;
import es.ua.dlsi.prog3.p6.graph.Node;
import es.ua.dlsi.prog3.p6.graph.NodeNotFoundException;

class DFS {
	private final Graph graph;
	private Set<Node> visited;
	private List<Node> visitSequence;

	public DFS(Graph graph) {
		this.graph = graph;
		visited = new HashSet<>();
		this.visitSequence = new LinkedList<>();
	}

	public void run(Node node) {
		visited.add(node);
		visitSequence.add(node);
		try {
			Set<Edge> outEdges = graph.getEdgesConnectedTo(node);
				for (Edge edge: outEdges) {
				if (!visited.contains(edge.getTarget())) {
					run(edge.getTarget());
				}
			}
		} catch (NodeNotFoundException e) {
			throw new RuntimeException(e);
		}
	}

	public List<Node> getVisitSequence() {
		LinkedList<Node> result = new LinkedList<>();
		for (Node node: visitSequence) {
			result.add(new Node(node));
		}
		return result;
	}

}
