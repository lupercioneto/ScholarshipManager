package Telas;

import bolsas.manage.PrograManage;
import bolsas.models.NumeroBolsasPorPrograma;
import bolsas.models.Programa;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import java.util.List;


/**
 *
 * @author maril
 */
public class TelaVisualizarProgramas extends javax.swing.JFrame {

    static void atualizarProgramas() {
    System.out.println("Atualizando programas...");
}


    private DefaultTableModel modeloTabela;
    private final List<Programa> programas;


    public TelaVisualizarProgramas() {

        this.programas = PrograManage.getProgramasDisponiveis();
        
        // Inicializa os dados das bolsas no NumeroBolsasPorPrograma
        NumeroBolsasPorPrograma.carregarDadosIniciais(programas);
        
        if(programas.isEmpty()) {
            programas.add(new Programa("Programa A", 10));  // 
            programas.add(new Programa("Programa B", 20));  
            programas.add(new Programa("Programa C", 15)); 
        }
        atualizarProgramas();
        
        initComponents();
        configurarTabela();
        carregarDadosNaTabela();
        instance = this;

    }
    
    private static TelaVisualizarProgramas instance;
    
    public static TelaVisualizarProgramas getInstance() {
    if (instance == null) {
        instance = new TelaVisualizarProgramas();
    }
    return instance;
}
    
    public void atualizarTabela() {
   carregarDadosNaTabela();

} 

    private void configurarTabela() {
        modeloTabela = new DefaultTableModel(new String[]{"Nome do Programa", "Bolsas Disponíveis", "Total de Bolsas"}, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false; // Impede a edição das células
        }
    };
    TabelaProgramas.setModel(modeloTabela);

    // Habilitar ordenação
    TableRowSorter<DefaultTableModel> sorter = new TableRowSorter<>(modeloTabela);
    TabelaProgramas.setRowSorter(sorter);
    }
    

   private void carregarDadosNaTabela() {
   modeloTabela.setRowCount(0); // Limpar os dados anteriores

    // Para cada programa, pega o nome, bolsas cadastradas e bolsas disponíveis
    for (Programa p : programas) {
        String nomePrograma = p.getNome();  // Aqui pegamos o nome do programa
        int bolsasCadastradas = NumeroBolsasPorPrograma.getBolsasCadastradas(nomePrograma); // Obter dinamicamente
        int bolsasDisponiveis = NumeroBolsasPorPrograma.getBolsasDisponiveis(nomePrograma); // Obter dinamicamente
        modeloTabela.addRow(new Object[]{
            nomePrograma,
            bolsasDisponiveis,
            bolsasCadastradas,
            p.getMaxBolsas()  // Total de bolsas continua fixo
        });
    }
}

    // </editor-fold>

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        LabelVisualizarProgramas = new javax.swing.JLabel();
        BtnVoltar = new javax.swing.JButton();
        BtnAtualizar = new javax.swing.JButton();
        BtnDetalhes = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        TabelaProgramas = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(229, 242, 229));

        LabelVisualizarProgramas.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        LabelVisualizarProgramas.setText("Visualizar  Programas");
        LabelVisualizarProgramas.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);

        BtnVoltar.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        BtnVoltar.setText("Voltar");
        BtnVoltar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnVoltarActionPerformed(evt);
            }
        });

        BtnAtualizar.setText("Atualizar");
        BtnAtualizar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnAtualizarActionPerformed(evt);
            }
        });

        BtnDetalhes.setText("Detalhes");
        BtnDetalhes.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnDetalhesActionPerformed(evt);
            }
        });

        TabelaProgramas.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null},
                {null, null, null},
                {null, null, null}
            },
            new String [] {
                "Nome do Programa", "Total de Bolsas", "Bolsas Disponíveis"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.Integer.class, java.lang.Integer.class
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }
        });
        TabelaProgramas.addAncestorListener(new javax.swing.event.AncestorListener() {
            public void ancestorAdded(javax.swing.event.AncestorEvent evt) {
                TabelaProgramasAncestorAdded(evt);
            }
            public void ancestorMoved(javax.swing.event.AncestorEvent evt) {
            }
            public void ancestorRemoved(javax.swing.event.AncestorEvent evt) {
            }
        });
        jScrollPane1.setViewportView(TabelaProgramas);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(29, 29, 29)
                        .addComponent(BtnVoltar)
                        .addGap(49, 49, 49)
                        .addComponent(LabelVisualizarProgramas, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(20, 20, 20)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(27, Short.MAX_VALUE))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(66, 66, 66)
                .addComponent(BtnAtualizar)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(BtnDetalhes)
                .addGap(82, 82, 82))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(BtnVoltar)
                    .addComponent(LabelVisualizarProgramas))
                .addGap(36, 36, 36)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 191, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(BtnAtualizar)
                    .addComponent(BtnDetalhes))
                .addContainerGap(34, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void BtnVoltarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnVoltarActionPerformed
        TelaMenuPrincipal mp = new TelaMenuPrincipal();
        mp.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_BtnVoltarActionPerformed

    private void BtnDetalhesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnDetalhesActionPerformed
                                                    
    int linhaSelecionada = TabelaProgramas.getSelectedRow();
    if (linhaSelecionada == -1) {
        JOptionPane.showMessageDialog(this, "Selecione um programa primeiro.");
        return;
    }

    String nomePrograma = (String) modeloTabela.getValueAt(linhaSelecionada, 0);
    Programa programa = PrograManage.getProgramByName(nomePrograma);
    if (programa != null) {
        int bolsasCadastradas = programa.getQuantityBolsas(); 
        int bolsasDisponiveis = programa.getMaxBolsas() - bolsasCadastradas; 
        JOptionPane.showMessageDialog(this,
            "Nome: " + programa.getNome() + "\n" +
            "Bolsas Disponíveis: " + bolsasDisponiveis + "\n" +
            "Bolsas Ocupadas: " + bolsasCadastradas + "\n" +
            "Total de Bolsas: " + programa.getMaxBolsas());
    }
    }//GEN-LAST:event_BtnDetalhesActionPerformed

    private void TabelaProgramasAncestorAdded(javax.swing.event.AncestorEvent evt) {//GEN-FIRST:event_TabelaProgramasAncestorAdded
        carregarDadosNaTabela();
    }//GEN-LAST:event_TabelaProgramasAncestorAdded

    private void BtnAtualizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnAtualizarActionPerformed
        carregarDadosNaTabela();
    }//GEN-LAST:event_BtnAtualizarActionPerformed

    
    
    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException | InstantiationException | IllegalAccessException | javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(TelaVisualizarProgramas.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> {
            new TelaVisualizarProgramas().setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton BtnAtualizar;
    private javax.swing.JButton BtnDetalhes;
    private javax.swing.JButton BtnVoltar;
    private javax.swing.JLabel LabelVisualizarProgramas;
    private javax.swing.JTable TabelaProgramas;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    // End of variables declaration//GEN-END:variables
}
