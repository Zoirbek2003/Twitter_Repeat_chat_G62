package entity;

public class Like {

    private int userId;
    private int PostId;

    public Like(int userId, int postId) {
        this.userId = userId;
        PostId = postId;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public int getPostId() {
        return PostId;
    }

    public void setPostId(int postId) {
        PostId = postId;
    }
}
