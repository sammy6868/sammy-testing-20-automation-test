//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
//    tên class phải trùng với tên file
//    tên main không được sửa , vì đây là nơi java sẽ chạy code
    //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
    // to see how IntelliJ IDEA suggests fixing it.
    IO.println(String.format("Hello and welcome!"));
//    đây là comment code
//    java sẽ không đi qua những comment code này
//    làm quen in dữ liệu ra màn hình terminal
    System.out.println("hello world");

    System.out.println("tôi tên là sam");
    System.out.println("tôi học khóa fullstack testing");

//    1.khai báo biến
//    số (số nguyên , số thực,chuỗi,ký tự)
//    <kiểu dữ liệu><tên biến>;
//    <kiểu dữ liệu><tên biến> = <giá trị mặc định>;
    int soTestCase =10;
    String ten ="nguyễn văn a";
    double thoiGian =10.5;
    boolean isTrue =true;
    System.out.println(soTestCase);
    System.out.println(ten);
    System.out.println(thoiGian);
    System.out.println(isTrue);
//  ép kiểu từ số thực sang -> số nguyên
    int a = (int)10.5;
//    chuỗi => số
        int timeout = Integer.parseInt("10");
//     số => chuỗi
        String num = String.valueOf(10);
//        hằng số - biến lưu giá trị không đổi
//        base_url , TIMEOUT,  USERNAME,TOKEN........
        final String BASE_URL ="https://demo5.cybersoft.edu.vn";

//        in chuoojt - 150000 - true
        String tenSanPham ="chuot";
        int giaTien = 150000;
        boolean isThanhToan = true;
        System.out.println(tenSanPham + "-" +giaTien + "-" +isThanhToan);

//      nhập dữ liệu từ bàn phím
//      => Scanner
//      B1: tạo đối tượng Scanner
//      Scanner scanner = new Scanner(System.in);
//      nhập dữ liệu từ bàn phím => lable , thông báo cho user biết là nhập cái gì
//        System.out.println("Moi ban nhap so");
//        int number1 = Integer.parseInt(scanner.nextLine());
//        System.out.println(number1);
//
//        System.out.println("moi ban nhapo ten");
//        int name = scanner.nextInt();
//        System.out.println(name);

//        lưu ý:nếu vừa nhập số vừa nhập chữ
//        -dung nextLine() de nhap chu
//        - noi nao dung kieu du lieu => convert ve kieu tuong ung
//          VD: Integer.parseInt(scanner.nextLine());
//          Double.parseDouble(scanner.nextLine());
//          Boolean.parseBoolean(scanner.nextLine());
//            System.out.println("moi ban nhap so thuc");
//            double number2 = Double.parseDouble(scanner.nextLine());
//            System.out.println(number2);
//
////            toán tử + - + /(chia lay nguyen)%(chia lay du)
//                int num3=10;
//                int num4=11;
//                int sum=num3+num4;
//                System.out.println("tong 2 so num3 va num4 la "+ sum);
////          cach 2 : khong tao bien sum,gan truc tiep trong println
//                System.out.println("ong 2 so num3 va num4 la" +(num3+num4));
//                num3 +=1;// num3 = num3+1
//                num3 +=10;// num3 = num3 + 10
//                num3++;// num3 = num3 + 1
//                ++num3;// num3 = num3 + 1

                int num5 = 10;
                int num6 = num5++;// gán giá trị num5(10) cho num6(10), tăng num5 lên 1 đơn vị (11)
                System.out.println(num5);//11
                System.out.println(num6);//10

                int num7 = ++num5;// tăng num5 lên 1 đơn vị sau đó mới gán cho num7 phép trừ tương tự
//              lưu ý: phép nhân và phép chia không thể (**,//,%% => sai )


//    phép toán logic
    int expected = 200;
    int actual = 404;
    boolean result1 =expected == actual; //false
    boolean result2 = expected != actual; //true

//    Lưu ý: các phép toán so sánh luôn đi kèm với condition statement
//    và toán tử 3 ngôi ( bản rút ngọn của IF-ELSE
//    nối nhiều điều kiện (&&,||)
//    &&: chỉ TRUE các ĐK đều là TRUE
//    true && true = true , false && true = false , true && false =false, false&&false=false
//    ||:chỉ FALSE khi các ĐK FALSE
//

//    bài 2; xep loai hoc lực của học sinh dựa vào điểm trung bịnh
//    9 <= diemTB <= 10 =>> xuat sac
//    8 <= diemTB < 9 =>> gioi
//    6.5 <= diemTB < 8 => kha
//    5 <= diemTB <6.5 => TB
//    diemTB < 5 => yeu
//    cách 1 : if-else if -...- else
    double diemTB =9;
//    Trường hợp 1: 9 -> 10
//    lưu ý : java không hỗ trợ viết 9 <= diemTB <= 10
//    => tách thành 2 đk do cần thỏa cả 2 đk
//    => dùng && để nối 2 đk
    if (9<= diemTB && diemTB <= 10){
        System.out.println("xuat sac");
    }else if (8 <= diemTB && diemTB < 9){
        System.out.println("gioi");
    }else if (6.5 <= diemTB && diemTB < 8){
        System.out.println("kha");
    }else if (5 <= diemTB && diemTB < 6.5){
        System.out.println("trung binh");
    }else {// dung cho dk sau cung
        System.out.println("yeu");}

//    bài 3:tìm số lớn nhất trong 3 số nguyên
    int so1 =5;
    int so2 =12074;
    int so3 =10;
//    maximum = 10
//    gan 1 so bat ky lam so "lon nhat"

    int maximum = so1;
    if (so2 > maximum){
        maximum = so2;
    }
    if (so3 > maximum){
        maximum = so3;
    }
    System.out.println("so lon nhat la " + maximum);

//    int maximum =soLonNhat (so1,so2,so3);
//    System.out.println();
//    VIET HAM
//    hien tai : trong ham main co qua nhieu dong code , muon chay dong code nao
//    thi phair comment code o cho khac
//    => qua cong kenh phuc tap kho doc
//    giai quyet : tach cac dong code thanh tung ham rieng le
//    muon dung thi goi ham
//    cu phap
//    <pham vi truy cap : public (hay dung), private,protected><kieu du lieu ham><ten ham>(<chua cac ham so>)


//    Bài 2: tim so lon nhat trong 3 so
//    input: 3 số nguyên , int so1 , int so2 , ínt so3
//    output: số lớn nhất ==> kieu du lieu : int
//    process:..
//    public static int soLonNhat(int so1 , int so2, int so3){
//        int maximum = so1;
//        if (so2 > maximum){
//            maximum = so2;
//        }
//        if (so3 > maximum){
//            maximum = so3;
//        }
//        return maximum;
//    }


//    cách 2 :switch case
    String browser = "chrome";
    switch (browser){
        case "chrome":
            System.out.println("moi ban dung trinh duyet chrome");
            break;
        case "firefox":
            System.out.println("moi ban dung trinh duyet firefox");
            break;
        default:
            System.out.println("moi ban dung trinh duyet khac");
    }

     {
        //TIP Press <shortcut actionId="Debug"/> to start debugging your code. We have set one <icon src="AllIcons.Debugger.Db_set_breakpoint"/> breakpoint
        // for you, but you can always add more by pressing <shortcut actionId="ToggleLineBreakpoint"/>.

    }
}
