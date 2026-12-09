/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package view;
import java.awt.CardLayout;
import database.ClientDAO;
import database.PropertyDAO;
import database.ViewingDAO;
import database.ContractDAO;
import database.UserDAO;
import model.Client;
import model.Contract;
import model.Viewing;
import model.Property;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import model.User;

/**
 * لوحة التحكم الرئيسية للنظام: فيها صفحات العملاء والعقارات والمعاينات
 * والعقود والتقارير والإعدادات، وكل صفحة فيها إضافة وتعديل وحذف وبحث.
 * @author Saed
 */
public class DashboardFrame extends javax.swing.JFrame {
    
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(DashboardFrame.class.getName());

    /**
     * Creates new form DashboardFrame
     */
    private void loadClients() {

    DefaultTableModel model =
        (DefaultTableModel) jTable1.getModel();

    model.setRowCount(0);

    ClientDAO dao = new ClientDAO();

    List<Client> clients = dao.getAllClients();

    for (Client c : clients) {

        model.addRow(new Object[]{
            c.getId(),
            c.getName(),
            c.getPhone(),
            c.getEmail(),
            c.getAddress(),
            c.getClientType()
        });

    }}
    private void refreshCounts() {
    lblClientsCount.setText(String.valueOf(new ClientDAO().getAllClients().size()));
    lblPropertiesCount.setText(String.valueOf(new PropertyDAO().getAllProperties().size()));
    lblViewingsCount.setText(String.valueOf(new ViewingDAO().getAllViewings().size()));
    jLabel19.setText(String.valueOf(new ContractDAO().getAllContracts().size()));
}
    private void makeCombosRTL(java.awt.Container c) {
    for (java.awt.Component comp : c.getComponents()) {
        if (comp instanceof javax.swing.JComboBox) {
            comp.setComponentOrientation(java.awt.ComponentOrientation.RIGHT_TO_LEFT);
        }
        if (comp instanceof java.awt.Container) {
            makeCombosRTL((java.awt.Container) comp);
        }
    }
}
    private void loadProperties() {
    DefaultTableModel model = (DefaultTableModel) tblProperties.getModel();
    model.setRowCount(0);

    List<Property> list = new PropertyDAO().getAllProperties();
    for (Property p : list) {
        model.addRow(new Object[]{
            p.getId(),
            p.getAddress(),
            p.getType(),
            p.getArea(),
            p.getPrice(),
            p.getStatus(),
            p.getLocation(),
            p.getViewingsCount()
        });
    }
    
}
  private void loadViewings() {
    DefaultTableModel model = (DefaultTableModel) tblViewings.getModel();
    model.setRowCount(0);

    List<Viewing> list = new ViewingDAO().getAllViewings();
    for (Viewing v : list) {
        model.addRow(new Object[]{
            v.getViewingId(),
            v.getPropertyId(),
            v.getClientId(),
            v.getAgentId(),
            v.getDate(),
            v.getStatus()
        });
    }
}
  private void loadViewCombos() {
    cmbViewProperty.removeAllItems();
    for (Property p : new PropertyDAO().getAllProperties()) {
    if (!p.getStatus().equals("متاح")) continue;
    cmbViewProperty.addItem(p.getId() + " - " + p.getType() + " - " + p.getAddress() + " - " + p.getLocation());
}
    cmbViewClient.removeAllItems();
    for (Client c : new ClientDAO().getAllClients()) {
        cmbViewClient.addItem(c.getId() + " - " + c.getName());
    }
    cmbViewProperty.setSelectedIndex(-1);
    cmbViewClient.setSelectedIndex(-1);
    cmbViewStatus.setSelectedIndex(-1);
}
  private void loadContracts() {
    javax.swing.table.DefaultTableModel model = (javax.swing.table.DefaultTableModel) tblContracts.getModel();
    model.setRowCount(0);
    for (Contract c : new ContractDAO().getAllContracts()) {
        model.addRow(new Object[]{
            c.getContractId(),
            c.getPropertyId(),
            c.getClientId(),
            c.getAgentId(),
            c.getDate(),
            c.getAmount(),
            c.getType(),
            c.getCommission()
        });
    }
}
  private void loadContractCombos() {
    cmbContProperty.removeAllItems();
    for (Property p : new PropertyDAO().getAllProperties()) {
    if (!p.getStatus().equals("متاح")) continue;
    cmbContProperty.addItem(p.getId() + " - " + p.getType() + " - " + p.getAddress() + " - " + p.getLocation());
}
    cmbContProperty.setSelectedIndex(-1);

    cmbContClient.removeAllItems();
    for (Client c : new ClientDAO().getAllClients()) {
        cmbContClient.addItem(c.getId() + " - " + c.getName());
    }
    cmbContClient.setSelectedIndex(-1);

    cmbContType.setSelectedIndex(-1);
}
  private void loadRepClientCombo() {
    cmbRepClient.removeAllItems();
    for (Client c : new ClientDAO().getAllClients()) {
        cmbRepClient.addItem(c.getId() + " - " + c.getName());
    }
    cmbRepClient.setSelectedIndex(-1);

    tblRepClient.setModel(new javax.swing.table.DefaultTableModel(
            new Object[][]{},
            new String[]{"رقم العقد", "رقم العقار", "التاريخ", "المبلغ", "النوع"}) {
        public boolean isCellEditable(int row, int col) {
            return false;
        }
    });
}
  private void loadRepAgentCombo() {
    cmbRepAgent.removeAllItems();
    for (User u : new UserDAO().getAllUsers()) {
        cmbRepAgent.addItem(u.getId() + " - " + u.getName());
    }
    cmbRepAgent.setSelectedIndex(-1);

    tblRepAgent.setModel(new javax.swing.table.DefaultTableModel(
            new Object[][]{},
            new String[]{"رقم العقد", "رقم العقار", "رقم العميل", "التاريخ", "المبلغ", "النوع", "العمولة"}) {
        public boolean isCellEditable(int row, int col) {
            return false;
        }
    });
}
  public void applyRole(String role) {
    if (!role.equals("مدير")) {
        jLabel8.setVisible(false);
    }
}
  private void loadPropAgents() {
    cmbPropAgent.removeAllItems();
    for (model.User u : new database.UserDAO().getAgents()) {
        cmbPropAgent.addItem(u.getId() + " - " + u.getName());
    }
    cmbPropAgent.setSelectedIndex(-1);
}
  private void loadUsers() {
        javax.swing.table.DefaultTableModel tm = (javax.swing.table.DefaultTableModel) tblUsers.getModel();
        tm.setRowCount(0);
        for (model.AppUser u : new database.AppUserDAO().getAllAppUsers()) {
            tm.addRow(new Object[]{u.getId(), u.getUsername(), u.getRole()});
        }
    }
  private void loadAgents() {
    javax.swing.table.DefaultTableModel m = (javax.swing.table.DefaultTableModel) tblAgents.getModel();
    m.setRowCount(0);
    for (model.User u : new database.UserDAO().getAgents()) {
        m.addRow(new Object[]{u.getId(), u.getName(), u.getPhone(), u.getEmail()});
    }
}


