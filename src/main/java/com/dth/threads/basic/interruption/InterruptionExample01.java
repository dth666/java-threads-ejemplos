package com.dth.threads.basic.interruption;

import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author dth666
 */
public class InterruptionExample01 implements Runnable {

    @Override
    public void run() {

        Runtime.getRuntime().addShutdownHook(new Thread(() -> System.out.println("In the middle of a shutdown")));
              
        for (int i = 0; i < 10; i++) {
            System.out.print(i);
            try {
                Thread.sleep(500);
            } catch (InterruptedException ex) {
                System.err.println("Paila");
                return;
            }
        }
    }

}
