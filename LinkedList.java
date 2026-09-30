public class LinkedList{

    private Node first;

    LinkedList(Node first){
        this.first = first;
    }

    LinkedList(){}

    public void setFirstNode(Node first){
        this.first = first;
    }

    public Node getFirstNode(){
        return first;
    }

    public void append(String data){
        this.first = appendRecursive(first, data);
    }

    private Node appendRecursive(Node node, String data){
        if (node != null){
            appendRecursive(node.getNext(), data);
            return node;
        }
        return new Node(data);
    }

    public void deletefirst(){
        this.first = deleteFirstRecursive(first);
    }

    private Node deleteFirstRecursive(Node node){
        if (node.getNext() != null){
            deleteFirstRecursive(node.getNext());
            return node.getNext();
        }
        return null;
    }

    public void deleteAll(){
        deleteAllRecursive(first);
    }

    private void deleteAllRecursive(Node node){
        if (node.getNext() != null){
            deleteAllRecursive(node.getNext());
            node = null;
        }
    }
}