    public DashboardFrame() {
        initComponents();
        setTitle("نظام مكتب العقارات");
        javax.swing.JComboBox[] combos = {
    cmbType, cmbPropType, cmbStatus,
    cmbViewProperty, cmbViewClient, cmbViewStatus,
    cmbContProperty, cmbContClient, cmbContType,
    cmbRepClient, cmbRepAgent
};
for (javax.swing.JComboBox cb : combos) {
    cb.setComponentOrientation(java.awt.ComponentOrientation.RIGHT_TO_LEFT);
}
        jLabel1.setOpaque(true);
        jLabel1.setBackground(new java.awt.Color(15, 40, 90));
        jLabel1.setForeground(java.awt.Color.WHITE);
        jLabel2.setOpaque(true);
        jLabel2.setBackground(new java.awt.Color(15, 40, 90));
        jLabel2.setForeground(java.awt.Color.WHITE);
        jLabel3.setOpaque(true);
        jLabel3.setBackground(new java.awt.Color(15, 40, 90));
        jLabel3.setForeground(java.awt.Color.WHITE);
        jLabel4.setOpaque(true);
        jLabel4.setBackground(new java.awt.Color(15, 40, 90));
        jLabel4.setForeground(java.awt.Color.WHITE);
        jLabel5.setOpaque(true);
        jLabel5.setBackground(new java.awt.Color(15, 40, 90));
        jLabel5.setForeground(java.awt.Color.WHITE);
        jLabel6.setOpaque(true);
        jLabel6.setBackground(new java.awt.Color(15, 40, 90));
        jLabel6.setForeground(java.awt.Color.WHITE);
        jLabel8.setOpaque(true);
        jLabel8.setBackground(new java.awt.Color(15, 40, 90));
        jLabel8.setForeground(java.awt.Color.WHITE);
        jLabel9.setOpaque(true);
        jLabel9.setBackground(new java.awt.Color(15, 40, 90));
        jLabel9.setForeground(java.awt.Color.WHITE);
       
        setSize(900, 500);
        setLocationRelativeTo(null);
        setResizable(false);
        makeCombosRTL(getContentPane());
        loadClients();
        lblClientsCount.setText(String.valueOf(new ClientDAO().getAllClients().size()));
        lblPropertiesCount.setText(String.valueOf(new PropertyDAO().getAllProperties().size()));
        lblViewingsCount.setText(String.valueOf(new ViewingDAO().getAllViewings().size()));
        jLabel19.setText(String.valueOf(new ContractDAO().getAllContracts().size()));
        loadProperties();
        loadViewings();
        loadViewCombos();
        loadPropAgents();
        
        spnViewDate.setLocale(java.util.Locale.ENGLISH);
spnViewDate.setModel(new javax.swing.SpinnerDateModel());
spnViewDate.setEditor(new javax.swing.JSpinner.DateEditor(spnViewDate, "yyyy-MM-dd"));
spnViewDate.applyComponentOrientation(java.awt.ComponentOrientation.LEFT_TO_RIGHT);

loadContracts();
loadContractCombos();

spnContDate.setLocale(java.util.Locale.ENGLISH);
spnContDate.setModel(new javax.swing.SpinnerDateModel());
javax.swing.JSpinner.DateEditor edCont = new javax.swing.JSpinner.DateEditor(spnContDate, "yyyy-MM-dd");
spnContDate.setEditor(edCont);
spnContDate.setComponentOrientation(java.awt.ComponentOrientation.LEFT_TO_RIGHT);
loadRepClientCombo();
loadRepAgentCombo();

loadUsers();
loadAgents();


    }
    
    
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jPanel9 = new javax.swing.JPanel();
        lblClients = new javax.swing.JPanel();
        jLabel11 = new javax.swing.JLabel();
        lblClientsCount = new javax.swing.JLabel();
        jPanel10 = new javax.swing.JPanel();
        jLabel16 = new javax.swing.JLabel();
        lblPropertiesCount = new javax.swing.JLabel();
        jPanel11 = new javax.swing.JPanel();
        jLabel17 = new javax.swing.JLabel();
        lblViewingsCount = new javax.swing.JLabel();
        jPanel12 = new javax.swing.JPanel();
        jLabel18 = new javax.swing.JLabel();
        jLabel19 = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        btnAdd = new javax.swing.JButton();
        btnEdit = new javax.swing.JButton();
        btnDelete = new javax.swing.JButton();
        jLabel20 = new javax.swing.JLabel();
        txtName = new javax.swing.JTextField();
        jLabel21 = new javax.swing.JLabel();
        txtPhone = new javax.swing.JTextField();
        jLabel22 = new javax.swing.JLabel();
        txtEmail = new javax.swing.JTextField();
        jLabel23 = new javax.swing.JLabel();
        cmbType = new javax.swing.JComboBox<>();
        jLabel24 = new javax.swing.JLabel();
        txtAddress = new javax.swing.JTextField();
        txtSearchClient = new javax.swing.JTextField();
        jLabel40 = new javax.swing.JLabel();
        jPanel4 = new javax.swing.JPanel();
        scrollContracts = new javax.swing.JScrollPane();
        tblContracts = new javax.swing.JTable();
        jLabel7 = new javax.swing.JLabel();
        cmbContProperty = new javax.swing.JComboBox<>();
        jLabel10 = new javax.swing.JLabel();
        cmbContClient = new javax.swing.JComboBox<>();
        jLabel35 = new javax.swing.JLabel();
        spnContDate = new javax.swing.JSpinner();
        jLabel36 = new javax.swing.JLabel();
        txtContAmount = new javax.swing.JTextField();
        jLabel37 = new javax.swing.JLabel();
        cmbContType = new javax.swing.JComboBox<>();
        jLabel38 = new javax.swing.JLabel();
        txtContCommission = new javax.swing.JTextField();
        btnContAdd = new javax.swing.JButton();
        btnContEdit = new javax.swing.JButton();
        btnContDelete = new javax.swing.JButton();
        jPanel5 = new javax.swing.JPanel();
        scrollViewings = new javax.swing.JScrollPane();
        tblViewings = new javax.swing.JTable();
        jLabel31 = new javax.swing.JLabel();
        jLabel32 = new javax.swing.JLabel();
        jLabel33 = new javax.swing.JLabel();
        jLabel34 = new javax.swing.JLabel();
        cmbViewProperty = new javax.swing.JComboBox<>();
        cmbViewClient = new javax.swing.JComboBox<>();
        cmbViewStatus = new javax.swing.JComboBox<>();
        btnViewAdd = new javax.swing.JButton();
        btnViewEdit = new javax.swing.JButton();
        btnViewDelete = new javax.swing.JButton();
        spnViewDate = new javax.swing.JSpinner();
        jPanel6 = new javax.swing.JPanel();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblProperties = new javax.swing.JTable();
        jLabel25 = new javax.swing.JLabel();
        cmbPropType = new javax.swing.JComboBox<>();
        txtPropAddress = new javax.swing.JTextField();
        jLabel26 = new javax.swing.JLabel();
        jLabel27 = new javax.swing.JLabel();
        txtArea = new javax.swing.JTextField();
        jLabel28 = new javax.swing.JLabel();
        txtPrice = new javax.swing.JTextField();
        jLabel29 = new javax.swing.JLabel();
        jLabel30 = new javax.swing.JLabel();
        txtLocation = new javax.swing.JTextField();
        cmbStatus = new javax.swing.JComboBox<>();
        btnPropAdd = new javax.swing.JButton();
        btnPropDelete = new javax.swing.JButton();
        btnPropEdit = new javax.swing.JButton();
        txtSearchProperty = new javax.swing.JTextField();
        jLabel42 = new javax.swing.JLabel();
        cmbPropAgent = new javax.swing.JComboBox<>();
        jLabel12 = new javax.swing.JLabel();
        jPanel7 = new javax.swing.JPanel();
        btnRepClientTab = new javax.swing.JButton();
        btnRepAgentTab = new javax.swing.JButton();
        btnRepManagerTab = new javax.swing.JButton();
        repCards = new javax.swing.JPanel();
        repClientPanel = new javax.swing.JPanel();
        cmbRepClient = new javax.swing.JComboBox<>();
        btnRepClient = new javax.swing.JButton();
        lblRepClientName = new javax.swing.JLabel();
        lblRepClientName1 = new javax.swing.JLabel();
        lblRepClientPhone = new javax.swing.JLabel();
        lblRepClientType = new javax.swing.JLabel();
        jScrollPane3 = new javax.swing.JScrollPane();
        tblRepClient = new javax.swing.JTable();
        btnPrintRepClient = new javax.swing.JButton();
        repAgentPanel = new javax.swing.JPanel();
        cmbRepAgent = new javax.swing.JComboBox<>();
        btnRepAgent = new javax.swing.JButton();
        lblRepAgentName = new javax.swing.JLabel();
        lblRepAgentPhone = new javax.swing.JLabel();
        lblRepAgentContracts = new javax.swing.JLabel();
        lblRepAgentCommission = new javax.swing.JLabel();
        scrollRepAgent = new javax.swing.JScrollPane();
        tblRepAgent = new javax.swing.JTable();
        btnPrintRepAgent = new javax.swing.JButton();
        repManagerPanel = new javax.swing.JPanel();
        btnRepManager = new javax.swing.JButton();
        lblMgrClients = new javax.swing.JLabel();
        lblMgrProperties = new javax.swing.JLabel();
        lblMgrViewings = new javax.swing.JLabel();
        lblMgrContracts = new javax.swing.JLabel();
        lblMgrAmount = new javax.swing.JLabel();
        lblMgrCommission = new javax.swing.JLabel();
        btnPrintRepManager = new javax.swing.JButton();
        settingsPanel = new javax.swing.JPanel();
        scorllUsers = new javax.swing.JScrollPane();
        tblUsers = new javax.swing.JTable();
        txtUserName = new javax.swing.JTextField();
        txtUserPass = new javax.swing.JPasswordField();
        cmbUserRole = new javax.swing.JComboBox<>();
        btnUserAdd = new javax.swing.JButton();
        btnUserEdit = new javax.swing.JButton();
        btnUserDelete = new javax.swing.JButton();
        jLabel13 = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        jLabel39 = new javax.swing.JLabel();
        btnSetUsersTab = new javax.swing.JButton();
        btnSetAgentsTab = new javax.swing.JButton();
        agentsPanel = new javax.swing.JPanel();
        jLabel15 = new javax.swing.JLabel();
        txtAgentName = new javax.swing.JTextField();
        jLabel41 = new javax.swing.JLabel();
        txtAgentPhone = new javax.swing.JTextField();
        jLabel43 = new javax.swing.JLabel();
        txtAgentEmail = new javax.swing.JTextField();
        btnAgentAdd = new javax.swing.JButton();
        btnAgentDelete = new javax.swing.JButton();
        btnAgentEdit = new javax.swing.JButton();
        jScrollPane4 = new javax.swing.JScrollPane();
        tblAgents = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(15, 40, 90));
        jPanel1.setLayout(new java.awt.GridLayout(8, 1, 0, 10));

        jLabel1.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("الرئيسية");
        jLabel1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel1MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                jLabel1MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                jLabel1MouseExited(evt);
            }
        });
        jPanel1.add(jLabel1);

        jLabel2.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel2.setText("إدارة العملاء");
        jLabel2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel2MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                jLabel2MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                jLabel2MouseExited(evt);
            }
        });
        jPanel1.add(jLabel2);

        jLabel3.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel3.setText("المعاينات");
        jLabel3.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel3MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                jLabel3MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                jLabel3MouseExited(evt);
            }
        });
        jPanel1.add(jLabel3);

        jLabel4.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(255, 255, 255));
        jLabel4.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel4.setText("العقود");
        jLabel4.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel4MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                jLabel4MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                jLabel4MouseExited(evt);
            }
        });
        jPanel1.add(jLabel4);

        jLabel5.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(255, 255, 255));
        jLabel5.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel5.setText(" العقارات");
        jLabel5.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel5MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                jLabel5MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                jLabel5MouseExited(evt);
            }
        });
        jPanel1.add(jLabel5);

        jLabel6.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(255, 255, 255));
        jLabel6.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel6.setText("التقارير");
        jLabel6.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel6MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                jLabel6MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                jLabel6MouseExited(evt);
            }
        });
        jPanel1.add(jLabel6);

        jLabel8.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(255, 255, 255));
        jLabel8.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel8.setText("الاعدادات");
        jLabel8.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel8MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                jLabel8MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                jLabel8MouseExited(evt);
            }
        });
        jPanel1.add(jLabel8);

        jLabel9.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(255, 255, 255));
        jLabel9.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel9.setText("خروج");
        jLabel9.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel9MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                jLabel9MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                jLabel9MouseExited(evt);
            }
        });
        jPanel1.add(jLabel9);

        jPanel2.setBackground(new java.awt.Color(204, 204, 204));
        jPanel2.setName(""); // NOI18N
        jPanel2.setLayout(new java.awt.CardLayout());

        jPanel9.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblClients.setBackground(new java.awt.Color(153, 153, 255));
        lblClients.setBorder(new javax.swing.border.MatteBorder(null));

        jLabel11.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel11.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel11.setText("عدد العملاء");

        lblClientsCount.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        lblClientsCount.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblClientsCount.setText("0");

        javax.swing.GroupLayout lblClientsLayout = new javax.swing.GroupLayout(lblClients);
        lblClients.setLayout(lblClientsLayout);
        lblClientsLayout.setHorizontalGroup(
            lblClientsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(lblClientsLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel11, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
            .addGroup(lblClientsLayout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(lblClientsCount, javax.swing.GroupLayout.PREFERRED_SIZE, 99, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(15, Short.MAX_VALUE))
        );
        lblClientsLayout.setVerticalGroup(
            lblClientsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(lblClientsLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel11)
                .addGap(18, 18, 18)
                .addComponent(lblClientsCount, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(16, Short.MAX_VALUE))
        );

        jPanel9.add(lblClients, new org.netbeans.lib.awtextra.AbsoluteConstraints(410, 70, 130, -1));

        jPanel10.setBackground(new java.awt.Color(204, 255, 204));
        jPanel10.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel16.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel16.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel16.setText("عدد العقارات");

        lblPropertiesCount.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        lblPropertiesCount.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblPropertiesCount.setText("0");

        javax.swing.GroupLayout jPanel10Layout = new javax.swing.GroupLayout(jPanel10);
        jPanel10.setLayout(jPanel10Layout);
        jPanel10Layout.setHorizontalGroup(
            jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel10Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel16, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel10Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(lblPropertiesCount, javax.swing.GroupLayout.PREFERRED_SIZE, 68, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(38, 38, 38))
        );
        jPanel10Layout.setVerticalGroup(
            jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel10Layout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addComponent(jLabel16)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblPropertiesCount, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(35, Short.MAX_VALUE))
        );

        jPanel9.add(jPanel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(72, 72, 141, -1));

        jPanel11.setBackground(new java.awt.Color(255, 255, 204));
        jPanel11.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel17.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel17.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel17.setText("عدد المعاينات");

        lblViewingsCount.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        lblViewingsCount.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblViewingsCount.setText("0");

        javax.swing.GroupLayout jPanel11Layout = new javax.swing.GroupLayout(jPanel11);
        jPanel11.setLayout(jPanel11Layout);
        jPanel11Layout.setHorizontalGroup(
            jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel11Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel17, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel11Layout.createSequentialGroup()
                .addContainerGap(18, Short.MAX_VALUE)
                .addComponent(lblViewingsCount, javax.swing.GroupLayout.PREFERRED_SIZE, 95, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(17, 17, 17))
        );
        jPanel11Layout.setVerticalGroup(
            jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel11Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel17)
                .addGap(18, 18, 18)
                .addComponent(lblViewingsCount, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(15, Short.MAX_VALUE))
        );

        jPanel9.add(jPanel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(410, 290, -1, -1));

        jPanel12.setBackground(new java.awt.Color(153, 255, 255));
        jPanel12.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel18.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel18.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel18.setText("عدد العقود");

        jLabel19.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        jLabel19.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel19.setText("0");

        javax.swing.GroupLayout jPanel12Layout = new javax.swing.GroupLayout(jPanel12);
        jPanel12.setLayout(jPanel12Layout);
        jPanel12Layout.setHorizontalGroup(
            jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel12Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel12Layout.createSequentialGroup()
                        .addGap(10, 10, 10)
                        .addComponent(jLabel19, javax.swing.GroupLayout.PREFERRED_SIZE, 109, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(16, Short.MAX_VALUE))
                    .addGroup(jPanel12Layout.createSequentialGroup()
                        .addComponent(jLabel18, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addContainerGap())))
        );
        jPanel12Layout.setVerticalGroup(
            jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel12Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel18)
                .addGap(18, 18, 18)
                .addComponent(jLabel19, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(17, Short.MAX_VALUE))
        );

        jPanel9.add(jPanel12, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 290, -1, -1));

        jPanel2.add(jPanel9, "homePanel");

        jPanel3.setName("clientsPanel"); // NOI18N
        jPanel3.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jPanel3MouseClicked(evt);
            }
        });

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null}
            },
            new String [] {
                "الرقم", "الاسم", "الهاتف", "الايميل", "العنوان", "النوع"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jTable1.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_NEXT_COLUMN);
        jTable1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTable1MouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(jTable1);
        if (jTable1.getColumnModel().getColumnCount() > 0) {
            jTable1.getColumnModel().getColumn(0).setMinWidth(1);
            jTable1.getColumnModel().getColumn(0).setPreferredWidth(2);
            jTable1.getColumnModel().getColumn(2).setPreferredWidth(30);
            jTable1.getColumnModel().getColumn(4).setPreferredWidth(20);
            jTable1.getColumnModel().getColumn(5).setPreferredWidth(20);
        }

        btnAdd.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        btnAdd.setText("اضافة");
        btnAdd.addActionListener(this::btnAddActionPerformed);

        btnEdit.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        btnEdit.setText("تعديل");
        btnEdit.addActionListener(this::btnEditActionPerformed);

        btnDelete.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        btnDelete.setText("حذف");
        btnDelete.addActionListener(this::btnDeleteActionPerformed);

        jLabel20.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel20.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel20.setText("الاسم");

        txtName.addActionListener(this::txtNameActionPerformed);

        jLabel21.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel21.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel21.setText("الهاتف");

        jLabel22.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel22.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel22.setText("الايميل");

        jLabel23.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel23.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel23.setText("النوع");

        cmbType.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "بائع", "مشتري", "مستأجر", "موجر" }));

        jLabel24.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel24.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel24.setText("العنوان");

        txtSearchClient.addActionListener(this::txtSearchClientActionPerformed);
        txtSearchClient.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtSearchClientKeyReleased(evt);
            }
        });

        jLabel40.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel40.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel40.setText("بحث");

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 665, Short.MAX_VALUE)
                .addContainerGap())
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(txtEmail, javax.swing.GroupLayout.PREFERRED_SIZE, 154, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(txtSearchClient, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 179, Short.MAX_VALUE)
                            .addComponent(jLabel40, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(cmbType, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(txtAddress))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(jLabel23, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(jLabel24, javax.swing.GroupLayout.DEFAULT_SIZE, 89, Short.MAX_VALUE))
                                .addGap(24, 24, 24)
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                    .addComponent(txtName, javax.swing.GroupLayout.PREFERRED_SIZE, 154, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtPhone, javax.swing.GroupLayout.PREFERRED_SIZE, 154, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                                .addComponent(btnDelete, javax.swing.GroupLayout.PREFERRED_SIZE, 95, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(btnEdit, javax.swing.GroupLayout.PREFERRED_SIZE, 103, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(8, 8, 8)))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addComponent(jLabel22, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel20, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel21, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 112, Short.MAX_VALUE))
                    .addComponent(btnAdd, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(28, 28, 28))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel20)
                    .addComponent(txtName, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel24)
                    .addComponent(txtAddress, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel21)
                    .addComponent(txtPhone, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cmbType, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel23))
                .addGap(18, 18, 18)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel22)
                    .addComponent(txtEmail, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 44, Short.MAX_VALUE)
                .addComponent(jLabel40)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnAdd)
                    .addComponent(btnEdit)
                    .addComponent(btnDelete)
                    .addComponent(txtSearchClient, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 268, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        jPanel2.add(jPanel3, "clientsPanel");

        jPanel4.setName("contractsPanel"); // NOI18N

        tblContracts.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null}
            },
            new String [] {
                "الرقم", "رقم العقار", "رقم العميل", "رقم الوكيل", "التاريخ", "المبلغ", "النوع", "العمولة"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblContracts.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblContractsMouseClicked(evt);
            }
        });
        scrollContracts.setViewportView(tblContracts);

        jLabel7.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel7.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel7.setText("العقار");

        jLabel10.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel10.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel10.setText("العميل");

        jLabel35.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel35.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel35.setText("التاريخ");

        jLabel36.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel36.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel36.setText("المبلغ");

        jLabel37.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel37.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel37.setText("النوع");

        cmbContType.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "بيع", "اجار" }));

        jLabel38.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel38.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel38.setText("العمولة");

        btnContAdd.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        btnContAdd.setText("إضافة");
        btnContAdd.addActionListener(this::btnContAddActionPerformed);

        btnContEdit.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        btnContEdit.setText("تعديل");
        btnContEdit.addActionListener(this::btnContEditActionPerformed);

        btnContDelete.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        btnContDelete.setText("حذف");
        btnContDelete.addActionListener(this::btnContDeleteActionPerformed);

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(scrollContracts)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel4Layout.createSequentialGroup()
                                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(txtContAmount)
                                    .addComponent(txtContCommission, javax.swing.GroupLayout.DEFAULT_SIZE, 154, Short.MAX_VALUE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(jLabel38, javax.swing.GroupLayout.DEFAULT_SIZE, 82, Short.MAX_VALUE)
                                    .addComponent(jLabel36, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                .addGap(36, 36, 36))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createSequentialGroup()
                                .addComponent(cmbContType, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jLabel37, javax.swing.GroupLayout.PREFERRED_SIZE, 76, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(59, 59, 59)))
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createSequentialGroup()
                                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(cmbContProperty, 0, 155, Short.MAX_VALUE)
                                    .addComponent(cmbContClient, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                .addGap(18, 18, 18)
                                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(jLabel10, javax.swing.GroupLayout.DEFAULT_SIZE, 82, Short.MAX_VALUE)
                                    .addComponent(jLabel7, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createSequentialGroup()
                                .addComponent(spnContDate, javax.swing.GroupLayout.DEFAULT_SIZE, 155, Short.MAX_VALUE)
                                .addGap(18, 18, 18)
                                .addComponent(jLabel35, javax.swing.GroupLayout.PREFERRED_SIZE, 74, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(8, 8, 8))))
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGap(286, 286, 286)
                        .addComponent(btnContDelete, javax.swing.GroupLayout.PREFERRED_SIZE, 86, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(btnContEdit, javax.swing.GroupLayout.PREFERRED_SIZE, 88, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(btnContAdd, javax.swing.GroupLayout.PREFERRED_SIZE, 83, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(31, 31, 31)))
                .addContainerGap())
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel7)
                    .addComponent(cmbContProperty, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel36)
                    .addComponent(txtContAmount, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel10)
                    .addComponent(cmbContClient, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel38)
                    .addComponent(txtContCommission, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel35)
                    .addComponent(spnContDate, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel37)
                    .addComponent(cmbContType, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 85, Short.MAX_VALUE)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnContAdd)
                    .addComponent(btnContEdit)
                    .addComponent(btnContDelete))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(scrollContracts, javax.swing.GroupLayout.PREFERRED_SIZE, 236, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        jPanel2.add(jPanel4, "contractsPanel");

        tblViewings.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null}
            },
            new String [] {
                "الرقم", "رقم العقار", "رقم العميل", "رقم الوكيل", "التاريخ", "الحالة", "عدد المعاينات"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblViewings.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblViewingsMouseClicked(evt);
            }
        });
        scrollViewings.setViewportView(tblViewings);

        jLabel31.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel31.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel31.setText("العقار");

        jLabel32.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel32.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel32.setText("العميل");

        jLabel33.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel33.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel33.setText("التاريخ");

        jLabel34.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel34.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel34.setText("الحالة");

        cmbViewProperty.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N

        cmbViewClient.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N

        cmbViewStatus.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        cmbViewStatus.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "مجدولة", "تمت", "ملغاة" }));

        btnViewAdd.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        btnViewAdd.setText("إضافة");
        btnViewAdd.addActionListener(this::btnViewAddActionPerformed);

        btnViewEdit.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        btnViewEdit.setText("تعديل");
        btnViewEdit.addActionListener(this::btnViewEditActionPerformed);

        btnViewDelete.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        btnViewDelete.setText("حذف");
        btnViewDelete.addActionListener(this::btnViewDeleteActionPerformed);

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel5Layout.createSequentialGroup()
                .addComponent(scrollViewings)
                .addContainerGap())
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel5Layout.createSequentialGroup()
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addContainerGap(128, Short.MAX_VALUE)
                        .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(cmbViewStatus, 0, 173, Short.MAX_VALUE)
                            .addComponent(spnViewDate))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(jLabel33, javax.swing.GroupLayout.DEFAULT_SIZE, 82, Short.MAX_VALUE)
                            .addComponent(jLabel34, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(cmbViewProperty, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(cmbViewClient, 0, 161, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jLabel32, javax.swing.GroupLayout.DEFAULT_SIZE, 85, Short.MAX_VALUE)
                            .addComponent(jLabel31, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addGap(260, 260, 260)
                        .addComponent(btnViewDelete, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(btnViewEdit, javax.swing.GroupLayout.PREFERRED_SIZE, 86, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(btnViewAdd, javax.swing.GroupLayout.PREFERRED_SIZE, 98, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(18, 18, 18))
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel31)
                    .addComponent(jLabel33)
                    .addComponent(cmbViewProperty, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(spnViewDate, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(22, 22, 22)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel32)
                    .addComponent(jLabel34)
                    .addComponent(cmbViewClient, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cmbViewStatus, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 62, Short.MAX_VALUE)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnViewAdd)
                    .addComponent(btnViewEdit)
                    .addComponent(btnViewDelete))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(scrollViewings, javax.swing.GroupLayout.PREFERRED_SIZE, 273, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        jPanel2.add(jPanel5, "viewingsPanel");

        tblProperties.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null}
            },
            new String [] {
                "الرقم", "العنوان", "النوع", "المساحة", "السعر", "الحالة", "الموقع", "عدد المعاينات"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, true
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblProperties.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblPropertiesMouseClicked(evt);
            }
        });
        jScrollPane2.setViewportView(tblProperties);

        jLabel25.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel25.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel25.setText("العنوان");

        cmbPropType.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        cmbPropType.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "شقة", "فيلا", "ارض", "محل" }));

        txtPropAddress.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        txtPropAddress.addActionListener(this::txtPropAddressActionPerformed);

        jLabel26.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel26.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel26.setText("النوع");

        jLabel27.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel27.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel27.setText("المساحة");

        txtArea.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N

        jLabel28.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel28.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel28.setText("الحالة");

        txtPrice.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        txtPrice.addActionListener(this::txtPriceActionPerformed);

        jLabel29.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel29.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel29.setText("السعر");

        jLabel30.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel30.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel30.setText("الموقع");

        txtLocation.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N

        cmbStatus.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        cmbStatus.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "قيد المراجعة", "متاح", "مباع", "مؤجر" }));

        btnPropAdd.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        btnPropAdd.setText("إضافة");
        btnPropAdd.addActionListener(this::btnPropAddActionPerformed);

        btnPropDelete.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        btnPropDelete.setText("حذف");
        btnPropDelete.addActionListener(this::btnPropDeleteActionPerformed);

        btnPropEdit.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        btnPropEdit.setText("تعديل");
        btnPropEdit.addActionListener(this::btnPropEditActionPerformed);

        txtSearchProperty.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtSearchPropertyKeyReleased(evt);
            }
        });

        jLabel42.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel42.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel42.setText("بحث");

        jLabel12.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel12.setText("الوكيل");

        javax.swing.GroupLayout jPanel6Layout = new javax.swing.GroupLayout(jPanel6);
        jPanel6.setLayout(jPanel6Layout);
        jPanel6Layout.setHorizontalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel6Layout.createSequentialGroup()
                        .addComponent(jScrollPane2)
                        .addContainerGap())
                    .addGroup(jPanel6Layout.createSequentialGroup()
                        .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel6Layout.createSequentialGroup()
                                .addGap(21, 21, 21)
                                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel6Layout.createSequentialGroup()
                                        .addComponent(cmbStatus, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addComponent(jLabel28, javax.swing.GroupLayout.PREFERRED_SIZE, 74, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(jPanel6Layout.createSequentialGroup()
                                        .addComponent(txtPrice, javax.swing.GroupLayout.PREFERRED_SIZE, 91, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(jLabel29, javax.swing.GroupLayout.PREFERRED_SIZE, 62, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addComponent(txtLocation, javax.swing.GroupLayout.PREFERRED_SIZE, 91, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                .addComponent(jLabel30, javax.swing.GroupLayout.PREFERRED_SIZE, 75, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGroup(jPanel6Layout.createSequentialGroup()
                                    .addComponent(txtSearchProperty, javax.swing.GroupLayout.PREFERRED_SIZE, 132, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                    .addComponent(jLabel42, javax.swing.GroupLayout.PREFERRED_SIZE, 57, javax.swing.GroupLayout.PREFERRED_SIZE))))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(jPanel6Layout.createSequentialGroup()
                                .addGap(0, 0, Short.MAX_VALUE)
                                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel6Layout.createSequentialGroup()
                                        .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                            .addComponent(txtArea, javax.swing.GroupLayout.PREFERRED_SIZE, 143, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(cmbPropType, javax.swing.GroupLayout.PREFERRED_SIZE, 143, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                            .addComponent(jLabel26, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                            .addComponent(jLabel27, javax.swing.GroupLayout.DEFAULT_SIZE, 60, Short.MAX_VALUE)))
                                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel6Layout.createSequentialGroup()
                                        .addComponent(btnPropDelete, javax.swing.GroupLayout.PREFERRED_SIZE, 104, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addComponent(btnPropEdit, javax.swing.GroupLayout.PREFERRED_SIZE, 101, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addComponent(btnPropAdd, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE))))
                            .addGroup(jPanel6Layout.createSequentialGroup()
                                .addComponent(cmbPropAgent, 0, 135, Short.MAX_VALUE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(jLabel12, javax.swing.GroupLayout.PREFERRED_SIZE, 62, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(txtPropAddress, javax.swing.GroupLayout.PREFERRED_SIZE, 142, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jLabel25, javax.swing.GroupLayout.PREFERRED_SIZE, 69, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(17, 17, 17))))
        );
        jPanel6Layout.setVerticalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel25)
                    .addComponent(txtPropAddress, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtPrice, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel29)
                    .addComponent(cmbPropAgent, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel12))
                .addGap(13, 13, 13)
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cmbPropType, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel26)
                    .addComponent(jLabel28)
                    .addComponent(cmbStatus, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel27)
                    .addComponent(txtArea, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel30)
                    .addComponent(txtLocation, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnPropEdit, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel42, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(btnPropAdd)
                        .addComponent(btnPropDelete)
                        .addComponent(txtSearchProperty, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 295, Short.MAX_VALUE)
                .addContainerGap())
        );

        jPanel2.add(jPanel6, "propertiesPanel");

        btnRepClientTab.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        btnRepClientTab.setText("تقرير العميل");
        btnRepClientTab.addActionListener(this::btnRepClientTabActionPerformed);

        btnRepAgentTab.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        btnRepAgentTab.setText("تقرير الوكيل");
        btnRepAgentTab.addActionListener(this::btnRepAgentTabActionPerformed);

        btnRepManagerTab.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        btnRepManagerTab.setText("تقرير المدير");
        btnRepManagerTab.addActionListener(this::btnRepManagerTabActionPerformed);

        repCards.setLayout(new java.awt.CardLayout());

        repClientPanel.setBackground(new java.awt.Color(204, 255, 204));

        btnRepClient.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        btnRepClient.setText("عرض التقرير");
        btnRepClient.addActionListener(this::btnRepClientActionPerformed);

        lblRepClientName.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        lblRepClientName.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);

        lblRepClientPhone.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        lblRepClientPhone.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);

        lblRepClientType.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        lblRepClientType.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);

        tblRepClient.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane3.setViewportView(tblRepClient);

        btnPrintRepClient.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        btnPrintRepClient.setText("طباعة التقرير");
        btnPrintRepClient.addActionListener(this::btnPrintRepClientActionPerformed);

        javax.swing.GroupLayout repClientPanelLayout = new javax.swing.GroupLayout(repClientPanel);
        repClientPanel.setLayout(repClientPanelLayout);
        repClientPanelLayout.setHorizontalGroup(
            repClientPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, repClientPanelLayout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 497, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, repClientPanelLayout.createSequentialGroup()
                .addGroup(repClientPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(repClientPanelLayout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(lblRepClientType, javax.swing.GroupLayout.PREFERRED_SIZE, 268, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(repClientPanelLayout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(repClientPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, repClientPanelLayout.createSequentialGroup()
                                .addGap(0, 0, Short.MAX_VALUE)
                                .addComponent(btnPrintRepClient, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(btnRepClient)
                                .addGap(18, 18, 18)
                                .addComponent(cmbRepClient, javax.swing.GroupLayout.PREFERRED_SIZE, 268, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(repClientPanelLayout.createSequentialGroup()
                                .addComponent(lblRepClientPhone, javax.swing.GroupLayout.PREFERRED_SIZE, 233, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 68, Short.MAX_VALUE)
                                .addComponent(lblRepClientName, javax.swing.GroupLayout.PREFERRED_SIZE, 258, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                .addGap(39, 39, 39))
            .addGroup(repClientPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, repClientPanelLayout.createSequentialGroup()
                    .addContainerGap(272, Short.MAX_VALUE)
                    .addComponent(lblRepClientName1, javax.swing.GroupLayout.PREFERRED_SIZE, 228, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(104, 104, 104)))
        );
        repClientPanelLayout.setVerticalGroup(
            repClientPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(repClientPanelLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(repClientPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cmbRepClient, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnRepClient)
                    .addComponent(btnPrintRepClient))
                .addGap(18, 18, 18)
                .addGroup(repClientPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(lblRepClientName, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblRepClientPhone, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(lblRepClientType, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane3, javax.swing.GroupLayout.DEFAULT_SIZE, 258, Short.MAX_VALUE))
            .addGroup(repClientPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(repClientPanelLayout.createSequentialGroup()
                    .addGap(85, 85, 85)
                    .addComponent(lblRepClientName1, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addContainerGap(290, Short.MAX_VALUE)))
        );

        repCards.add(repClientPanel, "repClient");

        repAgentPanel.setBackground(new java.awt.Color(255, 255, 204));

        btnRepAgent.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        btnRepAgent.setText("عرض التقرير");
        btnRepAgent.addActionListener(this::btnRepAgentActionPerformed);

        lblRepAgentName.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        lblRepAgentName.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);

        lblRepAgentPhone.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        lblRepAgentPhone.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);

        lblRepAgentContracts.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        lblRepAgentContracts.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);

        lblRepAgentCommission.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        lblRepAgentCommission.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);

        tblRepAgent.setModel(new javax.swing.table.DefaultTableModel(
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
        scrollRepAgent.setViewportView(tblRepAgent);

        btnPrintRepAgent.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        btnPrintRepAgent.setText("طباعة التقرير");
        btnPrintRepAgent.addActionListener(this::btnPrintRepAgentActionPerformed);

        javax.swing.GroupLayout repAgentPanelLayout = new javax.swing.GroupLayout(repAgentPanel);
        repAgentPanel.setLayout(repAgentPanelLayout);
        repAgentPanelLayout.setHorizontalGroup(
            repAgentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(repAgentPanelLayout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addComponent(scrollRepAgent, javax.swing.GroupLayout.PREFERRED_SIZE, 477, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(102, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, repAgentPanelLayout.createSequentialGroup()
                .addContainerGap(76, Short.MAX_VALUE)
                .addGroup(repAgentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(repAgentPanelLayout.createSequentialGroup()
                        .addComponent(btnPrintRepAgent, javax.swing.GroupLayout.PREFERRED_SIZE, 103, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(30, 30, 30)
                        .addComponent(btnRepAgent, javax.swing.GroupLayout.PREFERRED_SIZE, 111, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(41, 41, 41)
                        .addComponent(cmbRepAgent, javax.swing.GroupLayout.PREFERRED_SIZE, 217, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(repAgentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addGroup(repAgentPanelLayout.createSequentialGroup()
                            .addComponent(lblRepAgentCommission, javax.swing.GroupLayout.PREFERRED_SIZE, 155, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(lblRepAgentPhone, javax.swing.GroupLayout.PREFERRED_SIZE, 175, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(3, 3, 3))
                        .addGroup(repAgentPanelLayout.createSequentialGroup()
                            .addComponent(lblRepAgentContracts, javax.swing.GroupLayout.PREFERRED_SIZE, 175, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(63, 63, 63)
                            .addComponent(lblRepAgentName, javax.swing.GroupLayout.PREFERRED_SIZE, 175, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGap(26, 26, 26))
        );
        repAgentPanelLayout.setVerticalGroup(
            repAgentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(repAgentPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(repAgentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cmbRepAgent, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnRepAgent)
                    .addComponent(btnPrintRepAgent))
                .addGap(18, 18, 18)
                .addGroup(repAgentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblRepAgentName, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblRepAgentContracts, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(repAgentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblRepAgentPhone, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblRepAgentCommission, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 58, Short.MAX_VALUE)
                .addComponent(scrollRepAgent, javax.swing.GroupLayout.PREFERRED_SIZE, 216, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        repCards.add(repAgentPanel, "repAgent");

        repManagerPanel.setBackground(new java.awt.Color(153, 255, 255));

        btnRepManager.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        btnRepManager.setText("تحديث التقارير");
        btnRepManager.addActionListener(this::btnRepManagerActionPerformed);

        lblMgrClients.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        lblMgrClients.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);

        lblMgrProperties.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        lblMgrProperties.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);

        lblMgrViewings.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        lblMgrViewings.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);

        lblMgrContracts.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        lblMgrContracts.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);

        lblMgrAmount.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        lblMgrAmount.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);

        lblMgrCommission.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        lblMgrCommission.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);

        btnPrintRepManager.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        btnPrintRepManager.setText("طباعة التقرير");
        btnPrintRepManager.addActionListener(this::btnPrintRepManagerActionPerformed);

        javax.swing.GroupLayout repManagerPanelLayout = new javax.swing.GroupLayout(repManagerPanel);
        repManagerPanel.setLayout(repManagerPanelLayout);
        repManagerPanelLayout.setHorizontalGroup(
            repManagerPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(repManagerPanelLayout.createSequentialGroup()
                .addGroup(repManagerPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addGroup(repManagerPanelLayout.createSequentialGroup()
                        .addGap(16, 16, 16)
                        .addComponent(btnPrintRepManager, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(repManagerPanelLayout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(btnRepManager, javax.swing.GroupLayout.PREFERRED_SIZE, 162, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 185, Short.MAX_VALUE)
                .addGroup(repManagerPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(lblMgrClients, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblMgrProperties, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblMgrViewings, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblMgrContracts, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblMgrAmount, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblMgrCommission, javax.swing.GroupLayout.PREFERRED_SIZE, 245, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
        );
        repManagerPanelLayout.setVerticalGroup(
            repManagerPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, repManagerPanelLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(repManagerPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(lblMgrClients, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnPrintRepManager))
                .addGap(18, 18, 18)
                .addComponent(lblMgrProperties, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(lblMgrViewings, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(lblMgrContracts, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(lblMgrAmount, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(lblMgrCommission, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 59, Short.MAX_VALUE)
                .addComponent(btnRepManager)
                .addContainerGap())
        );

        repCards.add(repManagerPanel, "repManager");

        javax.swing.GroupLayout jPanel7Layout = new javax.swing.GroupLayout(jPanel7);
        jPanel7.setLayout(jPanel7Layout);
        jPanel7Layout.setHorizontalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel7Layout.createSequentialGroup()
                .addGap(36, 36, 36)
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(repCards, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(jPanel7Layout.createSequentialGroup()
                        .addComponent(btnRepManagerTab, javax.swing.GroupLayout.PREFERRED_SIZE, 131, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnRepAgentTab, javax.swing.GroupLayout.PREFERRED_SIZE, 134, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(98, 98, 98)
                        .addComponent(btnRepClientTab, javax.swing.GroupLayout.PREFERRED_SIZE, 128, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(31, 31, 31))
        );
        jPanel7Layout.setVerticalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel7Layout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnRepClientTab)
                    .addComponent(btnRepAgentTab)
                    .addComponent(btnRepManagerTab))
                .addGap(18, 18, 18)
                .addComponent(repCards, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        jPanel2.add(jPanel7, "reportsPanel");

        settingsPanel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        tblUsers.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null}
            },
            new String [] {
                "الرقم", "اسم المستخدم", "الصفة"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblUsers.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblUsersMouseClicked(evt);
            }
        });
        scorllUsers.setViewportView(tblUsers);

        settingsPanel.add(scorllUsers, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 220, 410, 190));

        txtUserName.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        settingsPanel.add(txtUserName, new org.netbeans.lib.awtextra.AbsoluteConstraints(440, 110, 130, -1));

        txtUserPass.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        settingsPanel.add(txtUserPass, new org.netbeans.lib.awtextra.AbsoluteConstraints(250, 110, 110, -1));

        cmbUserRole.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        cmbUserRole.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "مدير", "موظف" }));
        settingsPanel.add(cmbUserRole, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 110, 130, -1));

        btnUserAdd.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        btnUserAdd.setText("إضافة");
        btnUserAdd.addActionListener(this::btnUserAddActionPerformed);
        settingsPanel.add(btnUserAdd, new org.netbeans.lib.awtextra.AbsoluteConstraints(410, 160, 140, -1));

        btnUserEdit.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        btnUserEdit.setText("تعديل");
        btnUserEdit.addActionListener(this::btnUserEditActionPerformed);
        settingsPanel.add(btnUserEdit, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 160, 150, -1));

        btnUserDelete.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        btnUserDelete.setText("حذف");
        btnUserDelete.addActionListener(this::btnUserDeleteActionPerformed);
        settingsPanel.add(btnUserDelete, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 160, 150, -1));

        jLabel13.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel13.setText("اسم المستخدم");
        settingsPanel.add(jLabel13, new org.netbeans.lib.awtextra.AbsoluteConstraints(580, 110, 70, -1));

        jLabel14.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel14.setText("كلمة السر");
        settingsPanel.add(jLabel14, new org.netbeans.lib.awtextra.AbsoluteConstraints(380, 110, 50, -1));

        jLabel39.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel39.setText("الصفة");
        settingsPanel.add(jLabel39, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 110, 40, 20));

        btnSetUsersTab.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        btnSetUsersTab.setText("المستخدمون");
        btnSetUsersTab.addActionListener(this::btnSetUsersTabActionPerformed);
        settingsPanel.add(btnSetUsersTab, new org.netbeans.lib.awtextra.AbsoluteConstraints(430, 10, 130, -1));

        btnSetAgentsTab.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        btnSetAgentsTab.setText("الوكلاء");
        btnSetAgentsTab.addActionListener(this::btnSetAgentsTabActionPerformed);
        settingsPanel.add(btnSetAgentsTab, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 10, 130, -1));

        jPanel2.add(settingsPanel, "settingsPanel");

        agentsPanel.setPreferredSize(new java.awt.Dimension(850, 600));
        agentsPanel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel15.setText("الاسم");
        agentsPanel.add(jLabel15, new org.netbeans.lib.awtextra.AbsoluteConstraints(520, 20, 50, -1));

        txtAgentName.addActionListener(this::txtAgentNameActionPerformed);
        agentsPanel.add(txtAgentName, new org.netbeans.lib.awtextra.AbsoluteConstraints(313, 20, 200, -1));

        jLabel41.setText("الهاتف");
        agentsPanel.add(jLabel41, new org.netbeans.lib.awtextra.AbsoluteConstraints(520, 60, -1, -1));
        agentsPanel.add(txtAgentPhone, new org.netbeans.lib.awtextra.AbsoluteConstraints(313, 60, 200, -1));

        jLabel43.setText("الايميل");
        agentsPanel.add(jLabel43, new org.netbeans.lib.awtextra.AbsoluteConstraints(520, 100, -1, -1));
        agentsPanel.add(txtAgentEmail, new org.netbeans.lib.awtextra.AbsoluteConstraints(313, 100, 200, -1));

        btnAgentAdd.setText("إضافة");
        btnAgentAdd.addActionListener(this::btnAgentAddActionPerformed);
        agentsPanel.add(btnAgentAdd, new org.netbeans.lib.awtextra.AbsoluteConstraints(435, 160, 130, -1));

        btnAgentDelete.setText("حذف");
        btnAgentDelete.addActionListener(this::btnAgentDeleteActionPerformed);
        agentsPanel.add(btnAgentDelete, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 160, 120, -1));

        btnAgentEdit.setText("تعديل");
        btnAgentEdit.addActionListener(this::btnAgentEditActionPerformed);
        agentsPanel.add(btnAgentEdit, new org.netbeans.lib.awtextra.AbsoluteConstraints(292, 160, 130, -1));

        tblAgents.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "الرقم", "الاسم", "الهاتف", "الايميل"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblAgents.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblAgentsMouseClicked(evt);
            }
        });
        jScrollPane4.setViewportView(tblAgents);

        agentsPanel.add(jScrollPane4, new org.netbeans.lib.awtextra.AbsoluteConstraints(62, 197, 550, 200));

        jPanel2.add(agentsPanel, "agentsPanel");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, 671, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, 467, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jLabel1MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel1MouseEntered
        // TODO add your handling code here:
        jLabel1.setBackground(new java.awt.Color(255, 255, 255));
        jLabel1.setForeground(new java.awt.Color(0, 0, 0));
    }//GEN-LAST:event_jLabel1MouseEntered

    private void jLabel1MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel1MouseExited
            // TODO add your handling code here:
           jLabel1.setBackground(new java.awt.Color(15, 40, 90));
             jLabel1.setForeground(java.awt.Color.WHITE);
    }//GEN-LAST:event_jLabel1MouseExited

    private void jLabel2MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel2MouseEntered
           jLabel2.setBackground(new java.awt.Color(255, 255, 255));
        jLabel2.setForeground(new java.awt.Color(0, 0, 0)); // TODO add your handling code here:
    }//GEN-LAST:event_jLabel2MouseEntered

    private void jLabel2MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel2MouseExited
       jLabel2.setBackground(new java.awt.Color(15, 40, 90));
             jLabel2.setForeground(java.awt.Color.WHITE); // TODO add your handling code here:
    }//GEN-LAST:event_jLabel2MouseExited

    private void jLabel3MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel3MouseEntered
        // TODO add your handling code here:
        jLabel3.setBackground(new java.awt.Color(255, 255, 255));
        jLabel3.setForeground(new java.awt.Color(0, 0, 0)); 
    }//GEN-LAST:event_jLabel3MouseEntered

    private void jLabel3MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel3MouseExited
        // TODO add your handling code here:
        jLabel3.setBackground(new java.awt.Color(15, 40, 90));
             jLabel3.setForeground(java.awt.Color.WHITE); 
    }//GEN-LAST:event_jLabel3MouseExited

    private void jLabel4MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel4MouseEntered
        // TODO add your handling code here:
        jLabel4.setBackground(new java.awt.Color(255, 255, 255));
        jLabel4.setForeground(new java.awt.Color(0, 0, 0));
    }//GEN-LAST:event_jLabel4MouseEntered

    private void jLabel4MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel4MouseExited
        // TODO add your handling code here:
        jLabel4.setBackground(new java.awt.Color(15, 40, 90));
             jLabel4.setForeground(java.awt.Color.WHITE); 
    }//GEN-LAST:event_jLabel4MouseExited

    private void jLabel5MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel5MouseEntered
        // TODO add your handling code here:
        jLabel5.setBackground(new java.awt.Color(255, 255, 255));
        jLabel5.setForeground(new java.awt.Color(0, 0, 0));
    }//GEN-LAST:event_jLabel5MouseEntered

    private void jLabel5MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel5MouseExited
        // TODO add your handling code here:
        jLabel5.setBackground(new java.awt.Color(15, 40, 90));
             jLabel5.setForeground(java.awt.Color.WHITE);
    }//GEN-LAST:event_jLabel5MouseExited

    private void jLabel6MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel6MouseEntered
        // TODO add your handling code here:
        jLabel6.setBackground(new java.awt.Color(255, 255, 255));
        jLabel6.setForeground(new java.awt.Color(0, 0, 0));
    }//GEN-LAST:event_jLabel6MouseEntered

    private void jLabel6MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel6MouseExited
        // TODO add your handling code here:
        jLabel6.setBackground(new java.awt.Color(15, 40, 90));
             jLabel6.setForeground(java.awt.Color.WHITE);
    }//GEN-LAST:event_jLabel6MouseExited

    private void jLabel8MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel8MouseEntered
        // TODO add your handling code here:
        jLabel8.setBackground(new java.awt.Color(255, 255, 255));
        jLabel8.setForeground(new java.awt.Color(0, 0, 0));
    }//GEN-LAST:event_jLabel8MouseEntered

    private void jLabel8MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel8MouseExited
        // TODO add your handling code here:
        jLabel8.setBackground(new java.awt.Color(15, 40, 90));
             jLabel8.setForeground(java.awt.Color.WHITE);
    }//GEN-LAST:event_jLabel8MouseExited

    private void jLabel9MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel9MouseEntered
        // TODO add your handling code here:
        jLabel9.setBackground(new java.awt.Color(255, 255, 255));
        jLabel9.setForeground(new java.awt.Color(0, 0, 0));
    }//GEN-LAST:event_jLabel9MouseEntered

    private void jLabel9MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel9MouseExited
        // TODO add your handling code here:
        jLabel9.setBackground(new java.awt.Color(15, 40, 90));
             jLabel9.setForeground(java.awt.Color.WHITE);
    }//GEN-LAST:event_jLabel9MouseExited

    private void jLabel2MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel2MouseClicked
        // TODO add your handling code here:
        CardLayout cl =(CardLayout)jPanel2.getLayout();
        cl.show(jPanel2,"clientsPanel");
    }//GEN-LAST:event_jLabel2MouseClicked

    private void jLabel4MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel4MouseClicked
        // TODO add your handling code here:
