package es.ua.dlsi.prog3.p6.algorithms;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.List;

import es.ua.dlsi.prog3.p6.graph.Graph;
import es.ua.dlsi.prog3.p6.graph.Node;
import es.ua.dlsi.prog3.p6.graph.NodeNotFoundException;

public class Algorithms {
	public static List<Node> dfs(Graph graph, Node fromNode) {
		DFS dfs = new DFS(graph);
		dfs.run(fromNode);
		return dfs.getVisitSequence();
	}

	public static int shortestPathCost(Graph graph, Node fromNode, Node toNode) throws NodeNotFoundException, GraphAlgorithmException {
		DijkstraShortestPath dijkstraShortestPath = new DijkstraShortestPath(graph);
		dijkstraShortestPath.compute(fromNode);

		if (!graph.contains(toNode)) {
			throw new NodeNotFoundException(toNode);
		}

		Integer distance = dijkstraShortestPath.getComputedDistances().get(toNode);
		if (distance == null) {
			throw new GraphAlgorithmException("Cannot find a distance to the target node " + toNode);
		}

		return distance;
	}

	public static void exportDot(File file, Graph graph) throws FileNotFoundException {
		DotExporter dotExporter = new DotExporter();
		dotExporter.export(file, graph);
	}
}
