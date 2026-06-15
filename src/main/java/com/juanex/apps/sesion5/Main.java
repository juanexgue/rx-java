package com.juanex.apps.sesion5;

import io.reactivex.rxjava3.core.Observable;
import io.reactivex.rxjava3.core.Scheduler;
import io.reactivex.rxjava3.schedulers.Schedulers;

public class Main {
    public static void main(String[] args) {
        Observable.range(1, 1000000)
                .map(e -> {
                    System.out.println("Item producido es: "+ e + " : "+ Thread.currentThread().getName());
                    return e;
                })
                .observeOn(Schedulers.io())
                .subscribe( e -> {
                    sleep(100);
                    System.err.println("Item consumido es: "+ e +  " : "+ Thread.currentThread().getName());
                });
        sleep(1000000);
    }

    private static void sleep(long duration) {
        try {
            Thread.sleep(duration);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
