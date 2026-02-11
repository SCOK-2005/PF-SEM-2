import java.util.ArrayList;

public class NewsFeed {

    private ArrayList<MessagePost> posts;


    public NewsFeed() {
        posts = new ArrayList<>();
    }

    public boolean addPost(MessagePost post) {
        return posts.add(post);
    }

    public String show () {

        if(posts.isEmpty()) {
            return "no posts";
        }

        String returnme = "";

        for(int i = 0; i < posts.size(); i++) {
            returnme += "post " + i + "\n";
            returnme += posts.get(i).display();
            returnme += "\n";
        }

        return returnme;
    }


}
