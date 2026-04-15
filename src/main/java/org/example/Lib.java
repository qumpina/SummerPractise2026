package org.example;

import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.axis.NumberAxis;
import org.jfree.chart.plot.PlotOrientation;
import org.jfree.chart.plot.XYPlot;
import org.jfree.data.xy.XYSeries;
import org.jfree.data.xy.XYSeriesCollection;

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

  public static void createAndShowChart(ArrayList<Pair> charts) {
    XYSeriesCollection dataset = new XYSeriesCollection();

    // Добавляем каждую кривую как отдельную серию
    for (int i = 0; i < charts.size(); i++) {
      Pair pair = charts.get(i);
      String seriesName;

      // Определяем имя для серии
      if (i == charts.size() - 1) {
        seriesName = "Аналитическое решение";
      } else {
        // Для метода Эйлера количество шагов = количество точек - 1
        int n = pair.x().size();
        seriesName = "Метод Эйлера (N=" + n + ")";
      }

      XYSeries series = new XYSeries(seriesName);

      ArrayList<Double> xList = pair.x();
      ArrayList<Double> yList = pair.y();

      for (int j = 0; j < xList.size(); j++) {
        series.add(xList.get(j), yList.get(j));
      }

      dataset.addSeries(series);
    }

    // Создаем график
    JFreeChart chart = ChartFactory.createXYLineChart(
        "Сравнение метода Эйлера с аналитическим решением",
        "x",
        "y",
        dataset,
        PlotOrientation.VERTICAL,
        true,   // legend
        true,   // tooltips
        false   // urls
    );

    // Настраиваем оси
    XYPlot plot = chart.getXYPlot();
    NumberAxis xAxis = (NumberAxis) plot.getDomainAxis();
    NumberAxis yAxis = (NumberAxis) plot.getRangeAxis();

    xAxis.setRange(1.0, 2.0);
    yAxis.setRange(0.3, 0.75);

    // Настройка внешнего вида линий
    org.jfree.chart.renderer.xy.XYLineAndShapeRenderer renderer =
        new org.jfree.chart.renderer.xy.XYLineAndShapeRenderer(true, false);

    // Настраиваем цвета и стили линий
    for (int i = 0; i < charts.size(); i++) {
      // Цвета для разных кривых
      switch (i) {
        case 0 -> renderer.setSeriesPaint(i, Color.RED);
        case 1 -> renderer.setSeriesPaint(i, Color.GREEN);
        case 2 -> renderer.setSeriesPaint(i, Color.BLUE);
        case 3 -> renderer.setSeriesPaint(i, Color.BLACK);
        default -> renderer.setSeriesPaint(i, Color.GRAY);
      }

      // Для аналитического решения (последняя кривая) делаем сплошную толстую линию
      if (i == charts.size() - 1) {
        renderer.setSeriesStroke(i, new BasicStroke(2.5f));
      } else {
        // Для метода Эйлера используем пунктирные линии
        float[] dashPattern = {8f, 4f};
        renderer.setSeriesStroke(i, new BasicStroke(1.5f,
            BasicStroke.CAP_BUTT, BasicStroke.JOIN_MITER, 10, dashPattern, 0));
      }
    }

    plot.setRenderer(renderer);

    // Включаем приближение
    ChartPanel chartPanel = new ChartPanel(chart);
    chartPanel.setPreferredSize(new Dimension(900, 700));
    chartPanel.setMouseWheelEnabled(true);
    chartPanel.setDomainZoomable(true);
    chartPanel.setRangeZoomable(true);

    // Создаем окно
    JFrame frame = new JFrame("Сравнение метода Эйлера при разных N");
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    frame.getContentPane().add(chartPanel);
    frame.pack();
    frame.setLocationRelativeTo(null);
    frame.setVisible(true);

    // Выводим информацию в консоль
    System.out.println("\n=== Информация о графиках ===");
    for (int i = 0; i < charts.size(); i++) {
      Pair pair = charts.get(i);
      String name;
      int n = pair.x().size();

      if (i == charts.size() - 1) {
        name = "Аналитическое решение";
        System.out.println(name + ": " + pair.x().size() + " точек");
      } else {
        name = "Метод Эйлера (N=" + n + ")";
        System.out.println(name + ": " + pair.x().size() + " точек");
      }
    }
  }
}
