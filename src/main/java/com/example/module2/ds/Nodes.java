package com.example.module2.ds;

public class Nodes  {

   public int data;
   public Nodes left;
   public Nodes right;

    public Nodes(int data){ this.data = data;}

    public static int sumValues(Nodes root){
        if(root == null){
            return 0;
        }
        return root.data + sumValues(root.left) + sumValues(root.right);

    }
    public static int valueOfLeft(Nodes root){
        if(root == null){
            return 0;
        }
        return root.data + valueOfLeft(root.left) + valueOfLeft(root.right);
    }

}
