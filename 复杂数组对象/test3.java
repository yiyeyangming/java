package com.itheima.test8;

public class test3 {
    public static void main(String[] args) {
        Student[] arr = new Student[3];
        Student stu1 = new Student(1,"张三",23);
        Student stu2 = new Student(2,"李四",24);
        Student stu3 = new Student(3,"王五",25);
        arr[0] = stu1;
        arr[1] = stu2;
        arr[2] = stu3;

        int index = getIndex(arr,4);

        if(index >= 0){
            //年龄加一
            Student stu = arr[index];
            //把原来的年龄拿出来
            int newAge = stu.getAge() + 1;
            //把加一后的年龄塞回去
            stu.setAge(newAge);
            //遍历数组
            printArr(arr);
        }else{
            //不存在直接提示用户不存在
            System.out.println("Id不存在，修改失败");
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

    public static void printArr(Student[] arr) {
        for (int i = 0; i < arr.length; i++) {
            Student stu = arr[i];
            if (stu != null){
                System.out.println(stu.getId() + "," + stu.getName() + "," + stu.getAge());
            }
        }
    }
}