//        System.out.println("clicked");
        CardLayout cl =(CardLayout)jPanel2.getLayout();
        cl.show(jPanel2,"contractsPanel");
    }//GEN-LAST:event_jLabel4MouseClicked

    private void jLabel3MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel3MouseClicked
        // TODO add your handling code here:
        CardLayout cl =(CardLayout)jPanel2.getLayout();
        cl.show(jPanel2,"viewingsPanel");
    }//GEN-LAST:event_jLabel3MouseClicked

    private void jPanel3MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jPanel3MouseClicked
        // TODO add your handling code here:
        
    }//GEN-LAST:event_jPanel3MouseClicked

    private void jLabel1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel1MouseClicked
        // TODO add your handling code here:
        refreshCounts();
        CardLayout cl =(CardLayout)jPanel2.getLayout();
        cl.show(jPanel2,"homePanel");
    }//GEN-LAST:event_jLabel1MouseClicked

    private void jLabel5MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel5MouseClicked
        // TODO add your handling code here:
        CardLayout cl =(CardLayout)jPanel2.getLayout();
        cl.show(jPanel2,"propertiesPanel");
    }//GEN-LAST:event_jLabel5MouseClicked

    private void jLabel6MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel6MouseClicked
        // TODO add your handling code here:
        CardLayout cl =(CardLayout)jPanel2.getLayout();
        cl.show(jPanel2,"reportsPanel");
    }//GEN-LAST:event_jLabel6MouseClicked

    private void jLabel8MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel8MouseClicked
        // TODO add your handling code here:
        CardLayout cl =(CardLayout)jPanel2.getLayout();
        cl.show(jPanel2,"settingsPanel");
    }//GEN-LAST:event_jLabel8MouseClicked

    private void jLabel9MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel9MouseClicked
        // TODO add your handling code here:
        System.exit(0);
    }//GEN-LAST:event_jLabel9MouseClicked

    private void txtNameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtNameActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtNameActionPerformed

    private void btnAddActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddActionPerformed
        // TODO add your handling code here:
        String type = cmbType.getSelectedItem().toString();
