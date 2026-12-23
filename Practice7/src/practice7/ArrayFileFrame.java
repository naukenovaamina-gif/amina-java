package practice7;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.SwingConstants;

public class ArrayFileFrame extends JFrame {

    private static final int ROWS = 5;
    private static final int COLS = 6;
    private static final String INPUT_FILE = "input.txt";
    private static final String OUTPUT_FILE = "output.txt";

    private final JTextArea textArea = new JTextArea();
    private int[][] originalMatrix;
    private int[][] processedMatrix;

    public ArrayFileFrame() {
        super("Работа с массивами и файлами — Вариант 1");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        textArea.setEditable(false);
        textArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
        textArea.setMargin(new java.awt.Insets(10, 10, 10, 10));

        JScrollPane scroll = new JScrollPane(textArea);
        scroll.setPreferredSize(new Dimension(560, 340));

        JButton btnLoad = new JButton("Загрузить исходные данные из файла");
        JButton btnProcess = new JButton("Обработать данные");
        JButton btnSave = new JButton("Сохранить обработанные данные в файл");

        btnLoad.addActionListener(e -> loadFromFile());
        btnProcess.addActionListener(e -> processMatrix());
        btnSave.addActionListener(e -> saveToFile());

        JPanel buttonsPanel = new JPanel(new GridLayout(3, 1, 6, 6));
        buttonsPanel.setBorder(BorderFactory.createEmptyBorder(0, 12, 0, 12));
        buttonsPanel.add(btnLoad);
        buttonsPanel.add(btnProcess);
        buttonsPanel.add(btnSave);

        JLabel ruleLabel = new JLabel(
                "<html><center>Если максимальный элемент находится в последней строке таблицы,<br>"
                + "то увеличить все элементы первого столбца в 2 раза</center></html>",
                SwingConstants.CENTER
        );
        ruleLabel.setFont(new Font("SansSerif", Font.PLAIN, 14));
        ruleLabel.setBorder(BorderFactory.createEmptyBorder(6, 12, 12, 12));

        JPanel bottomPanel = new JPanel(new BorderLayout(6, 6));
        bottomPanel.add(buttonsPanel, BorderLayout.CENTER);
        bottomPanel.add(ruleLabel, BorderLayout.SOUTH);

        add(scroll, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);

        ensureSampleInputFile();
        pack();
        setLocationRelativeTo(null);
    }

    private void ensureSampleInputFile() {
        File file = new File(INPUT_FILE);
        if (file.exists()) {
            return;
        }
        String sample = ""
                + "1 1 0 4 5 6\n"
                + "7 1 9 10 11 12\n"
                + "13 1 15 16 17 18\n"
                + "19 1 21 22 23 24\n"
                + "25 1 27 28 29 30\n";
        try {
            Files.writeString(Path.of(INPUT_FILE), sample, StandardCharsets.UTF_8);
        } catch (IOException ignored) {
        }
    }

    private void loadFromFile() {
        File file = new File(INPUT_FILE);
        if (!file.exists()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Файл " + INPUT_FILE + " не найден в папке проекта:\n" + file.getAbsolutePath(),
                    "Ошибка",
                    JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        List<Integer> numbers = new ArrayList<>();
        try (Scanner sc = new Scanner(file, StandardCharsets.UTF_8.name())) {
            sc.useLocale(Locale.ROOT);
            while (sc.hasNextInt()) {
                numbers.add(sc.nextInt());
            }
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Ошибка чтения файла: " + ex.getMessage());
            return;
        }

        if (numbers.size() < ROWS * COLS) {
            JOptionPane.showMessageDialog(
                    this,
                    "В файле " + INPUT_FILE + " должно быть минимум " + (ROWS * COLS) + " целых чисел.",
                    "Ошибка данных",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        originalMatrix = new int[ROWS][COLS];
        int idx = 0;
        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                originalMatrix[r][c] = numbers.get(idx++);
            }
        }
        processedMatrix = null;

        textArea.setText("Исходные данные из файла:\n" + formatMatrix(originalMatrix));
    }

    private void processMatrix() {
        if (originalMatrix == null) {
            JOptionPane.showMessageDialog(this, "Сначала загрузите исходные данные из файла.");
            return;
        }

        int maxVal = originalMatrix[0][0];
        int maxRow = 0;
        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                if (originalMatrix[r][c] > maxVal) {
                    maxVal = originalMatrix[r][c];
                    maxRow = r;
                }
            }
        }

        processedMatrix = copyMatrix(originalMatrix);
        if (maxRow == ROWS - 1) {
            for (int r = 0; r < ROWS; r++) {
                processedMatrix[r][0] *= 2;
            }
        }

        textArea.setText(
                "Исходные данные из файла:\n"
                + formatMatrix(originalMatrix)
                + "\nОбработанные данные:\n"
                + formatMatrix(processedMatrix)
        );
    }

    private void saveToFile() {
        if (processedMatrix == null) {
            JOptionPane.showMessageDialog(this, "Сначала обработайте данные.");
            return;
        }

        File out = new File(OUTPUT_FILE);
        try (PrintWriter pw = new PrintWriter(out, StandardCharsets.UTF_8.name())) {
            for (int r = 0; r < ROWS; r++) {
                for (int c = 0; c < COLS; c++) {
                    if (c > 0) {
                        pw.print(" ");
                    }
                    pw.print(processedMatrix[r][c]);
                }
                pw.println();
            }
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Ошибка сохранения: " + ex.getMessage());
            return;
        }

        JOptionPane.showMessageDialog(
                this,
                "Сохранено в файл:\n" + out.getAbsolutePath()
        );
    }

    private static int[][] copyMatrix(int[][] src) {
        int[][] copy = new int[ROWS][COLS];
        for (int r = 0; r < ROWS; r++) {
            System.arraycopy(src[r], 0, copy[r], 0, COLS);
        }
        return copy;
    }

    private static String formatMatrix(int[][] m) {
        StringBuilder sb = new StringBuilder();
        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                sb.append(String.format("%5d", m[r][c]));
            }
            sb.append('\n');
        }
        return sb.toString();
    }
}
