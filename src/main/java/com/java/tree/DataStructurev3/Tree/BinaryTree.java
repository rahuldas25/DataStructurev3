package com.java.tree.DataStructurev3.Tree;

import java.util.Scanner;

class BinaryTree {
    public BinaryTree(){

    }
    private static class Node{
        int value;
        Node left;
        Node right;

        public Node(int value){
            this.value=value;
        }
    }
    private Node root;
    //insert element

    public void insert(Scanner sc){
        System.out.println("Enter The root Node: ");
        int value=sc.nextInt();
        root=new Node(value);
        insert(sc,root);
    }
    private void insert(Scanner sc,Node root){
        System.out.println("Do you Enter the value of left Node: "+root.value);
        boolean left=sc.nextBoolean();
        if (left){
            System.out.println("Enter the left value:"+root.value);
            int value=sc.nextInt();
            root.left=new Node(value);
            insert(sc,root.left);
        }
        System.out.println("Do you Enter the value of right node: "+root.value);
        boolean right=sc.nextBoolean();
        if (right){
            System.out.println("Enter the right value: "+root.value);
            int value=sc.nextInt();
            root.right=new Node(value);
            insert(sc,root.right);
        }
    }

    public void Display(){
        Display(this.root,"");
    }
    private void Display(Node root,String indent){
        if (root==null){
            return;
        }
        System.out.println(indent+root.value);
        Display(root.left,indent+"\t");
        Display(root.right,indent+"\t");
    }
    public void PreOrder(){
        PreOrder(this.root);
    }
    private void PreOrder(Node root){
        if (root==null){
            return;
        }
        System.out.print(root.value+",");
        PreOrder(root.left);
        PreOrder(root.right);
    }
    public void inOrder(){
        inOrder(this.root);
    }
    private void inOrder(Node root){
        if (root==null){
            return;
        }
        inOrder(root.left);
        System.out.print(root.value+",");
        inOrder(root.right);
    }
    public void postOrder(){
        postOrder(this.root);
    }
    private void postOrder(Node root){
        if (root==null){
            return;
        }
        postOrder(root.left);
        postOrder(root.right);
        System.out.print(root.value+",");
    }

}

