package com.example.sociallinkfx;

import java.util.*;
import java.io.*;

public class SocialNetwork {
    private Map<String,User> users = new HashMap<>();
    private Map<User, Set<User>> friendships = new HashMap<>();
    private Map<User, List<Message>> messageHistory=new HashMap<>();


    public void addUser(String username,String password) throws UserExistsException {
        if (users.containsKey(username)){
            throw new UserExistsException("Bu istifadəçi adı artıq mövcuddur.");
        }
        User newUser = new User(username,password);
        users.put(username,newUser);
        friendships.put(newUser,new LinkedHashSet<>());
        System.out.println(username + " adlı istifadəçi yaradıldı.");
    }
    public void addFriend(String userA,String userB)throws UserNotFoundException,FriendshipException{
        if (!users.containsKey(userA) || !users.containsKey(userB)){
            throw new UserNotFoundException("İstifadəçi tapılmadı.");
        }
        User uA = users.get(userA);
        User uB = users.get(userB);

        if (friendships.get(uA).contains(uB)){
            throw new FriendshipException(uB.getUsername() +"artıq"+ uA.getUsername()+"dostdur.");
        }
        friendships.get(uA).add(uB);
        friendships.get(uB).add(uA);
        System.out.println(uA.getUsername()+"və"+uB.getUsername()+"dost oldular.");
    }
    public void sendMessage(String sender, String receiver, String text) throws UserNotFoundException, FriendshipException {
        if (!users.containsKey(sender) || !users.containsKey(receiver)) {
            throw new UserNotFoundException("Göndərən və ya alan istifadəçi tapılmadı.");
        }
        User sUser = users.get(sender);
        User rUser = users.get(receiver);

        if (!friendships.get(sUser).contains(rUser)) {
            throw new FriendshipException(rUser.getUsername() + " sizin dostunuz deyil.");
        }

        Message newMessage = new Message(sUser, rUser, text);
        messageHistory.computeIfAbsent(sUser, k -> new LinkedList<>()).add(newMessage);
        messageHistory.computeIfAbsent(rUser, k -> new LinkedList<>()).add(newMessage);
        System.out.println("Mesaj göndərildi: " + text);
    }


    public void saveData() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("social_data.ser"))) {
            oos.writeObject(users);
            oos.writeObject(friendships);
            System.out.println("Məlumatlar yaddaşa yazıldı.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @SuppressWarnings("unchecked")
    public void loadData() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("social_data.ser"))) {
            this.users = (Map<String, User>) ois.readObject();
            this.friendships = (Map<User, Set<User>>) ois.readObject();
            System.out.println("Məlumatlar uğurla yükləndi.");
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Məlumat faylı tapılmadı, yeni sistem yaradılır.");
        }
    }
    public void removeFriend(String userA, String userB) throws UserNotFoundException, FriendshipException {
        if (!users.containsKey(userA) || !users.containsKey(userB)) {
            throw new UserNotFoundException("İstifadəçi tapılmadı.");
        }

        User uA = users.get(userA);
        User uB = users.get(userB);
        if (!friendships.get(uA).contains(uB)) {
            throw new FriendshipException(uB.getUsername() + " " + uA.getUsername() + " dostu deyil.");
        }
        friendships.get(uA).remove(uB);
        friendships.get(uB).remove(uA);

        System.out.println(uA.getUsername() + " və " + uB.getUsername() + " artıq dost deyillər.");
    }
    public void getMessages(String username) throws UserNotFoundException {
        if (!users.containsKey(username)) {
            throw new UserNotFoundException("İstifadəçi tapılmadı.");
        }

        User user = users.get(username);
        List<Message> userMessages = messageHistory.get(user);

        if (userMessages == null || userMessages.isEmpty()) {
            System.out.println("Sizin mesaj tarixçəniz yoxdur.");
            return;
        }
        System.out.println(user.getUsername() + " üçün mesajlar:");
        for (Message message : userMessages) {
            System.out.println("Göndərən: " + message.getSender().getUsername() +
                    ", Alan: " + message.getReceiver().getUsername() +
                    ", Mətn: " + message.getText());
        }
    }
    public boolean isUserExists(String username) {
        return users.containsKey(username);
    }

    public Set<String> getUsernames() {
        return users.keySet();
    }


}