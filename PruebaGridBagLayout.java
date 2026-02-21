import javax.swing.*;
import java.awt.*;

class VentanaInicio extends JFrame {
    
    public VentanaInicio() {

        setLayout(new GridBagLayout());
        GridBagConstraints gbcPrincipal = new GridBagConstraints();
        gbcPrincipal.insets = new Insets(10, 10, 10, 10);
        gbcPrincipal.fill = GridBagConstraints.BOTH;
        setTitle("Simulación de Formulario de Registro");
        setSize(800, 550); 
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null); 
        setVisible(true); 
        


        JPanel pnlOpciones = new JPanel(new GridBagLayout());
        GridBagConstraints gbcOpc = new GridBagConstraints();
        gbcOpc.anchor = GridBagConstraints.WEST;
        gbcOpc.fill = GridBagConstraints.HORIZONTAL;
        gbcOpc.gridx = 0;
        gbcOpc.weightx = 1.0;
        gbcOpc.insets = new Insets(2, 5, 2, 5);


        pnlOpciones.add(new JLabel("The Classic Form includes all visible fields for this list."), gbcOpc);
        
        JLabel lblFormOpt = new JLabel("Form options");
        lblFormOpt.setFont(new Font("Arial", Font.BOLD, 14));
        gbcOpc.gridy = 1; pnlOpciones.add(lblFormOpt, gbcOpc);
        
        gbcOpc.gridy = 2; pnlOpciones.add(new JLabel("Include the following:"), gbcOpc);
        gbcOpc.gridy = 3; pnlOpciones.add(new JCheckBox("a title for your form", true), gbcOpc);
        gbcOpc.gridy = 4; pnlOpciones.add(new JTextField("Subscribe to our mailing list"), gbcOpc);
        
        ButtonGroup group = new ButtonGroup();
        JRadioButton rb1 = new JRadioButton("only required fields");
        JRadioButton rb2 = new JRadioButton("all fields", true);
        group.add(rb1); group.add(rb2);
        gbcOpc.gridy = 5; pnlOpciones.add(rb1, gbcOpc);
        gbcOpc.gridy = 6; pnlOpciones.add(rb2, gbcOpc);
        
        gbcOpc.gridy = 7; pnlOpciones.add(new JLabel("(edit required fields in the form builder)"), gbcOpc);
        gbcOpc.gridy = 8; pnlOpciones.add(new JCheckBox("interest group fields", true), gbcOpc);
        gbcOpc.gridy = 9; pnlOpciones.add(new JCheckBox("required field indicators", true), gbcOpc);

        gbcOpc.gridy = 10; gbcOpc.insets = new Insets(15, 5, 2, 5);
        pnlOpciones.add(new JLabel("Set form width"), gbcOpc);
        gbcOpc.gridy = 11; gbcOpc.insets = new Insets(2, 5, 2, 5);
        pnlOpciones.add(new JTextField(), gbcOpc);
        
        gbcOpc.gridy = 12; gbcOpc.insets = new Insets(15, 5, 2, 5);
        JLabel lblEnhance = new JLabel("Enhance your form");
        lblEnhance.setFont(new Font("Arial", Font.PLAIN, 12));
        pnlOpciones.add(lblEnhance, gbcOpc);
        
        gbcOpc.gridy = 13; gbcOpc.insets = new Insets(2, 5, 2, 5);
        pnlOpciones.add(new JCheckBox("enable evil popup mode"), gbcOpc);
        gbcOpc.gridy = 14; pnlOpciones.add(new JCheckBox("disable all JavaScript"), gbcOpc);
        gbcOpc.gridy = 15; pnlOpciones.add(new JCheckBox("include archive link"), gbcOpc);
        gbcOpc.gridy = 16; pnlOpciones.add(new JCheckBox("include MonkeyRewards link"), gbcOpc);

        gbcPrincipal.gridx = 0; gbcPrincipal.gridy = 0;
        gbcPrincipal.weightx = 0.3; gbcPrincipal.gridheight = 2;
        add(pnlOpciones, gbcPrincipal);

        JPanel pnlPreview = new JPanel(new GridBagLayout());
        pnlPreview.setBorder(BorderFactory.createTitledBorder("Preview"));
        GridBagConstraints gbcPre = new GridBagConstraints();
        gbcPre.fill = GridBagConstraints.HORIZONTAL;
        gbcPre.weightx = 1.0;
        gbcPre.gridx = 0;
        gbcPre.insets = new Insets(5, 5, 5, 5);

        gbcPre.gridy = 0; gbcPre.anchor = GridBagConstraints.EAST;
        pnlPreview.add(new JLabel("* indicates required"), gbcPre);
        
        gbcPre.gridy = 1; gbcPre.anchor = GridBagConstraints.WEST;
        pnlPreview.add(new JLabel("Email Address *"), gbcPre);

        gbcPre.gridy = 2; 
        pnlPreview.add(new JFormattedTextField(), gbcPre);

        gbcPre.gridy = 3; pnlPreview.add(new JLabel("First Name"), gbcPre);
        gbcPre.gridy = 4; pnlPreview.add(new JTextField(), gbcPre);
        gbcPre.gridy = 5; pnlPreview.add(new JLabel("Last Name"), gbcPre);
        gbcPre.gridy = 6; pnlPreview.add(new JTextField(), gbcPre);

        JButton btnSub = new JButton("Subscribe");
        try {
            btnSub.setIcon(new ImageIcon(getClass().getResource("/icon.png")));
        } catch(Exception e) {}
        
        gbcPre.gridy = 7; gbcPre.fill = GridBagConstraints.NONE;
        pnlPreview.add(btnSub, gbcPre);

        gbcPrincipal.gridx = 1; gbcPrincipal.gridy = 0;
        gbcPrincipal.weightx = 0.7; gbcPrincipal.gridheight = 1;
        add(pnlPreview, gbcPrincipal);

        JPanel pnlCopy = new JPanel(new BorderLayout());
        pnlCopy.add(new JLabel("Copy/paste onto your site"), BorderLayout.NORTH);
        JTextArea areaCodigo = new JTextArea(10, 40);
        areaCodigo.setText("<div id=\"mc_embed_signup\">\n<form action=\"...\" method=\"post\">\n...");

        gbcPrincipal.gridx = 1; gbcPrincipal.gridy = 1;
        add(pnlCopy, gbcPrincipal);

    }
}

public class PruebaGridBagLayout {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new VentanaInicio();
            }
        });
    }
}
