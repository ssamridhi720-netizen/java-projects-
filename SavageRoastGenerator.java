import javax.swing.*;
import java.awt.*;
import java.util.*;

/* ================= EMOJI BACKGROUND PANEL ================= */
class BigEmojiPanel extends JPanel {

    private java.util.List<String> roasts = new ArrayList<>();
    private int emojiType = new Random().nextInt(6);

    public void setRoasts(java.util.List<String> r) {
        roasts = r;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);

        int w = getWidth();
        int h = getHeight();

        /* BACKGROUND */
        g2.setColor(new Color(25, 25, 35));
        g2.fillRect(0, 0, w, h);

        /* BIG EMOJI */
        int size = Math.min(w, h) - 120;
        int x = (w - size) / 2;
        int y = (h - size) / 2 - 80;

        Color[] emojiColors = {
                new Color(255, 215, 0),
                new Color(255, 200, 0),
                new Color(255, 185, 0),
                new Color(255, 230, 120),
                new Color(255, 190, 0),
                new Color(255, 220, 50)
        };

        g2.setColor(emojiColors[emojiType]);
        g2.fillOval(x, y, size, size);

        g2.setColor(Color.BLACK);
        g2.fillOval(x + size / 3 - 30, y + size / 3, 40, 50);
        g2.fillOval(x + 2 * size / 3 - 30, y + size / 3, 40, 50);

        g2.setStroke(new BasicStroke(8));
        g2.drawArc(x + size / 4, y + size / 2,
                size / 2, size / 3, 0,
                emojiType % 2 == 0 ? -180 : 180);

        /* TEXT BOX */
        int boxY = h / 2 + 60;
        g2.setColor(new Color(0, 0, 0, 150));
        g2.fillRoundRect(80, boxY - 40, w - 160, roasts.size() * 40 + 30, 30, 30);

        g2.setFont(new Font("Arial", Font.BOLD, 22));
        g2.setColor(Color.WHITE);

        int ty = boxY;
        for (String s : roasts) {
            int tw = g2.getFontMetrics().stringWidth(s);
            g2.drawString(s, (w - tw) / 2, ty);
            ty += 38;
        }
    }
}

/* ================= MAIN CLASS ================= */
public class SavageRoastGenerator {

    JFrame f1, f2;
    JTextField name, age, habit, secret;
    JRadioButton mild, savage;

    public SavageRoastGenerator() {
        firstFrame();
    }

    /* ================= FIRST FRAME ================= */
    void firstFrame() {
        f1 = new JFrame("Savage Roast Generator");
        f1.setSize(520, 560);
        f1.setLayout(null);
        f1.getContentPane().setBackground(new Color(255, 182, 193));
        f1.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel title = new JLabel("SAVAGE ROAST GENERATOR", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 24));
        title.setBounds(40, 20, 440, 40);

        name = new JTextField();
        age = new JTextField();
        habit = new JTextField();
        secret = new JTextField();

