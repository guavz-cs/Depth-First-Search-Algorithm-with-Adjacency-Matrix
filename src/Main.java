import java.io.*;
import java.util.*;

public class Main {
    public static ArrayList<Vertex> vertices = new ArrayList<>();
    public static ArrayList<Edge> edges = new ArrayList<>();
    public static void main(String[] args) {
        System.out.println();
        System.out.println("----------Assignment 4: Depth First Search----------");
        System.out.println();
        createVertices();
        createEdges();
        Vertex root = findVertex("Main Gate");
        ArrayList<Vertex> path = new ArrayList<>();
        DepthFirstSearch(path, root);
        System.out.println("Order of the vertices visited during the DFS from the Main Gate: ");
        for(int i=0; i<path.size(); i++){
            if(i<path.size()-1){
                System.out.print(path.get(i).getName() + " -> ");
            } else {
                System.out.println(path.get(i).getName());
            }
        }
        System.out.println();
        System.out.println("----------DFS Tree----------");
        displayDFSTree(root, 0);
        System.out.println();
        System.out.println("----------Adjacency Matrix----------");
        System.out.println();
        createVertexAndEdgeRepresentatives();
        createAndDisplayAdjacencyMatrix();

    }

    public static void createAndDisplayAdjacencyMatrix(){
        Edge[][] adjacencyMatrix = new Edge[vertices.size()][vertices.size()];
        for(Edge e : edges){
            if(e.getType().equals("discovery")){
                int i = vertices.indexOf(e.getFrom());
                int j = vertices.indexOf(e.getTo());
                adjacencyMatrix[i][j] = e;
                adjacencyMatrix[j][i] = e;
            }
        }
        System.out.print("\t");
        for(Vertex v : vertices){
            System.out.print(v.getVertexRep() + "\t");
        }
        System.out.println();
        for(int i=0; i<vertices.size(); i++){
            System.out.print(vertices.get(i).getVertexRep() + "\t");
            for(int j=0; j<vertices.size(); j++){
                if(adjacencyMatrix[i][j] != null){
                    System.out.print(adjacencyMatrix[i][j].getEdgeRep() + "\t");
                } else{
                    System.out.print("- \t");
                }
            }
            System.out.println();
        }
    }

    /**
     * This method is for when creating the matrix so we dont use the full names of the vertices, it looks congested
     * when its like that.
     * the representative of each vertex is its position on the vertices arraylist. i.e. Main Gate is the first
     * vertex, its position is 0 and therefore its representative is 0.
     * for edges, the edge representation is just fromVertexRep - toVertexRep, i.e for the edge Main Gate to Visitor
     * Centre, the edge rep is 0-1
     */
    public static void createVertexAndEdgeRepresentatives(){
        for(Vertex v : vertices){
            v.setVertexRep(vertices.indexOf(v));
            //System.out.println(v.getName() + " " + v.getVertexRep());
        }

        for(Edge e : edges){
            String from, to;
            from = String.valueOf(e.getFrom().getVertexRep());
            to = String.valueOf(e.getTo().getVertexRep());
            e.setEdgeRep(from+"-" +to);
            //System.out.println(e.getFrom().getName()+" "+e.getTo().getName()+" "+e.getEdgeRep());
        }
    }

    /**
     *This method is slighlty modified to keep track of the order of the path taken by the DFS.
     * path keeps track of that order.
     */
    public static void DepthFirstSearch(ArrayList<Vertex> path, Vertex root) {
        root.setExplored();
        path.add(root);
        for(Edge e : root.getEdges()) {
            if(!e.isExplored()) {
                Vertex w = e.getOther(root);
                if(!w.isExplored()){
                    e.setType("discovery");
                    e.setExplored();
                    DepthFirstSearch(path, w);
                } else {
                    e.setType("back");
                    e.setExplored();
                }
            }
        }

    }

    public static void createVertices(){
        try {
            BufferedReader br = new BufferedReader(new FileReader("attractions.txt"));
            String line = br.readLine();
            while(line != null){
                String vertexName = line.trim();
                Vertex v = new Vertex(vertexName);
                vertices.add(v);
                line = br.readLine();
            }
            br.close();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }

    public static void createEdges(){
        try {
            BufferedReader br = new BufferedReader(new FileReader("paths.txt"));
            String line = br.readLine();
            while(line != null){
                String[] path = line.split(",");
                Vertex from = findVertex(path[0].trim());
                Vertex to = findVertex(path[1].trim());
                Edge e = new Edge(from, to);
                from.addEdge(e);
                to.addEdge(e);
                edges.add(e);
                line = br.readLine();
            }
            br.close();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }

    public static Vertex findVertex(String vertexName) {
        for(Vertex v : vertices) {
            if(v.getName().equals(vertexName)) {
                return v;
            }
        }
        return null;
    }

    // method recursively prints graph (tree) from given vertex (root)
    public static void displayDFSTree(Vertex v, int depth) {
        System.out.println("  ".repeat(depth) + "- " + v.getName());
        v.setVisited();
        for (Edge e : v.getEdges()) {
            if ("discovery".equals(e.getType())) {
                Vertex next = e.getOther(v);
                if (!next.isVisited()) {
                    displayDFSTree(next, depth + 1);
                }
            }
        }
    }
}