package graph;

import java.util.HashSet;
import java.util.LinkedList;
import java.util.Random;
import java.util.Queue;

import javax.management.Query;

class Vertex{
    private String name;
    private LinkedList<Edge> edgeList;

    public Vertex(String name){
        this.name = name;
        edgeList = new LinkedList<>();
    }

    public String getName(){
        return name;
    }

    public LinkedList<Edge> getEdges(){
        return edgeList;
    }
}

class Edge{
    private int weight;
    private Vertex destVertex;

    public Edge(Vertex dest, int w){
        this.destVertex = dest;
        this.weight = w;
    }

    /* can use this approach for an unweighted graph
        or better remove variable weight altogether from Edge class */
    public Edge(Vertex dest){
        this.destVertex = dest;
        this.weight = 1;
    }

    public int getWeight(){
        return weight;
    }

    public Vertex getDestVertex(){
        return destVertex;
    }
}

class Graph{
    private HashSet<Vertex> nodes;
    
    public Graph(){
        nodes = new HashSet<>();
    }
    
    public boolean AddEdge(Vertex v1, Vertex v2, int weight){
        for (int i = 0; i < v1.getEdges().size(); i++) {
        	if (v1.getEdges().get(i).getDestVertex().equals(v2)) {
        		return false;
        	}
        }
        return v1.getEdges().add(new Edge(v2, weight)) && v2.getEdges().add(new Edge(v1, weight));
    }

    public boolean AddVertex(Vertex v){
        return nodes.add(v);
    }

    public void printGraph(){
        //I printed it like this. You can print it however you want though
        for(Vertex v : nodes){
            System.out.print("vertex name: "+ v.getName() + ": ");
            for(Edge e : v.getEdges()){
                System.out.print("destVertex: " + e.getDestVertex().getName() + " weight: " + e.getWeight() + " | ");
            }
            System.out.print("\n");
        }
    }
    
    public HashSet<Vertex> getNodes() {
    	return nodes;
    }
}

public class GraphImplementation{
    public static void main(String[] args){
        Graph ourGraph = new Graph(); 
        Random rand = new Random();
        int vSize = 10;
        int eSize = rand.nextInt(10) + 9;
        LinkedList<Vertex> vertices = new LinkedList<Vertex>();
        for (int i = 0; i < vSize; i++) {
         	Vertex x = new Vertex(Integer.toString(i + 1));
        	ourGraph.AddVertex(x);
        	vertices.add(x);
        }
        for (int i = 0; i < eSize; i++) {
        	LinkedList<Vertex> forUse = new LinkedList<Vertex>();
        	for (int j = 0; j < vertices.size(); j++) {
        		forUse.add(vertices.get(j));
        	}
        	Vertex x = forUse.remove(rand.nextInt(vSize));
        	Vertex y = forUse.get(rand.nextInt(vSize - 1));
        	ourGraph.AddEdge(x, y, rand.nextInt(20));
        }
        LinkedList<Vertex> found = new LinkedList<Vertex>();
        resetFound(found, ourGraph);
        Vertex current = vertices.get(rand.nextInt(vSize));
       	found = traverse(current, found);
       	for (int i = 0; i < found.size(); i++) {
       		int y = -1;
       		while (y <= 0) {
       			y = rand.nextInt(9);
       			//There's probably a more efficient way of checking this
       			for (int j = 0; j < found.size(); j++) {
       				if (found.get(j).getName() == Integer.toString(y)) {
       					y = -1;
       				}
       			}
       		}
       		ourGraph.AddEdge(found.get(i), vertices.get(y), rand.nextInt(20));
            found = traverse(found.get(i), found);
            i--;
       	}
        ourGraph.printGraph();
        resetFound(found, ourGraph);
        Vertex start = vertices.get(rand.nextInt(vSize));
        LinkedList<Edge> edges = new LinkedList<Edge>();
        String path = depthFirstSearch(start, "Depth first path: ", found, edges);
        System.out.print(path.substring(0, path.length() - 2));
    }
    
    public static void resetFound(LinkedList<Vertex> found, Graph ourGraph) {
        found.clear();
        for (Vertex v : ourGraph.getNodes()) {
        	found.add(v);
        }
    }

    public static LinkedList<Vertex> traverse(Vertex current, LinkedList<Vertex> found) {
    	if (current.getEdges().isEmpty() || !found.contains(current)) {
    		return found;
    	}
    	found.remove(current);
    	for (int i = 0; i < current.getEdges().size(); i++) {
    		traverse(current.getEdges().get(i).getDestVertex(), found);
    	}
    	return found;
    }

    public static String depthFirstSearch(Vertex node, String path, LinkedList<Vertex> found, LinkedList<Edge> directions) {
        if (found.isEmpty()) {
            return path;
        }
        for (int i = 0; i < node.getEdges().size(); i++) {
            if (!directions.contains(node.getEdges().get(i))) {
                directions.add(node.getEdges().get(i));
            }
        }
        path = path + node.getName() + ", ";
        found.remove(node);
        Edge next = directions.get(0);
        for (Edge e : directions) {
            if (found.contains(e.getDestVertex()) && e.getWeight() < next.getWeight()) {
                next = e;
            }
            if (!found.contains(next.getDestVertex())) {
                next = e;
            }
        }
        directions.remove(next);
        return depthFirstSearch(next.getDestVertex(), path, found, directions);
    }

    public static LinkedList<Vertex> breadthFirstSearch(Vertex current, Vertex end, Vertex parent, LinkedList<Edge> directions) {
        return null;
    }

    public static void breadthFirstPathPrint(LinkedList<Vertex> path) {
        for (int i = 0 ; i < path.size(); i++) {
            System.out.print(path.get(i).getName());
        }
    }
}
