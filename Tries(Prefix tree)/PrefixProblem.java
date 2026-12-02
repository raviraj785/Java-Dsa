public class PrefixProblem {
    class Node {
        Node [] children = new Node[26];
        boolean eow = false;
        int freq;

        public Node(){
            for(int i= 0; i <children.length ; i++){
                children[i] = null;
            }
            freq = 1;
        }

    }
    public static Node root = new Node();
    public static void Insert(String word){
        Node curr = root;
        for(int level = 0 ; level < word.length() ; level++){
            int idx = word.charAt(level) - 'a';
            if (curr.children [idx] == null ) {
                curr.children[idx] = new Node();
            }
            curr = curr.children[idx];
        }
        curr.eow = true;
    }
    public static void main(String[] args) {
        String arr[] = {"zebra" , "dog" , "duck" , "dove"};

    }
}
