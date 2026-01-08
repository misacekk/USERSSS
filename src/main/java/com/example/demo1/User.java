package com.example.demo1;

public class User {
private String name;
private String nickname;
private int phone;

public User(String name, String nickname, int phone) {
    this.name=name;
    this.nickname=nickname;
    this.phone=phone;
}
public String getName() {
    return name;
}
public void setName(String name) {
    this.name = name;
}

    public int getPhone() {
        return phone;
    }

    public void setPhone(int phone) {
        this.phone = phone;
    }

    public void setNickname(String nickname) {
        this.nickname = nickname;
    }

    public String getNickname() {
    return nickname;
}
@Override
public String toString(){
    return name+" ("+nickname+") - "+phone;
}
}
