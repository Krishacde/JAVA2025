import java.awt.*;
import java.awt.event.*;
import java.io.*;
import javax.swing.*;
import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;

class DrawArea extends JPanel
{
    public DrawArea()
    {
        setBackground(Color.WHITE);

        addMouseListener(new MouseAdapter() {
            public void mousePressed(MouseEvent e) {
                Graphics g = getGraphics();
                g.drawLine(e.getX(), e.getY(), e.getX(), e.getY());
            }
        });

        addMouseMotionListener(new MouseMotionAdapter() {
            public void mouseDragged(MouseEvent e) {
                Graphics g = getGraphics();
                g.drawLine(e.getX(), e.getY(), e.getX(), e.getY());
            }
        });
    }

    // ⭐ SUPER EASY SAVE DRAWING
    public void saveImage(File file) throws Exception
    {
        BufferedImage bi = new BufferedImage(getWidth(), getHeight(), BufferedImage.TYPE_INT_RGB);
        Graphics g = bi.getGraphics();
        paint(g);
        g.dispose();
        ImageIO.write(bi, "png", file);
    }

    public void clear()
    {
        repaint();
    }
}

class MyNotePad extends JFrame implements ActionListener
{
    JTextArea jta;
    MenuBar mb;
    Menu fi, ed, vi;

    MenuItem ne, op, sa, sas, ex;
    MenuItem cut, copy, paste, selectAll;
    MenuItem wrap, incFont, decFont;
    MenuItem clearDraw, saveDraw;

    JScrollPane jsp;
    JSplitPane split;

    DrawArea drawPanel;

    boolean isWrapped = false;
    int fontSize = 20;
    String currentFile = null;

    MyNotePad(String s)
    {
        super(s);

        // Menus
        mb = new MenuBar();
        fi = new Menu("File");
        ed = new Menu("Edit");
        vi = new Menu("View");

        // File Menu Items
        ne  = new MenuItem("New");
        op  = new MenuItem("Open");
        sa  = new MenuItem("Save");
        sas = new MenuItem("Save As");
        ex  = new MenuItem("Exit");

        // Edit
        cut = new MenuItem("Cut");
        copy = new MenuItem("Copy");
        paste = new MenuItem("Paste");
        selectAll = new MenuItem("Select All");

        // View
        wrap = new MenuItem("Word Wrap");
        incFont = new MenuItem("Increase Font");
        decFont = new MenuItem("Decrease Font");
        clearDraw = new MenuItem("Clear Drawing");
        saveDraw = new MenuItem("Save Drawing");

        // Add Listeners
        ne.addActionListener(this);
        op.addActionListener(this);
        sa.addActionListener(this);
        sas.addActionListener(this);
        ex.addActionListener(this);

        cut.addActionListener(this);
        copy.addActionListener(this);
        paste.addActionListener(this);
        selectAll.addActionListener(this);

        wrap.addActionListener(this);
        incFont.addActionListener(this);
        decFont.addActionListener(this);
        clearDraw.addActionListener(this);
        saveDraw.addActionListener(this);

        // Add Items to Menus
        fi.add(ne); fi.add(op); fi.add(sa); fi.add(sas); fi.add(ex);
        ed.add(cut); ed.add(copy); ed.add(paste); ed.add(selectAll);
        vi.add(wrap); vi.add(incFont); vi.add(decFont); 
        vi.add(clearDraw); vi.add(saveDraw);

        // Add Menus
        mb.add(fi); mb.add(ed); mb.add(vi);
        setMenuBar(mb);

        // TEXT AREA
        jta = new JTextArea();
        jta.setFont(new Font("Arial", Font.PLAIN, fontSize));
        jsp = new JScrollPane(jta);

        // DRAWING AREA
        drawPanel = new DrawArea();

        // Split Layout
        split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, jsp, drawPanel);
        split.setDividerLocation(900);
        add(split);

        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }

    public void actionPerformed(ActionEvent ae)
    {
        String lab = ae.getActionCommand();

        if (lab.equals("New")) {
            jta.setText("");
            currentFile = null;
        }
        else if (lab.equals("Exit")) {
            System.exit(0);
        }
        else if (lab.equals("Open")) {
            FileDialog fd = new FileDialog(this, "Open File", FileDialog.LOAD);
            fd.setVisible(true);
        }
        else if (lab.equals("Cut")) jta.cut();
        else if (lab.equals("Copy")) jta.copy();
        else if (lab.equals("Paste")) jta.paste();
        else if (lab.equals("Select All")) jta.selectAll();

        else if (lab.equals("Word Wrap")) {
            isWrapped = !isWrapped;
            jta.setLineWrap(isWrapped);
            jta.setWrapStyleWord(isWrapped);
        }

        else if (lab.equals("Increase Font")) {
            fontSize += 2;
            jta.setFont(new Font("Arial", Font.PLAIN, fontSize));
        }

        else if (lab.equals("Decrease Font")) {
            if (fontSize > 6) {
                fontSize -= 2;
                jta.setFont(new Font("Arial", Font.PLAIN, fontSize));
            }
        }

        else if (lab.equals("Clear Drawing")) {
            drawPanel.clear();
        }

        else if (lab.equals("Save Drawing")) {
            FileDialog fd = new FileDialog(this, "Save Drawing", FileDialog.SAVE);
            fd.setVisible(true);

            if (fd.getFile() != null) {
                try {
                    File f = new File(fd.getDirectory() + fd.getFile() + ".png");
                    drawPanel.saveImage(f);
                } catch (Exception e) {}
            }
        }
    }
}

public class NotePad
{
    public static void main(String[] args)
    {
        MyNotePad np = new MyNotePad("EASY NOTEPAD + DRAWING");
        np.setVisible(true);
        np.setSize(1400, 700);
        np.setLocation(50, 50);
    }
}
