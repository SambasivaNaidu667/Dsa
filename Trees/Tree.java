package Trees;

import java.util.ArrayDeque;
import java.util.Map;
import java.util.Queue;
import java.util.TreeMap;

class Node {
    int data;
    Node left, right;

    Node(int data) {
        this.data = data;
        this.left = null;
        this.right = null;
    }
}

public class Tree {
    Node head;
    private int idx = -1;
    int diameter=0;

    Tree(int[] arr) {
        this.head = preBuildTree(arr);
    }

    public Node preBuildTree(int[] arr) {
        idx++;
        if (idx >= arr.length || arr[idx] == -1) {
            return null;
        }

        Node root = new Node(arr[idx]);
        root.left = preBuildTree(arr);
        root.right = preBuildTree(arr);

        return root;
    }
    //inorder traversal;
    void inOrder(Node root){

        if(root==null){
            return ;
        }

        inOrder(root.left);
        System.out.println(root.data);
        inOrder(root.right);
    }
    // post ordertraversal
    void postOrder(Node root){
        if(root==null){
            return;
        }

        postOrder(root.left);
        postOrder(root.right);
        System.out.println(root.data);
    }
    //height of the tree

    int height(Node root){
        if(root==null){
            return 0;
        }
        int leftHeight=height(root.left);
        int rigthHeigth=height(root.right);
        diameter = Math.max(diameter, leftHeight + rigthHeigth);

        return Math.max(leftHeight,rigthHeigth)+1;

    }
    //count of the nodes
    int countNodes(Node root){
        if(root==null){
            return 0;
        }
        int leftcount=countNodes(root.left);
        int rightcount=countNodes(root.right);
        return leftcount+rightcount+1;

    }
    // sum of the nodes
    int sumofNodes(Node root){
        if(root==null){
            return 0;
        }
        int leftsum=sumofNodes(root.left);
        int rightsum=sumofNodes(root.right);

        return leftsum+rightsum+root.data;
    }
    //check Identical for 2 trees
    boolean checkIdentical(Node root1, Node root2){
        if(root1==null || root2==null){
            return root1==root2;
        }

        boolean isLeftSame=checkIdentical(root1.left, root2.left);
        boolean isRightSame=checkIdentical(root1.right, root2.right);

        return isLeftSame && isRightSame && root1.data==root2.data;
    }
    //check Subtree
    boolean check_subTree(Node mainRoot,Node subRoot){
        if(subRoot==null){
            return true;
        }
        if(mainRoot==null){
            return false;
        }

        if(checkIdentical(mainRoot, subRoot)){
            return true;
        }
        return check_subTree(mainRoot.left, subRoot)
                || check_subTree(mainRoot.right, subRoot);

    }
    int diamter(Node root){
        if(root==null){
            return 0;
        }

        diameter = 0;
        height(root);
        return diameter;
    }
    //top view of binary tree
    void printTopView(Node root){
        if (root == null) return;
        Queue<Pair> q = new ArrayDeque<>();
        Map<Integer,Integer> m= new TreeMap<>();


        q.add(new Pair(root,0));

        while(q.size()>0){

            Pair front=q.poll();
            Node n=front.node;
            int hd=front.hd;

            if(!m.containsKey(hd)){
                 m.put(hd, n.data);
            }
            if(n.left!=null){
                q.add(new Pair(n.left,hd-1));
            }
            if(n.right!=null){
                q.add(new Pair(n.right,hd+1));
            }
        }
        for (int val : m.values()) {
        System.out.print(val + " ");
    }

    }
    void printKlevel(Node root,int k){
        if(root==null || k<=0){
            return ;
        }
        if(k==1){
            System.out.println(root.data);
            return;
        }
        printKlevel(root.left, k-1);
        printKlevel(root.right, k-1);

    }
    boolean Exist(Node root,Node x){
        if(root==null || x==null){
            return false;
        }
        if(root==x){
            return true;
        }
        return Exist(root.left,x) || Exist(root.right,x);

    }
    //
    Node lowestCommonAncestor(Node root,Node P,Node Q){
            if(!Exist(root,P) || !Exist(root,Q)){
                return null;
            }
            return findLowestCommonAncestor(root, P, Q);
    }

    private Node findLowestCommonAncestor(Node root,Node P,Node Q){
            if(root==null){
                return null;
            }
            if(root==P || root==Q){
                    return root;

            }

            Node leftLca=findLowestCommonAncestor(root.left, P, Q);
            Node RightLca=findLowestCommonAncestor(root.right, P, Q);

            if(leftLca!=null && RightLca!=null){
                return root;
            }
            else if(leftLca!=null){
                return leftLca;
            }
            else{
                return RightLca;
            }

    }

}
class Pair{
    Node node;
    int hd;

    Pair(Node node,int hd){
        this.node=node;
        this.hd=hd;
    }
}