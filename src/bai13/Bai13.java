package bai13;

import java.util.ArrayList;
import java.util.Scanner;

// Custom Exception
class InvalidPhoneNumberLengthException extends Exception {
    public InvalidPhoneNumberLengthException(String message) {
        super(message);
    }

    public static void validatePhoneNumber(String phone)
            throws InvalidPhoneNumberLengthException {

        // Kiểm tra khoảng trắng
        if (phone.contains(" ")) {
            throw new InvalidPhoneNumberLengthException("Không được chứa khoảng trắng");
        }

        // Kiểm tra ký tự không hợp lệ (chỉ chứa số)
        if (!phone.matches("[0-9]+")) {
            throw new InvalidPhoneNumberLengthException("Chứa ký tự không hợp lệ");
        }

        // Kiểm tra độ dài
        if (phone.length() != 10) {
            throw new InvalidPhoneNumberLengthException(
                    "Sai độ dài (yêu cầu 10 số, hiện có " + phone.length() + " ký tự)");
        }
    }
}

public class Bai13 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhập danh sách số điện thoại (ngăn cách bằng dấu phẩy): ");
        String input = sc.nextLine().trim();

        String[] dsSoDT = input.split(",");

        ArrayList<String> hopLe    = new ArrayList<>();
        ArrayList<String> khongHopLe = new ArrayList<>(); // lưu "số : lý do"

        for (String sdt : dsSoDT) {
            String phone = sdt.trim(); // xóa khoảng trắng đầu/cuối do split

            try {
                InvalidPhoneNumberLengthException.validatePhoneNumber(phone);
                hopLe.add(phone);
            } catch (InvalidPhoneNumberLengthException e) {
                khongHopLe.add(phone + " : " + e.getMessage());
            }
        }

        // In kết quả
        System.out.println("\nSố điện thoại hợp lệ:");
        for (String s : hopLe) {
            System.out.println("- " + s);
        }

        System.out.println("\nSố điện thoại không hợp lệ:");
        for (String s : khongHopLe) {
            System.out.println("- " + s);
        }

        sc.close();
    }
}