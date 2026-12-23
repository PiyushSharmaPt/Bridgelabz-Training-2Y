import java.time.LocalDateTime;
import java.util.*;

/*
 * Linked-list assignment solutions.
 * Compile: javac LinkedListSolutions.java
 * Run:     java LinkedListSolutions
 */
public class LinkedListSolutions {

    // 1. Singly linked list: Student records
    static class StudentList {
        static class Node {
            int roll, age; String name, grade; Node next;
            Node(int r, String n, int a, String g) {
                roll=r; name=n; age=a; grade=g;
            }
        }
        Node head;

        void addFirst(int r, String n, int a, String g) {
            Node x=new Node(r,n,a,g); x.next=head; head=x;
        }
        void addLast(int r, String n, int a, String g) {
            Node x=new Node(r,n,a,g);
            if(head==null){head=x; return;}
            Node t=head; while(t.next!=null)t=t.next; t.next=x;
        }
        boolean addAt(int pos,int r,String n,int a,String g) {
            if(pos<1)return false;
            if(pos==1){addFirst(r,n,a,g);return true;}
            Node t=head;
            for(int i=1;t!=null && i<pos-1;i++)t=t.next;
            if(t==null)return false;
            Node x=new Node(r,n,a,g); x.next=t.next; t.next=x; return true;
        }
        boolean delete(int roll) {
            if(head==null)return false;
            if(head.roll==roll){head=head.next;return true;}
            Node t=head;
            while(t.next!=null && t.next.roll!=roll)t=t.next;
            if(t.next==null)return false;
            t.next=t.next.next; return true;
        }
        Node search(int roll) {
            for(Node t=head;t!=null;t=t.next)if(t.roll==roll)return t;
            return null;
        }
        boolean updateGrade(int roll,String grade) {
            Node x=search(roll); if(x==null)return false;
            x.grade=grade; return true;
        }
        void display() {
            for(Node t=head;t!=null;t=t.next)
                System.out.println(t.roll+" | "+t.name+" | "+t.age+" | "+t.grade);
        }
    }

    // 2. Doubly linked list: Movie records
    static class MovieList {
        static class Node {
            String title,director; int year; double rating; Node prev,next;
            Node(String t,String d,int y,double r){title=t;director=d;year=y;rating=r;}
        }
        Node head,tail;
        void addFirst(String t,String d,int y,double r) {
            Node x=new Node(t,d,y,r); x.next=head;
            if(head!=null)head.prev=x; else tail=x; head=x;
        }
        void addLast(String t,String d,int y,double r) {
            Node x=new Node(t,d,y,r); x.prev=tail;
            if(tail!=null)tail.next=x; else head=x; tail=x;
        }
        boolean addAt(int p,String t,String d,int y,double r) {
            if(p<1)return false; if(p==1){addFirst(t,d,y,r);return true;}
            Node cur=head; for(int i=1;cur!=null && i<p;i++)cur=cur.next;
            if(cur==null){if(p==size()+1){addLast(t,d,y,r);return true;}return false;}
            Node x=new Node(t,d,y,r); x.prev=cur.prev; x.next=cur;
            cur.prev.next=x; cur.prev=x; return true;
        }
        int size(){int n=0;for(Node x=head;x!=null;x=x.next)n++;return n;}
        boolean remove(String title) {
            for(Node x=head;x!=null;x=x.next)if(x.title.equalsIgnoreCase(title)){
                if(x.prev!=null)x.prev.next=x.next;else head=x.next;
                if(x.next!=null)x.next.prev=x.prev;else tail=x.prev;
                return true;
            } return false;
        }
        void searchDirector(String director) {
            for(Node x=head;x!=null;x=x.next)
                if(x.director.equalsIgnoreCase(director))print(x);
        }
        void searchRating(double rating) {
            for(Node x=head;x!=null;x=x.next)if(x.rating==rating)print(x);
        }
        boolean updateRating(String title,double rating) {
            for(Node x=head;x!=null;x=x.next)if(x.title.equalsIgnoreCase(title)){x.rating=rating;return true;}
            return false;
        }
        void forward(){for(Node x=head;x!=null;x=x.next)print(x);}
        void reverse(){for(Node x=tail;x!=null;x=x.prev)print(x);}
        static void print(Node x){System.out.println(x.title+" | "+x.director+" | "+x.year+" | "+x.rating);}
    }

