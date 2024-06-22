package graph;

import java.util.HashSet;
import java.util.LinkedList;
import java.util.Random;
import java.util.Stack;
import java.util.Queue;

/*
 * object for vertices
 */
class Vertex{
    private String name;
    private LinkedList<Edge> edgeList;
    private Vertex parent;

    public Vertex(String name){
        this.name = name;
        edgeList = new LinkedList<>();
        this.parent = null;
    }

    public String getName(){
        return name;
    }

    public LinkedList<Edge> getEdges(){
        return edgeList;
    }

    public Vertex getParent() {
        return parent;
    }

    public void changeParent(Vertex v) {
        this.parent = v;
    }
}

/*
 * class for edges, this is an undirected graph, in this implementation there will be two edge objects
 * representing one connection between two vertices but they will have the same weight just pointing to
 * one vertex or the other
 */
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

/*
 * graph object
 */
class Graph{
    private HashSet<Vertex> nodes;
    
    public Graph(){
        nodes = new HashSet<>();
    }
    
    public boolean AddEdge(Vertex v1, Vertex v2, int weight){
        if (v1.equals(v2)) {
            return false;
        }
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

/*
 * class that actually runs
 */
public class GraphImplementation{
    public static void main(String[] args){
        Graph ourGraph = new Graph(); 
        Random rand = new Random();
        int vSize = 10;
        int eSize = rand.nextInt(10) + vSize - 1;

        //populates the graph with vertices named 1 to however many specified and also documents them in a list
        LinkedList<Vertex> vertices = new LinkedList<Vertex>();
        for (int i = 0; i < vSize; i++) {
         	Vertex x = new Vertex(Integer.toString(i + 1));
        	ourGraph.AddVertex(x);
        	vertices.add(x);
        }

        //randomly generates connections between all vertices based on the number of edges generated
        for (int i = 0; i < eSize; i++) {
        	LinkedList<Vertex> forUse = new LinkedList<Vertex>();
        	for (int j = 0; j < vertices.size(); j++) {
        		forUse.add(vertices.get(j));
        	}
        	Vertex x = forUse.remove(rand.nextInt(vSize));
        	Vertex y = forUse.get(rand.nextInt(vSize - 1));
        	ourGraph.AddEdge(x, y, rand.nextInt(20));
        }

        //making a clone of the list of vertices so that connected values can be checked off
        LinkedList<Vertex> found = new LinkedList<Vertex>();
        resetFound(found, ourGraph);

        //randomly picks an anchor node and searches for all the nodes connected to it
        Vertex current = vertices.get(rand.nextInt(vSize));
       	if (current.getEdges().isEmpty()) {
               found.remove(current);
        } else {
            found = traverse(current, found);
        }

       	
        //once all connected nodes have been removed from the list the remaining nodes in the list are connected to a random
        //node that is deemed connected
        LinkedList<Vertex> inList = new LinkedList();
        for (int i = 0; i < vertices.size(); i++) {
            inList.add(vertices.get(i));
        }
        for (Vertex v : found) {
            if (inList.contains(v)) {
                inList.remove(v);
            }
        }
        if (!inList.isEmpty()) {
            for (int i = 0; i < found.size(); i++) {
                Vertex y = inList.get(rand.nextInt(inList.size()));
                ourGraph.AddEdge(found.get(i), y, rand.nextInt(20));

                //running traverse on the node being connected so that all the nodes it is connected to will count as connected as well
                found = traverse(found.get(i), found);
                i--;
            }
        }
        ourGraph.printGraph();
        resetFound(found, ourGraph);
        Vertex start = vertices.get(rand.nextInt(vSize));
        LinkedList<Edge> edges = new LinkedList<Edge>();
        String path = depthFirstSearch(start, "Depth first path: ", found, edges);
        System.out.print(path.substring(0, path.length() - 2) + "\n");
        int beginning = rand.nextInt(vSize) + 1;
        int ending = -1;
        while (ending <= 0) {
            ending = rand.nextInt(vSize) + 1;
            if (ending == beginning) {
                ending = -1;
            }
        }
        System.out.println("Breadth first search start point: " + beginning + ", Breadth first search end point: " + ending);
        Vertex end = null;
        start = null;
        for (int i = 0; i < vertices.size(); i++) {
            if (vertices.get(i).getName().equals(Integer.toString(beginning))) {
                start = vertices.get(i);
            } else if (vertices.get(i).getName().equals(Integer.toString(ending))) {
                end = vertices.get(i);
            }
        }
        breadthFirstPathPrint(breadthFirstSearch(start, end));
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

    public static Stack<Vertex> breadthFirstSearch(Vertex current, Vertex end) {
        Queue<Vertex> q = new LinkedList<Vertex>();
        q.add(current);
        LinkedList<Vertex> visited = new LinkedList<>();
        visited.add(current);
        Stack<Vertex> path = new Stack<Vertex>();
        while (!q.isEmpty()) {
            Vertex node = q.remove();
            LinkedList<Edge> neighbors = node.getEdges();
            for (Edge e: neighbors) {
                if (e.getDestVertex() == end) {
                    e.getDestVertex().changeParent(node);
                    Vertex next = e.getDestVertex();
                    while (next.getParent() != null) {
                        path.add(next);
                        next = next.getParent();
                    }
                    path.add(next);
                    return path;
                } else if (!visited.contains(e.getDestVertex())) {
                    q.add(e.getDestVertex());
                    visited.add(e.getDestVertex());
                    e.getDestVertex().changeParent(node);
                }
            }
        }
        return path;
    }

    public static void breadthFirstPathPrint(Stack<Vertex> path) {
        while (!path.empty()) {
            System.out.print(path.pop().getName());
            if (!path.empty()) {
                System.out.print(", ");
            }
        }
        System.out.print("\n");
    }
}
