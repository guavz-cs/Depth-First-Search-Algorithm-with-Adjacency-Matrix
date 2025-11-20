public class Edge {
    Vertex from;
    Vertex to;
    boolean isExplored;
    String type; // "discovery" or "back"
    String edgeRep;

    public Edge(Vertex from, Vertex to) {
        this.from = from;
        this.to = to;
        this.isExplored = false;
    }

    public Vertex getOther(Vertex current) {
        if (current == from)
            return to;
        else
            return from;
    }

    public Vertex getFrom() {
        return from;
    }

    public void setFrom(Vertex from) {
        this.from = from;
    }

    public Vertex getTo() {
        return to;
    }

    public void setTo(Vertex to) {
        this.to = to;
    }

    public boolean isExplored() {
        return isExplored;
    }

    public void setExplored() {
        isExplored = true;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getEdgeRep() {
        return edgeRep;
    }
    public void setEdgeRep(String edgeRep) {
        this.edgeRep = edgeRep;
    }
}
