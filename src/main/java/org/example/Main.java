package org.example;

import javax.swing.*;
import java.util.ArrayList;

import static org.example.Lib.*;

public class Main {
  static void main() {
    ArrayList<Pair> charts = new ArrayList<>();
    charts.add(eiler_method(5));
    charts.add(eiler_method(10));
    charts.add(eiler_method(100));

    charts.add(accurate_chart());

    SwingUtilities.invokeLater(() -> createAndShowChart(charts));
  }
}
