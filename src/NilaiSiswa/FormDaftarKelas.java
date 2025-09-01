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
public class FormDaftarKelas extends javax.swing.JDialog {
    private static DefaultTableModel model;
    private PreparedStatement ps;
    private ResultSet rs;
    private final   Connection conDB;

    /**
     * Creates new form FormDaftarKelas
     */
    public FormDaftarKelas(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        conDB = KelasKoneksi.koneksiDB();
    }
    
    public static void  setTxtNisNama(String nis, String Nama){
        txtNis.setText(nis);
        txtNamaSiswa.setText(Nama);
    }
    
    public static void  setTxtKodeNamaKelas(String kodeKelas, String namaKelas){
        txtKodeKelas.setText(kodeKelas);
        txtNamaKelas.setText(namaKelas);
    }
    
    public DefaultTableModel modelTabelSiswa(){
        Object data[][] = null;
        
        try{
            String querySelect = "SELECT nis, nama FROM siswa ORDER BY nis";
            ps = conDB.prepareStatement(querySelect);
            rs = ps.executeQuery();
            
            rs.last();
            int jmlh = rs.getRow();
            rs.first();
            
            data = new Object[jmlh][2];
            
            for (int i = 0; i < jmlh; i++){
                data[i][0] = rs.getString("nis");
                data[i][1] = rs.getString("nama");
                rs.next();
            }
            
        }catch (SQLException ex) {
            Logger.getLogger(FormJurusan.class.getName()).log(Level.SEVERE, null, ex);
        }
        String[] namaKolom = {"NIS", "NAMA SISWA"};
        
        model = new DefaultTableModel(data, namaKolom);
        return model;
    }
    
    public DefaultTableModel modelTabelKelas(){
        Object data[][] = null;
        
        try{
            String querySelect = "SELECT kodekelas, namakelas FROM kelas ORDER BY kodekelas";
            ps = conDB.prepareStatement(querySelect);
            rs = ps.executeQuery();
            
            rs.last();
            int jmlh = rs.getRow();
            rs.first();
            
            data = new Object[jmlh][2];
            
            for (int i = 0; i < jmlh; i++){
                data[i][0] = rs.getString("kodekelas");
                data[i][1] = rs.getString("namakelas");
                rs.next();
            }
            
        }catch (SQLException ex) {
            Logger.getLogger(FormJurusan.class.getName()).log(Level.SEVERE, null, ex);
        }
        String[] namaKolom = {"KODE KELAS", "NAMA KELAS"};
        
        model = new DefaultTableModel(data, namaKolom);
        return model;
    }
    
    public DefaultTableModel modelTabelDaftarKelas(){
        Object data[][] = null;
        
        try{
            String querySelect = "SELECT * FROM daftarkelas ORDER BY nis";
            ps = conDB.prepareStatement(querySelect);
            rs = ps.executeQuery();
            
            rs.last();
            int jmlh = rs.getRow();
            rs.first();
            
            data = new Object[jmlh][3];
            
            for (int i = 0; i < jmlh; i++){
                data[i][0] = rs.getString("nis");
                data[i][1] = rs.getString("kodekelas");
                data[i][2] = rs.getString("tahunmapel");
                rs.next();
            }
            
        }catch (SQLException ex) {
            Logger.getLogger(FormJurusan.class.getName()).log(Level.SEVERE, null, ex);
        }
        String[] namaKolom = {"NIS", "KODE KELAS", "TAHUN PELAJARAN"};
        
        model = new DefaultTableModel(data, namaKolom);
        return model;
    }
    