    // 3. Circular linked list: Task scheduler
    static class TaskList {
        static class Node {
            int id,priority; String name,due; Node next;
            Node(int i,String n,int p,String d){id=i;name=n;priority=p;due=d;}
        }
        Node head,tail,current;
        void addFirst(int id,String name,int priority,String due) {
            Node x=new Node(id,name,priority,due);
            if(head==null){head=tail=x;x.next=x;}
            else{x.next=head;head=x;tail.next=head;}
            if(current==null)current=head;
        }
        void addLast(int id,String name,int priority,String due) {
            if(head==null){addFirst(id,name,priority,due);return;}
            Node x=new Node(id,name,priority,due);x.next=head;tail.next=x;tail=x;
        }
        boolean addAt(int p,int id,String name,int priority,String due) {
            if(p<1)return false;if(p==1){addFirst(id,name,priority,due);return true;}
            if(head==null)return false;
            Node prev=head;for(int i=1;i<p-1 && prev!=tail;i++)prev=prev.next;
            if(p>size()+1)return false;
            Node x=new Node(id,name,priority,due);x.next=prev.next;prev.next=x;
            if(prev==tail)tail=x;tail.next=head;return true;
        }
        int size(){if(head==null)return 0;int n=0;Node x=head;do{n++;x=x.next;}while(x!=head);return n;}
        boolean remove(int id) {
            if(head==null)return false;
            Node cur=head,prev=tail;
            do {
                if(cur.id==id) {
                    if(cur==head && cur==tail){head=tail=current=null;return true;}
                    prev.next=cur.next;
                    if(cur==head)head=cur.next;
                    if(cur==tail)tail=prev;
                    tail.next=head;
                    if(current==cur)current=cur.next;
                    return true;
                }
                prev=cur;cur=cur.next;
            } while(cur!=head);
            return false;
        }
        void viewCurrent(){if(current==null)System.out.println("No tasks");else print(current);}
        void moveNext(){if(current!=null)current=current.next;}
        void display(){if(head==null){System.out.println("No tasks");return;}Node x=head;do{print(x);x=x.next;}while(x!=head);}
        void searchPriority(int p){if(head==null)return;Node x=head;do{if(x.priority==p)print(x);x=x.next;}while(x!=head);}
        static void print(Node x){System.out.println(x.id+" | "+x.name+" | priority "+x.priority+" | "+x.due);}
    }

    // 4. Singly linked list: Inventory
    static class Inventory {
        static class Node {
            String name;int id,quantity;double price;Node next;
            Node(String n,int i,int q,double p){name=n;id=i;quantity=q;price=p;}
        }
        Node head;
        void addFirst(String n,int id,int q,double p){Node x=new Node(n,id,q,p);x.next=head;head=x;}
        void addLast(String n,int id,int q,double p){
            Node x=new Node(n,id,q,p);if(head==null){head=x;return;}
            Node t=head;while(t.next!=null)t=t.next;t.next=x;
        }
        boolean addAt(int pos,String n,int id,int q,double p){
            if(pos<1)return false;if(pos==1){addFirst(n,id,q,p);return true;}
            Node t=head;for(int i=1;t!=null&&i<pos-1;i++)t=t.next;
            if(t==null)return false;Node x=new Node(n,id,q,p);x.next=t.next;t.next=x;return true;
        }
        boolean remove(int id){
            if(head==null)return false;if(head.id==id){head=head.next;return true;}
            Node t=head;while(t.next!=null&&t.next.id!=id)t=t.next;
            if(t.next==null)return false;t.next=t.next.next;return true;
        }
        boolean updateQuantity(int id,int q){Node x=findId(id);if(x==null)return false;x.quantity=q;return true;}
        Node findId(int id){for(Node x=head;x!=null;x=x.next)if(x.id==id)return x;return null;}
        void searchName(String name){for(Node x=head;x!=null;x=x.next)if(x.name.equalsIgnoreCase(name))print(x);}
        double totalValue(){double sum=0;for(Node x=head;x!=null;x=x.next)sum+=x.price*x.quantity;return sum;}
        void sortByName(boolean ascending){sort((a,b)->a.name.compareToIgnoreCase(b.name),ascending);}
        void sortByPrice(boolean ascending){sort((a,b)->Double.compare(a.price,b.price),ascending);}
        interface Compare {int compare(Node a,Node b);}
        void sort(Compare cmp,boolean asc){
            for(Node a=head;a!=null;a=a.next)for(Node b=a.next;b!=null;b=b.next){
                int c=cmp.compare(a,b);if((asc&&c>0)||(!asc&&c<0)){
                    String n=a.name;a.name=b.name;b.name=n;
                    int id=a.id;a.id=b.id;b.id=id;
                    int q=a.quantity;a.quantity=b.quantity;b.quantity=q;
                    double p=a.price;a.price=b.price;b.price=p;
                }
            }
        }
        void display(){for(Node x=head;x!=null;x=x.next)print(x);}
        static void print(Node x){System.out.println(x.id+" | "+x.name+" | qty "+x.quantity+" | price "+x.price);}
    }

