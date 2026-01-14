package com.gt.sbeans;

import org.springframework.stereotype.Component;

import java.util.Random;

@Component
public class CricketBat {

    private int runs;

    public int setRuns(int runs) {
        Random rand=new Random();
        return this.runs=rand.nextInt(300)+1;

    }

}
