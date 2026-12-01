package br.ufu.facom.petshop.app;

import br.ufu.facom.petshop.service.SistemaPetShopService;
import br.ufu.facom.petshop.ui.PetShopFrame;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        try {
            for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception ignored) {
        }

        SwingUtilities.invokeLater(() -> {
            SistemaPetShopService sistema = new SistemaPetShopService();
            PetShopFrame tela = new PetShopFrame(sistema);
            tela.setVisible(true);
        });
    }
}