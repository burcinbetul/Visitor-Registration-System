public class Page {
    public String url;
    public Page next;
    public Page prev;

    public Page(String url){
        this.next = null;
        this.prev = null;
        this.url = url;
    }

}