    // 5. Doubly linked list: Library
    static class Library {
        static class Node {
            String title,author,genre;int id;boolean available;Node prev,next;
            Node(String t,String a,String g,int i,boolean av){title=t;author=a;genre=g;id=i;available=av;}
        }
        Node head,tail;
        void addFirst(String t,String a,String g,int id,boolean av){
            Node x=new Node(t,a,g,id,av);x.next=head;if(head!=null)head.prev=x;else tail=x;head=x;
        }
        void addLast(String t,String a,String g,int id,boolean av){
            Node x=new Node(t,a,g,id,av);x.prev=tail;if(tail!=null)tail.next=x;else head=x;tail=x;
        }
        boolean addAt(int p,String t,String a,String g,int id,boolean av){
            if(p<1)return false;if(p==1){addFirst(t,a,g,id,av);return true;}
            Node cur=head;for(int i=1;cur!=null&&i<p;i++)cur=cur.next;
            if(cur==null){if(p==count()+1){addLast(t,a,g,id,av);return true;}return false;}
            Node x=new Node(t,a,g,id,av);x.prev=cur.prev;x.next=cur;cur.prev.next=x;cur.prev=x;return true;
        }
        boolean remove(int id){
            for(Node x=head;x!=null;x=x.next)if(x.id==id){
                if(x.prev==null)head=x.next;else x.prev.next=x.next;
                if(x.next==null)tail=x.prev;else x.next.prev=x.prev;return true;
            }return false;
        }
        void searchTitle(String s){for(Node x=head;x!=null;x=x.next)if(x.title.equalsIgnoreCase(s))print(x);}
        void searchAuthor(String s){for(Node x=head;x!=null;x=x.next)if(x.author.equalsIgnoreCase(s))print(x);}
        boolean updateAvailability(int id,boolean av){for(Node x=head;x!=null;x=x.next)if(x.id==id){x.available=av;return true;}return false;}
        int count(){int n=0;for(Node x=head;x!=null;x=x.next)n++;return n;}
        void forward(){for(Node x=head;x!=null;x=x.next)print(x);}
        void reverse(){for(Node x=tail;x!=null;x=x.prev)print(x);}
        static void print(Node x){System.out.println(x.id+" | "+x.title+" | "+x.author+" | "+x.genre+" | "+(x.available?"Available":"Issued"));}
    }