String name = txtName.getText();
String phone = txtPhone.getText();
String email = txtEmail.getText();
String address = txtAddress.getText();

Client c = new Client(type, 0, name, phone, email, address);
new ClientDAO().save(c);

loadClients();

txtName.setText("");
txtPhone.setText("");
txtEmail.setText("");
txtAddress.setText("");
    }//GEN-LAST:event_btnAddActionPerformed

    private void btnDeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeleteActionPerformed
        // TODO add your handling code here:
        int row = jTable1.getSelectedRow();
if (row == -1) {
    JOptionPane.showMessageDialog(this, "اختر عميلاً من الجدول أولاً");
    return;
}
String[] options = {"نعم", "لا"};
int confirm = JOptionPane.showOptionDialog(this, "هل أنت متأكد من الحذف؟", "تأكيد الحذف",
        JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE, null, options, options[1]);
if (confirm == 0) {
    int id = Integer.parseInt(jTable1.getValueAt(row, 0).toString());
    new ClientDAO().delete(id);
    loadClients();
}
    }//GEN-LAST:event_btnDeleteActionPerformed

    private void jTable1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTable1MouseClicked
        // TODO add your handling code here:
        int row = jTable1.getSelectedRow();
txtName.setText(jTable1.getValueAt(row, 1).toString());
txtPhone.setText(jTable1.getValueAt(row, 2).toString());
txtEmail.setText(jTable1.getValueAt(row, 3).toString());
txtAddress.setText(jTable1.getValueAt(row, 4).toString());
cmbType.setSelectedItem(jTable1.getValueAt(row, 5).toString());
    }//GEN-LAST:event_jTable1MouseClicked

    private void btnEditActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditActionPerformed
        // TODO add your handling code here:
        int row = jTable1.getSelectedRow();
