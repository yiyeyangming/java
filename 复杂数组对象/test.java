package com.itheima.test8;

public class test {
    public static void main(String[] args) {
        /*定义一个长度为 3 的数组，数组存储 1~3 名学生对象作为初始数据，学生对象的学号，姓名各不相同。
        学生的属性：学号，姓名，年龄。
        要求 1：再次添加一个学生对象，并在添加的时候进行学号的唯一性判断。
        要求 2：添加完毕之后，遍历所有学生信息。
        要求 3：通过 id 删除学生信息如果存在，则删除，如果不存在，则提示删除失败。
        要求 4：删除完毕之后，遍历所有学生信息。
        要求 5：查询数组 id 为 “2” 的学生，如果存在，则将他的年龄 + 1 岁*/



        Student[] arr = new Student[3];
        Student stu1 = new Student(1,"张三",23);
        Student stu2 = new Student(2,"李四",24);
        Student stu3 = new Student(3,"王五",25);
        arr[0] = stu1;
        arr[1] = stu2;
        arr[2] = stu3;

        Student Stu4 = new Student(4,"赵六",26);

        //唯一性的判断
        //已存在 ------不添加
        //不存在 ------添加
        boolean flag = contains(arr, Stu4.getId());
        if (flag){
            System.out.println("学号已存在");
        }else{
            // 把Stu4添加到数组中
            //1.数组已经存满 ----只能创建一个新的数组，新数组的长度=原数组的长度+1
            //2.数组没有存满 ----直接把Stu4赋值给数组
            int count = getCount(arr);
            if(count == arr.length){
                //数组已经存满
                Student[] newArr = createNewArr(arr);
                newArr[count] = Stu4;
                //printArr(newArr);
            }else{
                //数组没有存满
                //[stu1,stu2,null]
                //getCount获取到的是2，表示数组中已经有了2个元素
                //还有一层意思：如果下一次要添加数据，直接把数据赋值到2索引位置
                arr[count] = Stu4;
                //printArr(arr);
            }
        }
        //通过id删除学生信息
        //如果存在就删除，如果不存在就输出删除失败
        int index = getIndex(arr,2);
        if(index >= 0){
            arr[index] = null;
            printArr(arr);
        }else {
            System.out.println("Id不存在，删除失败");
        }
    }


    //定义一个方法进行唯一性的判断
    public static boolean contains(Student[] arr , int id) {
        for (int i = 0; i < arr.length; i++) {
            Student stu = arr[i];
            if(stu != null){
                int sid = stu.getId();
                if(sid == id){
                    return true;
                }
            }
        }
        return false;
    }

    //定义一个方法判断数组中已经存了几个元素了
    public static int getCount(Student arr[]){
        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            if(arr[i] != null){
                count++;
            }
        }
        return count;
    }

    //定义一个方法创建一个新的数组
    //新数组的长度=原数组的长度+1
    public static Student[] createNewArr(Student arr[]){
        Student[] newArr = new Student[arr.length + 1];
        for (int i = 0; i < arr.length; i++) {
            newArr[i] = arr[i];
        }
        return newArr;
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
}
