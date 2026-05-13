
package Design;
class Node{
    public String data;
    public Node next;
    public Node back;

    public Node(String data){
        this.data=data;
        this.next=null;
        this.back=null;
    }
    public Node(String data,Node next,Node back){
        this.data=data;
        this.next=next;
        this.back=back;
    }
}
class BrowserHistory {
    Node currentPage;

    public BrowserHistory(String homePage) {
        currentPage= new Node(homePage);
    }

    public void visit(String url) {
        Node newNode= new Node(url);
        currentPage.next= newNode;
        newNode.back=currentPage;
        currentPage=newNode;
    }

    public String back(int steps) {
        while(currentPage.back!=null && steps>0){
            currentPage=currentPage.back;
            steps--;
        }
        return currentPage.data;

    }

    public String forward(int steps) {
        while(currentPage.next!=null && steps>0){
            currentPage=currentPage.next;
            steps--;
        }
        return currentPage.data;

    }
}

public class Design_Med_1472_Design_Browser_History {
    public static void main(String[] args) {

    }
}
