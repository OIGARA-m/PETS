
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class BUTTONS extends JFrame implements ActionListener {
    
    // 1. Make buttons and image label available everywhere
    JRadioButton birdBtn, catBtn, dogBtn, rabbitBtn, pigBtn;
    JLabel imageLabel;
    ButtonGroup group;

    public BUTTONS() {
        // 2. Window setup
        setTitle("Select Your Pet");
        setSize(450, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        
        // 3. Top panel for buttons
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new FlowLayout());
        
        birdBtn = new JRadioButton("Bird");
        catBtn = new JRadioButton("Cat");
        dogBtn = new JRadioButton("Dog");
        rabbitBtn = new JRadioButton("Rabbit");
        pigBtn = new JRadioButton("Pig");
        
        // 4. Group them so only 1 is selected
        group = new ButtonGroup();
        group.add(birdBtn);
        group.add(catBtn);
        group.add(dogBtn);
        group.add(rabbitBtn);
        group.add(pigBtn);
        
        // 5. Add buttons to top panel
        buttonPanel.add(birdBtn);
        buttonPanel.add(catBtn);
        buttonPanel.add(dogBtn);
        buttonPanel.add(rabbitBtn);
        buttonPanel.add(pigBtn);
        
        // 6. Center panel for image
        imageLabel = new JLabel("", SwingConstants.CENTER);
        imageLabel.setPreferredSize(new Dimension(400, 250));
        
        // 7. Add panels to window
        add(buttonPanel, BorderLayout.NORTH);
        add(imageLabel, BorderLayout.CENTER);
        
        // 8. Tell all buttons: "when clicked, call actionPerformed"
        birdBtn.addActionListener(this);
        catBtn.addActionListener(this);
        dogBtn.addActionListener(this);
        rabbitBtn.addActionListener(this);
        pigBtn.addActionListener(this);
        
        // 9. Set Pig as default like your assignment pic
        pigBtn.setSelected(true);
        showPetImage("Pig");
        
        setVisible(true);
    }
    
    // This runs every time you click a button
    public void actionPerformed(ActionEvent e) {
        String pet = e.getActionCommand();
        showPetImage(pet);
        JOptionPane.showMessageDialog(this, "You selected: " + pet);
    }
    
    // This method loads and shows the image
    void showPetImage(String pet) {
        String filename = pet.toLowerCase() + ".jpg";
        System.out.println("Looking for: " + new java.io.File(filename).getAbsolutePath());
        ImageIcon icon = new ImageIcon(filename);
        
        // Resize image to fit nicely
        Image img = icon.getImage().getScaledInstance(300, 200, Image.SCALE_SMOOTH);
        imageLabel.setIcon(new ImageIcon(img));
    }
    
    // This starts the program
    public static void main(String[] args) {
        new BUTTONS();
    }
}