    public void addData(){
        try{
            String queryInsert = "INSERT INTO daftarkelas VALUES (?, ?, ?)";
            ps = conDB.prepareStatement(queryInsert);
            ps.setString(1, txtNis.getText());
            ps.setString(2, txtKodeKelas.getText());
            ps.setString(3, tahunMapel.getSelectedItem().toString());
            ps.executeUpdate();
            
            JOptionPane.showMessageDialog(null, "Data Baerhasil Di input");
            clear();
        }catch (SQLException ex) {
            Logger.getLogger(FormJurusan.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    public void deleteData(){
        try{
            ps = conDB.prepareStatement("DELETE FROM daftarkelas WHERE nis=?");
            ps.setString(1, txtNis.getText());
            ps.executeUpdate();
            
            JOptionPane.showMessageDialog(null, "Date Berhasil Di hapus");
            clear();
        }catch (SQLException ex) {
            Logger.getLogger(FormJurusan.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    public void updateData(){
        try{
            ps = conDB.prepareStatement("UPDATE daftarkelas SET kodekelas = ? , tahunmapel = ? WHERE nis = ?");
            ps.setString(1, txtKodeKelas.getText());
            ps.setString(2, tahunMapel.getSelectedItem().toString());
            ps.setString(3, txtNis.getText());
            ps.executeUpdate();
            
            JOptionPane.showMessageDialog(null, "Data berhasil di update");
        }catch (SQLException ex) {
            Logger.getLogger(FormJurusan.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    public void saveData(){
        try{
            ps = conDB.prepareStatement("SELECT * FROM daftarkelas WHERE nis = ?");
            ps.setString(1, txtNis.getText());
            rs = ps.executeQuery();
            
            if (rs.next()){
                updateData();
            }else{
                addData();
            }
        }catch (SQLException ex) {
            Logger.getLogger(FormJurusan.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    public void clear (){
        txtNis.setText(null);
        txtNamaSiswa.setText(null);
        txtKodeKelas.setText(null);
        txtNamaKelas.setText(null);
    }
    
    public void tampilanSiswa(){
        try {
            String querySelect = "SELECT * FROM siswa WHERE nis=?";
           ps = conDB.prepareStatement(querySelect);
           ps.setString(1, txtNis.getText());
           rs = ps.executeQuery();
           
           if (rs.next()){
               txtNamaSiswa.setText(rs.getString("nama"));
           }else{
               txtNamaSiswa.setText("");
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
               txtNamaKelas.setText(rs.getString("namakelas"));
           }else{
               txtNamaKelas.setText("");
           }
        }catch (SQLException ex) {
            Logger.getLogger(FormJurusan.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane3 = new javax.swing.JScrollPane();
        tabel = new javax.swing.JTable();
        jButton5 = new javax.swing.JButton();
        txtNamaSiswa = new javax.swing.JTextField();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        txtNis = new javax.swing.JTextField();
        txtKodeKelas = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        jButton3 = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();
        jButton4 = new javax.swing.JButton();
        jLabel8 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jButton6 = new javax.swing.JButton();
        txtNamaKelas = new javax.swing.JTextField();
        tahunMapel = new javax.swing.JComboBox();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowOpened(java.awt.event.WindowEvent evt) {
                formWindowOpened(evt);
            }
        });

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

        jButton5.setText("LOOKUP");
        jButton5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton5ActionPerformed(evt);
            }
        });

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

        txtNis.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txtNisKeyPressed(evt);
            }
        });

        txtKodeKelas.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txtKodeKelasKeyPressed(evt);
            }
        });

        jLabel2.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jLabel2.setText("NIS");

        jButton3.setText("DELETE");
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });

        jLabel3.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jLabel3.setText("TAHUN PELAJARAN");

        jButton4.setText("EXIT");
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });

        jLabel8.setFont(new java.awt.Font("MS Reference Sans Serif", 1, 18)); // NOI18N
        jLabel8.setText("DAFTAR KELAS");

        jLabel5.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jLabel5.setText("KODE KELAS");

