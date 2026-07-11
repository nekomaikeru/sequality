package org.example;

public class Calculate {
  public int sum(int x, int y) {
    return x + y;
  }

  public int getIndividualFee(int age) {
    return (age > 12 ? 2000 : 1000);
  }

  public int getTotalFee(int age, int groupSize) {
    return (groupSize >= 10 ? (int) (getIndividualFee(age) * groupSize * 0.9) : getIndividualFee(age) * groupSize);
  }
}
