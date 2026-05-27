package org.example.bai1;

import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.*;

class ShippingFeeCalculatorTest {
    private final ShippingFeeCalculator calculator = new ShippingFeeCalculator();

    // Cân nặng <= 1kg
    // Khoảng cách < 10km
    @Test
    void testCase1() {
        double result = calculator.calculateFee(1.0, 5.0);
        assertThat(result).isEqualTo(50000);
    }

    // Cân nặng > 1kg (số nguyên)
    // Khoảng cách từ 10km đến dưới 50km
    @Test
    void testCase2() {
        double result = calculator.calculateFee(3.0, 20.0);
        assertThat(result).isEqualTo(170000);
    }

    // Cân nặng là số lẻ
    // Khoảng cách >= 50km
    @Test
    void testCase3() {
        double result = calculator.calculateFee(1.5, 60.0);
        assertThat(result).isEqualTo(300000);
    }

    @Test
    void testDistance10Km() {
        double result = calculator.calculateFee(1.0, 10.0);
        assertThat(result).isEqualTo(100000);
    }

    @Test
    void testDistance50Km() {
        double result = calculator.calculateFee(1.0, 50.0);
        assertThat(result).isEqualTo(250000);
    }

    @Test
    void testInvalidInput() {
        assertThatThrownBy(() ->
                calculator.calculateFee(0, 10)
        ).isInstanceOf(IllegalArgumentException.class);
    }
}