if (row == -1) {
    JOptionPane.showMessageDialog(this, "اختر عميلاً من الجدول أولاً");
    return;
}
int id = Integer.parseInt(jTable1.getValueAt(row, 0).toString());
String type = cmbType.getSelectedItem().toString();

Client c = new Client(type, id, txtName.getText(), txtPhone.getText(), txtEmail.getText(), txtAddress.getText());
new ClientDAO().update(c);

loadClients();

txtName.setText("");
txtPhone.setText("");
txtEmail.setText("");
txtAddress.setText("");
cmbType.setSelectedIndex(-1);
jTable1.clearSelection();
    }//GEN-LAST:event_btnEditActionPerformed

    private void txtPriceActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtPriceActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtPriceActionPerformed

    private void btnPropAddActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPropAddActionPerformed
        // TODO add your handling code here:
        if (txtPropAddress.getText().trim().isEmpty() || txtLocation.getText().trim().isEmpty()
        || cmbPropType.getSelectedIndex() == -1 || cmbStatus.getSelectedIndex() == -1) {
    JOptionPane.showMessageDialog(this, "عبّئ كل الخانات واختر النوع والحالة");
    return;
}
        if (cmbPropAgent.getSelectedIndex() == -1) {
    JOptionPane.showMessageDialog(this, "اختر الوكيل");
    return;
}
try {
    double area = Double.parseDouble(txtArea.getText().trim());
    double price = Double.parseDouble(txtPrice.getText().trim());
    int agentId = Integer.parseInt(cmbPropAgent.getSelectedItem().toString().split(" - ")[0].trim());
    String address = txtPropAddress.getText().trim();
    String type = cmbPropType.getSelectedItem().toString();
    String status = cmbStatus.getSelectedItem().toString();
    String location = txtLocation.getText().trim();

    Property p = new Property(0, address, type, area, price, status, location, 0, agentId);
    new PropertyDAO().save(p);

    loadProperties();

    txtPropAddress.setText("");
    txtArea.setText("");
    txtPrice.setText("");
    txtLocation.setText("");
    cmbPropType.setSelectedIndex(-1);
    cmbStatus.setSelectedIndex(-1);
    cmbPropAgent.setSelectedIndex(-1);
} catch (NumberFormatException ex) {
    JOptionPane.showMessageDialog(this, "المساحة والسعر لازم أرقام فقط");
}
    }//GEN-LAST:event_btnPropAddActionPerformed

    private void btnPropDeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPropDeleteActionPerformed
        // TODO add your handling code here:
        int row = tblProperties.getSelectedRow();
if (row == -1) {
    JOptionPane.showMessageDialog(this, "اختر عقاراً من الجدول أولاً");
    return;
}
String[] options = {"نعم", "لا"};
int confirm = JOptionPane.showOptionDialog(this, "هل أنت متأكد من الحذف؟", "تأكيد الحذف",
        JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE, null, options, options[1]);
if (confirm == 0) {
    int id = Integer.parseInt(tblProperties.getValueAt(row, 0).toString());
    new PropertyDAO().delete(id);
    loadProperties();
}
    }//GEN-LAST:event_btnPropDeleteActionPerformed

    private void tblPropertiesMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblPropertiesMouseClicked
        // TODO add your handling code here:
        int row = tblProperties.getSelectedRow();
txtPropAddress.setText(tblProperties.getValueAt(row, 1).toString());
cmbPropType.setSelectedItem(tblProperties.getValueAt(row, 2).toString());
txtArea.setText(tblProperties.getValueAt(row, 3).toString());
txtPrice.setText(tblProperties.getValueAt(row, 4).toString());
cmbStatus.setSelectedItem(tblProperties.getValueAt(row, 5).toString());
txtLocation.setText(tblProperties.getValueAt(row, 6).toString());
// اختيار وكيل العقار في القائمة
int selRow = tblProperties.getSelectedRow();
int pid = Integer.parseInt(tblProperties.getValueAt(selRow, 0).toString());
cmbPropAgent.setSelectedIndex(-1);
for (Property pr : new PropertyDAO().getAllProperties()) {
    if (pr.getId() == pid) {
        for (int i = 0; i < cmbPropAgent.getItemCount(); i++) {
            if (cmbPropAgent.getItemAt(i).toString().startsWith(pr.getAgentId() + " - ")) {
                cmbPropAgent.setSelectedIndex(i);
                break;
            }
        }
    }
}
    }//GEN-LAST:event_tblPropertiesMouseClicked

    private void btnPropEditActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPropEditActionPerformed
        // TODO add your handling code here:
        int row = tblProperties.getSelectedRow();
if (row == -1) {
    JOptionPane.showMessageDialog(this, "اختر عقاراً من الجدول أولاً");
    return;
}
if (txtPropAddress.getText().trim().isEmpty() || txtLocation.getText().trim().isEmpty()
        || cmbPropType.getSelectedIndex() == -1 || cmbStatus.getSelectedIndex() == -1
        || cmbPropAgent.getSelectedIndex() == -1) {
    JOptionPane.showMessageDialog(this, "املأ كل الخانات واختر النوع والحالة والوكيل");
    return;
}
try {
    int id = Integer.parseInt(tblProperties.getValueAt(row, 0).toString());
    double area = Double.parseDouble(txtArea.getText().trim());
    double price = Double.parseDouble(txtPrice.getText().trim());
    int agentId = Integer.parseInt(cmbPropAgent.getSelectedItem().toString().split(" - ")[0].trim());

    Property p = new Property(id, txtPropAddress.getText().trim(),
            cmbPropType.getSelectedItem().toString(), area, price,
            cmbStatus.getSelectedItem().toString(), txtLocation.getText().trim(), 0, agentId);
    new PropertyDAO().update(p);

    loadProperties();
    loadContractCombos();
    loadViewCombos();

    txtPropAddress.setText("");
    txtArea.setText("");
    txtPrice.setText("");
    txtLocation.setText("");
    cmbPropType.setSelectedIndex(-1);
    cmbStatus.setSelectedIndex(-1);
    cmbPropAgent.setSelectedIndex(-1);
    tblProperties.clearSelection();
    JOptionPane.showMessageDialog(this, "تم التعديل");
} catch (NumberFormatException ex) {
    JOptionPane.showMessageDialog(this, "المساحة والسعر لازم أرقام فقط");
}
    }//GEN-LAST:event_btnPropEditActionPerformed

    private void btnViewAddActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnViewAddActionPerformed
        // TODO add your handling code here:
