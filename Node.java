public class Node{

        private String data;
        private Node next;

        Node(String data){
            this.data = data;
            next = null;
        }

        Node(){}

        public void setData(String data){
            this.data = data;
        }

        public void setNode(Node node){
            this.next = node;
        }

        public String getData(){
            return data;
        }

        public Node getNext(){
            return next;
        }
    }
