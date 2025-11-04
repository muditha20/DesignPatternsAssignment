public class PrototypePatternDemo {
    public static void main(String[] args) {
    try {
        //Create the original document object
        Document originalDoc = new Document("Book A", "This is the original content");
        System.out.println("Original Doc : ");
        originalDoc.showDocument();

        //clone the original doc
        Document cloneDoc = (Document) originalDoc.clone();

        //Modify the clone contetnt
        cloneDoc.setContent("Modified document in original");

        System.out.println("After Clonneing and changing");
        System.out.println("Original Doc");
        originalDoc.showDocument();

        System.out.println("Cloned Doc");
        cloneDoc.showDocument();

    } catch (CloneNotSupportedException e){
        e.printStackTrace();
    }
    }
}

class Document implements Cloneable{ // clonning by implementing clonable class
    private String title;
    private String content;

    public Document(String title, String content){
        this.title = title;
        this.content = content;
    }

    //returns a copy of the current object
    @Override
    protected Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    public void setContent(String content) {
        this.content = content;
    }

    //method to display document details
    public void showDocument(){
        System.out.println("Title " + title);
        System.out.println("Content " + content);
        System.out.println("---------------------- ");

    }
}
