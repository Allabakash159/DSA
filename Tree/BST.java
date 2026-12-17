// Yet to code

class Node{
    Node root;
    Node left;
    Node right;
    int val;

    Node(int val){
        this.val=val;
    }

    
}

class Main {
    public static void main(String[] args) {
        Scaner sc =  new Scanner(System.in);
        System.out.println("Do you want to create a binary search tree (y | n) :");
        char c = sc.next().charAt();
        if(c=='y'){
            Node n = BST();
        }
    }

    public static Node BST(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a value");
        int temp = sc.nextInt();
        if(root.val==null){
            root.val=temp;
        }else if(root.val<temp){
            left.val=temp;
        }else {
            right.val=temp;
        }
    }
}
