package hust.soict.computerscience.aims.screen.manager;

import hust.soict.computerscience.aims.media.Media;
import hust.soict.computerscience.aims.exception.PlayerException;
import hust.soict.computerscience.aims.media.Playable;
import java.awt.*;
import javax.swing.*;

public class MediaStore extends JPanel {
    private Media media;

    public MediaStore(Media media) {
        this.media = media;
        this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

        JLabel title = new JLabel(media.getTitle());
        title.setFont(new Font(title.getFont().getName(), Font.PLAIN, 15));
        title.setAlignmentX(CENTER_ALIGNMENT);

        JLabel cost = new JLabel("" + media.getCost() + " $");
        cost.setAlignmentX(CENTER_ALIGNMENT);

        JPanel container = new JPanel();
        container.setLayout(new FlowLayout(FlowLayout.CENTER));

        if (media instanceof Playable) {
            JButton playButton = new JButton("Play");
            playButton.addActionListener(e -> showPlayDialog());
            container.add(playButton);
        }

        this.add(Box.createVerticalGlue());
        this.add(title);
        this.add(cost);
        this.add(Box.createVerticalGlue());
        this.add(container);

        this.setBorder(BorderFactory.createLineBorder(Color.BLACK));
    }

    private void showPlayDialog() {
        JDialog dialog = new JDialog(
            SwingUtilities.getWindowAncestor(this),
            "Playing " + media.getTitle(), 
            Dialog.ModalityType.APPLICATION_MODAL
        );

        String info;
        try {
            info = ((Playable) media).getPlayInfo();
        } catch (PlayerException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(),
                    "Cannot play " + media.getTitle(), JOptionPane.ERROR_MESSAGE);
            return;
        }
        JTextArea text = new JTextArea(info);
        text.setEditable(false);

        dialog.add(new JScrollPane(text));
        dialog.setSize(350, 200);
        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);
    }
}