    // 6. Circular linked list: Round Robin CPU scheduling (all arrivals = 0)
    static class RoundRobin {
        static class Process {int id,burst,remaining,completion;Process next;Process(int i,int b){id=i;burst=b;remaining=b;}}
        Process head,tail;
        void add(int id,int burst){
            Process x=new Process(id,burst);
            if(head==null){head=tail=x;x.next=x;}else{x.next=head;tail.next=x;tail=x;}
        }
        void display(){if(head==null){System.out.println("Queue empty");return;}Process x=head;do{System.out.print("P"+x.id+"("+x.remaining+") ");x=x.next;}while(x!=head);System.out.println();}
        void run(int quantum){
            if(quantum<=0)throw new IllegalArgumentException("Time quantum must be positive");
            int time=0;Map<Integer,Process> done=new LinkedHashMap<>();
            while(head!=null){
                Process prev=tail,cur=head;
                do {
                    int used=Math.min(quantum,cur.remaining);cur.remaining-=used;time+=used;
                    if(cur.remaining==0){
                        cur.completion=time;done.put(cur.id,cur);
                        if(cur==head&&cur==tail){head=tail=null;break;}
                        prev.next=cur.next;
                        if(cur==head)head=cur.next;
                        if(cur==tail)tail=prev;
                        tail.next=head;
                        cur=prev.next;
                    } else {prev=cur;cur=cur.next;}
                    break; // one process gets one time slice per outer iteration
                } while(head!=null);
                display();
            }
            double wait=0,tat=0;
            for(Process p:done.values()){
                int turnaround=p.completion;int waiting=turnaround-p.burst;
                wait+=waiting;tat+=turnaround;
                System.out.println("P"+p.id+": Burst="+p.burst+", Completion="+p.completion+
                        ", Waiting="+waiting+", Turnaround="+turnaround);
            }
            if(!done.isEmpty()){
                System.out.println("Average waiting time = "+wait/done.size());
                System.out.println("Average turnaround time = "+tat/done.size());
            }
        }
    }

    // 7. Singly linked list: users; HashSet holds each user's friend IDs
    static class SocialNetwork {
        static class User {int id,age;String name;Set<Integer> friends=new HashSet<>();User next;
            User(int i,String n,int a){id=i;name=n;age=a;}}
        User head;
        void addUser(int id,String name,int age){User x=new User(id,name,age);x.next=head;head=x;}
        User find(int id){for(User x=head;x!=null;x=x.next)if(x.id==id)return x;return null;}
        User findName(String name){for(User x=head;x!=null;x=x.next)if(x.name.equalsIgnoreCase(name))return x;return null;}
        boolean addFriend(int a,int b){User x=find(a),y=find(b);if(x==null||y==null||a==b)return false;x.friends.add(b);y.friends.add(a);return true;}
        boolean removeFriend(int a,int b){User x=find(a),y=find(b);if(x==null||y==null)return false;x.friends.remove(b);y.friends.remove(a);return true;}
        Set<Integer> mutual(int a,int b){User x=find(a),y=find(b);if(x==null||y==null)return Collections.emptySet();
            Set<Integer> result=new HashSet<>(x.friends);result.retainAll(y.friends);return result;}
        void displayFriends(int id){User x=find(id);if(x==null){System.out.println("User not found");return;}
            System.out.println(x.name+"'s friends: "+x.friends);}
        int friendCount(int id){User x=find(id);return x==null?-1:x.friends.size();}
    }

    // 8. Doubly linked list: text editor history, maximum 10 states
    static class TextHistory {
        static class Node {String text;Node prev,next;Node(String s){text=s;}}
        Node head,tail,current;int size=0;final int limit=10;
        void addState(String text){
            if(current==null){head=tail=current=new Node(text);size=1;return;}
            Node x=current.next;
            while(x!=null){Node next=x.next;x.prev=x.next=null;x=next;}
            current.next=null;tail=current;
            Node fresh=new Node(text);fresh.prev=current;current.next=fresh;current=tail=fresh;size++;
            while(size>limit){head=head.next;head.prev=null;size--;}
        }
        boolean undo(){if(current==null||current.prev==null)return false;current=current.prev;return true;}
        boolean redo(){if(current==null||current.next==null)return false;current=current.next;return true;}
        void show(){System.out.println(current==null?"(empty history)":current.text);}
    }

