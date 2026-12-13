/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package GUI;
import Gerenciamento.*;
/**
 *
 * @author Khalil e Marcella
 */
public class TelaInicial extends javax.swing.JFrame {
    private GerenciadorClientes gc;
    private GerenciadorLocacoes gl;
    private GerenciadorEquipamentos ge;
    
    public TelaInicial(GerenciadorClientes gc, GerenciadorEquipamentos ge, GerenciadorLocacoes gl) {
        this.gc = gc;
        this.ge = ge;
        this.gl = gl;
        initComponents();
        setLocationRelativeTo(null);
        setResizable(false);
    }


    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        botaoEquipamentos = new javax.swing.JButton();
        botaoClientes = new javax.swing.JButton();
        botaoLocacoes = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(29, 45, 68));

        jLabel1.setFont(new java.awt.Font("League Spartan SemiBold", 1, 48)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(240, 235, 216));
        jLabel1.setText("Close & Cena Locações");

        jLabel3.setBackground(new java.awt.Color(240, 235, 216));
        jLabel3.setFont(new java.awt.Font("League Spartan SemiBold", 1, 36)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(240, 235, 216));
        jLabel3.setText("Selecione uma opção");

        botaoEquipamentos.setBackground(new java.awt.Color(145, 169, 200));
        botaoEquipamentos.setFont(new java.awt.Font("League Spartan SemiBold", 0, 18)); // NOI18N
        botaoEquipamentos.setForeground(new java.awt.Color(1, 19, 45));
        botaoEquipamentos.setText("Equipamentos");
        botaoEquipamentos.setBorderPainted(false);
        botaoEquipamentos.addActionListener(this::botaoEquipamentosActionPerformed);

        botaoClientes.setBackground(new java.awt.Color(145, 169, 200));
        botaoClientes.setFont(new java.awt.Font("League Spartan SemiBold", 0, 18)); // NOI18N
        botaoClientes.setForeground(new java.awt.Color(1, 19, 45));
        botaoClientes.setText("Clientes");
        botaoClientes.setBorderPainted(false);
        botaoClientes.addActionListener(this::botaoClientesActionPerformed);

        botaoLocacoes.setBackground(new java.awt.Color(145, 169, 200));
        botaoLocacoes.setFont(new java.awt.Font("League Spartan SemiBold", 0, 18)); // NOI18N
        botaoLocacoes.setForeground(new java.awt.Color(1, 19, 45));
        botaoLocacoes.setText("Gerenciamento de Locações");
        botaoLocacoes.setBorderPainted(false);
        botaoLocacoes.addActionListener(this::botaoLocacoesActionPerformed);

        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Design/IconeG.png"))); // NOI18N

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel1)
                .addGap(208, 208, 208))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(73, 73, 73)
                        .addComponent(jLabel3))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(103, 103, 103)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(botaoLocacoes, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(botaoClientes, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(botaoEquipamentos, javax.swing.GroupLayout.PREFERRED_SIZE, 274, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 97, Short.MAX_VALUE)
                .addComponent(jLabel2)
                .addGap(96, 96, 96))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addComponent(jLabel1)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(36, 36, 36)
                        .addComponent(jLabel3)
                        .addGap(47, 47, 47)
                        .addComponent(botaoEquipamentos, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(28, 28, 28)
                        .addComponent(botaoClientes, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(28, 28, 28)
                        .addComponent(botaoLocacoes, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(26, 26, 26)
                        .addComponent(jLabel2)))
                .addContainerGap(95, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void botaoEquipamentosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botaoEquipamentosActionPerformed
        new TelaEquipamentos(gc, ge, gl).setVisible(true);
        dispose();
    }//GEN-LAST:event_botaoEquipamentosActionPerformed

    private void botaoClientesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botaoClientesActionPerformed
        new TelaClientes(gc, ge, gl).setVisible(true);
        dispose();
    }//GEN-LAST:event_botaoClientesActionPerformed

    private void botaoLocacoesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botaoLocacoesActionPerformed
        new TelaGerenciamento(gc, ge, gl).setVisible(true);
        dispose();
    }//GEN-LAST:event_botaoLocacoesActionPerformed

    

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton botaoClientes;
    private javax.swing.JButton botaoEquipamentos;
    private javax.swing.JButton botaoLocacoes;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JPanel jPanel1;
    // End of variables declaration//GEN-END:variables
}
