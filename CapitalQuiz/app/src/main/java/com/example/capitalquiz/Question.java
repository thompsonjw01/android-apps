package com.example.capitalquiz;

public class Question {

    int textResId;
    boolean answer;

    public Question(int textResId, boolean answer) {
        this.textResId = textResId;
        this.answer = answer;
    }
}