import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

public class Vertex<T> {
    private T data;
    private Map<Vertex<T>, Double> adjacentVertices;

    public Vertex(T data) {
        this.data=data;
        adjacentVertices = new HashMap<>();
    }

    public boolean contains(T item) {
        return adjacentVertices.containsKey(new Vertex<>(item));
    }

    public List<T> adjacencyList(){
        List<T> list = new LinkedList<>();

        for (Vertex<T> item : adjacentVertices.keySet()) {
            list.add(item.getData());
        }
        return list;
    }

    public void addAdjacentVertex(Vertex<T> destination, double weight) {
        adjacentVertices.put(destination, weight);
    }

    public Map<Vertex<T>, Double> getAdjacentVertices() {
        return adjacentVertices;
    }

    public int getAdjacentVerticesCount() {
        return adjacentVertices.size();
    }

    public T getData() {
        return data;
    }


    @Override
    public boolean equals(Object o) {
        if (this == o) return true;

        if (o == null || getClass() != o.getClass()) return false;

        Vertex<?> vertex = (Vertex<?>) o;

        return data.equals(vertex.data);
    }

    @Override
    public int hashCode() {
        return data.hashCode();
    }



    // getters&setters constructors
    // equals
}
