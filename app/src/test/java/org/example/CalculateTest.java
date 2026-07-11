package org.example;

import org.junit.Test;
import static org.junit.Assert.*;

public class CalculateTest {
  @Test
  public void testSum() {
    Calculate calculate = new Calculate();
    int expected = 5;
    assertEquals(expected, calculate.sum(2, 3));
  }

  @Test
  public void testGetIndividualFee_Age12_Returns1000() {
    Calculate calculate = new Calculate();

    assertEquals(1000, calculate.getIndividualFee(12));
  }

  @Test
  public void testGetIndividualFee_Age13_Returns2000() {
    Calculate calculate = new Calculate();

    assertEquals(2000, calculate.getIndividualFee(13));
  }

  @Test
  public void testGetTotalFee_GroupSize9_NoDiscount() {
    Calculate calculate = new Calculate();

    assertEquals(9000, calculate.getTotalFee(12, 9));
  }

  @Test
  public void testGetTotalFee_GroupSize10_DiscountApplied() {
    Calculate calculate = new Calculate();

    assertEquals(9000, calculate.getTotalFee(12, 10));
  }
}
