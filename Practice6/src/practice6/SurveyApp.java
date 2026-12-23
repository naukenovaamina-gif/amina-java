package practice6;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.swing.BorderFactory;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.ListSelectionModel;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableModel;

public class SurveyApp {

    private static final String W1 = "w1";
    private static final String W2 = "w2";
    private static final String W3 = "w3";
    private static final String W4 = "w4";
    private static final String W5 = "w5";

    private static final String KEY_CHILDHOOD = "Мое детство (до 7 лет)";
    private static final String KEY_TEEN = "Мое отрочество (от 7 до 16 лет)";
    private static final String KEY_YOUTH = "Моя юность (от 16 до 23 лет)";

    private final JFrame frame = new JFrame("Практическая работа №6 — Вариант 1");
    private final CardLayout cards = new CardLayout();
    private final JPanel root = new JPanel(cards);

    private final Map<String, String> answers = new LinkedHashMap<>();

    private JList<String> listChildhood;
    private JTextArea areaChildhood;

    private JComboBox<String> comboTeen;
    private JTextArea areaTeen;

    private JTextArea areaYouth;
    private DefaultTableModel resultsModel;

    private static final String[] Q_CHILDHOOD = {
        "Кем вы мечтали стать до 7 лет? — Космонавтом или врачом.",
        "Какая была любимая игрушка? — Плюшевый мишка.",
        "Любимое лакомство в детстве? — Мороженое и каша."
    };

    private static final String[] Q_TEEN = {
        "Как вы учились в 5 классе? — В основном на «хорошо» и «отлично».",
        "Какой предмет нравился больше всего? — Математика и информатика.",
        "Чем увлекались после школы? — Спортом и чтением."
    };

    private static final String[] Q_YOUTH = {
        "Какое у вас образование? — Высшее / получаю высшее.",
        "Главный навык периода 16–23 лет? — Самостоятельность и работа в команде.",
        "Первая цель в профессии? — Практический опыт в IT."
    };

    public SurveyApp() {
        answers.put(KEY_CHILDHOOD, Q_CHILDHOOD[0]);
        answers.put(KEY_TEEN, Q_TEEN[0]);
        answers.put(KEY_YOUTH, Q_YOUTH[0]);

        root.add(buildWelcomeWindow(), W1);
        root.add(buildChildhoodWindow(), W2);
        root.add(buildTeenWindow(), W3);
        root.add(buildYouthWindow(), W4);
        root.add(buildThanksWindow(), W5);

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setContentPane(root);
        frame.setSize(700, 420);
        frame.setLocationRelativeTo(null);
    }

    public void start() {
        cards.show(root, W1);
        frame.setVisible(true);
    }

    // Окно 1: Приветствие
    private JPanel buildWelcomeWindow() {
        JPanel p = new JPanel(new BorderLayout(12, 12));
        p.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel title = new JLabel("Приветствие", SwingConstants.CENTER);
        title.setFont(new Font("SansSerif", Font.BOLD, 24));

        JTextArea info = new JTextArea(
                "Автор программы: Амина (Вариант 1)\n"
                + "Тема: Периоды жизни (справочная анкета)\n\n"
                + "Окно 2 — Мое детство (JList)\n"
                + "Окно 3 — Мое отрочество (JComboBox)\n"
                + "Окно 4 — Моя юность (JRadioButton)\n"
                + "Окно 5 — Спасибо ! (JTable)"
        );
        info.setEditable(false);
        info.setFont(new Font("SansSerif", Font.PLAIN, 14));
        info.setBackground(p.getBackground());

        JButton btnExit = new JButton("Выход");
        JButton btnNext = new JButton("Начать");
        btnExit.addActionListener(e -> frame.dispose());
        btnNext.addActionListener(e -> cards.show(root, W2));

        JPanel nav = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        nav.add(btnExit);
        nav.add(btnNext);

        p.add(title, BorderLayout.NORTH);
        p.add(info, BorderLayout.CENTER);
        p.add(nav, BorderLayout.SOUTH);
        return p;
    }