if (cmbViewProperty.getSelectedIndex() == -1 || cmbViewClient.getSelectedIndex() == -1
        || cmbViewStatus.getSelectedIndex() == -1) {
    JOptionPane.showMessageDialog(this, "اختر العقار والعميل والحالة");
    return;
}
int propertyId = Integer.parseInt(cmbViewProperty.getSelectedItem().toString().split(" - ")[0]);
int clientId = Integer.parseInt(cmbViewClient.getSelectedItem().toString().split(" - ")[0]);
String date = new java.text.SimpleDateFormat("yyyy-MM-dd", java.util.Locale.ENGLISH).format(spnViewDate.getValue());
String status = cmbViewStatus.getSelectedItem().toString();

Viewing v = new Viewing(0, propertyId, clientId, date, status, 1);
new ViewingDAO().save(v);
new ViewingDAO().save(v);
new PropertyDAO().incrementViewings(propertyId);
loadViewings();

cmbViewProperty.setSelectedIndex(-1);
cmbViewClient.setSelectedIndex(-1);
cmbViewStatus.setSelectedIndex(-1);
    }//GEN-LAST:event_btnViewAddActionPerformed

    private void btnViewDeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnViewDeleteActionPerformed
        // TODO add your handling code here:
        int row = tblViewings.getSelectedRow();
if (row == -1) {
    JOptionPane.showMessageDialog(this, "اختر معاينة من الجدول أولاً");
    return;
}
String[] options = {"نعم", "لا"};
int confirm = JOptionPane.showOptionDialog(this, "هل أنت متأكد من الحذف؟", "تأكيد الحذف",
        JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE, null, options, options[1]);
if (confirm == 0) {
    int id = Integer.parseInt(tblViewings.getValueAt(row, 0).toString());
    new ViewingDAO().delete(id);
    loadViewings();
}
    }//GEN-LAST:event_btnViewDeleteActionPerformed

    private void tblViewingsMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblViewingsMouseClicked
        // TODO add your handling code here:
        int row = tblViewings.getSelectedRow();
String propId = tblViewings.getValueAt(row, 1).toString();
String clientId = tblViewings.getValueAt(row, 2).toString();

for (int i = 0; i < cmbViewProperty.getItemCount(); i++) {
    if (cmbViewProperty.getItemAt(i).startsWith(propId + " - ")) {
        cmbViewProperty.setSelectedIndex(i);
        break;
    }
}
for (int i = 0; i < cmbViewClient.getItemCount(); i++) {
    if (cmbViewClient.getItemAt(i).startsWith(clientId + " - ")) {
        cmbViewClient.setSelectedIndex(i);
        break;
    }
}
try {
    java.util.Date d = new java.text.SimpleDateFormat("yyyy-MM-dd").parse(tblViewings.getValueAt(row, 4).toString());
    spnViewDate.setValue(d);
} catch (Exception ex) {
}
cmbViewStatus.setSelectedItem(tblViewings.getValueAt(row, 5).toString());
    }//GEN-LAST:event_tblViewingsMouseClicked

    private void btnViewEditActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnViewEditActionPerformed
        // TODO add your handling code here:
       int row = tblViewings.getSelectedRow();
if (row == -1) {
    JOptionPane.showMessageDialog(this, "اختر معاينة من الجدول أولاً");
    return;
}
if (cmbViewProperty.getSelectedIndex() == -1 || cmbViewClient.getSelectedIndex() == -1
        || cmbViewStatus.getSelectedIndex() == -1) {
    JOptionPane.showMessageDialog(this, "اختر العقار والعميل والحالة");
    return;
}
int id = Integer.parseInt(tblViewings.getValueAt(row, 0).toString());
int propertyId = Integer.parseInt(cmbViewProperty.getSelectedItem().toString().split(" - ")[0]);
int clientId = Integer.parseInt(cmbViewClient.getSelectedItem().toString().split(" - ")[0]);
String date = new java.text.SimpleDateFormat("yyyy-MM-dd", java.util.Locale.ENGLISH).format(spnViewDate.getValue());
String status = cmbViewStatus.getSelectedItem().toString();

Viewing v = new Viewing(id, propertyId, clientId, date, status, 1);
new ViewingDAO().update(v);

loadViewings();

cmbViewProperty.setSelectedIndex(-1);
cmbViewClient.setSelectedIndex(-1);
cmbViewStatus.setSelectedIndex(-1);
spnViewDate.setValue(new java.util.Date());
tblViewings.clearSelection();
    }//GEN-LAST:event_btnViewEditActionPerformed

    private void btnContAddActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnContAddActionPerformed
        // TODO add your handling code here:
        if (cmbContProperty.getSelectedIndex() == -1 || cmbContClient.getSelectedIndex() == -1
        || cmbContType.getSelectedIndex() == -1
        || txtContAmount.getText().trim().isEmpty() || txtContCommission.getText().trim().isEmpty()) {
    JOptionPane.showMessageDialog(this, "املأ جميع الحقول");
    return;
}
try {
    int propertyId = Integer.parseInt(cmbContProperty.getSelectedItem().toString().split(" - ")[0]);
    int clientId = Integer.parseInt(cmbContClient.getSelectedItem().toString().split(" - ")[0]);
    String date = new java.text.SimpleDateFormat("yyyy-MM-dd", java.util.Locale.ENGLISH)
            .format(spnContDate.getValue());
    double amount = Double.parseDouble(txtContAmount.getText().trim());
    double commission = Double.parseDouble(txtContCommission.getText().trim());
    String type = cmbContType.getSelectedItem().toString();

    Contract c = new Contract(0, propertyId, clientId, 1, date, amount, type, commission);
    new ContractDAO().save(c);
    loadContracts();


// تغيير حالة العقار حسب نوع العقد
String newStatus = type.equals("بيع") ? "مباع" : "مؤجر";
new PropertyDAO().updateStatus(propertyId, newStatus);
loadProperties();
loadContractCombos();
loadViewCombos();
    cmbContProperty.setSelectedIndex(-1);
    cmbContClient.setSelectedIndex(-1);
    cmbContType.setSelectedIndex(-1);
    txtContAmount.setText("");
    txtContCommission.setText("");
} catch (NumberFormatException e) {
    JOptionPane.showMessageDialog(this, "المبلغ والعمولة أرقام فقط");
}
    }//GEN-LAST:event_btnContAddActionPerformed

    private void btnContDeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnContDeleteActionPerformed
        // TODO add your handling code here:
        int row = tblContracts.getSelectedRow();
if (row == -1) {
    JOptionPane.showMessageDialog(this, "اختر عقداً من الجدول أولاً");
    return;
}
Object[] options = {"نعم", "لا"};
int choice = JOptionPane.showOptionDialog(this, "هل تريد حذف هذا العقد؟", "تأكيد الحذف",
        JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE, null, options, options[1]);
if (choice == 0) {
    int id = Integer.parseInt(tblContracts.getValueAt(row, 0).toString());
    new ContractDAO().delete(id);
    loadContracts();
}
    }//GEN-LAST:event_btnContDeleteActionPerformed

    private void tblContractsMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblContractsMouseClicked
        // TODO add your handling code here:
        int row = tblContracts.getSelectedRow();
if (row == -1) return;

String propId = tblContracts.getValueAt(row, 1).toString();
String cliId = tblContracts.getValueAt(row, 2).toString();

for (int i = 0; i < cmbContProperty.getItemCount(); i++) {
    if (cmbContProperty.getItemAt(i).toString().startsWith(propId + " - ")) {
        cmbContProperty.setSelectedIndex(i);
        break;
    }
}
for (int i = 0; i < cmbContClient.getItemCount(); i++) {
    if (cmbContClient.getItemAt(i).toString().startsWith(cliId + " - ")) {
        cmbContClient.setSelectedIndex(i);
        break;
    }
}
try {
    spnContDate.setValue(new java.text.SimpleDateFormat("yyyy-MM-dd")
            .parse(tblContracts.getValueAt(row, 4).toString()));
} catch (Exception e) {
}
txtContAmount.setText(tblContracts.getValueAt(row, 5).toString());
cmbContType.setSelectedItem(tblContracts.getValueAt(row, 6).toString());
txtContCommission.setText(tblContracts.getValueAt(row, 7).toString());
    }//GEN-LAST:event_tblContractsMouseClicked

    private void btnContEditActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnContEditActionPerformed
        // TODO add your handling code here:
        int row = tblContracts.getSelectedRow();
if (row == -1) {
    JOptionPane.showMessageDialog(this, "اختر عقداً من الجدول أولاً");
    return;
}
if (cmbContProperty.getSelectedIndex() == -1 || cmbContClient.getSelectedIndex() == -1
        || cmbContType.getSelectedIndex() == -1
        || txtContAmount.getText().trim().isEmpty() || txtContCommission.getText().trim().isEmpty()) {
    JOptionPane.showMessageDialog(this, "املأ جميع الحقول");
    return;
}
try {
    int id = Integer.parseInt(tblContracts.getValueAt(row, 0).toString());
    int agentId = Integer.parseInt(tblContracts.getValueAt(row, 3).toString());
    int propertyId = Integer.parseInt(cmbContProperty.getSelectedItem().toString().split(" - ")[0]);
    int clientId = Integer.parseInt(cmbContClient.getSelectedItem().toString().split(" - ")[0]);
    String date = new java.text.SimpleDateFormat("yyyy-MM-dd", java.util.Locale.ENGLISH)
            .format(spnContDate.getValue());
    double amount = Double.parseDouble(txtContAmount.getText().trim());
    double commission = Double.parseDouble(txtContCommission.getText().trim());
    String type = cmbContType.getSelectedItem().toString();

    Contract c = new Contract(id, propertyId, clientId, agentId, date, amount, type, commission);
    new ContractDAO().update(c);
    loadContracts();
    cmbContProperty.setSelectedIndex(-1);    // يفضّي العقار
cmbContClient.setSelectedIndex(-1);      // يفضّي العميل
cmbContType.setSelectedIndex(-1);        // يفضّي النوع
txtContAmount.setText("");               // يفضّي المبلغ
txtContCommission.setText("");           // يفضّي العمولة
spnContDate.setValue(new java.util.Date()); // يرجّع التاريخ لليوم
tblContracts.clearSelection();           // يلغي تحديد الصف
} catch (NumberFormatException e) {
    JOptionPane.showMessageDialog(this, "المبلغ والعمولة أرقام فقط");
    
}

    }//GEN-LAST:event_btnContEditActionPerformed

    private void btnRepClientTabActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRepClientTabActionPerformed
        // TODO add your handling code here:
        CardLayout cl = (CardLayout) repCards.getLayout();
cl.show(repCards, "repClient");
    }//GEN-LAST:event_btnRepClientTabActionPerformed

    private void btnRepAgentTabActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRepAgentTabActionPerformed
        // TODO add your handling code here:
        CardLayout cl = (CardLayout) repCards.getLayout();
cl.show(repCards, "repAgent");
    }//GEN-LAST:event_btnRepAgentTabActionPerformed

    private void btnRepManagerTabActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRepManagerTabActionPerformed
        // TODO add your handling code here:
        CardLayout cl = (CardLayout) repCards.getLayout();
cl.show(repCards, "repManager");
    }//GEN-LAST:event_btnRepManagerTabActionPerformed

    private void btnRepClientActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRepClientActionPerformed
        // TODO add your handling code here:
        if (cmbRepClient.getSelectedIndex() == -1) {
    JOptionPane.showMessageDialog(this, "اختر عميلاً أولاً");
    return;
}
int clientId = Integer.parseInt(cmbRepClient.getSelectedItem().toString().split(" - ")[0]);

for (Client c : new ClientDAO().getAllClients()) {
    if (c.getId() == clientId) {
        lblRepClientName.setText("الاسم: " + c.getName());
        lblRepClientPhone.setText("الهاتف: " + c.getPhone());
        lblRepClientType.setText("النوع: " + c.getClientType());
        break;
    }
}

javax.swing.table.DefaultTableModel model = (javax.swing.table.DefaultTableModel) tblRepClient.getModel();
model.setRowCount(0);
for (Contract ct : new ContractDAO().getAllContracts()) {
    if (ct.getClientId() == clientId) {
        model.addRow(new Object[]{
            ct.getContractId(),
            ct.getPropertyId(),
            ct.getDate(),
            ct.getAmount(),
            ct.getType()
        });
    }
}
    }//GEN-LAST:event_btnRepClientActionPerformed

    private void btnRepAgentActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRepAgentActionPerformed
        // TODO add your handling code here:
        if (cmbRepAgent.getSelectedIndex() == -1) {
    JOptionPane.showMessageDialog(this, "اختر وكيلاً أولاً");
    return;
}
int agentId = Integer.parseInt(cmbRepAgent.getSelectedItem().toString().split(" - ")[0]);

for (User u : new UserDAO().getAllUsers()) {
    if (u.getId() == agentId) {
        lblRepAgentName.setText("الاسم: " + u.getName());
        lblRepAgentPhone.setText("الهاتف: " + u.getPhone());
        break;
    }
}

