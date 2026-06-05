package repository;

import entity.Like;
import entity.Post;
import entity.User;
import enums.UserRole;
import utils.Util;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class TwitterRepository {
    private ArrayList<User>userList=new ArrayList<>();
    private LinkedList<Post> postList=new LinkedList<>();

    private LinkedList<Like>likeList=new LinkedList<>();

    public void saveUser( User user){
        userList.add(user);
    }

    public void savePost( Post post){
        postList.add(post);
    }
    public void saveLike(Like like){
        likeList.add(like);
    }


    public  User getUserByUsername ( String username){
        for (User user :userList){
            if (user.getUsername().equals(username)){
                return user;
            }
        }
        return null;
    }


    public User  getUserById( int id){
        for (User user: userList){
            if ( user.getId()==id){
                return user;
            }
        }
        return null ;
    }

    public List<Post> getAllPost() {
        return postList;
    }

    public List<Like> getAlllikes(){
        return  likeList;
    }

    public Post getPostId(int id) {
        for (Post post: postList){
            if (post.getId()==id){
                return post;
            }
        }
        return null;
    }


    {
        userList.add(new User(Util.userId++," Ali Aliyev","Ali","cat" , UserRole.USER) );
        userList.add(new User(Util.userId++," Vali Valiyev","Vali","dog" , UserRole.ADMIN) );
    }




}