    // Окно 2: JList
    private JPanel buildChildhoodWindow() {
        JPanel p = new JPanel(new BorderLayout(10, 10));
        p.setBorder(BorderFactory.createEmptyBorder(14, 14, 14, 14));

        JLabel title = new JLabel("Мое детство (до 7 лет) — JList");
        title.setFont(new Font("SansSerif", Font.BOLD, 18));

        listChildhood = new JList<>(Q_CHILDHOOD);
        listChildhood.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        listChildhood.setSelectedIndex(0);

        areaChildhood = new JTextArea(3, 40);
        areaChildhood.setEditable(true);
        areaChildhood.setLineWrap(true);
        areaChildhood.setWrapStyleWord(true);
        areaChildhood.setText(Q_CHILDHOOD[0]);

        listChildhood.addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                String sel = listChildhood.getSelectedValue();
                if (sel != null) {
                    areaChildhood.setText(sel);
                    answers.put(KEY_CHILDHOOD, sel);
                }
            }
        });

        JPanel center = new JPanel(new BorderLayout(8, 8));
        center.add(new JScrollPane(listChildhood), BorderLayout.CENTER);
        center.add(new JScrollPane(areaChildhood), BorderLayout.SOUTH);

        p.add(title, BorderLayout.NORTH);
        p.add(center, BorderLayout.CENTER);
        p.add(navBar(W1, W3, false), BorderLayout.SOUTH);
        return p;
    }

    // Окно 3: JComboBox
    private JPanel buildTeenWindow() {
        JPanel p = new JPanel(new BorderLayout(10, 10));
        p.setBorder(BorderFactory.createEmptyBorder(14, 14, 14, 14));

        JLabel title = new JLabel("Мое отрочество (от 7 до 16 лет) — JComboBox");
        title.setFont(new Font("SansSerif", Font.BOLD, 18));

        comboTeen = new JComboBox<>(Q_TEEN);

        areaTeen = new JTextArea(5, 40);
        areaTeen.setEditable(true);
        areaTeen.setLineWrap(true);
        areaTeen.setWrapStyleWord(true);
        areaTeen.setText(Q_TEEN[0]);

        comboTeen.addActionListener(e -> {
            String sel = (String) comboTeen.getSelectedItem();
            if (sel != null) {
                areaTeen.setText(sel);
                answers.put(KEY_TEEN, sel);
            }
        });

        JPanel center = new JPanel(new BorderLayout(8, 8));
        center.add(comboTeen, BorderLayout.NORTH);
        center.add(new JScrollPane(areaTeen), BorderLayout.CENTER);

        p.add(title, BorderLayout.NORTH);
        p.add(center, BorderLayout.CENTER);
        p.add(navBar(W2, W4, false), BorderLayout.SOUTH);
        return p;
    }

    // Окно 4: JRadioButton
    private JPanel buildYouthWindow() {
        JPanel p = new JPanel(new BorderLayout(10, 10));
        p.setBorder(BorderFactory.createEmptyBorder(14, 14, 14, 14));

        JLabel title = new JLabel("Моя юность (от 16 до 23 лет) — JRadioButton");
        title.setFont(new Font("SansSerif", Font.BOLD, 18));

        JRadioButton r1 = new JRadioButton(Q_YOUTH[0], true);
        JRadioButton r2 = new JRadioButton(Q_YOUTH[1]);
        JRadioButton r3 = new JRadioButton(Q_YOUTH[2]);

        ButtonGroup group = new ButtonGroup();
        group.add(r1);
        group.add(r2);
        group.add(r3);

        areaYouth = new JTextArea(3, 40);
        areaYouth.setEditable(true);
        areaYouth.setLineWrap(true);
        areaYouth.setWrapStyleWord(true);
        areaYouth.setText(Q_YOUTH[0]);

        r1.addActionListener(e -> setYouthAnswer(Q_YOUTH[0]));
        r2.addActionListener(e -> setYouthAnswer(Q_YOUTH[1]));
        r3.addActionListener(e -> setYouthAnswer(Q_YOUTH[2]));

        JPanel radios = new JPanel(new GridLayout(3, 1, 6, 6));
        radios.add(r1);
        radios.add(r2);
        radios.add(r3);

        JPanel center = new JPanel(new BorderLayout(8, 8));
        center.add(radios, BorderLayout.CENTER);
        center.add(new JScrollPane(areaYouth), BorderLayout.SOUTH);

        p.add(title, BorderLayout.NORTH);
        p.add(center, BorderLayout.CENTER);
        p.add(navBar(W3, W5, false), BorderLayout.SOUTH);
        return p;
    }

    private void setYouthAnswer(String text) {
        areaYouth.setText(text);
        answers.put(KEY_YOUTH, text);
    }

    // Окно 5: JTable
    private JPanel buildThanksWindow() {
        JPanel p = new JPanel(new BorderLayout(10, 10));
        p.setBorder(BorderFactory.createEmptyBorder(14, 14, 14, 14));

        JLabel title = new JLabel("Спасибо !", SwingConstants.CENTER);
        title.setFont(new Font("SansSerif", Font.BOLD, 22));

        resultsModel = new DefaultTableModel(new Object[]{"Этап", "Последний выбранный вопрос и ответ"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        JTable table = new JTable(resultsModel);
        table.setRowHeight(28);
        refreshTable();

        p.add(title, BorderLayout.NORTH);
        p.add(new JScrollPane(table), BorderLayout.CENTER);
        p.add(navBar(W4, null, true), BorderLayout.SOUTH);
        return p;
    }

    private void saveCurrentAnswers() {
        if (areaChildhood != null) {
            answers.put(KEY_CHILDHOOD, areaChildhood.getText().trim());
        }
        if (areaTeen != null) {
            answers.put(KEY_TEEN, areaTeen.getText().trim());
        }
        if (areaYouth != null) {
            answers.put(KEY_YOUTH, areaYouth.getText().trim());
        }
    }

    private void refreshTable() {
        resultsModel.setRowCount(0);
        for (Map.Entry<String, String> entry : answers.entrySet()) {
            resultsModel.addRow(new Object[]{entry.getKey(), entry.getValue()});
        }
    }

    private JPanel navBar(String prevCard, String nextCard, boolean isLast) {
        JPanel nav = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));

        if (prevCard != null) {
            JButton btnBack = new JButton("Назад");
            btnBack.addActionListener(e -> {
                saveCurrentAnswers();
                cards.show(root, prevCard);
            });
            nav.add(btnBack);
        }

        if (nextCard != null) {
            JButton btnNext = new JButton("Вперед");
            btnNext.addActionListener(e -> {
                saveCurrentAnswers();
                if (W5.equals(nextCard)) {
                    refreshTable();
                }
                cards.show(root, nextCard);
            });
            nav.add(btnNext);
        }

        if (isLast) {
            JButton btnExit = new JButton("Выход");
            btnExit.addActionListener(e -> frame.dispose());
            nav.add(btnExit);
        }
        return nav;
    }
}
