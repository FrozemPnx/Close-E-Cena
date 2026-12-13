/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package GUI;

import Clientes.Clientes;
import Gerenciamento.GerenciadorClientes;
import Gerenciamento.GerenciadorEquipamentos;
import Gerenciamento.GerenciadorLocacoes;
import Excecoes.*;
import javax.swing.JOptionPane;

/**
 *
 * @author Khali
 */
public class ConsultaClientes extends javax.swing.JFrame {

    private GerenciadorClientes gc;
    private GerenciadorLocacoes gl;
    private GerenciadorEquipamentos ge;
    int i = 0;

    public ConsultaClientes(GerenciadorClientes gc, GerenciadorEquipamentos ge, GerenciadorLocacoes gl) {
        this.gc = gc;
        this.ge = ge;
        this.gl = gl;
        initComponents();
        setLocationRelativeTo(null);
        exibirCliente();
        setResizable(false);
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel2 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        botaoAntCliente = new javax.swing.JButton();
        botaoVoltar = new javax.swing.JButton();
        jLabel4 = new javax.swing.JLabel();
        idCliente = new javax.swing.JTextField();
        nomeCliente = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        telefone = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        email = new javax.swing.JTextField();
        botaoProxCliente = new javax.swing.JButton();
        botaoExcluir = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setSize(new java.awt.Dimension(955, 531));

        jPanel2.setBackground(new java.awt.Color(29, 45, 68));

        jLabel1.setBackground(new java.awt.Color(240, 235, 216));
        jLabel1.setFont(new java.awt.Font("League Spartan SemiBold", 1, 36)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(29, 45, 68));
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Design/IconeP.png"))); // NOI18N
        jLabel1.setLabelFor(jLabel1);
        jLabel1.setText("   Close & Cena Locações - Consulta Clientes");
        jLabel1.setHorizontalTextPosition(javax.swing.SwingConstants.LEFT);
        jLabel1.setIconTextGap(140);
        jLabel1.setOpaque(true);

        jLabel3.setBackground(new java.awt.Color(240, 235, 216));
        jLabel3.setFont(new java.awt.Font("League Spartan SemiBold", 1, 36)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(240, 235, 216));
        jLabel3.setText("Resultados");

        botaoAntCliente.setBackground(new java.awt.Color(116, 140, 171));
        botaoAntCliente.setFont(new java.awt.Font("League Spartan SemiBold", 0, 24)); // NOI18N
        botaoAntCliente.setForeground(new java.awt.Color(1, 19, 45));
        botaoAntCliente.setText("<<");
        botaoAntCliente.setBorderPainted(false);
        botaoAntCliente.addActionListener(this::botaoAntClienteActionPerformed);

        botaoVoltar.setBackground(new java.awt.Color(145, 169, 200));
        botaoVoltar.setFont(new java.awt.Font("League Spartan SemiBold", 0, 18)); // NOI18N
        botaoVoltar.setForeground(new java.awt.Color(1, 19, 45));
        botaoVoltar.setText("Voltar");
        botaoVoltar.setBorderPainted(false);
        botaoVoltar.addActionListener(this::botaoVoltarActionPerformed);

        jLabel4.setBackground(new java.awt.Color(240, 235, 216));
        jLabel4.setFont(new java.awt.Font("League Spartan SemiBold", 1, 24)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(240, 235, 216));
        jLabel4.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel4.setText("Identificação:");

        idCliente.setBackground(new java.awt.Color(253, 251, 243));
        idCliente.setFont(new java.awt.Font("League Spartan SemiBold", 1, 18)); // NOI18N
        idCliente.setForeground(new java.awt.Color(29, 45, 68));
        idCliente.setToolTipText("Identificacao");
        idCliente.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(253, 251, 243), 0, true));
        idCliente.setOpaque(true);
        idCliente.addActionListener(this::idClienteActionPerformed);

        nomeCliente.setBackground(new java.awt.Color(253, 251, 243));
        nomeCliente.setFont(new java.awt.Font("League Spartan SemiBold", 1, 18)); // NOI18N
        nomeCliente.setForeground(new java.awt.Color(29, 45, 68));
        nomeCliente.setToolTipText("Identificacao");
        nomeCliente.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(253, 251, 243), 0, true));
        nomeCliente.setOpaque(true);
        nomeCliente.addActionListener(this::nomeClienteActionPerformed);

        jLabel5.setBackground(new java.awt.Color(240, 235, 216));
        jLabel5.setFont(new java.awt.Font("League Spartan SemiBold", 1, 24)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(240, 235, 216));
        jLabel5.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel5.setText("Nome:");

        jLabel6.setBackground(new java.awt.Color(240, 235, 216));
        jLabel6.setFont(new java.awt.Font("League Spartan SemiBold", 1, 24)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(240, 235, 216));
        jLabel6.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel6.setText("Telefone:");

        telefone.setBackground(new java.awt.Color(253, 251, 243));
        telefone.setFont(new java.awt.Font("League Spartan SemiBold", 1, 18)); // NOI18N
        telefone.setForeground(new java.awt.Color(29, 45, 68));
        telefone.setToolTipText("Identificacao");
        telefone.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(253, 251, 243), 0, true));
        telefone.setOpaque(true);
        telefone.addActionListener(this::telefoneActionPerformed);

        jLabel7.setBackground(new java.awt.Color(240, 235, 216));
        jLabel7.setFont(new java.awt.Font("League Spartan SemiBold", 1, 24)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(240, 235, 216));
        jLabel7.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel7.setText("E-mail:");

        email.setBackground(new java.awt.Color(253, 251, 243));
        email.setFont(new java.awt.Font("League Spartan SemiBold", 1, 18)); // NOI18N
        email.setForeground(new java.awt.Color(29, 45, 68));
        email.setToolTipText("Identificacao");
        email.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(253, 251, 243), 0, true));
        email.setOpaque(true);
        email.addActionListener(this::emailActionPerformed);

        botaoProxCliente.setBackground(new java.awt.Color(116, 140, 171));
        botaoProxCliente.setFont(new java.awt.Font("League Spartan SemiBold", 0, 24)); // NOI18N
        botaoProxCliente.setForeground(new java.awt.Color(1, 19, 45));
        botaoProxCliente.setText(">>");
        botaoProxCliente.setBorderPainted(false);
        botaoProxCliente.addActionListener(this::botaoProxClienteActionPerformed);

        botaoExcluir.setBackground(new java.awt.Color(145, 169, 200));
        botaoExcluir.setFont(new java.awt.Font("League Spartan SemiBold", 0, 18)); // NOI18N
        botaoExcluir.setForeground(new java.awt.Color(1, 19, 45));
        botaoExcluir.setText("Excluir");
        botaoExcluir.setBorderPainted(false);
        botaoExcluir.addActionListener(this::botaoExcluirActionPerformed);

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, 955, Short.MAX_VALUE)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(20, 20, 20)
                        .addComponent(botaoVoltar, javax.swing.GroupLayout.PREFERRED_SIZE, 99, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(248, 248, 248)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(idCliente, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(nomeCliente, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(telefone, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(email, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGap(54, 54, 54)
                                .addComponent(botaoAntCliente, javax.swing.GroupLayout.PREFERRED_SIZE, 126, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(59, 59, 59)
                                .addComponent(botaoProxCliente, javax.swing.GroupLayout.PREFERRED_SIZE, 126, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(366, 366, 366)
                        .addComponent(jLabel3))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(411, 411, 411)
                        .addComponent(botaoExcluir, javax.swing.GroupLayout.PREFERRED_SIZE, 99, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(29, 29, 29)
                .addComponent(jLabel3)
                .addGap(31, 31, 31)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(idCliente, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(31, 31, 31)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(nomeCliente, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(31, 31, 31)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6)
                    .addComponent(telefone, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(31, 31, 31)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel7)
                    .addComponent(email, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(28, 28, 28)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(botaoAntCliente, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(botaoProxCliente, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(botaoExcluir, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 7, Short.MAX_VALUE)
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
    public void exibirCliente() {

        try {
            Clientes c = gc.consultarCliente(i);
            idCliente.setText("" + c.getIdCliente());
            nomeCliente.setText(c.getNome());
            telefone.setText(c.getTelefone());
            email.setText(c.getEmail());
        } catch (ListaClientesVazia lc) {
            JOptionPane.showMessageDialog(this, lc.getMessage());
        }

    }

    private void limparCampos() {
        idCliente.setText("");
        nomeCliente.setText("");
        telefone.setText("");
        email.setText("");
    }


    private void botaoAntClienteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botaoAntClienteActionPerformed
        i--;
        if (i < 0) {
            i = gc.qtdClientes() - 1;
        }
        exibirCliente();
    }//GEN-LAST:event_botaoAntClienteActionPerformed

    private void botaoVoltarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botaoVoltarActionPerformed
        new TelaClientes(gc, ge, gl).setVisible(true);
        dispose();
    }//GEN-LAST:event_botaoVoltarActionPerformed

    private void idClienteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_idClienteActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_idClienteActionPerformed

    private void nomeClienteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_nomeClienteActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_nomeClienteActionPerformed

    private void telefoneActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_telefoneActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_telefoneActionPerformed

    private void emailActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_emailActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_emailActionPerformed

    private void botaoProxClienteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botaoProxClienteActionPerformed
        i++;
        if (i > gc.qtdClientes() - 1) {
            i = 0;
        }
        exibirCliente();
    }//GEN-LAST:event_botaoProxClienteActionPerformed

    private void botaoExcluirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botaoExcluirActionPerformed

        try {
            Clientes c = gc.consultarCliente(i);
            int r = JOptionPane.showConfirmDialog(this,
                    "Excluir o cliente " + c.getNome() + "?",
                    "Confirmar exclusão", JOptionPane.YES_NO_OPTION);
            if (r != JOptionPane.YES_OPTION) {
                return;
            }
            gc.excluir(c, gl);
            JOptionPane.showMessageDialog(this, "Cliente excluído.");
            if (i >= gc.qtdClientes()) {
                i = 0;
            }
            limparCampos();
            exibirCliente();
        } catch (ListaClientesVazia | ExclusaoInvalidaException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }//GEN-LAST:event_botaoExcluirActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton botaoAntCliente;
    private javax.swing.JButton botaoExcluir;
    private javax.swing.JButton botaoProxCliente;
    private javax.swing.JButton botaoVoltar;
    private javax.swing.JTextField email;
    private javax.swing.JTextField idCliente;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JTextField nomeCliente;
    private javax.swing.JTextField telefone;
    // End of variables declaration//GEN-END:variables
}
