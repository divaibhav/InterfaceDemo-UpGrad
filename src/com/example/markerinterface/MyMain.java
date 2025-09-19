package com.example.markerinterface;

import derived.MyClass;

public class MyMain {
    static void play(Playable object){
        System.out.println(object);
        System.out.println("Playing");
    }

    public static void main(String[] args) {
        MyAudio myAudio = new MyAudio();
        play(myAudio);
        MyClass myClass = new MyClass();
        play(myClass);
    }
}
