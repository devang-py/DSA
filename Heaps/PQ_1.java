import java.util.*;

public class PQ_1{
    static class Student implements Comparable<Student>{
        String name;
        int rank;

        public Student(String name , int rank){
            this.name=name;
            this.rank=rank;
        }

        @Override
        public int compareTo(Student s2){
            return this.rank-s2.rank;
        }
    }
    public static void main(String[] args) {
        PriorityQueue<Student> pq = new PriorityQueue<>();//Comparator.reverseOrder() to reverse the priority order 
        pq.add(new Student("A", 5));
        pq.add(new Student("B", 3));
        pq.add(new Student("E", 1));
        pq.add(new Student("C", 2));
        pq.add(new Student("D", 45));

        //add() -> O(logn) because adds by comparing priority rank
        //remove() -> O(logn)
        //pee() -> O(1)

        while(!pq.isEmpty()){
            Student temp = pq.peek();
            pq.remove();
            System.out.println(temp.name + " -> " + temp.rank);
        }
    }
}