package controller;

import dto.UserDTO;
import entity.Post;
import entity.User;
import enums.UserRole;
import service.TwitterService;
import utils.Util;

import java.util.List;

import static utils.Util.*;

public class TwitterController {

    private final  TwitterService service=new TwitterService();

    public void start() {
        while (true) {
            System.out.println("""
                    1. Login
                    2. Regisration
                    0. Exit""");
            int menu= getInt(" Coose one");
            switch (menu){
                case 1-> login();
                case 2-> regisration();
                case 0-> {return;}
            }
        }
    }

    public void login(){
        String username=getStr(" Enter username");
        String password=getStr(" Enter password");
        UserRole role= service.login( username,password);//null
        if ( role == null){
            System.out.println( "wrong");
        }
        else if (role.equals(UserRole.USER)){
             userMenu();
        } else if (role.equals(UserRole.ADMIN)) {
//            adminMenu();
        }
    }

    public void regisration(){
    String fuulName= getStr(" Enter your full name");
    String username=getStr(" Create username");
    String password=getStr(" Create password");

        UserDTO  dto =new UserDTO( fuulName,username,password);

     boolean res=service.regisration( dto);

     if (res) System.out.println(" Succesfully registered");
     else System.out.println(" Username error");
    }


    //--------------User Menu________________

    public void userMenu(){
        while (true){
            System.out.println("""
                    1. Add Post
                    2. Show my post
                    3. Show global posts
                    4. Delete psot
                    5. Update Post
                    0. Log out""");

            int menu= getInt(" Choos one");
            switch (menu){
                case 1-> addPost();
                case 2-> showPost();
                case 3-> showGlobalPost();
                case 0-> {}
            }
        }
    }

    private void showGlobalPost() {

    }

    private void showPost() {
        List<Post> list = service.getallPost();
        System.out.println(" ________Posts________");
        for (Post post : list) {
            System.out.println(post);
        }
        System.out.println("________________");

        int postId= getInt(" coose one By id ");
        Post post= service.getPostById(postId);

        // View count
        int likeCount=service.getlikeCount(postId);
        // commment


        System.out.println(" __________"+service.getUserById(post.getUserId()).getUsername()+"______");
        System.out.println("Title"+post.getTitle());
        System.out.println("Content"+post.getContent());
        System.out.println( " views: 1000"+ " Likes:"+likeCount+" Comment: 50");
        System.out.println("1.Like\n2.Comment");
        int menu=getInt(" Cosose one");
        if ( menu ==1){
            service.createLik (currentUserId, postId);
        } else if (menu==2) {
            // show comment list
            String text=getStr(" Enter text");

            
        }

        service.createView(currentUserId, postId);

    }

    private void addPost() {
        String title = getStr(" Enter title");
        String content = getStr(" Enter content");
        boolean res =service.createPost( title,content);
        if (res){
            System.out.println("ok");
        }
        else {
            System.out.println("no");
        }
    }


    //---------------- Admin Menu----------
    // -----

}
