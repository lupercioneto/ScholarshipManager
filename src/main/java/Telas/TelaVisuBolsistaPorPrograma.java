
package Telas;

import java.util.List;
import javax.swing.JOptionPane;
import java.util.ArrayList;
import java.util.Map;
import java.util.HashMap;

        
public class TelaVisuBolsistaPorPrograma extends javax.swing.JFrame {
    
    private final Map<String, List<String[]>> bolsistasPorPrograma = new HashMap<>();

    public TelaVisuBolsistaPorPrograma() {
        initComponents();
    }

   public void adicionarDados(String programa, String matricula, String nome, String curso, String orientador, String valorBolsa) {
        bolsistasPorPrograma.putIfAbsent(programa, new ArrayList<>());
        bolsistasPorPrograma.get(programa).add(new String[]{matricula, nome, curso, orientador, valorBolsa});
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jSeparator1 = new javax.swing.JSeparator();
        jPanel1 = new javax.swing.JPanel();
        BtnVoltar = new javax.swing.JButton();
        LblVisuBolProgm = new javax.swing.JLabel();
        ComboBoxPrograma = new javax.swing.JComboBox<>();
        LblPrograma = new javax.swing.JLabel();
        BtnVisualizar = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTextArea1 = new javax.swing.JTextArea();
        BtnRemover = new javax.swing.JButton();
        BtnSalvar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(229, 242, 229));

        BtnVoltar.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        BtnVoltar.setText("Voltar");
        BtnVoltar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnVoltarActionPerformed(evt);
            }
        });

        LblVisuBolProgm.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        LblVisuBolProgm.setText("Visualizar Bolsista Por Programa");

        ComboBoxPrograma.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Selecionar Programa", "Programa A", "Programa B", "Programa C", " " }));

        LblPrograma.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        LblPrograma.setText("Programa:");

        BtnVisualizar.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        BtnVisualizar.setText("Visualizar");
        BtnVisualizar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnVisualizarActionPerformed(evt);
            }
        });

        jTextArea1.setColumns(20);
        jTextArea1.setRows(5);
        jScrollPane1.setViewportView(jTextArea1);

        BtnRemover.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        BtnRemover.setText("Remover");
        BtnRemover.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnRemoverActionPerformed(evt);
            }
        });

        BtnSalvar.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        BtnSalvar.setText("Salvar");
        BtnSalvar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnSalvarActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(49, 49, 49)
                                .addComponent(BtnVoltar)
                                .addGap(29, 29, 29))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                                .addContainerGap()
                                .addComponent(LblPrograma, javax.swing.GroupLayout.PREFERRED_SIZE, 83, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)))
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(LblVisuBolProgm, javax.swing.GroupLayout.PREFERRED_SIZE, 292, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(ComboBoxPrograma, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addGap(18, 18, 18)
                                .addComponent(BtnVisualizar))))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(61, 61, 61)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 426, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(BtnRemover)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(BtnSalvar)
                                .addGap(11, 11, 11)))))
                .addContainerGap(59, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(34, 34, 34)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(BtnVoltar)
                    .addComponent(LblVisuBolProgm))
                .addGap(50, 50, 50)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(LblPrograma)
                    .addComponent(ComboBoxPrograma, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(BtnVisualizar))
                .addGap(34, 34, 34)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(38, 38, 38)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(BtnRemover)
                    .addComponent(BtnSalvar))
                .addContainerGap(57, Short.MAX_VALUE))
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

    private void BtnVoltarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnVoltarActionPerformed
        TelaMenuPrincipal mp = new TelaMenuPrincipal();
        mp.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_BtnVoltarActionPerformed

    private void BtnVisualizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnVisualizarActionPerformed
        String programaSelecionado = (String) ComboBoxPrograma.getSelectedItem();

        if (programaSelecionado.equals("Selecione um Programa")) {
            JOptionPane.showMessageDialog(this, "Por favor, selecione um programa!", "Erro", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Buscar os bolsistas cadastrados no GerenciadorBolsistas
        List<String[]> bolsistas = GerenciadorBolsistas.getBolsistasPorPrograma(programaSelecionado);

        if (bolsistas.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nenhum bolsista encontrado para este programa!", "Informação", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        // Construir a string com os bolsistas do programa selecionado
        StringBuilder mensagem = new StringBuilder("Bolsistas do " + programaSelecionado + ":\n");
        for (String[] bolsista : bolsistas) {
            mensagem.append("Matrícula: ").append(bolsista[0])
                    .append("\nNome: ").append(bolsista[1])
                    .append("\nCurso: ").append(bolsista[2])
                    .append("\nOrientador: ").append(bolsista[3])
                    .append("\nBolsa: ").append(bolsista[4])
                    .append("\n------------------\n");
        }

        JOptionPane.showMessageDialog(this, mensagem.toString(), "Bolsistas Cadastrados", JOptionPane.INFORMATION_MESSAGE);
    }//GEN-LAST:event_BtnVisualizarActionPerformed

    private void BtnRemoverActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnRemoverActionPerformed
         String programaSelecionado = (String) ComboBoxPrograma.getSelectedItem();

    if (programaSelecionado.equals("Selecionar Programa")) {
        JOptionPane.showMessageDialog(this, "Por favor, selecione um programa!", "Erro", JOptionPane.ERROR_MESSAGE);
        return;
    }

    String matriculaBolsista = JOptionPane.showInputDialog(this, "Digite a matrícula do bolsista a ser removido:");

    if (matriculaBolsista == null || matriculaBolsista.trim().isEmpty()) {
        JOptionPane.showMessageDialog(this, "Matrícula não fornecida. Cancelando remoção.", "Erro", JOptionPane.ERROR_MESSAGE);
        return;
    }

    // Chama a função de remoção do GerenciadorBolsistas
    boolean removido = GerenciadorBolsistas.removerBolsista(programaSelecionado, matriculaBolsista.trim());

    if (removido) {
        JOptionPane.showMessageDialog(this, "Bolsista removido com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
    } else {
        JOptionPane.showMessageDialog(this, "Bolsista não encontrado com a matrícula fornecida.", "Erro", JOptionPane.ERROR_MESSAGE);
    }
    }//GEN-LAST:event_BtnRemoverActionPerformed

    private void BtnSalvarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnSalvarActionPerformed
        JOptionPane.showMessageDialog(this, "Informações salvas com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
        this.dispose();
    }//GEN-LAST:event_BtnSalvarActionPerformed

    public static void main(String args[]) {

        java.awt.EventQueue.invokeLater(() -> {
            new TelaVisuBolsistaPorPrograma().setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton BtnRemover;
    private javax.swing.JButton BtnSalvar;
    private javax.swing.JButton BtnVisualizar;
    private javax.swing.JButton BtnVoltar;
    private javax.swing.JComboBox<String> ComboBoxPrograma;
    private javax.swing.JLabel LblPrograma;
    private javax.swing.JLabel LblVisuBolProgm;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JTextArea jTextArea1;
    // End of variables declaration//GEN-END:variables
}
