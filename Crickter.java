package com.gt.sbeans;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component("crickter")
public class Crickter {
   //has-a realtion
    private CricketBat cricketBat;

    @Autowired
    public void setCricketBat(CricketBat cricketBat) {
        this.cricketBat = cricketBat;
    }

    //b.method
    public void runs() {
        int run=cricketBat.setRuns(100);
        if(run>100) {
            System.out.println(" One centuary!!!");
        }
        else if(run>200 && run<300) {
            System.out.println("Two centuary !!1");
        }
        else {
            System.out.println("Duck out :(");
        }
    }

}
