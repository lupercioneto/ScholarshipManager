package Telas;

import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

public class TelaCadastrarBolsista extends javax.swing.JFrame {


    private final List<String[]> bolsistas = new ArrayList<>();
    
    public TelaCadastrarBolsista() {
        initComponents();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        LabelCadastrarBolsista = new javax.swing.JLabel();
        ButtonVoltar = new javax.swing.JButton();
        LabelNome = new javax.swing.JLabel();
        LabelMatricula = new javax.swing.JLabel();
        LabelCurso = new javax.swing.JLabel();
        LabelPrograma = new javax.swing.JLabel();
        LabelOrientador = new javax.swing.JLabel();
        LabelValorBolsa = new javax.swing.JLabel();
        TextFieldNome = new javax.swing.JTextField();
        TextFieldMatricula = new javax.swing.JTextField();
        ComboBoxCurso = new javax.swing.JComboBox<>();
        ComboBoxPrograma = new javax.swing.JComboBox<>();
        ComboBoxOrientador = new javax.swing.JComboBox<>();
        TextFieldBolsa = new javax.swing.JTextField();
        BtnCadastrar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(229, 242, 229));

        LabelCadastrarBolsista.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        LabelCadastrarBolsista.setText("Cadastrar Bolsista");

        ButtonVoltar.setText("Voltar");
        ButtonVoltar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ButtonVoltarActionPerformed(evt);
            }
        });

        LabelNome.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        LabelNome.setText("Nome: ");

        LabelMatricula.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        LabelMatricula.setText("Matrícula: ");

        LabelCurso.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        LabelCurso.setText("Curso: ");

        LabelPrograma.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        LabelPrograma.setText("Programa: ");

        LabelOrientador.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        LabelOrientador.setText("Orientador: ");

        LabelValorBolsa.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        LabelValorBolsa.setText("Valor Bolsa: ");

        ComboBoxCurso.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Selecione um Curso", "Análise Desenvolvimento de Sistemas", "Agropecuária", "Engenharia de Software", "Ciência da Computação", "Letras", " " }));

        ComboBoxPrograma.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Selecione um Programa", "Programa A", "Programa B", "Programa C", " " }));

        ComboBoxOrientador.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Selecione o Orientador", "Samuel Alves", "Júlio Martins", "Lucas Mendes", " " }));

        TextFieldBolsa.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        TextFieldBolsa.setToolTipText(""); // NOI18N
        TextFieldBolsa.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                TextFieldBolsaActionPerformed(evt);
            }
        });

        BtnCadastrar.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        BtnCadastrar.setText("Cadastrar");
        BtnCadastrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnCadastrarActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(20, 20, 20)
                        .addComponent(ButtonVoltar)
                        .addGap(116, 116, 116)
                        .addComponent(LabelCadastrarBolsista))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(92, 92, 92)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(LabelNome)
                            .addComponent(LabelMatricula)
                            .addComponent(LabelCurso, javax.swing.GroupLayout.PREFERRED_SIZE, 57, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(LabelPrograma, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(LabelOrientador, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(LabelValorBolsa, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(17, 17, 17)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                    .addComponent(TextFieldMatricula, javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(ComboBoxCurso, javax.swing.GroupLayout.PREFERRED_SIZE, 230, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(TextFieldNome)))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(18, 18, 18)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(ComboBoxPrograma, 0, 229, Short.MAX_VALUE)
                                    .addComponent(ComboBoxOrientador, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(TextFieldBolsa)
                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                        .addGap(75, 75, 75)
                                        .addComponent(BtnCadastrar)))))))
                .addContainerGap(155, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(LabelCadastrarBolsista)
                    .addComponent(ButtonVoltar))
                .addGap(44, 44, 44)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(LabelNome)
                    .addComponent(TextFieldNome, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(28, 28, 28)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(LabelMatricula)
                    .addComponent(TextFieldMatricula, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(30, 30, 30)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(LabelCurso)
                    .addComponent(ComboBoxCurso, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(30, 30, 30)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(LabelPrograma)
                    .addComponent(ComboBoxPrograma, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(34, 34, 34)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(LabelOrientador)
                    .addComponent(ComboBoxOrientador, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(32, 32, 32)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(LabelValorBolsa)
                    .addComponent(TextFieldBolsa, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(30, 30, 30)
                .addComponent(BtnCadastrar)
                .addContainerGap(48, Short.MAX_VALUE))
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

    private void ButtonVoltarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ButtonVoltarActionPerformed
        TelaMenuPrincipal tp = new TelaMenuPrincipal ();
        tp.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_ButtonVoltarActionPerformed
        // MELHORAR ESSA PARTE
    private void BtnCadastrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnCadastrarActionPerformed
       String nome = TextFieldNome.getText().trim();
    String matricula = TextFieldMatricula.getText().trim();
    String curso = (String) ComboBoxCurso.getSelectedItem();
    String programa = (String) ComboBoxPrograma.getSelectedItem();
    String orientador = (String) ComboBoxOrientador.getSelectedItem();
    String valorBolsa = TextFieldBolsa.getText().trim();

    String regexNumeros = "^[0-9]+$";
    String regexValorBolsa = "^\\d+([,.]\\d{1,2})?$";
    
    TelaVisualizarProgramas.getInstance().atualizarTabela();

    if (nome.isEmpty() || matricula.isEmpty() || curso.equals("Selecione um Curso") ||
        programa.equals("Selecione um Programa") || orientador.equals("Selecione o Orientador") || valorBolsa.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Por favor, preencha todos os campos!", "Erro", JOptionPane.ERROR_MESSAGE);
        return;
    }

    if (!matricula.matches(regexNumeros)) {
        JOptionPane.showMessageDialog(this, "A matrícula deve conter apenas números!", "Erro", JOptionPane.ERROR_MESSAGE);
        return;
    }

     if (!valorBolsa.matches(regexValorBolsa)) {
        JOptionPane.showMessageDialog(this, "O valor da bolsa deve ser um número válido! (Ex: 1000.50 ou 1000,50)", "Erro", JOptionPane.ERROR_MESSAGE);
        return;
    }

    boolean cadastrado = GerenciadorBolsistas.adicionarBolsista(programa, matricula, nome, curso, orientador, valorBolsa);

    if (!cadastrado) {
        JOptionPane.showMessageDialog(this, "Já existe um bolsista com essa matrícula neste programa!", "Erro", JOptionPane.ERROR_MESSAGE);
        return;
    }

    JOptionPane.showMessageDialog(this, "Bolsista cadastrado com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);

    TextFieldNome.setText("");
    TextFieldMatricula.setText("");
    ComboBoxCurso.setSelectedIndex(0);
    ComboBoxPrograma.setSelectedIndex(0);
    ComboBoxOrientador.setSelectedIndex(0);
    TextFieldBolsa.setText("");

    if (TelaVisualizarProgramas.getInstance() != null) {
        TelaVisualizarProgramas.getInstance().atualizarTabela();
    }

    TelaMenuPrincipal tp = new TelaMenuPrincipal();
    tp.setVisible(true);
    this.dispose();
    }//GEN-LAST:event_BtnCadastrarActionPerformed

    private void TextFieldBolsaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TextFieldBolsaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_TextFieldBolsaActionPerformed

    public static void main(String args[]) {

        java.awt.EventQueue.invokeLater(() -> {
            new TelaCadastrarBolsista().setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton BtnCadastrar;
    private javax.swing.JButton ButtonVoltar;
    private javax.swing.JComboBox<String> ComboBoxCurso;
    private javax.swing.JComboBox<String> ComboBoxOrientador;
    private javax.swing.JComboBox<String> ComboBoxPrograma;
    private javax.swing.JLabel LabelCadastrarBolsista;
    private javax.swing.JLabel LabelCurso;
    private javax.swing.JLabel LabelMatricula;
    private javax.swing.JLabel LabelNome;
    private javax.swing.JLabel LabelOrientador;
    private javax.swing.JLabel LabelPrograma;
    private javax.swing.JLabel LabelValorBolsa;
    private javax.swing.JTextField TextFieldBolsa;
    private javax.swing.JTextField TextFieldMatricula;
    private javax.swing.JTextField TextFieldNome;
    private javax.swing.JPanel jPanel1;
    // End of variables declaration//GEN-END:variables
}
