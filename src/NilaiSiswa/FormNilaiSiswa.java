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
public class FormNilaiSiswa extends javax.swing.JDialog {
    private static DefaultTableModel model;
    private PreparedStatement ps;
    private ResultSet rs;
    private final   Connection conDB;
    private String predikat;

    /**
     * Creates new form FormNilaiSiswa
     */
    public FormNilaiSiswa(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        conDB = KelasKoneksi.koneksiDB();
    }
    
    public static void  setTxtKodeNamaJurusan(String kodeJurusan, String namaJurusan){
        txtKodeJurusan.setText(kodeJurusan);
        txtNamaJurusan.setText(namaJurusan);
    }
    
    public DefaultTableModel ModelLookupJurusan(){
        Object data[][] = null;
        try{
            String querySelect = "SELECT * FROM jurusan";
            ps = conDB.prepareStatement(querySelect);
            rs = ps.executeQuery();
            rs.last();
            
            int jmlhBaris = rs.getRow();
            rs.first();
            
            data = new Object[jmlhBaris][2];
            
            for (int i = 0; i<jmlhBaris; i++){
                data[i][0] = rs.getString("kodejurusan");
                data[i][1] = rs.getString("namajurusan");
                rs.next();
            }
        }catch (SQLException ex) {
            Logger.getLogger(FormJurusan.class.getName()).log(Level.SEVERE, null, ex);
        }
        String[] judulTable = {"Kode Jurusan","Nama Jurusan"};
        
        model = new DefaultTableModel(data, judulTable);

        return model;
    }
    
    public static void  setTxtKodeNamaKelas(String kodeKelas, String namaKelas){
        txtKodeKelas.setText(kodeKelas);
        txtNamaKelas.setText(namaKelas);
    }
    
