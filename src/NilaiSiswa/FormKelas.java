/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package NilaiSiswa;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author ThinkPad
 */
public class FormKelas extends javax.swing.JDialog {
    
    private static DefaultTableModel model;
    private PreparedStatement ps;
    private ResultSet rs;
    private final   Connection conDB;

    /**
     * Creates new form FormKelas
     */
    public FormKelas(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        conDB = KelasKoneksi.koneksiDB();
    }
    
    public static void  setTxtKodeNamaJurusan(String kodeJurusan, String namaJurusan){
        txtKode.setText(kodeJurusan);
        txtNamaJurusan.setText(namaJurusan);
    }
    
    public void tampilanJurusan(){
       try {
           String querySelect = "SELECT * FROM jurusan WHERE kodejurusan=?";
           ps = conDB.prepareStatement(querySelect);
           ps.setString(1, txtKode.getText());
           rs = ps.executeQuery();
           
           if (rs.next()){
               txtNamaJurusan.setText(rs.getString("namajurusan"));
           }else{
               txtNamaJurusan.setText("");
           }
        }catch (SQLException ex) {
            Logger.getLogger(FormJurusan.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    public void tampilanKelas(){
       try {
           String querySelect = "SELECT * FROM kelas WHERE kodekelas=?";
           ps = conDB.prepareStatement(querySelect);
           ps.setString(1, txtKodeKelas.getText());
           rs = ps.executeQuery();
           
           if (rs.next()){
               txtKode.setText(rs.getString("kodejurusan"));
               txtNamaKelas.setText(rs.getString("namakelas"));
           }else{
               txtKode.setText("");
               txtNamaKelas.setText("");
           }
        }catch (SQLException ex) {
            Logger.getLogger(FormJurusan.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    public DefaultTableModel ModelLookupJurusan(){
        Object data[][] = null;
        
        try{
            String querySelect = "SELECT * FROM jurusan";
            
            ps = conDB.prepareStatement(querySelect);
            rs = ps.executeQuery();
            
            rs.last();
            int jmlh = rs.getRow();
            rs.first();
            
            data = new Object[jmlh][2];
            
            for (int i = 0; i < jmlh; i++){
                data[i][0] = rs.getString("kodejurusan");
                data[i][1] = rs.getString("namajurusan");
                rs.next();
            }
            
        }catch (SQLException ex) {
            Logger.getLogger(FormJurusan.class.getName()).log(Level.SEVERE, null, ex);
        }
        String[] namaKolom = {"KODE JURUSAN", "NAMA JURUSAN"};
        
        model = new DefaultTableModel(data, namaKolom);
        return model;
    }
    
    public DefaultTableModel modelTabelKelas(){
        Object data[][] = null;
        
        try{
            String querySelect = "SELECT * FROM kelas";
            
            ps = conDB.prepareStatement(querySelect);
            rs = ps.executeQuery();
            
            rs.last();
            int jmlh = rs.getRow();
            rs.first();
            
            data = new Object[jmlh][3];
            
            for (int i = 0; i < jmlh; i++){
                data[i][0] = rs.getString("kodeJurusan");
                data[i][1] = rs.getString("kodekelas");
                data[i][2] = rs.getString("namakelas");
                rs.next();
            }
        }catch (SQLException ex) {
            Logger.getLogger(FormJurusan.class.getName()).log(Level.SEVERE, null, ex);
        }
        String[] judulTable = {"KODE JURUSAN","KODE KELAS","NAMA KELAS"};
        
        model = new DefaultTableModel(data, judulTable);

        return model;
    }
    
    public DefaultTableModel modelTabelKelas1(){
        Object data[][] = null;
        
        try{
            String querySelect = "SELECT * FROM kelas WHERE kodejurusan = ?";
            
            ps = conDB.prepareStatement(querySelect);
            ps.setString(1, txtKode.getText());
            rs = ps.executeQuery();
            
            rs.last();
            int jmlh = rs.getRow();
            rs.first();
            
            data = new Object[jmlh][3];
            
            for (int i = 0; i < jmlh; i++){
                data[i][0] = rs.getString("kodeJurusan");
                data[i][1] = rs.getString("kodekelas");
                data[i][2] = rs.getString("namakelas");
                rs.next();
            }
        }catch (SQLException ex) {
            Logger.getLogger(FormJurusan.class.getName()).log(Level.SEVERE, null, ex);
        }
        String[] judulTable = {"KODE JURUSAN","KODE KELAS","NAMA KELAS"};
        
        model = new DefaultTableModel(data, judulTable);

        return model;
    }
    
    public void addKelas(){
        try {
            String queryInsert ="INSERT INTO kelas VALUES(?,?,?)";
            ps =conDB.prepareStatement(queryInsert);
            ps.setString(1, txtKode.getText());
            ps.setString(2, txtKodeKelas.getText());
            ps.setString(3, txtNamaKelas.getText());
            ps.executeUpdate();
            
            JOptionPane.showMessageDialog(null, "Data Berhasil Di simpan");
            clear();
            
        }catch (SQLException ex) {
            Logger.getLogger(FormJurusan.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    public void updateKelas(){
        try{
            String queryUpdate = "UPDATE kelas SET kodejurusan=?, namakelas = ? WHERE kodekelas =?";
            ps = conDB.prepareStatement(queryUpdate);
            ps.setString(1, txtKode.getText());
            ps.setString(2, txtNamaKelas.getText());
            ps.setString(3, txtKodeKelas.getText());
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data Berhasil Di Update ");
            clear();
            
        }catch (SQLException ex) {
            Logger.getLogger(FormJurusan.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    public void clear(){
        txtKode.setText("");
        txtNamaJurusan.setText("");
        txtKodeKelas.setText("");
        txtNamaKelas.setText("");
    }
    
    public void saveData(){
        try{
            String querySelect = "SELECT * FROM kelas WHERE kodekelas =?";
            
            ps = conDB.prepareStatement(querySelect);
            ps.setString(1, txtKodeKelas.getText());
            rs = ps.executeQuery();
            
            if (rs.next()){
                updateKelas();
            }else{
                addKelas();
            }
            
        }catch (SQLException ex) {
            Logger.getLogger(FormJurusan.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    public void deleteData(){
        try{
            String queryDelete = "DELETE FROM kelas WHERE kodekelas = ?";
            ps = conDB.prepareStatement(queryDelete);
            ps.setString(1, txtKodeKelas.getText());
            ps.executeUpdate();
            
            JOptionPane.showMessageDialog(null,"Data Berhasil Dihapus");
            clear();    
        }catch (SQLException ex) {
            Logger.getLogger(FormJurusan.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    //public void 

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel3 = new javax.swing.JLabel();
        jButton4 = new javax.swing.JButton();
        jLabel8 = new javax.swing.JLabel();
        jScrollPane3 = new javax.swing.JScrollPane();
        tabel = new javax.swing.JTable();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        txtKode = new javax.swing.JTextField();
        txtKodeKelas = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        jButton3 = new javax.swing.JButton();
        txtNamaKelas = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jButton5 = new javax.swing.JButton();
        txtNamaJurusan = new javax.swing.JTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowOpened(java.awt.event.WindowEvent evt) {
                formWindowOpened(evt);
            }
        });

        jLabel3.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jLabel3.setText("NAMA KELAS");

        jButton4.setText("EXIT");
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });

        jLabel8.setFont(new java.awt.Font("MS Reference Sans Serif", 1, 18)); // NOI18N
        jLabel8.setText("DATA KELAS");

        tabel.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "NIS", "NAMA LENGKAP", "TELEPON", "ALAMAT", "Title 5"
            }
        ));
        tabel.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tabelMouseClicked(evt);
            }
        });
        jScrollPane3.setViewportView(tabel);

        jButton1.setText("SAVE");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        jButton2.setText("CLEAR");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });

        txtKode.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txtKodeKeyPressed(evt);
            }
        });

        txtKodeKelas.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txtKodeKelasKeyPressed(evt);
            }
        });

