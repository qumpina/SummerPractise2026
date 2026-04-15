package org.example;

import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.axis.NumberAxis;
import org.jfree.chart.plot.PlotOrientation;
import org.jfree.chart.plot.XYPlot;
import org.jfree.chart.renderer.xy.XYLineAndShapeRenderer;
import org.jfree.data.xy.XYSeries;
import org.jfree.data.xy.XYSeriesCollection;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class ChartBuilder {
  public static void createAndShowChart(ArrayList<Pair> charts) {
    var dataset = getXySeriesCollection(charts);

    // Создаем график
    JFreeChart chart = ChartFactory.createXYLineChart(
        "Сравнение метода Эйлера с аналитическим решением",
        "x",
        "y",
        dataset,
        PlotOrientation.VERTICAL,
        true,
        true,
        false
    );

    // Настраиваем оси
    XYPlot plot = chart.getXYPlot();
    NumberAxis xAxis = (NumberAxis) plot.getDomainAxis();
    NumberAxis yAxis = (NumberAxis) plot.getRangeAxis();

    xAxis.setRange(1.0, 2.0);
    yAxis.setRange(0.4, 0.75);

    // Настройка внешнего вида линий
    XYLineAndShapeRenderer renderer = getXyLineAndShapeRenderer(charts);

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

  }

  private static XYLineAndShapeRenderer getXyLineAndShapeRenderer(ArrayList<Pair> charts) {
    XYLineAndShapeRenderer renderer =
        new XYLineAndShapeRenderer(true, false);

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
    return renderer;
  }

  private static XYSeriesCollection getXySeriesCollection(ArrayList<Pair> charts) {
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
    return dataset;
  }
}
