import java.util.Arrays;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
//        vòng lặp
//        vòng lặp for (chuyên dung cho automation test),while , do...while
//    b1: đk bắt đầu vòng lặp
//    b2: tìm đk kết thúc vòng lặp (quan trọng)
//    b3:bước nhảy để tiện tới đk đúng (quan trọng)
//        for (<điều kiện bắt đầu vòng lặp>; <đk gì> ; <bước nhảy>){
//        code ở đây
//        }
//        bài 1: in các só từ 1 -> 50
//        có biến chạy (i) để chạy xuyên suốt vòng lặp
//        b1: điều kiện bắt đầu vòng lặp i=1
//        b2: điều kiện đúng i <= 50
//        b3: bước nhảy i= i+1 => i++
//        for (int i=1;i <= 50;i++){}
//        =>tạo fumction cho bai 1
        inSo1Den50();// gợi hàm bằng lệnh đã khai báo sau
//        bài 2 : tính tổng từ 1 đến 50
//        b1 :đk bắt đầu vòng lặp i=1
//        b2 : đk kết thúc vòng lặp i <= 50
//        b3 : i++
//        tính tổng  phải có biến SUM dồn các só từ 1 đến 50

        tong1Den50();
        //    bai 3 ： tính tổng các số chẵn từ 1  -> 100
//    b1 :dk bắt đầu vòng lặp i=1
//

        tongSoChan1Den100();

//        bài 4: in bản cửu chường bất kỳ (n:2 -> 9)
//        input : n nhap ban phim
//        output: in bang cuu chuong -> void
//        cach 2: dung String.format()
//        %d => so nguyen
//        %s => chuoi
//        %f => so thuc
//        %b => boolean
//        %n => xuong dong
//        %c => ky tu (char)
//        flag thuong gap
//        - => can trai => String.format("%-5d|",42) =>"42 |
//
        inBanCuuChuong(9);

//        bai 3: tim so lon nhat tromg arr--..(SAI HET)

        int[] arr = {5,12,3,16,8};
        int max = arr[0];
        for (int i =0; i < arr.length;i++){
            if (arr[i]>max){
                max = arr[i];
            }
        }
        System.out.println("so lon nhat arr:" +max);

        System.out.println("-----------------------");
        for (int i= arr.length -1; i >=0; i--){
            System.out.println(arr[i]);
        }
//        BAI 4:DAO nguoc mang
//        4,1,5,8,7,10
//        10,8,7,5,4,1
//        b1: i = arr.length - 1 (index cuoi cua arr)
//        b2: i >=0
//        b3: i--

//        bai 5: sap xep arr theo thu tu tang dan
//        dung thu vien java de ho tro sap xep
//        => arrays co san cua java
//        => sort()
//        LUU Y: hàm sort sẽ thay đổi vị trí các phần tử của mạng
//        KHUYEN: sao chép ra mãng mới rồi sử dụng => copyOf
//        sao chép bao nhiêu phân tử của mảng cũ
        int[] copyArr= Arrays.copyOf(arr, arr.length);
        Arrays.sort(copyArr);
//        in cac phan tu cua copyArr => toString()
        System.out.println(Arrays.toString(copyArr));

//      load du lieu len tu file csv , excel va luu vao java
//      hiểu cách lưu trữ đối tượng vào java => object,json
//      đối tượng Users: ta ikhoan,matkhau,expected
//        {"admin","123456","success"};
//        {"user","123456","fail"};
//        => lưu théo dạng ma trận (matrix) => M (số hàng) xN (số cột)
//        String [][]
        String [][] duLieu ={
                {"admin","123456","success"},
                {"user","123456","fail"}
        };
//        dùng 2 vòng for lồng nhau
//        vòng  for 1 => số hàng
//        vòng for 2 => số cột
        for (int hang = 0; hang < duLieu.length;hang++){
            for (int cot = 0; cot < duLieu[hang].length;cot++){
                System.out.println(duLieu[hang][cot]);
            }
        }
//        phep toan logic
        int expected = 200;
        int actual =404;
        boolean result1 = expected == actual;//false
        boolean result2 = expected != actual;//true
//        luu y ; cac phep toan so sanh luon di kem voi condition statement
//        va toan tu ba ngoi (ban rut gon cua IF-ELSE)
//        nối nhiều đk(&&,||)
//        &&: chỉ TRUE khi các đk đều là TRUE
        int soNguyen = 11;

//        VIET HAM
//        HIEN TAI: trong hàm main có quá nhiều dong code , muon chay dong code
//        nao thi comment code cho khac
//        giai quyet : tach nho cac dong code thanh tung ham rieng le
//        cú pháp
//        <phạm vi truy câp: public(hay thuong dung), private, protected> <kieu du lieu ham> <ten ham>(<chua cac tham so>)
//

    }

    public static void inBanCuuChuong(int n){
        if (n<2|| n>9){
            System.out.println("nhập một số để xem bản cứu chương:");
            return;// dung ngay tai day
        }
        for (int i = 1; i <=10; i++){
//                cách 1: noi chuoi => hoi phuc tạp
            System.out.println(n +"x" + i + "="+(n*i));
//                cách 2:dung String.format()
            String format = String.format("%d x %d = %d",n,i,n*i);
        }

    }


    public static void tongSoChan1Den100(){
        int sum = 0;
        for (int i = 2 ; i <= 100 ; i+=2){
            sum +=i; // sum ++
        }
        System.out.println("tong so chan tu 1 den 100:" +sum);
    }


    public static void tong1Den50(){
        int sum = 0;
        for (int i = 1 ; i <= 50; i++){
            sum = sum + i ;// sum +=i
        }
        System.out.println("Tong  cac so tuw 1 den 50:" + sum);
    }


    public static void inSo1Den50 (){
        System.out.println("in cac so tu 1 den 50");
        for (int i= 1; i <= 50;i++){
            System.out.println(i);
        }
    }
}