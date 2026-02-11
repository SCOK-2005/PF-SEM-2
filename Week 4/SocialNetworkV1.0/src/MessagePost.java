public class MessagePost {

    private String author = "";
    private String message = "";
    private int likes = 0;


    public MessagePost (String author, String message) {

        this.author = author;
        this.message = message;

    }


    public String getAuthor() {
        return getAuthor();
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public int getLikes() {
        return likes;
    }

    public void setLikes(int likes) {
        this.likes = likes;
    }

    public String display() {

        String returnme= "";

        returnme += (author + "\n");

        if(!message.isEmpty()) {
            returnme += message + "\n";
        }

        if(likes > 0) {
            returnme += (" - " + likes + "likes \n");
        }else {
            returnme += "0 likes\n";
        }

        return returnme;

    }
}