import view.CalculadoraView;

import javax.swing.*;

void main(){
    SwingUtilities.invokeLater(()->{
        new CalculadoraView().setVisible(true);
    });
}