package service;

import dto.UserDTO;
import entity.Like;
import entity.Post;
import entity.User;
import enums.Status;
import enums.UserRole;
import repository.TwitterRepository;
import utils.Util;

import java.util.List;

public class TwitterService {

    private final TwitterRepository repository=new TwitterRepository();

    public boolean regisration(UserDTO dto){

         User test= repository.getUserByUsername(dto.username());
         if ( test != null) return false;


        User user=new User(Util.userId++, dto.fullName(),dto.username(),dto.password(),UserRole.USER);

        repository.saveUser(user);
        return  true;
    }

    public UserRole login(String username, String password) {
       User user= repository.getUserByUsername(username);
       if ( user==null)return null;
       if (!user.getPassword().equals(password))return null;
       Util.currentUserId =user.getId();
       return user.getRole();
    }

    public boolean createPost(String title, String content) {

        User user = repository.getUserById( Util.currentUserId);
        if ( user.getStatus().equals(Status.BLOCK))return false;

        Post post= new Post(Util.postId++,title,content,Util.currentUserId);
        repository.savePost(post);
        return false;
    }

    public List<Post> getallPost() {
        return repository.getAllPost();
    }

    public Post getPostById( int id){
        return repository.getPostId(id);
    }

    public User getUserById(int id){
    return repository.getUserById(id);
    }

    public void createLik(int currentUserId, int postId) {
        Like like =new Like(currentUserId, postId);
        repository.saveLike(like);
    }

    public int getlikeCount(int postId) {
        int count =0;

        List<Like>list= repository.getAlllikes();
        for (Like like : list) {
            if (like.getPostId()==postId)count++;
        }
        return count;
    }

    public void createView(int currentUserId, int postId) {

    }
}
