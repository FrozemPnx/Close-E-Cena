/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package GUI;

import Gerenciamento.GerenciadorClientes;
import Gerenciamento.GerenciadorEquipamentos;
import Gerenciamento.GerenciadorLocacoes;

/**
 *
 * @author Khali
 */
public class TelaClientes extends javax.swing.JFrame {
    
    private GerenciadorClientes gc;
    private GerenciadorLocacoes gl;
    private GerenciadorEquipamentos ge;
    public TelaClientes(GerenciadorClientes gc, GerenciadorEquipamentos ge, GerenciadorLocacoes gl) {
        this.gc = gc;
        this.ge = ge;
        this.gl = gl;
        initComponents();
        setLocationRelativeTo(null);
        setResizable(false);
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel2 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        botaoTelaCadastroCliente = new javax.swing.JButton();
        botaoConsultarCliente = new javax.swing.JButton();
        botaoVoltar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setSize(new java.awt.Dimension(955, 531));

        jPanel2.setBackground(new java.awt.Color(29, 45, 68));

        jLabel1.setBackground(new java.awt.Color(240, 235, 216));
        jLabel1.setFont(new java.awt.Font("League Spartan SemiBold", 1, 36)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(29, 45, 68));
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Design/IconeP.png"))); // NOI18N
        jLabel1.setLabelFor(jLabel1);
        jLabel1.setText("   Close & Cena Locações - Clientes");
        jLabel1.setHorizontalTextPosition(javax.swing.SwingConstants.LEFT);
        jLabel1.setIconTextGap(300);
        jLabel1.setOpaque(true);

        jLabel3.setBackground(new java.awt.Color(240, 235, 216));
        jLabel3.setFont(new java.awt.Font("League Spartan SemiBold", 1, 36)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(240, 235, 216));
        jLabel3.setText("Opções");

        botaoTelaCadastroCliente.setBackground(new java.awt.Color(145, 169, 200));
        botaoTelaCadastroCliente.setFont(new java.awt.Font("League Spartan SemiBold", 0, 18)); // NOI18N
        botaoTelaCadastroCliente.setForeground(new java.awt.Color(1, 19, 45));
        botaoTelaCadastroCliente.setText("Cadastrar Clientes");
        botaoTelaCadastroCliente.setBorderPainted(false);
        botaoTelaCadastroCliente.addActionListener(this::botaoTelaCadastroClienteActionPerformed);

        botaoConsultarCliente.setBackground(new java.awt.Color(145, 169, 200));
        botaoConsultarCliente.setFont(new java.awt.Font("League Spartan SemiBold", 0, 18)); // NOI18N
        botaoConsultarCliente.setForeground(new java.awt.Color(1, 19, 45));
        botaoConsultarCliente.setText("Consultar Clientes");
        botaoConsultarCliente.setBorderPainted(false);
        botaoConsultarCliente.addActionListener(this::botaoConsultarClienteActionPerformed);

        botaoVoltar.setBackground(new java.awt.Color(145, 169, 200));
        botaoVoltar.setFont(new java.awt.Font("League Spartan SemiBold", 0, 18)); // NOI18N
        botaoVoltar.setForeground(new java.awt.Color(1, 19, 45));
        botaoVoltar.setText("Voltar");
        botaoVoltar.setBorderPainted(false);
        botaoVoltar.addActionListener(this::botaoVoltarActionPerformed);

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, 955, Short.MAX_VALUE)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(307, 307, 307)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(botaoConsultarCliente, javax.swing.GroupLayout.PREFERRED_SIZE, 338, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(botaoTelaCadastroCliente, javax.swing.GroupLayout.PREFERRED_SIZE, 338, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(20, 20, 20)
                        .addComponent(botaoVoltar, javax.swing.GroupLayout.PREFERRED_SIZE, 99, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(413, 413, 413)
                        .addComponent(jLabel3)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(93, 93, 93)
                .addComponent(jLabel3)
                .addGap(28, 28, 28)
                .addComponent(botaoTelaCadastroCliente, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(28, 28, 28)
                .addComponent(botaoConsultarCliente, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 151, Short.MAX_VALUE)
                .addComponent(botaoVoltar, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(14, 14, 14))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void botaoTelaCadastroClienteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botaoTelaCadastroClienteActionPerformed
        new CadastroClientes(gc, ge, gl).setVisible(true);
        dispose();
    }//GEN-LAST:event_botaoTelaCadastroClienteActionPerformed

    private void botaoConsultarClienteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botaoConsultarClienteActionPerformed
        new ConsultaClientes(gc, ge, gl).setVisible(true);
        dispose();
    }//GEN-LAST:event_botaoConsultarClienteActionPerformed

    private void botaoVoltarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botaoVoltarActionPerformed
        new TelaInicial(gc, ge, gl).setVisible(true);
        dispose();
    }//GEN-LAST:event_botaoVoltarActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton botaoConsultarCliente;
    private javax.swing.JButton botaoTelaCadastroCliente;
    private javax.swing.JButton botaoVoltar;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JPanel jPanel2;
    // End of variables declaration//GEN-END:variables
}
