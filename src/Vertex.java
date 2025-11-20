import java.util.*;

public class Vertex {
    String name;
    boolean explored;
    List<Edge> edges;
    boolean visited; // for DFS display method
    int vertexRep; //for adjacency matrix

    public Vertex(String name) {
        this.name = name;
        this.explored = false;
        this.edges = new ArrayList<>();
        this.visited = false;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public boolean isExplored() {
        return explored;
    }

    public void setExplored() {
        this.explored = true;
    }

    public List<Edge> getEdges() {
        return edges;
    }

    public void addEdge(Edge e) {

        edges.add(e);
    }

    public boolean isVisited() {
        return visited;
    }

    public void setVisited() {
        this.visited = true;
    }

    public int getVertexRep() {
        return vertexRep;
    }
    public void setVertexRep(int vertexRep) {
        this.vertexRep = vertexRep;
    }

}
