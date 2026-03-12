import java.util.*;

/* ---------------- DONOR MODEL ---------------- */

class Donor {
    String name;
    String blood;
    String hospital;
    int distance;

    Donor(String n,String b,String h,int d){
        name=n;
        blood=b;
        hospital=h;
        distance=d;
    }

    public String toString(){
        return name+" | "+blood+" | "+hospital+" | "+distance+"km";
    }
}

/* ---------------- LINKED LIST (ADT) ---------------- */

class Node{
    Donor data;
    Node next;

    Node(Donor d){
        data=d;
        next=null;
    }
}

class DonorList{

    Node head;

    void insert(Donor d){

        Node n=new Node(d);

        if(head==null){
            head=n;
            return;
        }

        Node temp=head;

        while(temp.next!=null)
            temp=temp.next;

        temp.next=n;
    }

    void display(){

        Node temp=head;

        while(temp!=null){
            System.out.println(temp.data);
            temp=temp.next;
        }
    }

    /* SEARCH DONOR BY BLOOD GROUP AND RADIUS */

    void searchBlood(String group,int radius){

        Node temp=head;
        boolean found=false;

        while(temp!=null){

            if(temp.data.blood.equalsIgnoreCase(group)
                    && temp.data.distance<=radius){

                System.out.println("Matching Donor Found:");
                System.out.println(temp.data);
                found=true;
            }

            temp=temp.next;
        }

        if(!found)
            System.out.println("No donors found in given radius.");
    }
}

/* ---------------- SORTING ---------------- */

class Sorting{

    static void bubble(int a[]){
        for(int i=0;i<a.length-1;i++)
            for(int j=0;j<a.length-i-1;j++)
                if(a[j]>a[j+1]){
                    int t=a[j];
                    a[j]=a[j+1];
                    a[j+1]=t;
                }
    }
}

/* ---------------- STACK ---------------- */

class StackExample{

    static boolean balance(String exp){

        Stack<Character> s=new Stack<>();

        for(char c:exp.toCharArray()){

            if(c=='(')
                s.push(c);

            if(c==')'){

                if(s.isEmpty())
                    return false;

                s.pop();
            }
        }

        return s.isEmpty();
    }

    static int prec(char c){

        if(c=='+'||c=='-') return 1;
        if(c=='*'||c=='/') return 2;
        return -1;
    }

    static String infixToPostfix(String exp){

        String result="";
        Stack<Character> s=new Stack<>();

        for(char c:exp.toCharArray()){

            if(Character.isLetterOrDigit(c))
                result+=c;

            else if(c=='(')
                s.push(c);

            else if(c==')'){

                while(!s.isEmpty() && s.peek()!='(')
                    result+=s.pop();

                if(!s.isEmpty())
                    s.pop();
            }

            else{

                while(!s.isEmpty() &&
                        prec(c)<=prec(s.peek()))
                    result+=s.pop();

                s.push(c);
            }
        }

        while(!s.isEmpty())
            result+=s.pop();

        return result;
    }
}

/* ---------------- QUEUE ---------------- */

class RequestQueue{

    Queue<String> q=new LinkedList<>();

    void add(String r){
        q.add(r);
    }

    void process(){

        if(!q.isEmpty())
            System.out.println("Processing Request: "+q.poll());
    }
}

/* ---------------- PRIORITY QUEUE ---------------- */

class DonorPriority{

    PriorityQueue<Donor> pq=
            new PriorityQueue<>(Comparator.comparingInt(d->d.distance));

    void add(Donor d){
        pq.add(d);
    }

    void nearest(){

        if(!pq.isEmpty())
            System.out.println("Nearest Donor: "+pq.poll());
    }
}

/* ---------------- HASHING ---------------- */

class HashSystem{

    HashMap<String,Donor> map=new HashMap<>();

    void add(Donor d){
        map.put(d.blood,d);
    }

    void find(String blood){

        Donor d=map.get(blood);

        if(d!=null)
            System.out.println("Hash Search Result: "+d);
    }
}

/* ---------------- MAIN PROGRAM ---------------- */

public class BloodDonorSystem{

    public static void main(String args[]){

        Scanner sc=new Scanner(System.in);

        System.out.println("Blood Donor Finder System\n");

        DonorList list=new DonorList();

        list.insert(new Donor("Ravi","O+","City Hospital",5));
        list.insert(new Donor("Ajay","A+","Apollo",8));
        list.insert(new Donor("Kiran","B+","Care Hospital",3));

        System.out.println("All Donors:");
        list.display();

        /* PATIENT INPUT */

        System.out.println("\nEnter Patient Name:");
        String patient=sc.nextLine();

        System.out.println("Enter Required Blood Group:");
        String blood=sc.nextLine();

        System.out.println("Enter Search Radius (km):");
        int radius=sc.nextInt();

        System.out.println("\nSearching donors for "+patient+"...\n");

        list.searchBlood(blood,radius);

        /* QUEUE */

        RequestQueue rq=new RequestQueue();
        rq.add("Emergency Request for "+blood);
        rq.process();

        /* PRIORITY QUEUE */

        DonorPriority dp=new DonorPriority();
        dp.add(new Donor("Ravi","O+","City",5));
        dp.add(new Donor("Kiran","O+","City",2));
        dp.nearest();

        /* HASH */

        HashSystem hs=new HashSystem();
        hs.add(new Donor("Ajay","A+","Apollo",8));
        hs.find("A+");

        /* STACK */

        System.out.println("\nBalanced Symbols: "+
                StackExample.balance("(a+b)"));

        System.out.println("Postfix Expression: "+
                StackExample.infixToPostfix("A+B*C"));

        /* SORTING */

        int arr[]={5,2,9,1,3};

        Sorting.bubble(arr);

        System.out.println("\nSorted Distances:");

        for(int i:arr)
            System.out.print(i+" ");
    }
}