        age.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent e) {
                if (!Character.isDigit(e.getKeyChar())) e.consume();
            }
        });

        JLabel[] labels = {
                new JLabel("Name:"), new JLabel("Age:"),
                new JLabel("Bad Habit:"), new JLabel("Secret:")
        };

        JTextField[] fields = {name, age, habit, secret};

        int y = 100;
        for (int i = 0; i < labels.length; i++) {
            labels[i].setBounds(80, y, 120, 25);
            fields[i].setBounds(220, y, 200, 25);
            f1.add(labels[i]);
            f1.add(fields[i]);
            y += 40;
        }

        mild = new JRadioButton("Mild 😇");
        savage = new JRadioButton("Savage 😈");
        mild.setBackground(new Color(255, 182, 193));
        savage.setBackground(new Color(255, 182, 193));

        ButtonGroup bg = new ButtonGroup();
        bg.add(mild);
        bg.add(savage);

        mild.setBounds(160, 270, 90, 30);
        savage.setBounds(260, 270, 100, 30);

        JButton btn = new JButton("🔥 BREAK YOUR EGO 🔥");
        btn.setBounds(140, 330, 240, 50);

        btn.addActionListener(e -> {
            if (!isFilled()) {
                JOptionPane.showMessageDialog(f1,
                        "⚠️ Pehle saari details fill kar bhai!",
                        "Alert", JOptionPane.WARNING_MESSAGE);
                return;
            }
            secondFrame();
            f1.dispose();
        });

        f1.add(title);
        f1.add(mild);
        f1.add(savage);
        f1.add(btn);
        f1.setVisible(true);
    }

    boolean isFilled() {
        return !name.getText().trim().isEmpty()
                && !age.getText().trim().isEmpty()
                && !habit.getText().trim().isEmpty()
                && !secret.getText().trim().isEmpty()
                && (mild.isSelected() || savage.isSelected());
    }

    /* ================= SECOND FRAME ================= */
    void secondFrame() {
        f2 = new JFrame("🔥 ROAST ZONE 🔥");
        f2.setSize(900, 650);
        f2.setLayout(new BorderLayout());
        f2.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        BigEmojiPanel panel = new BigEmojiPanel();

        ArrayList<String> show = generateRoasts(
                name.getText(),
                habit.getText(),
                secret.getText(),
                mild.isSelected()
        );

        panel.setRoasts(show);

        JButton calm = new JButton("😌 CALM YOUR EGO");
        calm.setFont(new Font("Arial", Font.BOLD, 18));
        calm.addActionListener(e -> {
            f2.dispose();
            new SavageRoastGenerator();
        });

        f2.add(panel, BorderLayout.CENTER);
        f2.add(calm, BorderLayout.SOUTH);
        f2.setVisible(true);
    }

    /* ================= DYNAMIC ROAST GENERATOR ================= */
    ArrayList<String> generateRoasts(String name, String habit, String secret, boolean isMild) {
        ArrayList<String> roasts = new ArrayList<>();

        if (isMild) {
            roasts.add("%s, tumhari habit '%s' sabko smile de deti hai 😅");
            roasts.add("%s, secret '%s' sirf tumhare diary me safe hai 📖");
            roasts.add("%s, tum '%s' me pro ho par thoda lazy 😇");
            roasts.add("%s, log tumhare '%s' pe quietly laugh karte hai 😆");
            roasts.add("%s, tumhari habit '%s' weekend ke liye perfect excuse hai 😴");
            roasts.add("%s, '%s' tumhare liye talent hai, sab ke liye cute distraction 😌");
            roasts.add("%s, secret '%s' bas tumhare liye inside joke hai 🤫");
            roasts.add("%s, tum '%s' karte ho aur style maintain karte ho ✨");
            roasts.add("%s, tumhari habit '%s' friends ko entertain karti hai 😂");
            roasts.add("%s, secret '%s' pe tum thoda mysterious lagte ho 🕵️");
            roasts.add("%s, '%s' me tum relaxed king ho 👑");
            roasts.add("%s, tumhari habit '%s' sabko chill mode me daal deti hai 😎");
            roasts.add("%s, secret '%s' bas fun ka part hai 🎉");
            roasts.add("%s, tum '%s' karte ho aur sabko hasi aati hai 😁");
            roasts.add("%s, tumhari habit '%s' weekend ka highlight hai 🌸");
            roasts.add("%s, secret '%s' ko sirf select log samajhte hai 😏");
            roasts.add("%s, tum '%s' me relaxed aur cute lagte ho 🐢");
            roasts.add("%s, tumhari habit '%s' sabko inspire karti hai 😇");
            roasts.add("%s, secret '%s' pe sabko curiosity hoti hai 🤔");
            roasts.add("%s, tum '%s' me master aur chill combo ho 🛋️");

        } else {
            roasts.add("%s, tumhari habit '%s' se office me panic failta hai 😈");
            roasts.add("%s, secret '%s' se log darr ke soye nahi 💀");
            roasts.add("%s, '%s' tumhare liye talent hai, baaki ke liye disaster 🤡");
            roasts.add("%s, tumhari secret '%s' viral hone se bach nahi sakti 😎");
            roasts.add("%s, habit '%s' dekh ke boss resign kar denge 😤");
            roasts.add("%s, '%s' karte karte log aankh phad dete hai 👀");
            roasts.add("%s, secret '%s' public ho gaya toh meme ban jaoge 😂");
            roasts.add("%s, tumhari habit '%s' warning sign hai ⚠️");
            roasts.add("%s, '%s' kar ke tum legend ban sakte ho, ya disaster 😈");
            roasts.add("%s, secret '%s' itni savage hai ki log shock ho jaaye 💥");
            roasts.add("%s, habit '%s' dekh ke sab bhag jaate hai 🏃");
            roasts.add("%s, '%s' tumhare liye party ka invitation hai 🎉");
            roasts.add("%s, secret '%s' se log blackmail mode me aa jaaye 😎");
            roasts.add("%s, tumhari habit '%s' boss ke nightmares hai 😱");
            roasts.add("%s, '%s' se sabko tension hoti hai 😤");
            roasts.add("%s, secret '%s' itni risky hai ki adventure lagti hai 🧨");
            roasts.add("%s, habit '%s' kar ke tum sabko confuse kar dete ho 🤯");
            roasts.add("%s, '%s' tumhare liye weapon hai, sab ke liye challenge 😈");
            roasts.add("%s, secret '%s' ke liye sab log whisper karte hai 🤫");
            roasts.add("%s, tumhari habit '%s' sabko horror movie jaisa feel deti hai 👻");
        }

        // Format with actual user input
        ArrayList<String> finalRoasts = new ArrayList<>();
        for (String r : roasts) {
            finalRoasts.add(String.format(r, name, r.contains("%s") && r.indexOf("%s")!=0 ? secret : habit));
        }

        Collections.shuffle(finalRoasts);
        return new ArrayList<>(finalRoasts.subList(0, 5)); // top 5 per display
    }

    public static void main(String[] args) {
        new SavageRoastGenerator();
    }
}
