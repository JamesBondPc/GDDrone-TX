package com.apextoyscn.gddrone.common.utils;

import java.util.LinkedList;

public class Utils {
    /**
     *  n次数值相同，则认为数值出错，设为默认值
     * @param num num > = 2，指定的队列大小
     * @param value
     * @return false 出错
     */
    static LinkedList<Integer> queue = null;
    public static boolean checkValue(int num ,int value){
        if(queue == null) {
            queue = new LinkedList<Integer>();
        }
        if(num < 2) return true;

        if(queue.size() < num - 1){//还差一个以上的数据才达到指定队列大小
            queue.offer(Integer.valueOf(value));//队列中添加一个数据
            return true;
        }
        if(queue.size() == num - 1){//差一个数据达到指定队列大小
            queue.offer(Integer.valueOf(value));//队列中添加一个数据
            for(int i = queue.size(); i > 1; i --){
                if(queue.get(i - 1) != queue.get(i - 2)){
                    queue.pollFirst();
                    return true;
                }
            }
            queue.pollFirst();
        }
        return false;
    }
}