javax.swing.table.DefaultTableModel model = (javax.swing.table.DefaultTableModel) tblRepAgent.getModel();
model.setRowCount(0);
int count = 0;
double totalCommission = 0;
for (Contract ct : new ContractDAO().getAllContracts()) {
    if (ct.getAgentId() == agentId) {
        model.addRow(new Object[]{
            ct.getContractId(),
            ct.getPropertyId(),
            ct.getClientId(),
            ct.getDate(),
            ct.getAmount(),
            ct.getType(),
            ct.getCommission()
        });
        count++;
        totalCommission += ct.getCommission();
    }
}
lblRepAgentContracts.setText("عدد العقود: " + count);
lblRepAgentCommission.setText("إجمالي العمولات: " + totalCommission);
    }//GEN-LAST:event_btnRepAgentActionPerformed

    private void btnRepManagerActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRepManagerActionPerformed
        // TODO add your handling code here:
        lblMgrClients.setText("عدد العملاء: " + new ClientDAO().getAllClients().size());
lblMgrProperties.setText("عدد العقارات: " + new PropertyDAO().getAllProperties().size());
lblMgrViewings.setText("عدد المعاينات: " + new ViewingDAO().getAllViewings().size());

double totalAmount = 0;
double totalCommission = 0;
int contractsCount = 0;
for (Contract ct : new ContractDAO().getAllContracts()) {
    totalAmount += ct.getAmount();
    totalCommission += ct.getCommission();
    contractsCount++;
}
lblMgrContracts.setText("عدد العقود: " + contractsCount);
lblMgrAmount.setText("إجمالي مبالغ العقود: " + totalAmount);
lblMgrCommission.setText("إجمالي العمولات: " + totalCommission);
    }//GEN-LAST:event_btnRepManagerActionPerformed

    private void btnUserAddActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUserAddActionPerformed
        // TODO add your handling code here:
        String username = txtUserName.getText().trim();
        String password = new String(txtUserPass.getPassword()).trim();
        String role = (String) cmbUserRole.getSelectedItem();

        if (username.isEmpty() || password.isEmpty() || role == null) {
            javax.swing.JOptionPane.showMessageDialog(this, "الرجاء تعبئة كل الحقول");
            return;
        }

        boolean ok = new database.AppUserDAO().save(new model.AppUser(0, username, password, role));
        if (ok) {
            loadUsers();
            txtUserName.setText("");
            txtUserPass.setText("");
            cmbUserRole.setSelectedIndex(-1);
        } else {
            javax.swing.JOptionPane.showMessageDialog(this, "اسم المستخدم موجود مسبقاً");
        }
    }//GEN-LAST:event_btnUserAddActionPerformed

    private void tblUsersMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblUsersMouseClicked
        // TODO add your handling code here:
        int row = tblUsers.getSelectedRow();
        if (row == -1) {
            return;
        }
        txtUserName.setText(tblUsers.getValueAt(row, 1).toString());
        cmbUserRole.setSelectedItem(tblUsers.getValueAt(row, 2).toString());
        txtUserPass.setText("");
    }//GEN-LAST:event_tblUsersMouseClicked

    private void btnUserEditActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUserEditActionPerformed
        // TODO add your handling code here:
        int row = tblUsers.getSelectedRow();
        if (row == -1) {
            javax.swing.JOptionPane.showMessageDialog(this, "اختر مستخدماً من الجدول أولاً");
            return;
        }

        int id = Integer.parseInt(tblUsers.getValueAt(row, 0).toString());
        String username = txtUserName.getText().trim();
        String password = new String(txtUserPass.getPassword()).trim();
        String role = (String) cmbUserRole.getSelectedItem();

        if (username.isEmpty() || role == null) {
            javax.swing.JOptionPane.showMessageDialog(this, "اسم المستخدم والصفة مطلوبان");
            return;
        }

        if (id == 1 && !role.equals("مدير")) {
            javax.swing.JOptionPane.showMessageDialog(this, "لا يمكن تغيير صفة المدير الأساسي");
            return;
        }

        if (password.isEmpty()) {
            for (model.AppUser u : new database.AppUserDAO().getAllAppUsers()) {
                if (u.getId() == id) {
                    password = u.getPassword();
                }
            }
        }

        boolean ok = new database.AppUserDAO().update(new model.AppUser(id, username, password, role));
        if (ok) {
            loadUsers();
            txtUserName.setText("");
            txtUserPass.setText("");
            cmbUserRole.setSelectedIndex(-1);
        } else {
            javax.swing.JOptionPane.showMessageDialog(this, "اسم المستخدم مستخدم لشخص آخر");
        }
    }//GEN-LAST:event_btnUserEditActionPerformed

    private void btnUserDeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUserDeleteActionPerformed
        // TODO add your handling code here:
        int row = tblUsers.getSelectedRow();
        if (row == -1) {
            javax.swing.JOptionPane.showMessageDialog(this, "اختر مستخدماً من الجدول أولاً");
            return;
        }

        int id = Integer.parseInt(tblUsers.getValueAt(row, 0).toString());
        if (id == 1) {
            javax.swing.JOptionPane.showMessageDialog(this, "لا يمكن حذف المدير الأساسي");
            return;
        }

        Object[] options = {"نعم", "لا"};
        int choice = javax.swing.JOptionPane.showOptionDialog(this,
                "هل أنت متأكد من حذف هذا المستخدم؟",
                "تأكيد الحذف",
                javax.swing.JOptionPane.YES_NO_OPTION,
                javax.swing.JOptionPane.QUESTION_MESSAGE,
                null, options, options[1]);

        if (choice == 0) {
            if (new database.AppUserDAO().delete(id)) {
                loadUsers();
                txtUserName.setText("");
                txtUserPass.setText("");
                cmbUserRole.setSelectedIndex(-1);
            } else {
                javax.swing.JOptionPane.showMessageDialog(this, "تعذّر حذف المستخدم");
            }
        }
    }//GEN-LAST:event_btnUserDeleteActionPerformed

    private void txtSearchClientActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtSearchClientActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtSearchClientActionPerformed

    private void txtSearchClientKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtSearchClientKeyReleased
        // TODO add your handling code here:
        String text = txtSearchClient.getText().trim();
javax.swing.table.TableRowSorter<javax.swing.table.TableModel> sorter =
        new javax.swing.table.TableRowSorter<>(jTable1.getModel());
jTable1.setRowSorter(sorter);

if (text.isEmpty()) {
    sorter.setRowFilter(null);
} else {
    sorter.setRowFilter(javax.swing.RowFilter.regexFilter("(?i)" + java.util.regex.Pattern.quote(text)));
}
    }//GEN-LAST:event_txtSearchClientKeyReleased

    private void txtSearchPropertyKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtSearchPropertyKeyReleased
        // TODO add your handling code here:
        String text = txtSearchProperty.getText().trim();
javax.swing.table.TableRowSorter<javax.swing.table.TableModel> sorter =
        new javax.swing.table.TableRowSorter<>(tblProperties.getModel());
tblProperties.setRowSorter(sorter);

if (text.isEmpty()) {
    sorter.setRowFilter(null);
} else {
    sorter.setRowFilter(javax.swing.RowFilter.regexFilter("(?i)" + java.util.regex.Pattern.quote(text)));
}
    }//GEN-LAST:event_txtSearchPropertyKeyReleased

    private void btnPrintRepClientActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPrintRepClientActionPerformed
        // TODO add your handling code here:
        if (tblRepClient.getRowCount() == 0) {
    javax.swing.JOptionPane.showMessageDialog(this, "اعرض التقرير أولاً قبل الطباعة");
    return;
}

// 1) رقم العميل من الـ ComboBox ثم بياناته من قاعدة البيانات
String sel = cmbRepClient.getSelectedItem().toString();
int id = Integer.parseInt(sel.split("-")[0].trim());
model.Client client = null;
for (model.Client c : new database.ClientDAO().getAllClients()) {
    if (c.getId() == id) { client = c; break; }
}
if (client == null) {
    javax.swing.JOptionPane.showMessageDialog(this, "لم يتم العثور على العميل");
    return;
}

final String[] info = {
    "الاسم: " + client.getName(),
    "رقم الهاتف: " + client.getPhone(),
    "البريد الإلكتروني: " + client.getEmail(),
    "العنوان: " + client.getAddress(),
    "نوع العميل: " + client.getClientType(),
    "تاريخ التقرير: " + java.time.LocalDate.now()
};

// 2) رسم الصفحة
java.awt.print.PrinterJob job = java.awt.print.PrinterJob.getPrinterJob();
job.setPrintable((g, pf, page) -> {
    if (page > 0) return java.awt.print.Printable.NO_SUCH_PAGE;

    java.awt.Graphics2D g2 = (java.awt.Graphics2D) g;
    g2.setRenderingHint(java.awt.RenderingHints.KEY_ANTIALIASING,
                        java.awt.RenderingHints.VALUE_ANTIALIAS_ON);
    g2.translate(pf.getImageableX(), pf.getImageableY());
    int w = (int) pf.getImageableWidth();
    int h = (int) pf.getImageableHeight();
    int margin = 20;

    // إطار الصفحة
    g2.setStroke(new java.awt.BasicStroke(2f));
    g2.setColor(new java.awt.Color(15, 40, 90));
    g2.drawRect(1, 1, w - 2, h - 2);

    // العنوان
    int y = 45;
    g2.setFont(new java.awt.Font("Arial", java.awt.Font.BOLD, 22));
    String title = "تقرير العميل";
    g2.drawString(title, (w - g2.getFontMetrics().stringWidth(title)) / 2, y);
    y += 15;
    g2.drawLine(margin, y, w - margin, y);
    y += 25;

    // صندوق بيانات العميل
    int lineH = 24;
    int boxTop = y;
    int boxH = info.length * lineH + 20;
    g2.setColor(new java.awt.Color(240, 243, 248));
    g2.fillRoundRect(margin, boxTop, w - margin * 2, boxH, 15, 15);
    g2.setColor(new java.awt.Color(15, 40, 90));
    g2.setStroke(new java.awt.BasicStroke(1.2f));
    g2.drawRoundRect(margin, boxTop, w - margin * 2, boxH, 15, 15);

    g2.setColor(java.awt.Color.BLACK);
    g2.setFont(new java.awt.Font("Arial", java.awt.Font.PLAIN, 14));
    y = boxTop + 28;
    for (String line : info) {
        g2.drawString(line, w - margin - 15 - g2.getFontMetrics().stringWidth(line), y);
        y += lineH;
    }
    y = boxTop + boxH + 35;

    // عنوان الجدول
    g2.setFont(new java.awt.Font("Arial", java.awt.Font.BOLD, 15));
    g2.setColor(new java.awt.Color(15, 40, 90));
    String t2 = "العقود";
    g2.drawString(t2, w - margin - 5 - g2.getFontMetrics().stringWidth(t2), y);
    y += 12;

    // الجدول من اليمين مع إطار
    javax.swing.table.JTableHeader th = tblRepClient.getTableHeader();
    int tableW = tblRepClient.getWidth();
    int tableH = th.getHeight() + tblRepClient.getHeight();
    double scale = Math.min(1.0, (double) (w - margin * 2) / tableW);

    g2.translate(w - margin - tableW * scale, y);
    g2.scale(scale, scale);
    th.printAll(g2);
    g2.translate(0, th.getHeight());
    tblRepClient.printAll(g2);
    g2.translate(0, -th.getHeight());

    g2.setColor(new java.awt.Color(15, 40, 90));
    g2.setStroke(new java.awt.BasicStroke(1.5f));
    g2.drawRect(0, 0, tableW - 1, tableH);

    return java.awt.print.Printable.PAGE_EXISTS;
});

if (job.printDialog()) {
    try {
        job.print();
    } catch (java.awt.print.PrinterException e) {
        javax.swing.JOptionPane.showMessageDialog(this, "خطأ في الطباعة: " + e.getMessage());
    }
}
    }//GEN-LAST:event_btnPrintRepClientActionPerformed

    private void btnPrintRepAgentActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPrintRepAgentActionPerformed
        // TODO add your handling code here:
       if (tblRepAgent.getRowCount() == 0) {
    javax.swing.JOptionPane.showMessageDialog(this, "اعرض التقرير أولاً قبل الطباعة");
    return;
}
String sel = cmbRepAgent.getSelectedItem().toString();
int id = Integer.parseInt(sel.split("-")[0].trim());
model.User agent = null;
for (model.User u : new database.UserDAO().getAllUsers()) {
    if (u.getId() == id) { agent = u; break; }
}
if (agent == null) return;

String[] info = {
    "اسم الوكيل: " + agent.getName(),
    "رقم الهاتف: " + agent.getPhone(),
    "البريد الإلكتروني: " + agent.getEmail(),
    lblRepAgentContracts.getText(),
    lblRepAgentCommission.getText(),
    "تاريخ التقرير: " + java.time.LocalDate.now()
};
printReport("تقرير الوكيل", info, tblRepAgent, "عقود الوكيل"); 
    }//GEN-LAST:event_btnPrintRepAgentActionPerformed

    private void btnPrintRepManagerActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPrintRepManagerActionPerformed
        // TODO add your handling code here:
        java.util.List<javax.swing.JLabel> labels = new java.util.ArrayList<>();
for (java.awt.Component comp : repManagerPanel.getComponents()) {
    if (comp instanceof javax.swing.JLabel) {
        javax.swing.JLabel lbl = (javax.swing.JLabel) comp;
        if (!lbl.getText().trim().isEmpty()) {
            labels.add(lbl);
        }
    }
}

if (labels.isEmpty()) {
    javax.swing.JOptionPane.showMessageDialog(this, "اعرض التقرير أولاً قبل الطباعة");
    return;
}

