package com.weil.picganme;

import com.weil.xx.Dog;
import com.weil.xx.Fu;
import com.weil.xx.Zi;

import java.time.*;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.*;
import java.util.function.Function;

/**
 * @Name: Demo
 * @Description:
 * @Author: weil
 * @Date: 2026-08-20 20:07
 * @Version: 1.0
 */
public class Demo {
    public static void main(String[] args) throws CloneNotSupportedException {
//        Set<String> availableZoneIds = ZoneId.getAvailableZoneIds();
//        for (String zoneId : availableZoneIds) {
//            if(zoneId.contains("Asia"))
//            System.out.println(zoneId);
//        }
//        System.out.println(ZoneId.systemDefault());
//        Instant now = Instant.now();
//        System.out.println(now);
//        ZonedDateTime time = now.atZone(ZoneId.systemDefault());
//        System.out.println(time);
//
//        ZonedDateTime now1 = ZonedDateTime.now();
//        System.out.println(now1);
//        Instant now = Instant.now();
//        System.out.println(now);
//        Date from = Date.from(now);
//        System.out.println(now.toEpochMilli());
//        System.out.println(System.currentTimeMillis());
//        System.out.println(new Date().getTime());
//        System.out.println(new Date());
//        ZonedDateTime time = now.atZone(ZoneId.systemDefault());
//        System.out.println(time.toInstant());
//        System.out.println(from);

//        Calendar calendar = Calendar.getInstance();
//        calendar.setTime(new Date());
//        calendar.set(Calendar.HOUR, calendar.get(Calendar.HOUR) - 8);
//        System.out.println(calendar.getTime());
//        Instant instant = calendar.toInstant();
//        System.out.println(instant);
//        System.out.println(Instant.now());
//        ZonedDateTime zonedDateTime = instant.atZone(ZoneId.systemDefault());
//        zonedDateTime = zonedDateTime.plusHours(8);
//        System.out.println(zonedDateTime);
//        System.out.println(new Date().toInstant());
//        System.out.println(new Date().toInstant().atZone(ZoneId.systemDefault()));

//        Date date = new Date();
//        Instant instant = date.toInstant();
//        ZonedDateTime now = instant.atZone(ZoneId.systemDefault());
////        ZonedDateTime now = ZonedDateTime.now();
//        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
//        System.out.println(formatter.format(instant));
//        System.out.println(formatter.format(now));

//        System.out.println(Date.from(now.atZone(ZoneId.systemDefault()).toInstant()));

//        LocalDateTime from = LocalDateTime.from(new Date().toInstant().atZone(ZoneId.systemDefault()));
//        System.out.println(from);
//        Instant instant = from.atZone(ZoneId.systemDefault()).toInstant();
//        System.out.println(instant);
//        Date dd = Date.from(instant);
//        System.out.println(dd);
//        Instant instant1 = from.toInstant(ZoneOffset.of("+8"));
//        System.out.println(instant1);
//        System.out.println(Date.from(instant1));
//        Instant instant2 = from.toInstant(ZoneOffset.UTC);
//        System.out.println(instant2);
//        System.out.println(Date.from(instant2));
//        System.out.println(Date.from(Instant.now()));
//        System.out.println("1");

//        String ss = "12345";
//        int i =0;
//        double sum = 0;
//        for (int length = ss.length(); length > 0; length--) {
//            char c = ss.charAt(length - 1);
//            int num = c - '0';
//            sum += Math.pow(10, i) * num;
//            i++;
//            System.out.println(Double.valueOf(sum).intValue());
//        }

        int[] arr = {1,3,5,2,7,9,4};

//        int[] arr = new int[10000];
//        Random r = new Random();
//        for (int i = 0; i < arr.length; i++) {
//            arr[i] = r.nextInt();
//        }
//        long t1 = System.currentTimeMillis();
//        maopao(arr);
//        xuanze(arr);
//        charu(arr);
//        quick(arr, 0, arr.length-1);
//        long t2 = System.currentTimeMillis();
//        System.out.println(t2 - t1);
//        printArr(arr);


//        Arrays.toString(arr);
//        List<Dog> dogs = new ArrayList<>();
//        dogs.stream().forEach(System.out::println);

//        System.out.println(getTao(10));
//        System.out.println(getFeiBo2(20));

//        ArrayList<String> c = new ArrayList();
//        c.add("a");
//        c.add("c");
//        System.out.println(c);
//        c.remove("a");
//        System.out.println(c);
//        ListIterator<String> stringListIterator = c.listIterator();
//        Iterator<String> iterator = c.iterator();
//        System.out.println(LocalDate.of(2026, 1, 30));
//        System.out.println(LocalDate.of(2026, 1, 30).plusMonths(1L));

//        System.out.println("abc".hashCode());
//        System.out.println("acD".hashCode());





    }

    /**
     * 爬台阶，一次可以爬1个，2个，3个
     * 1,2,4,
     */
    private static int getFeiBo2(int num){
        if(num == 1){
            return 1;
        }
        if(num == 2){
            return 2;
        }
        if(num == 3){
            return 3;
        }
        return getFeiBo2(num-1)+getFeiBo2(num-2)+getFeiBo2(num-3);
    }


    /**
     * 计算桃子个数
     * F(n)=(F(n-1)+1)*2
     */
    private static int getTao(int day){
        if(day == 1){
            return 1;
        }
        return (getTao(day-1)+1)*2;
    }

    private static void quick(int[] arr, int start, int end) {
        if (start >= end) {
            return;
        }
        // 记录位置
        int i = start;
        int j = end;

        // 基准
        int baseIndex = i;

        while(i != j){
            // 结束指针往前找比基准小
            while(j>i){
                if(arr[j]<arr[baseIndex]){
                    break;
                }
                j--;
            }

            // 开始指针往后找比基准大的
            while(j>i){
                if(arr[i]>arr[baseIndex]){
                    break;
                }
                i++;
            }
            // 交换数据
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
        }
        // 此刻end = i
        // 进行基准归位
        int temp = arr[i];
        arr[i] = arr[baseIndex];
        arr[baseIndex] = temp;

        // 递归左右两边
        quick(arr, start, i-1);
        quick(arr, i + 1, end);

    }


    private static void charu(int[] arr) {
        // 先找到无序索引位置
        int unSortIndex = 0;
        for (int i = 0; i < arr.length; i++) {
            if(arr[i]>arr[i+1]) {
                unSortIndex = i;
                break;
            }
        }
        if(unSortIndex>=arr.length-1) {
            // 已经是顺序排序
            return;
        }
        // 编列无序索引及之后的数据
        for (int i = unSortIndex; i < arr.length; i++) {
            // 无序索引依次和前面的数据比大小
            int j = i;
            while (j > 0 && arr[j-1]>arr[j]) {
                // 交换数据
                int temp = arr[j-1];
                arr[j-1] = arr[j];
                arr[j] = temp;
                j --;
            }
        }
    }

    private static void xuanze(int[] arr){
        // 选择
        for (int i = 0; i < arr.length -1; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] > arr[j]) {
                    int temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
            }
        }
    }

    private static void maopao(int[] arr) {
        // 冒泡
        for (int i = 0; i < arr.length-1; i++) {
            for (int j = 0; j < arr.length-1-i; j++) {
                if (arr[j] > arr[j+1]) {
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
            }
        }
    }

    private static void printArr(int[] arr){
        StringJoiner sb = new StringJoiner(",");
        for (int i : arr) {
            sb.add(Integer.toString(i));
        }
        System.out.println(sb.toString());
    }
}

