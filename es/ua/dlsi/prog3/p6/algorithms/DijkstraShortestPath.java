package es.ua.dlsi.prog3.p6.algorithms;

import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Set;

import es.ua.dlsi.prog3.p6.graph.Edge;
import es.ua.dlsi.prog3.p6.graph.Graph;
import es.ua.dlsi.prog3.p6.graph.Node;
import es.ua.dlsi.prog3.p6.graph.NodeNotFoundException;

class DijkstraShortestPath {
	class Cost implements Comparator<Cost> {
	    Node node;
	    int cost;

	    Cost() {
	    }

	    Cost(Node node, int cost)
	    {
	        this.node = node;
	        this.cost = cost;
	    }

	    @Override
	    public int compare(Cost node1, Cost node2)
	    {
	        if (node1.cost < node2.cost) {
	            return -1;
	        }

	        if (node1.cost > node2.cost) {
	            return 1;
	        }

	        return 0;
	    }
	}

	private final Graph graph;

	private Map<Node, Integer> dist;

    private Set<Node> settled;

	private PriorityQueue<Cost> priorityQueue;

	public DijkstraShortestPath(Graph graph) {
		this.graph = graph;
	}

	public void compute(Node fromNode) throws NodeNotFoundException {
		if (!graph.contains(fromNode)) {
			throw new NodeNotFoundException(fromNode);
		}
		this.dist = new HashMap<>();
		this.settled = new HashSet<>();
		this.priorityQueue = new PriorityQueue<Cost>(graph.getSize(), new Cost());
		for (Node n: graph.getNodes()) {
			dist.put(n, Integer.MAX_VALUE);
		}

        priorityQueue.add(new Cost(fromNode, 0));

        dist.put(fromNode, 0);

        while (settled.size() != graph.getSize()) {

            if (priorityQueue.isEmpty()) {
                return;
            }

            Node u = priorityQueue.remove().node;

            if (settled.contains(u)) {
                continue;
            }

            settled.add(u);

            processNeighbours(u);
        }
	}

    private void processNeighbours(Node source) {
        try {
			for (Edge edge: graph.getOutEdges(source)) {
				Node target = edge.getTarget();

			    if (!settled.contains(target)) {
			        int edgeDistance = Integer.parseInt(edge.getLabel());
			        int newDistance = dist.get(source) + edgeDistance;

			        if (newDistance < dist.get(target)) {
			            dist.put(target, newDistance);
			        }

			        priorityQueue.add(new Cost(target, dist.get(target)));
			    }
			}
		} catch (NumberFormatException | NodeNotFoundException e) {
			throw new RuntimeException(e);
		}
    }

	public Map<Node, Integer> getComputedDistances() throws GraphAlgorithmException {
		if (dist == null) {
			throw new GraphAlgorithmException("Compute has not been invoked first");
		}
		Map<Node, Integer> result = new HashMap<>();
		for (Map.Entry<Node, Integer> entry: dist.entrySet()) {
			result.put(new Node(entry.getKey()), entry.getValue());
		}
		return result;
	}

}