        jLabel2.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jLabel2.setText("KODE JURUSAN");

        jButton3.setText("DELETE");
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });

        jLabel4.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N

        jLabel5.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jLabel5.setText("KODE KELAS");

        jButton5.setText("LOOKUP");
        jButton5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton5ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap(35, Short.MAX_VALUE)
                        .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 653, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                        .addGap(35, 35, 35)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addComponent(jLabel2)
                                .addGap(46, 46, 46))
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel3)
                                    .addComponent(jLabel5))
                                .addGap(59, 59, 59)))
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(txtKodeKelas, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 69, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(txtKode, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(jButton5)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(txtNamaJurusan)
                                .addGap(18, 18, 18)
                                .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 69, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(txtNamaKelas, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel4))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jButton4, javax.swing.GroupLayout.PREFERRED_SIZE, 69, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jButton3, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE))))))
                .addGap(40, 40, 40))
            .addGroup(layout.createSequentialGroup()
                .addGap(291, 291, 291)
                .addComponent(jLabel8)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(27, 27, 27)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtKode, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel2)
                    .addComponent(jButton1)
                    .addComponent(jButton5)
                    .addComponent(txtNamaJurusan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButton2)
                    .addComponent(txtKodeKelas, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel5))
                .addGap(13, 13, 13)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButton3)
                    .addComponent(txtNamaKelas, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel3))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jButton4)
                .addGap(19, 19, 19)
                .addComponent(jLabel4)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 34, Short.MAX_VALUE)
                .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 205, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(33, 33, 33))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
        // TODO add your handling code here:
        dispose(); 
    }//GEN-LAST:event_jButton4ActionPerformed

    private void tabelMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tabelMouseClicked
        // TODO add your handling code here:
        txtKodeKelas.setText(model.getValueAt(tabel.getSelectedRow(), 1).toString());
        tampilanKelas();
        tampilanJurusan();
    }//GEN-LAST:event_tabelMouseClicked

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        // TODO add your handling code here:
        if (txtKode.getText().trim().equals("")){
            JOptionPane.showMessageDialog(null, "KODE JURUSAN WAJIB DI ISI");
            txtKode.requestFocusInWindow();
        }else if(txtKodeKelas.getText().trim().equals("") ){
            JOptionPane.showMessageDialog(null, "KODE KELAS WAJIB DI ISI");
            txtKodeKelas.requestFocusInWindow();
        }else if(txtNamaKelas.getText().trim().equals("")){
            JOptionPane.showMessageDialog(null, "NAMA KELAS WAJIB DI ISI");
            txtNamaKelas.requestFocusInWindow();
        }else{
            saveData();
        }
        tabel.setModel(modelTabelKelas());
    }//GEN-LAST:event_jButton1ActionPerformed
 
    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        // TODO add your handling code here:
        clear();
    }//GEN-LAST:event_jButton2ActionPerformed

    private void txtKodeKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtKodeKeyPressed
        // TODO add your handling code here:
        if(txtKode.getText().equals("")){
            tabel.setModel(modelTabelKelas());
        }else{
            tabel.setModel(modelTabelKelas1());
        }
    }//GEN-LAST:event_txtKodeKeyPressed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        // TODO add your handling code here:
        deleteData();
        tabel.setModel(modelTabelKelas());
    }//GEN-LAST:event_jButton3ActionPerformed

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed
        // TODO add your handling code here:
        FormLookup lk = new FormLookup(new javax.swing.JFrame(), true);
        FormLookup.labelLook.setText("DATA JURUSAN");
        FormLookup.lookupForm = "DataJurusan";             
        FormLookup.model = ModelLookupJurusan();
        FormLookup.tabelLookup.setModel(ModelLookupJurusan());
        //FormLookup.skroll.setViewportView(FormLookup.labelLook);
        lk.setModal(true);
        lk.setVisible(true);
    }//GEN-LAST:event_jButton5ActionPerformed

    private void formWindowOpened(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowOpened
        // TODO add your handling code here:
        tabel.setModel(modelTabelKelas());
    }//GEN-LAST:event_formWindowOpened

    private void txtKodeKelasKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtKodeKelasKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtKodeKelasKeyPressed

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
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(FormKelas.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(FormKelas.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(FormKelas.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(FormKelas.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the dialog */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                FormKelas dialog = new FormKelas(new javax.swing.JFrame(), true);
                dialog.addWindowListener(new java.awt.event.WindowAdapter() {
                    @Override
                    public void windowClosing(java.awt.event.WindowEvent e) {
                        System.exit(0);
                    }
                });
                dialog.setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private static javax.swing.JLabel jLabel8;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JTable tabel;
    private static javax.swing.JTextField txtKode;
    private javax.swing.JTextField txtKodeKelas;
    private static javax.swing.JTextField txtNamaJurusan;
    private javax.swing.JTextField txtNamaKelas;
    // End of variables declaration//GEN-END:variables
}