    // 9. Circular linked list: ticket reservations
    static class TicketList {
        static class Ticket {int id,seat;String customer,movie;LocalDateTime time;Ticket next;
            Ticket(int i,String c,String m,int s){id=i;customer=c;movie=m;seat=s;time=LocalDateTime.now();}}
        Ticket head,tail;
        void add(int id,String customer,String movie,int seat){
            Ticket x=new Ticket(id,customer,movie,seat);
            if(head==null){head=tail=x;x.next=x;}else{x.next=head;tail.next=x;tail=x;}
        }
        boolean remove(int id){
            if(head==null)return false;Ticket cur=head,prev=tail;
            do{if(cur.id==id){
                if(cur==head&&cur==tail){head=tail=null;return true;}
                prev.next=cur.next;if(cur==head)head=cur.next;if(cur==tail)tail=prev;tail.next=head;return true;
            }prev=cur;cur=cur.next;}while(cur!=head);return false;
        }
        void display(){if(head==null){System.out.println("No bookings");return;}Ticket x=head;do{print(x);x=x.next;}while(x!=head);}
        void searchCustomer(String s){search(s,true);}
        void searchMovie(String s){search(s,false);}
        void search(String s,boolean byCustomer){if(head==null)return;Ticket x=head;do{
            if((byCustomer?x.customer:x.movie).equalsIgnoreCase(s))print(x);x=x.next;
        }while(x!=head);}
        int count(){if(head==null)return 0;int n=0;Ticket x=head;do{n++;x=x.next;}while(x!=head);return n;}
        static void print(Ticket x){System.out.println(x.id+" | "+x.customer+" | "+x.movie+" | seat "+x.seat+" | "+x.time);}
    }

    public static void main(String[] args) {
        System.out.println("1. Students");
        StudentList students=new StudentList();
        students.addLast(1,"Aman",19,"A");students.addFirst(2,"Riya",18,"B");
        students.updateGrade(1,"A+");students.display();

        System.out.println("\n2. Movies");
        MovieList movies=new MovieList();
        movies.addLast("Dangal","Nitesh Tiwari",2016,8.3);
        movies.addFirst("3 Idiots","Rajkumar Hirani",2009,8.4);
        movies.forward();System.out.println("Reverse:");movies.reverse();

        System.out.println("\n3. Tasks");
        TaskList tasks=new TaskList();
        tasks.addLast(10,"Assignment",2,"2026-12-25");
        tasks.addLast(11,"Project",1,"2026-12-30");
        tasks.display();tasks.viewCurrent();tasks.moveNext();tasks.viewCurrent();

        System.out.println("\n4. Inventory");
        Inventory inventory=new Inventory();
        inventory.addLast("Mouse",1,5,400);inventory.addLast("Keyboard",2,3,800);
        inventory.display();System.out.println("Total value = "+inventory.totalValue());

        System.out.println("\n5. Library");
        Library library=new Library();
        library.addLast("Wings of Fire","A.P.J. Abdul Kalam","Biography",101,true);
        library.addLast("1984","George Orwell","Fiction",102,false);
        library.forward();System.out.println("Book count = "+library.count());

        System.out.println("\n6. Round Robin");
        RoundRobin rr=new RoundRobin();rr.add(1,5);rr.add(2,3);rr.add(3,1);rr.run(2);

        System.out.println("\n7. Social network");
        SocialNetwork social=new SocialNetwork();
        social.addUser(1,"Asha",20);social.addUser(2,"Dev",21);social.addUser(3,"Kabir",20);
        social.addFriend(1,2);social.addFriend(1,3);social.addFriend(2,3);
        social.displayFriends(1);System.out.println("Mutual friends of 1 and 2: "+social.mutual(1,2));

        System.out.println("\n8. Text history");
        TextHistory history=new TextHistory();
        history.addState("Hello");history.addState("Hello world");history.undo();history.show();
        history.redo();history.show();

        System.out.println("\n9. Tickets");
        TicketList tickets=new TicketList();
        tickets.add(501,"Aarav","Interstellar",12);tickets.add(502,"Meera","Inception",8);
        tickets.display();System.out.println("Total bookings = "+tickets.count());
    }
}