    public DefaultTableModel modelTabelKelas(){
        Object data[][] = null;
        
        try{
            String querySelect = "SELECT kodekelas, namakelas FROM kelas WHERE kodejurusan = ?";
            ps = conDB.prepareStatement(querySelect);
            ps.setString(1, txtKodeJurusan.getText());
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
    
    public static void  setTxtNisNama(String nis, String Nama){
        txtNis.setText(nis);
        txtNamaSiswa.setText(Nama);
    }
     
    public DefaultTableModel modelTabelSiswa(){
        Object data[][] = null;
        
        try{
            String querySelect = "SELECT daftarkelas.nis, siswa.nama FROM daftarkelas INNER JOIN siswa ON daftarkelas.nis = siswa.nis WHERE daftarkelas.kodekelas = ? AND daftarkelas.tahunmapel = ?";
            ps = conDB.prepareStatement(querySelect);
            ps.setString(1, txtKodeKelas.getText());
            ps.setString(2, comboTP.getSelectedItem().toString());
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
    
    public static void  setTxtIdNamaMapel(String id, String Nama){
        txtId.setText(id);
        txtNamaMapel.setText(Nama);
    }
    
    public DefaultTableModel modelTableMapel(){
        Object data[][] = null;
        
        try{
            String querySelect = "SELECT * FROM mapel ORDER BY idmapel";
            ps = conDB.prepareStatement(querySelect);
            rs = ps.executeQuery();
            
            rs.last();
            int jmlh = rs.getRow();
            rs.first();
            
            data = new Object[jmlh][2];
            
            for (int i = 0; i < jmlh; i++){
                data[i][0] = rs.getString("idmapel");
                data[i][1] = rs.getString("namamapel");
                rs.next();
            }
            
        }catch (SQLException ex) {
            Logger.getLogger(FormJurusan.class.getName()).log(Level.SEVERE, null, ex);
        }
        String[] namaKolom = {"ID MATA PELAJARAN", "NAMA MATA PELAJARAN"};
        
        model = new DefaultTableModel(data, namaKolom);
        return model;
    }
    
    private void comboTP(){
        try{
            ps = conDB.prepareStatement("SELECT DISTINCT tahunmapel FROM daftarkelas ORDER BY tahunmapel");
            rs = ps.executeQuery();
            
            while(rs.next()){
                comboTP.addItem(rs.getString("tahunmapel"));
            }
            
        }catch (SQLException ex) {
            Logger.getLogger(FormJurusan.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    public DefaultTableModel modelTableNilai(){
        Object data[][] = null;
        
        try{
            String querySelect = "SELECT * FROM nilai INNER JOIN siswa ON nilai.nis = siswa.nis LEFT JOIN mapel ON nilai.idmapel = mapel.idmapel";
            ps = conDB.prepareStatement(querySelect);
            rs = ps.executeQuery();
            
            rs.last();
            int jmlh = rs.getRow();
            rs.first();
            
            data = new Object[jmlh][9];
            
            for (int i = 0; i < jmlh; i++){
                data[i][0] = rs.getString("kodejurusan");
                data[i][1] = rs.getString("tahunmapel");
                data[i][2] = rs.getString("kodekelas");
                data[i][3] = rs.getString("nis");
                data[i][4] = rs.getString("nama");
                data[i][5] = rs.getString("idmapel");
                data[i][6] = rs.getString("namamapel");
                data[i][7] = rs.getString("nilaisiswa");
                data[i][8] = rs.getString("predikat");
                rs.next();
            }
            
        }catch (SQLException ex) {
            Logger.getLogger(FormJurusan.class.getName()).log(Level.SEVERE, null, ex);
        }
        String[] namaKolom = {"KODE JURUSAN", "TAHUN", "KODE KELAS", "NIS" , "NAMA" ,  "ID MATA PELAJARAN","NAMA MAPEL",  "NILAI", "PREDIKAT"};
        
        model = new DefaultTableModel(data, namaKolom);
        return model;
    }
    
    public void addData(){
        try{
            String queryInsert = "INSERT INTO nilai VALUES (?, ?, ?, ?, ?, ?, ?)";
            ps = conDB.prepareStatement(queryInsert);
            ps.setString(1, txtKodeJurusan.getText());
            ps.setString(3, txtKodeKelas.getText());
            ps.setString(2, comboTP.getSelectedItem().toString());
            ps.setString(4, txtNis.getText());
            ps.setString(5, txtId.getText());
            ps.setString(6, txtNilai.getText());
            int nilai = Integer.parseInt(txtNilai.getText());
            if(nilai >= 85){
                predikat = "A";
            }else if(nilai >= 75){
                predikat = "B";
            }else if (nilai >= 65){
                predikat = "C";
            }else{
                predikat = "D";
            }
            ps.setString(7, predikat);
            ps.executeUpdate();
            
            JOptionPane.showMessageDialog(null, "Data Baerhasil Di input");
        }catch (SQLException ex) {
            Logger.getLogger(FormJurusan.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    public void updateData(){
        try{
            String queryInsert = "UPDATE nilai SET nilaisiswa = ?, predikat=? WHERE nis = ? AND idmapel = ?";
            ps = conDB.prepareStatement(queryInsert);
            ps.setString(3, txtNis.getText());
            ps.setString(4, txtId.getText());
            ps.setString(1, txtNilai.getText());
            int nilai = Integer.parseInt(txtNilai.getText());
            if(nilai >= 85){
                predikat = "A";
            }else if(nilai >= 75){
                predikat = "B";
            }else if (nilai >= 65){
                predikat = "C";
            }else{
                predikat = "D";
            }
            ps.setString(2, predikat);
            ps.executeUpdate();
            
            JOptionPane.showMessageDialog(null, "Data Baerhasil Di update");
        }catch (SQLException ex) {
            Logger.getLogger(FormJurusan.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    public void saveData(){
        try{
            String querySelect = "SELECT * FROM nilai WHERE idmapel =? AND nis = ?";
            
            ps = conDB.prepareStatement(querySelect);
            ps.setString(1, txtId.getText());
            ps.setString(2, txtNis.getText());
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
    
    public void tampilanJurusan(){
        try{
            String querySelect = "SELECT * FROM jurusan WHERE kodejurusan = ?";
            ps = conDB.prepareStatement(querySelect);
            ps.setString(1, txtKodeJurusan.getText());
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
        try{
            String querySelect = "SELECT * FROM kelas WHERE kodekelas = ?";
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
    
    public void tampilanSiswa(){
        try{
            String querySelect = "SELECT * FROM siswa WHERE nis = ?";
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
    
    public void tampilanMapel(){
        try{
            String querySelect = "SELECT * FROM mapel WHERE idmapel = ?";
            ps = conDB.prepareStatement(querySelect);
            ps.setString(1, txtId.getText());
            rs = ps.executeQuery();
            
            if (rs.next()){
                txtNamaMapel.setText(rs.getString("namamapel"));
            }else{
                txtNamaMapel.setText("");
            }
        }catch (SQLException ex) {
            Logger.getLogger(FormJurusan.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    private void enableTahun(){
        if(txtNis.getText().isEmpty()){
            comboTP.enable(true);
        }else{
            comboTP.enable(false);
        }
    }
    
    private void clear(){
        txtKodeJurusan.setText(null);
        txtNamaJurusan.setText(null);
        txtKodeKelas.setText(null);
        txtNamaKelas.setText(null);
        txtNis.setText(null);
        txtNamaSiswa.setText(null);
        txtId.setText(null);
        txtNamaMapel.setText(null);
        txtNilai.setText(null);
        comboTP.setSelectedIndex(0);
    }
    
    private void deleteData(){
        try{
            ps = conDB.prepareStatement("DELETE FROM nilai WHERE nis = ? AND idmapel = ?");
            ps.setString(1, txtNis.getText());
            ps.setString(2, txtId.getText());
            ps.executeUpdate();
            
            JOptionPane.showMessageDialog(null, "Data Berhasil Di hapus");
            clear();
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

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        txtKodeJurusan = new javax.swing.JTextField();
        txtKodeKelas = new javax.swing.JTextField();
        txtNis = new javax.swing.JTextField();
        txtId = new javax.swing.JTextField();
        txtNilai = new javax.swing.JTextField();
        comboTP = new javax.swing.JComboBox();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
        txtNamaJurusan = new javax.swing.JTextField();
        txtNamaKelas = new javax.swing.JTextField();
        txtNamaSiswa = new javax.swing.JTextField();
        txtNamaMapel = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        tabel = new javax.swing.JTable();
        jButton5 = new javax.swing.JButton();
        jButton6 = new javax.swing.JButton();
        jButton7 = new javax.swing.JButton();
        jButton8 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowOpened(java.awt.event.WindowEvent evt) {
                formWindowOpened(evt);
            }
        });

        jLabel1.setFont(new java.awt.Font("MS Reference Sans Serif", 1, 18)); // NOI18N
        jLabel1.setText("Nilai Siswa");

        jLabel2.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jLabel2.setText("KODE JURUSAN");

        jLabel3.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jLabel3.setText("TAHUN PELAJARAN");

        jLabel4.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jLabel4.setText("KODE KELAS");

        jLabel5.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jLabel5.setText("NIS");

        jLabel6.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jLabel6.setText("ID MAPEL");

        jLabel7.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jLabel7.setText("NILAI");

        txtKodeJurusan.setEditable(false);
        txtKodeJurusan.setCursor(new java.awt.Cursor(java.awt.Cursor.TEXT_CURSOR));
        txtKodeJurusan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtKodeJurusanActionPerformed(evt);
            }
        });

        txtKodeKelas.setEditable(false);

        txtNis.setEditable(false);
        txtNis.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txtNisKeyPressed(evt);
            }
        });

        txtId.setEditable(false);

        jButton1.setText("LOOKUP");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        jButton2.setText("LOOKUP");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });

        jButton3.setText("LOOKUP");
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });

        jButton4.setText("LOOKUP");
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });

        txtNamaJurusan.setEditable(false);

        txtNamaKelas.setEditable(false);

        txtNamaSiswa.setEditable(false);

        txtNamaMapel.setEditable(false);

        tabel.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        tabel.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tabelMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tabel);

        jButton5.setText("EXIT");
        jButton5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton5ActionPerformed(evt);
            }
        });

        jButton6.setText("DELETE");
        jButton6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton6ActionPerformed(evt);
            }
        });

        jButton7.setText("CLEAR");
        jButton7.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton7ActionPerformed(evt);
            }
        });

        jButton8.setText("SAVE");
        jButton8.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton8ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(27, 27, 27)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel7)
                                    .addComponent(jLabel6)
                                    .addComponent(jLabel5)
                                    .addComponent(jLabel4)
                                    .addComponent(jLabel3)
                                    .addComponent(jLabel2))
                                .addGap(47, 47, 47)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(txtKodeJurusan)
                                    .addComponent(txtKodeKelas)
                                    .addComponent(txtNis)
                                    .addComponent(txtId)
                                    .addComponent(txtNilai)
                                    .addComponent(comboTP, 0, 103, Short.MAX_VALUE))
                                .addGap(24, 24, 24)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(jButton4)
                                        .addGap(26, 26, 26)
                                        .addComponent(txtNamaMapel))
                                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(jButton1)
                                            .addComponent(jButton2))
                                        .addGap(26, 26, 26)
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(txtNamaKelas)
                                            .addComponent(txtNamaJurusan)))
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(jButton3)
                                        .addGap(26, 26, 26)
                                        .addComponent(txtNamaSiswa))))
                            .addGroup(layout.createSequentialGroup()
                                .addGap(296, 296, 296)
                                .addComponent(jLabel1)))
                        .addGap(30, 30, 30)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(jButton5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jButton6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jButton7, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jButton8, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                        .addGap(27, 27, 27)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 653, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(24, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(txtKodeJurusan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton1)
                    .addComponent(txtNamaJurusan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(comboTP, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton8))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(txtKodeKelas, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton2)
                    .addComponent(txtNamaKelas, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton7))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(txtNis, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton3)
                    .addComponent(txtNamaSiswa, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton6))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6)
                    .addComponent(txtId, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton4)
                    .addComponent(txtNamaMapel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton5))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel7)
                    .addComponent(txtNilai, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(86, 86, 86)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 161, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(41, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtKodeJurusanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtKodeJurusanActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtKodeJurusanActionPerformed

    private void jButton8ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton8ActionPerformed
        // TODO add your handling code here:
        saveData();
        tabel.setModel(modelTableNilai());
        clear();
        enableTahun();
    }//GEN-LAST:event_jButton8ActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        // TODO add your handling code here:
         FormLookup lk = new FormLookup(new javax.swing.JFrame(), true);
        FormLookup.labelLook.setText("DATA JURUSAN");
        FormLookup.lookupForm = "DataJurusan2";             
        FormLookup.model = ModelLookupJurusan();
        FormLookup.tabelLookup.setModel(ModelLookupJurusan());
        //FormLookup.skroll.setViewportView(FormLookup.labelLook);
        lk.setModal(true);
        lk.setVisible(true);
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        // TODO add your handling code here:
        FormLookup lk = new FormLookup(new javax.swing.JFrame(), true);
        FormLookup.labelLook.setText("DATA KELAS");
        FormLookup.lookupForm = "DataKelas2"; 
        FormLookup.model = modelTabelKelas();
        FormLookup.tabelLookup.setModel(modelTabelKelas());
        //FormLookup.skroll.setViewportView(FormLookup.labelLook);
        lk.setModal(true);
        lk.setVisible(true);
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        // TODO add your handling code here:
        FormLookup lk = new FormLookup(new javax.swing.JFrame(), true);
        FormLookup.labelLook.setText("DATA SISWA");
        FormLookup.lookupForm = "DataSiswa2"; 
        FormLookup.model = modelTabelSiswa();
        FormLookup.tabelLookup.setModel(modelTabelSiswa());
        //FormLookup.skroll.setViewportView(FormLookup.labelLook);
        lk.setModal(true);
        lk.setVisible(true);
        enableTahun();
    }//GEN-LAST:event_jButton3ActionPerformed

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
        // TODO add your handling code here:
        FormLookup lk = new FormLookup(new javax.swing.JFrame(), true);
        FormLookup.labelLook.setText("DATA MAPEL");
        FormLookup.lookupForm = "DataMapel"; 
        FormLookup.model = modelTableMapel();
        FormLookup.tabelLookup.setModel(modelTableMapel());
        //FormLookup.skroll.setViewportView(FormLookup.labelLook);
        lk.setModal(true);
        lk.setVisible(true);
    }//GEN-LAST:event_jButton4ActionPerformed

    private void formWindowOpened(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowOpened
        // TODO add your handling code here
        tabel.setModel(modelTableNilai());
        comboTP();
    }//GEN-LAST:event_formWindowOpened

    private void tabelMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tabelMouseClicked
        // TODO add your handling code here:
        txtKodeJurusan.setText(tabel.getValueAt(tabel.getSelectedRow(), 0).toString());
        tampilanJurusan();
        comboTP.setSelectedItem(tabel.getValueAt(tabel.getSelectedRow(), 1));
        txtKodeKelas.setText(tabel.getValueAt(tabel.getSelectedRow(), 2).toString());
        tampilanKelas();
        txtNis.setText(tabel.getValueAt(tabel.getSelectedRow(), 3).toString());
        tampilanSiswa();
        txtId.setText(tabel.getValueAt(tabel.getSelectedRow(), 5).toString());
        tampilanMapel();
        txtNilai.setText(tabel.getValueAt(tabel.getSelectedRow(), 7).toString());
        enableTahun();
    }//GEN-LAST:event_tabelMouseClicked

    private void jButton7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton7ActionPerformed
        // TODO add your handling code here:
        clear();
        enableTahun();
    }//GEN-LAST:event_jButton7ActionPerformed

    private void txtNisKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtNisKeyPressed
        // TODO add your handling code here:
        comboTP.enable(false);
    }//GEN-LAST:event_txtNisKeyPressed

    private void jButton6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton6ActionPerformed
        // TODO add your handling code here:
        deleteData();
        tabel.setModel(modelTableNilai());
    }//GEN-LAST:event_jButton6ActionPerformed

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed
        // TODO add your handling code here:
        dispose();
    }//GEN-LAST:event_jButton5ActionPerformed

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
            java.util.logging.Logger.getLogger(FormNilaiSiswa.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(FormNilaiSiswa.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(FormNilaiSiswa.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(FormNilaiSiswa.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the dialog */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                FormNilaiSiswa dialog = new FormNilaiSiswa(new javax.swing.JFrame(), true);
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
    private javax.swing.JComboBox comboTP;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    private javax.swing.JButton jButton6;
    private javax.swing.JButton jButton7;
    private javax.swing.JButton jButton8;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tabel;
    private static javax.swing.JTextField txtId;
    private static javax.swing.JTextField txtKodeJurusan;
    private static javax.swing.JTextField txtKodeKelas;
    private static javax.swing.JTextField txtNamaJurusan;
    private static javax.swing.JTextField txtNamaKelas;
    private static javax.swing.JTextField txtNamaMapel;
    private static javax.swing.JTextField txtNamaSiswa;
    private javax.swing.JTextField txtNilai;
    private static javax.swing.JTextField txtNis;
    // End of variables declaration//GEN-END:variables
}
