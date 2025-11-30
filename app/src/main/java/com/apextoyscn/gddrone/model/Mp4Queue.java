package com.apextoyscn.gddrone.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Created by caibaojian on 10/17/16.
 */
public class Mp4Queue
{
 //   public static LinkedBlockingQueue<String> mp4Queue = new LinkedBlockingQueue<String>(1);
    public static List<String> mp4Queue = new ArrayList<>();
    private final static int MAX=1;
    public static void putToMp4Queue(String path)
    {
        if(path==null){
            return;
        }
        if(mp4Queue.size()==MAX){
            mp4Queue.remove(0);
        }
        mp4Queue.add(path);
    }

    public static String takeFromMp4Queue()
    {
        if(mp4Queue.size()==0){
            return null;
        }
        return mp4Queue.get(0);
    }
    public static int size(){
        return mp4Queue.size();
    }
    public static void clear()
    {
        mp4Queue.clear();
    }
}