// نرتبها من الأعلى للأسفل حسب مكانها في الشاشة
labels.sort((a, b) -> Integer.compare(a.getY(), b.getY()));

String[] info = new String[labels.size() + 1];
for (int i = 0; i < labels.size(); i++) {
    info[i] = labels.get(i).getText();
}
info[labels.size()] = "تاريخ التقرير: " + java.time.LocalDate.now();

printReport("تقرير المدير", info, null, "");
    }//GEN-LAST:event_btnPrintRepManagerActionPerformed

    private void txtPropAddressActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtPropAddressActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtPropAddressActionPerformed

    private void btnSetAgentsTabActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSetAgentsTabActionPerformed
        // TODO add your handling code here:
        CardLayout cl = (CardLayout) jPanel2.getLayout();
cl.show(jPanel2, "agentsPanel");
       
    }//GEN-LAST:event_btnSetAgentsTabActionPerformed

    private void btnSetUsersTabActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSetUsersTabActionPerformed
        // TODO add your handling code here:
       
    }//GEN-LAST:event_btnSetUsersTabActionPerformed

    private void txtAgentNameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtAgentNameActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtAgentNameActionPerformed

    private void btnAgentAddActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAgentAddActionPerformed
        // TODO add your handling code here:
        String name = txtAgentName.getText().trim();
String phone = txtAgentPhone.getText().trim();
String email = txtAgentEmail.getText().trim();
if (name.isEmpty() || phone.isEmpty()) {
    JOptionPane.showMessageDialog(this, "اكتب الاسم والهاتف");
    return;
}
new database.UserDAO().save(new model.Agent(0, name, phone, email), "Agent");
loadAgents();
loadPropAgents();
loadRepAgentCombo();
txtAgentName.setText("");
txtAgentPhone.setText("");
txtAgentEmail.setText("");
JOptionPane.showMessageDialog(this, "تمت إضافة الوكيل");
    }//GEN-LAST:event_btnAgentAddActionPerformed

    private void tblAgentsMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblAgentsMouseClicked
        // TODO add your handling code here:
        int row = tblAgents.getSelectedRow();
if (row == -1) return;
txtAgentName.setText(tblAgents.getValueAt(row, 1).toString());
txtAgentPhone.setText(tblAgents.getValueAt(row, 2).toString());
Object em = tblAgents.getValueAt(row, 3);
txtAgentEmail.setText(em == null ? "" : em.toString());
    }//GEN-LAST:event_tblAgentsMouseClicked

    private void btnAgentEditActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAgentEditActionPerformed
        // TODO add your handling code here:
        int row = tblAgents.getSelectedRow();
if (row == -1) {
    JOptionPane.showMessageDialog(this, "اختر وكيلاً من الجدول أولاً");
    return;
}
int id = Integer.parseInt(tblAgents.getValueAt(row, 0).toString());
new database.UserDAO().update(new model.Agent(id,
        txtAgentName.getText().trim(),
        txtAgentPhone.getText().trim(),
        txtAgentEmail.getText().trim()));
loadAgents();
loadPropAgents();
loadRepAgentCombo();
JOptionPane.showMessageDialog(this, "تم التعديل");
    }//GEN-LAST:event_btnAgentEditActionPerformed

    private void btnAgentDeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAgentDeleteActionPerformed
        // TODO add your handling code here:
        int row = tblAgents.getSelectedRow();
if (row == -1) {
    JOptionPane.showMessageDialog(this, "اختر وكيلاً من الجدول أولاً");
    return;
}
int id = Integer.parseInt(tblAgents.getValueAt(row, 0).toString());
int ok = JOptionPane.showOptionDialog(this, "هل تريد حذف هذا الوكيل؟", "تأكيد",
        JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE, null,
        new Object[]{"نعم", "لا"}, "لا");
if (ok != 0) return;
new database.UserDAO().delete(id);
loadAgents();
loadPropAgents();
loadRepAgentCombo();
txtAgentName.setText("");
txtAgentPhone.setText("");
txtAgentEmail.setText("");
    }//GEN-LAST:event_btnAgentDeleteActionPerformed
private void printReport(String title, String[] info, javax.swing.JTable table, String tableTitle) {
    java.awt.print.PrinterJob job = java.awt.print.PrinterJob.getPrinterJob();
    job.setPrintable((g, pf, page) -> {
        if (page > 0) return java.awt.print.Printable.NO_SUCH_PAGE;

        java.awt.Graphics2D g2 = (java.awt.Graphics2D) g;
        g2.setRenderingHint(java.awt.RenderingHints.KEY_ANTIALIASING,
                            java.awt.RenderingHints.VALUE_ANTIALIAS_ON);
        g2.translate(pf.getImageableX(), pf.getImageableY());
        int w = (int) pf.getImageableWidth();
        int h = (int) pf.getImageableHeight();
        int margin = 20;
        java.awt.Color blue = new java.awt.Color(15, 40, 90);

        // إطار الصفحة
        g2.setStroke(new java.awt.BasicStroke(2f));
        g2.setColor(blue);
        g2.drawRect(1, 1, w - 2, h - 2);

        // العنوان
        int y = 45;
        g2.setFont(new java.awt.Font("Arial", java.awt.Font.BOLD, 22));
        g2.drawString(title, (w - g2.getFontMetrics().stringWidth(title)) / 2, y);
        y += 15;
        g2.drawLine(margin, y, w - margin, y);
        y += 25;

        // صندوق البيانات
        int lineH = 24;
        int boxTop = y;
        int boxH = info.length * lineH + 20;
        g2.setColor(new java.awt.Color(240, 243, 248));
        g2.fillRoundRect(margin, boxTop, w - margin * 2, boxH, 15, 15);
        g2.setColor(blue);
        g2.setStroke(new java.awt.BasicStroke(1.2f));
        g2.drawRoundRect(margin, boxTop, w - margin * 2, boxH, 15, 15);

        g2.setColor(java.awt.Color.BLACK);
        g2.setFont(new java.awt.Font("Arial", java.awt.Font.PLAIN, 14));
        y = boxTop + 28;
        for (String line : info) {
            g2.drawString(line, w - margin - 15 - g2.getFontMetrics().stringWidth(line), y);
            y += lineH;
        }
        y = boxTop + boxH + 35;

        // الجدول (فقط إذا أرسلنا جدولاً)
        if (table != null) {
            g2.setFont(new java.awt.Font("Arial", java.awt.Font.BOLD, 15));
            g2.setColor(blue);
            g2.drawString(tableTitle, w - margin - 5 - g2.getFontMetrics().stringWidth(tableTitle), y);
            y += 12;

            javax.swing.table.JTableHeader th = table.getTableHeader();
            int tableW = table.getWidth();
            int tableH = th.getHeight() + table.getHeight();
            double scale = Math.min(1.0, (double) (w - margin * 2) / tableW);

            g2.translate(w - margin - tableW * scale, y);
            g2.scale(scale, scale);
            th.printAll(g2);
            g2.translate(0, th.getHeight());
            table.printAll(g2);
            g2.translate(0, -th.getHeight());

            g2.setColor(blue);
            g2.setStroke(new java.awt.BasicStroke(1.5f));
            g2.drawRect(0, 0, tableW - 1, tableH);
        }

        return java.awt.print.Printable.PAGE_EXISTS;
    });

    if (job.printDialog()) {
        try {
            job.print();
        } catch (java.awt.print.PrinterException e) {
            javax.swing.JOptionPane.showMessageDialog(this, "خطأ في الطباعة: " + e.getMessage());
        }
    }
}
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
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new DashboardFrame().setVisible(true));
    }
    

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel agentsPanel;
    private javax.swing.JButton btnAdd;
    private javax.swing.JButton btnAgentAdd;
    private javax.swing.JButton btnAgentDelete;
    private javax.swing.JButton btnAgentEdit;
    private javax.swing.JButton btnContAdd;
    private javax.swing.JButton btnContDelete;
    private javax.swing.JButton btnContEdit;
    private javax.swing.JButton btnDelete;
    private javax.swing.JButton btnEdit;
    private javax.swing.JButton btnPrintRepAgent;
    private javax.swing.JButton btnPrintRepClient;
    private javax.swing.JButton btnPrintRepManager;
    private javax.swing.JButton btnPropAdd;
    private javax.swing.JButton btnPropDelete;
    private javax.swing.JButton btnPropEdit;
    private javax.swing.JButton btnRepAgent;
    private javax.swing.JButton btnRepAgentTab;
    private javax.swing.JButton btnRepClient;
    private javax.swing.JButton btnRepClientTab;
    private javax.swing.JButton btnRepManager;
    private javax.swing.JButton btnRepManagerTab;
    private javax.swing.JButton btnSetAgentsTab;
    private javax.swing.JButton btnSetUsersTab;
    private javax.swing.JButton btnUserAdd;
    private javax.swing.JButton btnUserDelete;
    private javax.swing.JButton btnUserEdit;
    private javax.swing.JButton btnViewAdd;
    private javax.swing.JButton btnViewDelete;
    private javax.swing.JButton btnViewEdit;
    private javax.swing.JComboBox<String> cmbContClient;
    private javax.swing.JComboBox<String> cmbContProperty;
    private javax.swing.JComboBox<String> cmbContType;
    private javax.swing.JComboBox<String> cmbPropAgent;
    private javax.swing.JComboBox<String> cmbPropType;
    private javax.swing.JComboBox<String> cmbRepAgent;
    private javax.swing.JComboBox<String> cmbRepClient;
    private javax.swing.JComboBox<String> cmbStatus;
    private javax.swing.JComboBox<String> cmbType;
    private javax.swing.JComboBox<String> cmbUserRole;
    private javax.swing.JComboBox<String> cmbViewClient;
    private javax.swing.JComboBox<String> cmbViewProperty;
    private javax.swing.JComboBox<String> cmbViewStatus;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel21;
    private javax.swing.JLabel jLabel22;
    private javax.swing.JLabel jLabel23;
    private javax.swing.JLabel jLabel24;
    private javax.swing.JLabel jLabel25;
    private javax.swing.JLabel jLabel26;
    private javax.swing.JLabel jLabel27;
    private javax.swing.JLabel jLabel28;
    private javax.swing.JLabel jLabel29;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel30;
    private javax.swing.JLabel jLabel31;
    private javax.swing.JLabel jLabel32;
    private javax.swing.JLabel jLabel33;
    private javax.swing.JLabel jLabel34;
    private javax.swing.JLabel jLabel35;
    private javax.swing.JLabel jLabel36;
    private javax.swing.JLabel jLabel37;
    private javax.swing.JLabel jLabel38;
    private javax.swing.JLabel jLabel39;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel40;
    private javax.swing.JLabel jLabel41;
    private javax.swing.JLabel jLabel42;
    private javax.swing.JLabel jLabel43;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel10;
    private javax.swing.JPanel jPanel11;
    private javax.swing.JPanel jPanel12;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JPanel jPanel9;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JTable jTable1;
    private javax.swing.JPanel lblClients;
    private javax.swing.JLabel lblClientsCount;
    private javax.swing.JLabel lblMgrAmount;
    private javax.swing.JLabel lblMgrClients;
    private javax.swing.JLabel lblMgrCommission;
    private javax.swing.JLabel lblMgrContracts;
    private javax.swing.JLabel lblMgrProperties;
    private javax.swing.JLabel lblMgrViewings;
    private javax.swing.JLabel lblPropertiesCount;
    private javax.swing.JLabel lblRepAgentCommission;
    private javax.swing.JLabel lblRepAgentContracts;
    private javax.swing.JLabel lblRepAgentName;
    private javax.swing.JLabel lblRepAgentPhone;
    private javax.swing.JLabel lblRepClientName;
    private javax.swing.JLabel lblRepClientName1;
    private javax.swing.JLabel lblRepClientPhone;
    private javax.swing.JLabel lblRepClientType;
    private javax.swing.JLabel lblViewingsCount;
    private javax.swing.JPanel repAgentPanel;
    private javax.swing.JPanel repCards;
    private javax.swing.JPanel repClientPanel;
    private javax.swing.JPanel repManagerPanel;
    private javax.swing.JScrollPane scorllUsers;
    private javax.swing.JScrollPane scrollContracts;
    private javax.swing.JScrollPane scrollRepAgent;
    private javax.swing.JScrollPane scrollViewings;
    private javax.swing.JPanel settingsPanel;
    private javax.swing.JSpinner spnContDate;
    private javax.swing.JSpinner spnViewDate;
    private javax.swing.JTable tblAgents;
    private javax.swing.JTable tblContracts;
    private javax.swing.JTable tblProperties;
    private javax.swing.JTable tblRepAgent;
    private javax.swing.JTable tblRepClient;
    private javax.swing.JTable tblUsers;
    private javax.swing.JTable tblViewings;
    private javax.swing.JTextField txtAddress;
    private javax.swing.JTextField txtAgentEmail;
    private javax.swing.JTextField txtAgentName;
    private javax.swing.JTextField txtAgentPhone;
    private javax.swing.JTextField txtArea;
    private javax.swing.JTextField txtContAmount;
    private javax.swing.JTextField txtContCommission;
    private javax.swing.JTextField txtEmail;
    private javax.swing.JTextField txtLocation;
    private javax.swing.JTextField txtName;
    private javax.swing.JTextField txtPhone;
    private javax.swing.JTextField txtPrice;
    private javax.swing.JTextField txtPropAddress;
    private javax.swing.JTextField txtSearchClient;
    private javax.swing.JTextField txtSearchProperty;
    private javax.swing.JTextField txtUserName;
    private javax.swing.JPasswordField txtUserPass;
    // End of variables declaration//GEN-END:variables
}
