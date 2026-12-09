import java.awt.FlowLayout;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

public class RegistrationForm {

    /**
     * Builds the form panel with two stacked label/text-field rows and a
     * centred row of buttons underneath.
     *
     * @return the form's root panel
     */
    public static JPanel buildForm() {
        JPanel root = new JPanel();
        root.setLayout(new BoxLayout(root, BoxLayout.Y_AXIS));

        JPanel firstNameRow = new JPanel(new FlowLayout(FlowLayout.CENTER));
        firstNameRow.add(new JLabel("First name:"));
        firstNameRow.add(new JTextField(12));

        JPanel lastNameRow = new JPanel(new FlowLayout(FlowLayout.CENTER));
        lastNameRow.add(new JLabel("Last name:"));
        lastNameRow.add(new JTextField(12));

        JPanel buttonRow = new JPanel(new FlowLayout(FlowLayout.CENTER));
        buttonRow.add(new JButton("Submit"));
        buttonRow.add(new JButton("Cancel"));

        root.add(firstNameRow);
        root.add(lastNameRow);
        root.add(buttonRow);

        return root;
    }

    /** Shows the form in a window so you can compare it with the target picture. */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(
                () -> {
                    JFrame frame = new JFrame("Registration");
                    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                    frame.setContentPane(buildForm());
                    frame.pack();
                    frame.setVisible(true);
                });
    }
}
