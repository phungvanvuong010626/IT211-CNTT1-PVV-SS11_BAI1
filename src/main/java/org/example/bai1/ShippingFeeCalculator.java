package org.example.bai1;

public class ShippingFeeCalculator {
    public double calculateFee(double weightKg, double distanceKm) {
        if (weightKg <= 0 || distanceKm <= 0) {
            throw new IllegalArgumentException("Weight and distance must be positive");
        }
        double weightFee;
        if (weightKg <= 1) {
            weightFee = 50000;
        } else {
            weightFee = 50000 + (Math.ceil(weightKg - 1) * 10000);
        }

        double distanceFee;
        if (distanceKm < 10) {
            distanceFee = 0;
        } else if (distanceKm < 50) {
            distanceFee = distanceKm * 5000;
        } else {
            distanceFee = distanceKm * 4000;
        }
        return weightFee + distanceFee;
    }
}



//1. Lỗi tính phí cân nặng số lẻ
//Quy tắc nghiệp vụ:
//Mỗi kg tiếp theo hoặc phân số của kg tính thêm 10.000 VND.
//Nghĩa là nếu đơn hàng 1.5kg, phần vượt quá 1kg là 0.5kg, vẫn phải tính thành 1kg tiếp theo.
//Code hiện tại: weightFee = 50000 + (Math.floor(weightKg - 1) * 10000);
//Sai ở chỗ dùng Math.floor(), làm tròn xuống
// Cần dùng: Math.ceil(weightKg - 1)

//2. Phân tích khoảng cách biên 10km, 49km, 50km
//Code hiện tại:
//        if (distanceKm < 10) {
//distanceFee = 0;
//        } else if (distanceKm < 50) {
//distanceFee = distanceKm * 5000;
//        } else {
//distanceFee = distanceKm * 4000;
//        }

//Tuy nhiên, nếu hệ thống tính sai ở 49km hoặc 50km thì cần viết test để kiểm tra rõ:
//49km phải tính theo mức 5.000 VND/km
//50km phải tính theo mức 4.000 VND/km