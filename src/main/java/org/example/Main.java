package org.example;

import javax.swing.*;
import java.util.ArrayList;

import static java.lang.Math.abs;
import static java.lang.Math.min;
import static org.example.ChartBuilder.createAndShowChart;
import static org.example.Lib.*;

public class Main {
  static void main() {
    ArrayList<Pair> charts = new ArrayList<>();
    charts.add(eiler_method(5));
    charts.add(eiler_method(10));
    charts.add(eiler_method(100));

    charts.add(accurate_chart());
    for (int i = 0; i < charts.size() - 1; i++) {
      double biggest_dif = 0;
      Pair eiler = charts.get(i);
      Pair accurate = charts.getLast();
      int minSize = min(eiler.x().size(), accurate.x().size());
      for (int j = 0; j < minSize; j++) {
        if (abs(eiler.x().get(j) - accurate.x().get(j)) < (double) 1 / (minSize)) {
          double dif = abs(eiler.y().get(j) - accurate.y().get(j));
          if (dif > biggest_dif) {
            biggest_dif = dif;
          }
        }
      }
      System.out.printf("Ошибка при N=%d: %f", minSize, biggest_dif);
      System.out.println();

    }
    SwingUtilities.invokeLater(() -> createAndShowChart(charts));
  }
}
