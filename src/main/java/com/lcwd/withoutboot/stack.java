package com.lcwd.withoutboot;

import java.util.*;

public class stack {
    public static void main(String args[]){
//      ;
//        Stack<Integer> list=new Stack<>();
//        list.push(10);
//        //add
//        list.add(10);
//        list.add(20);
//        list.add(30);
//        System.out.println(list);
//        list.add(40);
//        System.out.println(list);
//        list.remove(0);
//        System.out.println(list);
//
//        //add
//        List<Integer> list2=new Stack<>();
//        list2.add(101);
//        list2.add(102);
//        list2.add(20);
//        list.addAll(list2);
//        System.out.println(list);
//        list.removeAll(list2);
//        System.out.println(list);
//        System.out.println(list.size());
//        System.out.println("printing list2 : " +list2);
//        list2.clear();
//        System.out.println(list2.size());
//
//
//        // i want to traverse list using iterator
//        Iterator<Integer> iterator= list.iterator();
//        while(iterator.hasNext()){
//            System.out.println("Element :" +iterator.next());
//        }
//
//        List<Integer> list3= new Stack<>();
//        list3.add(11);
//        list3.add(12);
//        list3.add(14);
//        System.out.println(list3.get(2)); //get
//        System.out.println("before set :"+list3);//set
//        list3.set(0,100);
//        System.out.println("after set :" +list3);
//        //toArray
//        Object[] arr =list3.toArray();
//        for(Object obj:arr){
//            System.out.println(obj);
//        }
//
//
//        //contains
//        System.out.println(list3.contains(10009));
//
//        list.add(60);
//        list.add(6);
//        System.out.println("Printing Entire List :" +list);
//        //sort
//        Collections.sort(list);
//        System.out.println("Printing Entire List:" +list);
//
//        //hw -> hoe can we sort nin desending order
//
//        //ArrayList<Integer> newList=(ArrayList<Integer>)list.clone();
//        //System.out.println("Printing Entire newList:"+newList);
//        System.out.println("Printing original list :"+list);
//        System.out.println(list.indexOf(40));
//
//
//
//
//
//
//method push()/pop()/peek()/search()/empty()
        Stack<Integer>st =new Stack<>();
        st.push(11);
        System.out.println(st);
        st.push(12);
        System.out.println(st);
        st.push(13);
        System.out.println(st);
        st.pop();
        System.out.println(st);
        System.out.println(st.peek());
        System.out.println(st.search(12));

    }
}
