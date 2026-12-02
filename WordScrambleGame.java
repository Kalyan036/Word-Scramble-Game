import javax.swing.*;
import java.awt.*;
import java.util.*;
import java.util.List;

public class WordScrambleGame extends JFrame {

    private static final String[] W = {
        "ALGORITHM", "VARIABLE", "INTERFACE", "INHERITANCE", "POLYMORPHISM",
        "EXCEPTION", "ITERATOR", "COLLECTION", "COMPILER", "DEBUGGING",
        "ENCAPSULATION", "RECURSION", "SYNTAX", "PACKAGE", "THREAD"
    };

    private static final int T = 30;

    private final JLabel a;
    private final JLabel b;
    private final JLabel c;
    private final JLabel d;
    private final JLabel e;
    private final JLabel f;
    private final JTextField g;
    private final JButton h;
    private final JButton i;
    private final JButton j;

    private final Random r = new Random();
    private javax.swing.Timer k;

    private String w;
    private int x;
    private int s = 0;
    private int m = 0;
    private int l = T;

    public WordScrambleGame() {
        setTitle("Word Scramble Game");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(460, 380);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JPanel p = new JPanel(new GridLayout(1, 3, 8, 8));
        p.setBorder(BorderFactory.createEmptyBorder(12, 12, 0, 12));

        a = lbl("Score: 0");
        b = lbl("High Score: 0");
        c = lbl("Time: " + T + "s");

        p.add(a);
        p.add(b);
        p.add(c);
        add(p, BorderLayout.NORTH);

        JPanel q = new JPanel();
        q.setLayout(new BoxLayout(q, BoxLayout.Y_AXIS));
        q.setBorder(BorderFactory.createEmptyBorder(10, 16, 10, 16));

        d = new JLabel("", SwingConstants.CENTER);
        d.setAlignmentX(Component.CENTER_ALIGNMENT);
        d.setFont(new Font("Monospaced", Font.BOLD, 30));
        d.setForeground(new Color(25, 65, 130));

        e = new JLabel("Hint: None yet", SwingConstants.CENTER);
        e.setAlignmentX(Component.CENTER_ALIGNMENT);
        e.setFont(new Font("SansSerif", Font.ITALIC, 14));
        e.setForeground(new Color(90, 90, 90));

        g = new JTextField();
        g.setMaximumSize(new Dimension(280, 38));
        g.setFont(new Font("SansSerif", Font.PLAIN, 20));
        g.setHorizontalAlignment(JTextField.CENTER);

        f = new JLabel("Unscramble the letters and press Enter or Submit!", SwingConstants.CENTER);
        f.setAlignmentX(Component.CENTER_ALIGNMENT);
        f.setFont(new Font("SansSerif", Font.BOLD, 14));

        q.add(d);
        q.add(Box.createVerticalStrut(10));
        q.add(e);
        q.add(Box.createVerticalStrut(14));
        q.add(g);
        q.add(Box.createVerticalStrut(12));
        q.add(f);

        add(q, BorderLayout.CENTER);

        JPanel u = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        h = new JButton("Submit");
        i = new JButton("Hint (-2 pts)");
        j = new JButton("Skip");

        h.setFont(new Font("SansSerif", Font.BOLD, 14));
        i.setFont(new Font("SansSerif", Font.PLAIN, 14));
        j.setFont(new Font("SansSerif", Font.PLAIN, 14));

        u.add(h);
        u.add(i);
        u.add(j);
        add(u, BorderLayout.SOUTH);

        h.addActionListener(v -> chk());
        g.addActionListener(v -> chk());
        i.addActionListener(v -> hnt());
        j.addActionListener(v -> skp());

        k = new javax.swing.Timer(1000, v -> {
            l--;
            c.setText("Time: " + l + "s");
            if (l <= 0) {
                k.stop();
                f.setText("Time's up! Word was: " + w);
                f.setForeground(new Color(180, 35, 35));
                s = Math.max(0, s - 3);
                upd();
                nxt();
            }
        });

        nxt();
    }

    private JLabel lbl(String t) {
        JLabel z = new JLabel(t, SwingConstants.CENTER);
        z.setFont(new Font("SansSerif", Font.BOLD, 14));
        z.setOpaque(true);
        z.setBackground(new Color(240, 244, 248));
        z.setBorder(BorderFactory.createEmptyBorder(8, 6, 8, 6));
        return z;
    }

    private void nxt() {
        k.stop();
        w = W[r.nextInt(W.length)];
        String y = shf(w);

        d.setText(spc(y));
        x = 0;
        e.setText("Hint: None yet (Length: " + w.length() + " letters)");
        g.setText("");
        g.requestFocusInWindow();

        l = T;
        c.setText("Time: " + l + "s");
        k.start();
    }

    private String shf(String y) {
        List<Character> z = new ArrayList<>();
        for (char ch : y.toCharArray()) {
            z.add(ch);
        }

        StringBuilder sb;
        int n = 0;
        do {
            Collections.shuffle(z, r);
            sb = new StringBuilder(z.size());
            for (char ch : z) {
                sb.append(ch);
            }
            n++;
        } while (sb.toString().equals(y) && n < 10);

        return sb.toString();
    }

    private String spc(String y) {
        StringBuilder sb = new StringBuilder();
        for (int n = 0; n < y.length(); n++) {
            sb.append(y.charAt(n));
            if (n < y.length() - 1) {
                sb.append(' ');
            }
        }
        return sb.toString();
    }

    private void hnt() {
        if (x < w.length()) {
            x++;
            String y = w.substring(0, x);
            String z = "_".repeat(w.length() - x);
            e.setText("Hint: " + spc(y + z));
            s = Math.max(0, s - 2);
            f.setText("Hint revealed (-2 pts).");
            f.setForeground(new Color(140, 95, 10));
            upd();
        } else {
            f.setText("All letters already hinted!");
            f.setForeground(new Color(90, 90, 90));
        }
        g.requestFocusInWindow();
    }

    private void skp() {
        f.setText("Skipped! Answer was: " + w);
        f.setForeground(new Color(140, 95, 10));
        nxt();
    }

    private void chk() {
        String y = g.getText().trim().toUpperCase();
        if (y.isEmpty()) {
            f.setText("Please enter a word first.");
            f.setForeground(new Color(180, 35, 35));
            return;
        }

        if (y.equals(w)) {
            int o = 10 + (l / 5);
            s += o;
            if (s > m) {
                m = s;
            }
            f.setText("Correct! +" + o + " points.");
            f.setForeground(new Color(20, 130, 60));
            upd();
            nxt();
        } else {
            f.setText("Not quite — try again!");
            f.setForeground(new Color(180, 35, 35));
            g.selectAll();
            g.requestFocusInWindow();
        }
    }

    private void upd() {
        a.setText("Score: " + s);
        b.setText("High Score: " + m);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new WordScrambleGame().setVisible(true));
    }
}