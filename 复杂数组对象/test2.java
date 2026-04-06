package com.itheima.test8;

public class test2 {
    public static void main(String[] args) {
        Student[] arr = new Student[3];
        Student stu1 = new Student(1,"张三",23);
        Student stu2 = new Student(2,"李四",24);
        Student stu3 = new Student(3,"王五",25);
        arr[0] = stu1;
        arr[1] = stu2;
        arr[2] = stu3;


        int index = getIndex(arr,2);
        if(index >= 0){
            arr[index] = null;
            printArr(arr);
        }else {
            System.out.println("Id不存在，删除失败");
        }
    }

    public static int getIndex(Student[] arr, int id){
        for (int i = 0; i < arr.length; i++) {
            //依次得到学生对象
            Student stu = arr[i];
            //对stu进行非空判断
            if(stu!=null){
                int sid = stu.getId();
                if(sid == id){
                    return i;
                }
            }
        }
        //当循环结束，没有找到id对应的索引位置，返回-1，表示不存在
        return -1;
    }


    //定义一个方法打印数组中的元素
    public static void printArr(Student[] arr) {
        for (int i = 0; i < arr.length; i++) {
            Student stu = arr[i];
            if (stu != null){
                System.out.println(stu.getId() + "," + stu.getName() + "," + stu.getAge());
            }
        }
    }
}
