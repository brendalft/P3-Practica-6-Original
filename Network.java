package es.ua.dlsi.prog3.p6.network;

import java.io.File;
import java.io.FileNotFoundException;
import java.text.DecimalFormat;
import java.util.*;

import es.ua.dlsi.prog3.p6.algorithms.Algorithms;
import es.ua.dlsi.prog3.p6.algorithms.GraphAlgorithmException;
import es.ua.dlsi.prog3.p6.algorithms.ICostOperators;
import es.ua.dlsi.prog3.p6.graph.Graph;
import es.ua.dlsi.prog3.p6.graph.Node;
import es.ua.dlsi.prog3.p6.graph.NodeNotFoundException;

public class Network {
	private Graph<Device, Double> graph;

	private Map<Device, Node<Device>> deviceNodes;

	public Network() {
		this.graph = new Graph<>();
		this.deviceNodes = new HashMap<>();
	}

	public void addDevice(Device device) {
		Node<Device> node = this.graph.addNode(device);
		this.deviceNodes.put(device, node);
	}

	private Node<Device> getNode(Device device) {
		Node<Device> result = deviceNodes.get(device);
		if (result == null) {
			throw new RuntimeException("Cannot find device " + device);
		}
		return result;
	}

	public void addLatency(Device fromDevice, Device toDevice, Double milliseconds) {
		Node<Device> fromNode = getNode(fromDevice);
		Node<Device> toNode = getNode(toDevice);

		try {
			this.graph.addEdge(fromNode, milliseconds, toNode);
		} catch (NodeNotFoundException e) {
			throw new RuntimeException(e);
		}
	}

	public void printNetwork(File file) throws FileNotFoundException {
		Algorithms.exportDot(file, graph);
	}

	public static class Latency implements Comparable<Latency> {
		private Device source;
		private Device target;
		private double time;

		public Latency(Device source, Device target, double time) {
			this.source = source;
			this.target = target;
			this.time = time;
		}

		public Device getSource() {
			return source;
		}
		public Device getTarget() {
			return target;
		}
		public double getTime() {
			return time;
		}

		@Override
		public boolean equals(Object o) {
			if (this == o) return true;
			if (!(o instanceof Latency)) return false;

			Latency latency = (Latency) o;

			if (Double.compare(latency.time, time) != 0) return false;
			if (!source.equals(latency.source)) return false;
			return target.equals(latency.target);
		}

		@Override
		public int hashCode() {
			int result;
			long temp;
			result = source.hashCode();
			result = 31 * result + target.hashCode();
			temp = Double.doubleToLongBits(time);
			result = 31 * result + (int) (temp ^ (temp >>> 32));
			return result;
		}

		@Override
		public int compareTo(Latency o) {
			int from = source.compareTo(o.source);
			if (from == 0) {
				return target.compareTo(o.target);
			} else {
				return from;
			}
		}
	}

	public SortedSet<Latency> computeLatencyMap(List<Device> devices) {
		ICostOperators<Double> costOperators = new ICostOperators<Double>() {
			@Override
			public Double zero() {
				return 0.0;
			}

			@Override
			public Double maximumValue() {
				return Double.MAX_VALUE;
			}

			@Override
			public Double add(Double a, Double b) {
				return a+b;
			}
		};
		TreeSet<Latency> result = new TreeSet<>();
		try {
			for (Device fromDevice: devices) {
				Node<Device> fromNode = getNode(fromDevice);
				for (Device toDevice: devices) {
					Node<Device> toNode = getNode(toDevice);
					Double cost = Algorithms.shortestPathCost(graph, fromNode, toNode, costOperators);
					result.add(new Latency(fromDevice, toDevice, cost));
				}
			}
		} catch (NodeNotFoundException | GraphAlgorithmException exception) {
			System.err.println("Cannot compute the latency map: " + exception);
		}
		return result;
	}

	public void printLatencyMap(List<Device> devices) {
		Set<Latency> latencies = computeLatencyMap(devices);
		System.out.println("From device\tTo device\tLatency");
	    DecimalFormat formatter = new DecimalFormat("#0.00");
		for (Latency latency: latencies) {
				System.out.println(latency.getSource() + "\t" + latency.getTarget() + "\t" + formatter.format(latency.getTime()));
		}
	}

	public static final void main(String [] args) {
		Network network = new Network();
		Computer c1 = new Computer("Computer #1", "192.168.1.2");
		Computer c2 = new Computer("Computer #2", "192.168.1.32");
		Router r = new Router("Main router", "192.168.1.1");
		network.addDevice(c1);
		network.addDevice(c2);
		network.addDevice(r);
		network.addLatency(r, c1, 20.2);
		network.addLatency(c1, r, 19.6);
		network.addLatency(r, c2, 11.3);
		network.addLatency(c2, r, 12.1);
		network.addLatency(c1, c2, 44.2);
		network.addLatency(c2, c1, 42.9);

		List<Computer> computers = Arrays.asList(c1, c2);
		network.printLatencyMap(computers);

	}
}