        jButton6.setText("LOOKUP");
        jButton6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton6ActionPerformed(evt);
            }
        });

        tahunMapel.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "2019/2020", "2020/2021", "2021/2022", "2022/2023", "2023/2024" }));
        tahunMapel.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                tahunMapelActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(0, 168, Short.MAX_VALUE)
                        .addComponent(tahunMapel, javax.swing.GroupLayout.PREFERRED_SIZE, 121, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel2)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(txtKodeKelas, javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(txtNis, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 120, Short.MAX_VALUE))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jButton6)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(txtNamaKelas, javax.swing.GroupLayout.PREFERRED_SIZE, 211, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jButton5)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(txtNamaSiswa, javax.swing.GroupLayout.PREFERRED_SIZE, 211, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(85, 85, 85))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 653, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addContainerGap()
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(layout.createSequentialGroup()
                            .addGap(256, 256, 256)
                            .addComponent(jLabel8)
                            .addGap(275, 275, 275))
                        .addGroup(layout.createSequentialGroup()
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(jLabel3)
                                .addComponent(jLabel5))
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(jButton1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 69, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(jButton2, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 69, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jButton4, javax.swing.GroupLayout.PREFERRED_SIZE, 69, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jButton3, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addContainerGap()))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(75, 75, 75)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButton5)
                    .addComponent(txtNamaSiswa, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel2)
                    .addComponent(txtNis, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButton6)
                    .addComponent(txtNamaKelas, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtKodeKelas, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(tahunMapel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 99, Short.MAX_VALUE)
                .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 183, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(23, 23, 23))
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addContainerGap()
                    .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(27, 27, 27)
                    .addComponent(jButton1)
                    .addGap(18, 18, 18)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jButton2)
                        .addComponent(jLabel5))
                    .addGap(13, 13, 13)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jButton3)
                        .addComponent(jLabel3))
                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                    .addComponent(jButton4)
                    .addContainerGap(268, Short.MAX_VALUE)))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void tabelMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tabelMouseClicked
        // TODO add your handling code here:
        txtNis.setText(tabel.getValueAt(tabel.getSelectedRow(),0).toString());
        tampilanSiswa();
        txtKodeKelas.setText(tabel.getValueAt(tabel.getSelectedRow(), 1).toString());
        tampilanKelas();
        tahunMapel.setSelectedItem(tabel.getValueAt(tabel.getSelectedRow(), 2).toString());
    }//GEN-LAST:event_tabelMouseClicked

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed
        // TODO add your handling code here:
        FormLookup lk = new FormLookup(new javax.swing.JFrame(), true);
        FormLookup.labelLook.setText("DATA SISWA");
        FormLookup.lookupForm = "DataSiswa"; 
        FormLookup.model = modelTabelSiswa();
        FormLookup.tabelLookup.setModel(modelTabelSiswa());
        //FormLookup.skroll.setViewportView(FormLookup.labelLook);
        lk.setModal(true);
        lk.setVisible(true);
    }//GEN-LAST:event_jButton5ActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        // TODO add your handling code here:
        if (txtNis.getText().equals("")){
            JOptionPane.showMessageDialog(null, "Data Siswa Harus Di Isi");
        }else if(txtKodeKelas.getText().equals("")){
            JOptionPane.showMessageDialog(null, "Data Kelas Harus Di isi");
        }else{
            saveData();
        }
        tabel.setModel(modelTabelDaftarKelas());
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        // TODO add your handling code here:
        clear();
    }//GEN-LAST:event_jButton2ActionPerformed

    private void txtNisKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtNisKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtNisKeyPressed

    private void txtKodeKelasKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtKodeKelasKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtKodeKelasKeyPressed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        // TODO add your handling code here:
        deleteData();
        tabel.setModel(modelTabelDaftarKelas());
    }//GEN-LAST:event_jButton3ActionPerformed

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
        // TODO add your handling code here:
        dispose();
    }//GEN-LAST:event_jButton4ActionPerformed

    private void jButton6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton6ActionPerformed
        // TODO add your handling code here:
        FormLookup lk = new FormLookup(new javax.swing.JFrame(), true);
        FormLookup.labelLook.setText("DATA KELAS");
        FormLookup.lookupForm = "DataKelas"; 
        FormLookup.model = modelTabelKelas();
        FormLookup.tabelLookup.setModel(modelTabelKelas());
        //FormLookup.skroll.setViewportView(FormLookup.labelLook);
        lk.setModal(true);
        lk.setVisible(true);
    }//GEN-LAST:event_jButton6ActionPerformed

    private void formWindowOpened(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowOpened
        // TODO add your handling code here:
        tabel.setModel(modelTabelDaftarKelas());
    }//GEN-LAST:event_formWindowOpened

    private void tahunMapelActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tahunMapelActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_tahunMapelActionPerformed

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
            java.util.logging.Logger.getLogger(FormDaftarKelas.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(FormDaftarKelas.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(FormDaftarKelas.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(FormDaftarKelas.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the dialog */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                FormDaftarKelas dialog = new FormDaftarKelas(new javax.swing.JFrame(), true);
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
    private javax.swing.JButton jButton6;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel5;
    private static javax.swing.JLabel jLabel8;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JTable tabel;
    private javax.swing.JComboBox tahunMapel;
    private static javax.swing.JTextField txtKodeKelas;
    private static javax.swing.JTextField txtNamaKelas;
    private static javax.swing.JTextField txtNamaSiswa;
    private static javax.swing.JTextField txtNis;
    // End of variables declaration//GEN-END:variables
}
