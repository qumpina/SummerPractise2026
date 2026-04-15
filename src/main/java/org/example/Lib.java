package org.example;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

import static java.lang.Math.pow;
import static java.lang.Math.sqrt;

public class Lib {
  public static double f(double x, double y) {
    return (((-1) * (5 * pow(x, 2) + 3) * pow(y, 3)) + (3 * y)) / (2 * x);
  }

  public static Pair eiler_method(double N) {
    Double x0 = 1.0;
    Double y0 = sqrt(2) / 2;
    Integer a = 1;
    Integer b = 2;
    double h = (b - a) / N;
    ArrayList<Double> y_list = new ArrayList<>();
    y_list.add(y0);
    ArrayList<Double> x_list = new ArrayList<>();
    x_list.add(x0);
    for (int i = 1; i < N; i++) {
      double yi = y_list.get(i - 1) + h * f(x_list.get(i - 1), y_list.get(i - 1));
      y_list.add(yi);
      x_list.add(x_list.get(i - 1) + h);
    }
    return new Pair(x_list, y_list);

  }

  public static Pair accurate_chart() {
    ArrayList<Double> y_list = new ArrayList<>();
    ArrayList<Double> x_list = new ArrayList<>();
    for (double x = 1; x < 2; x += (double) 1 / 1000) {
      x_list.add(x);
      y_list.add(1 / sqrt(pow(x, 2) + 1));
    }
    return new Pair(x_list, y_list);
  }
}
