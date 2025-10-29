public class Past {
    public Page head;
    public Page tail;
    public Page currentPage;

    public Past(){
        this.head = null;
        this.tail = null;
        this.currentPage = null;
    }
    public void visitPage(String url){
        Page newPage = new Page(url);
        if(head == null){
            head = newPage;
            tail = newPage;
            currentPage = newPage;
            System.out.println("New page (First page): " + url);
            return;
        }
        else{
            tail.next = newPage;
            newPage.prev = tail;
            tail = newPage;
            currentPage = newPage;
            System.out.println("New visit: " + url);
        }
    }
    public void goBack(){
        if(currentPage == null){
            System.out.println("No page on the system.");
        } else if(currentPage != null){
            currentPage = currentPage.prev;
            System.out.println("-> Go to back " + currentPage.url);
        }else{
            System.out.println("Top of list reached");
        }
    }
    public void goNext(){
        if(currentPage == null){
            System.out.println("No page on the system.");
        } else if(currentPage != null){
            currentPage = currentPage.next;
            System.out.println("-> Go the next " + currentPage.url);
        }else{
            System.out.println("End of the list reached.");
        }
    }
    public void cleaningPast(String url){
        if(head == null){
            System.out.println("The list is empty.");
            return;
        }
        Page deletedPage = null;
        Page temp = head;
        while(temp != null) {
            if (temp.url.equals(url)) {
                deletedPage = temp;
                break;
            }
            temp = temp.next;
        }
        if(deletedPage == null){
            System.out.println("Warning: " + url + "didn't find on the past.");
            return;
        }

        System.out.println("-> deleting: " + deletedPage.url);

        if(deletedPage.prev != null){
                deletedPage.prev.next = deletedPage.next;
        }else{
            head = deletedPage.next;
        }
        if(deletedPage.next != null){
                deletedPage.next.prev = deletedPage.prev;
        } else{
            tail = deletedPage.prev;
        }
        if(deletedPage == currentPage){
            if(deletedPage.next != null){
                currentPage = deletedPage.next;
            }else if(deletedPage.prev != null){
                currentPage = deletedPage.next;
            }else{
                currentPage = null;
            }
            if(currentPage != null){
                System.out.println("-> new current page: " + currentPage.url);
            }else{
                System.out.println("All past is cleaning.");
            }

        }
        }

    public void printToList(){
        Page temp = this.head;
        if(temp == null){
            System.out.println("The list is empty.");
            return;
        }
           while(temp != null){
               System.out.println(temp.url);
               temp = temp.next;
            }

    }

}
