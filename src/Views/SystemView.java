/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package Views;

import Controllers.CategoriesController;
import Controllers.EmployeesController;
import Controllers.SettingsControllers;
import Controllers.SuppliersController;
import Models.Categories;
import Models.CategoriesDao;
import Models.Employees;
import Models.EmployeesDao;
import static Models.EmployeesDao.Name_user;
import static Models.EmployeesDao.role_user;
import Models.Suppliers;
import Models.SuppliersDao;

/**
 *
 * @author lesly
 */
public class SystemView extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(SystemView.class.getName());

    //Crear instancias
    //Empleados
    Employees employee = new Employees();
    EmployeesDao employeesDao = new EmployeesDao();
    //Proveedores
    Suppliers supplier= new Suppliers();
    SuppliersDao supplierDao= new SuppliersDao();
    //Categoria
    Categories category = new Categories();
    CategoriesDao categoryDao = new CategoriesDao();

    public SystemView() {
        initComponents();
        setSize(1208, 680); //medidas de la interfaz
        setResizable(false);// para que el usuario no pueda agrandar ni modifica la ventana
        titleInterface();
        setLocationRelativeTo(null);//para que se centrado

        /* es el nombre de la clase y su objeto (setting) y esta diseñada para manejar los eventos y se esta creando una nueva instancia (objeto) 
         de la clase y se le esta pasando el argumento (this), this hace referencia al objeto de la clase, es para que tenga acceso   
         */
        SettingsControllers setting = new SettingsControllers(this);
        this.repaint();//para que los cambios se apliquen

        //Controlador de empleados
        EmployeesController employee_account = new EmployeesController(employee, employeesDao, this);
        employee_account.listAllEmployees();
        //Controlador de Proveedores
        SuppliersController supplier_account = new SuppliersController(supplier, supplierDao, this);
        supplier_account.listAllSuppliers();
        //controlador categorias
        CategoriesController category_section = new CategoriesController(category, categoryDao, this);
        category_section.listAllCategories();
    }

    public String titleInterface(){
        setTitle("Panel-"+role_user);
        label_name_employee.setText(Name_user);
        label_name_rol.setText(role_user);
        return role_user.trim();
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panelBotones = new javax.swing.JPanel();
        panelBtnProducts = new javax.swing.JPanel();
        jLabelProducts = new javax.swing.JLabel();
        panelBtnPurchases = new javax.swing.JPanel();
        jLabelPurchases = new javax.swing.JLabel();
        panelBtnCustomers = new javax.swing.JPanel();
        jLabelCustomers = new javax.swing.JLabel();
        panelBtnEmployees = new javax.swing.JPanel();
        jLabelEmployees = new javax.swing.JLabel();
        panelBtnSuppliers = new javax.swing.JPanel();
        jLabelSuppliers = new javax.swing.JLabel();
        panelBtnCategories = new javax.swing.JPanel();
        jLabelCategories = new javax.swing.JLabel();
        panelBtnReports = new javax.swing.JPanel();
        jLabelReports = new javax.swing.JLabel();
        panelBtnSettings = new javax.swing.JPanel();
        jLabelSettings = new javax.swing.JLabel();
        panelBtnSales = new javax.swing.JPanel();
        jLabelSales = new javax.swing.JLabel();
        panelLogo = new javax.swing.JPanel();
        jLabelLogo = new javax.swing.JLabel();
        panelSuperior = new javax.swing.JPanel();
        txtPV = new javax.swing.JLabel();
        btnLoginOut = new javax.swing.JButton();
        btnUser = new javax.swing.JButton();
        label_name_employee = new javax.swing.JLabel();
        label_name_rol = new javax.swing.JLabel();
        jTabbedPane1 = new javax.swing.JTabbedPane();
        panelProducts = new javax.swing.JPanel();
        jPanel8 = new javax.swing.JPanel();
        jLabelCode = new javax.swing.JLabel();
        jLabelName = new javax.swing.JLabel();
        jLabelPrice = new javax.swing.JLabel();
        jLabelDescription = new javax.swing.JLabel();
        jLabelCategory = new javax.swing.JLabel();
        jLabelID = new javax.swing.JLabel();
        txtProductCode = new javax.swing.JTextField();
        txtProductName = new javax.swing.JTextField();
        txtProductPrice = new javax.swing.JTextField();
        txtProductDescription = new javax.swing.JTextField();
        txtID = new javax.swing.JTextField();
        cmbProductCategory = new javax.swing.JComboBox<>();
        btnRegisterProduct = new javax.swing.JButton();
        btnUpdateProduct = new javax.swing.JButton();
        btnDeleteProduct = new javax.swing.JButton();
        btnCancelProduct = new javax.swing.JButton();
        jLabelSearch = new javax.swing.JLabel();
        txtSearchProduct = new javax.swing.JTextField();
        jScrollPaneProducts = new javax.swing.JScrollPane();
        tableProducts = new javax.swing.JTable();
        panelShopping = new javax.swing.JPanel();
        panelNewPurchases = new javax.swing.JPanel();
        jLabelPurchasesProductCode = new javax.swing.JLabel();
        jLabelPurchasesProductName = new javax.swing.JLabel();
        jLabelPurchasesProductQuantity = new javax.swing.JLabel();
        jLabelPurchasesSupplier = new javax.swing.JLabel();
        txtPurchaseProductCode = new javax.swing.JTextField();
        txtPurchaseProductName = new javax.swing.JTextField();
        txtPurchaseProductQuantity = new javax.swing.JTextField();
        cmbPurchaseSuppliers = new javax.swing.JComboBox<>();
        jLabelPurchasePrice = new javax.swing.JLabel();
        jLabelPurchaseSubtotal = new javax.swing.JLabel();
        jLabelPurchaseID = new javax.swing.JLabel();
        jLabelPurchaseTotalPay = new javax.swing.JLabel();
        txtPurchasePrice = new javax.swing.JTextField();
        txtPurchaseSubtotal = new javax.swing.JTextField();
        txtPurchaseID = new javax.swing.JTextField();
        txtPurchasesTotalPay = new javax.swing.JTextField();
        btnAddProductToBuy = new javax.swing.JButton();
        btnConfirmPurchase = new javax.swing.JButton();
        btnRemovePurchase = new javax.swing.JButton();
        btnNewPurchase = new javax.swing.JButton();
        jScrollPaneShoppping = new javax.swing.JScrollPane();
        TableShopping = new javax.swing.JTable();
        panelSales = new javax.swing.JPanel();
        jPanel1 = new javax.swing.JPanel();
        jLabelSalesProductCode = new javax.swing.JLabel();
        jLabelSalesProductName = new javax.swing.JLabel();
        jLabelSalesQuantity = new javax.swing.JLabel();
        jLabelSalesCustomerID = new javax.swing.JLabel();
        jLabelSalesAmount = new javax.swing.JLabel();
        jLabelSalesID = new javax.swing.JLabel();
        jLabelSalesPrice = new javax.swing.JLabel();
        jLabelSalesSubtotal = new javax.swing.JLabel();
        jLabelSalesStock = new javax.swing.JLabel();
        jLabelSalesCustomerName = new javax.swing.JLabel();
        txtSalesProductCode = new javax.swing.JTextField();
        txtSalesProductName = new javax.swing.JTextField();
        txtSalesQuantity = new javax.swing.JTextField();
        txtSalesCustomerID = new javax.swing.JTextField();
        txtSalesAmount = new javax.swing.JTextField();
        txtSalesID = new javax.swing.JTextField();
        txtSalesPrice = new javax.swing.JTextField();
        txtSalesSubtotal = new javax.swing.JTextField();
        txtSalesStock = new javax.swing.JTextField();
        txtSalesCustomerName = new javax.swing.JTextField();
        btnSalesAdd = new javax.swing.JButton();
        btnSalesBuy = new javax.swing.JButton();
        btnSalesDelete = new javax.swing.JButton();
        btnSalesNew = new javax.swing.JButton();
        tableSales = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        panelCustomers = new javax.swing.JPanel();
        jPanel10 = new javax.swing.JPanel();
        jLabelCustomerId = new javax.swing.JLabel();
        jLabel6CustomerName = new javax.swing.JLabel();
        jLabelCustomerAddress = new javax.swing.JLabel();
        jLabelCustomerPhoneNumber = new javax.swing.JLabel();
        jLabelCustomerEmail = new javax.swing.JLabel();
        txtCustomerId = new javax.swing.JTextField();
        txtCustomerName = new javax.swing.JTextField();
        txtCustomerAddress = new javax.swing.JTextField();
        txtCustomerPhone = new javax.swing.JTextField();
        txtCustomerMail = new javax.swing.JTextField();
        btnCustomerRegister = new javax.swing.JButton();
        btnCustomerUpdate = new javax.swing.JButton();
        btnCustomerDelete = new javax.swing.JButton();
        btnCustomerCancel = new javax.swing.JButton();
        jLabelSearchCustomers = new javax.swing.JLabel();
        txtSearchCustomer = new javax.swing.JTextField();
        jScrollPaneCustomers = new javax.swing.JScrollPane();
        tableCustomers = new javax.swing.JTable();
        panelEmployees = new javax.swing.JPanel();
        panelEmployeesEdit = new javax.swing.JPanel();
        jLabelEmployeeId = new javax.swing.JLabel();
        jLabelEmployeeName = new javax.swing.JLabel();
        jLabelEmployeeUser = new javax.swing.JLabel();
        jLabelEmployeeRole = new javax.swing.JLabel();
        jLabelEmployeeAddress = new javax.swing.JLabel();
        jLabelEmployeePhone = new javax.swing.JLabel();
        jLabelEmployeeEmail = new javax.swing.JLabel();
        jLabelEmployeePassword = new javax.swing.JLabel();
        txtEmployeId = new javax.swing.JTextField();
        txtEmployeeName = new javax.swing.JTextField();
        txtEmployeeUser = new javax.swing.JTextField();
        cmbEmployeeRole = new javax.swing.JComboBox<>();
        txtEmployeeAddress = new javax.swing.JTextField();
        txtEmployeePhone = new javax.swing.JTextField();
        txtEmployeeEmail = new javax.swing.JTextField();
        txtEmployeePassword = new javax.swing.JPasswordField();
        btnEmployeeRegister = new javax.swing.JButton();
        btnEmployeeUpdate = new javax.swing.JButton();
        btnEmployeeDelete = new javax.swing.JButton();
        btnEmployeeCancel = new javax.swing.JButton();
        jLabelSearchEmployee = new javax.swing.JLabel();
        txtSearchEmployee = new javax.swing.JTextField();
        jScrollPaneEmployees = new javax.swing.JScrollPane();
        tableEmployees = new javax.swing.JTable();
        panelSuppliers = new javax.swing.JPanel();
        panelSuppliersEdit = new javax.swing.JPanel();
        jLabelSupplierName = new javax.swing.JLabel();
        jLabelSupplierAddress = new javax.swing.JLabel();
        jLabelSupplierPhone = new javax.swing.JLabel();
        jLabelSupplierEmail = new javax.swing.JLabel();
        jLabelSupplierDescription = new javax.swing.JLabel();
        jLabelSupplierCity = new javax.swing.JLabel();
        jLabelSupplierID = new javax.swing.JLabel();
        txtSupplierName = new javax.swing.JTextField();
        txtSupplierAddress = new javax.swing.JTextField();
        txtSupplierPhone = new javax.swing.JTextField();
        txtSupplierEmail = new javax.swing.JTextField();
        txtSupplierDescription = new javax.swing.JTextField();
        txtSupplierID = new javax.swing.JTextField();
        cmbSupplierCity = new javax.swing.JComboBox<>();
        btnSupplierRegister = new javax.swing.JButton();
        btnSupplierUpdate = new javax.swing.JButton();
        btnSupplierDelete = new javax.swing.JButton();
        btnSupplierCancel = new javax.swing.JButton();
        jLabelSuppliersSearch = new javax.swing.JLabel();
        txtSuppliersSearch = new javax.swing.JTextField();
        jScrollPaneSuppliers = new javax.swing.JScrollPane();
        tableSuppliers = new javax.swing.JTable();
        panelCategory = new javax.swing.JPanel();
        panelCategoryEdit = new javax.swing.JPanel();
        jLabelCategoryID = new javax.swing.JLabel();
        jLabelCategoryName = new javax.swing.JLabel();
        txtCategoryID = new javax.swing.JTextField();
        txtCategoryName = new javax.swing.JTextField();
        btnCategoryRegister = new javax.swing.JButton();
        btnCategoryUpdate = new javax.swing.JButton();
        btnCategoryDelete = new javax.swing.JButton();
        btn_cancel_category = new javax.swing.JButton();
        jLabelCategorySearch = new javax.swing.JLabel();
        txtCategorySearch = new javax.swing.JTextField();
        jScrollPaneCategory = new javax.swing.JScrollPane();
        tableCategory = new javax.swing.JTable();
        panelReports = new javax.swing.JPanel();
        jLabelPurchaseHistory = new javax.swing.JLabel();
        jScrollPaneReports = new javax.swing.JScrollPane();
        tableAllPurchases = new javax.swing.JTable();
        jLabel1 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tableAllSales = new javax.swing.JTable();
        panelProfile = new javax.swing.JPanel();
        panelProfileEdit = new javax.swing.JPanel();
        jLabelProfileIdentification = new javax.swing.JLabel();
        jLabelProfileName = new javax.swing.JLabel();
        jLabelProfielAddress = new javax.swing.JLabel();
        jLabelProfielPhone = new javax.swing.JLabel();
        jLabelProfileEmail = new javax.swing.JLabel();
        jLabelProfileNewPassword = new javax.swing.JLabel();
        jLabelProfileConfirmPassword = new javax.swing.JLabel();
        txtProfileIdentification = new javax.swing.JTextField();
        txtProfileName = new javax.swing.JTextField();
        txtProfileAddress = new javax.swing.JTextField();
        txtProfilePhone = new javax.swing.JTextField();
        txtProfileEmail = new javax.swing.JTextField();
        txtProfileNewPassword = new javax.swing.JPasswordField();
        txtProfileConfirmPassword = new javax.swing.JPasswordField();
        jButton1 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        panelBotones.setBackground(new java.awt.Color(140, 113, 97));
        panelBotones.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        panelBtnProducts.setBackground(new java.awt.Color(140, 113, 97));

        jLabelProducts.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        jLabelProducts.setForeground(new java.awt.Color(255, 255, 255));
        jLabelProducts.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/sneakers.png"))); // NOI18N
        jLabelProducts.setText("   Productos");
        jLabelProducts.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

        javax.swing.GroupLayout panelBtnProductsLayout = new javax.swing.GroupLayout(panelBtnProducts);
        panelBtnProducts.setLayout(panelBtnProductsLayout);
        panelBtnProductsLayout.setHorizontalGroup(
            panelBtnProductsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelBtnProductsLayout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addComponent(jLabelProducts, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        panelBtnProductsLayout.setVerticalGroup(
            panelBtnProductsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabelProducts, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        panelBotones.add(panelBtnProducts, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 10, 200, 35));

        panelBtnPurchases.setBackground(new java.awt.Color(140, 113, 97));

        jLabelPurchases.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        jLabelPurchases.setForeground(new java.awt.Color(255, 255, 255));
        jLabelPurchases.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/sprint.png"))); // NOI18N
        jLabelPurchases.setText("   Compras");
        jLabelPurchases.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

        javax.swing.GroupLayout panelBtnPurchasesLayout = new javax.swing.GroupLayout(panelBtnPurchases);
        panelBtnPurchases.setLayout(panelBtnPurchasesLayout);
        panelBtnPurchasesLayout.setHorizontalGroup(
            panelBtnPurchasesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelBtnPurchasesLayout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addComponent(jLabelPurchases, javax.swing.GroupLayout.DEFAULT_SIZE, 169, Short.MAX_VALUE)
                .addContainerGap())
        );
        panelBtnPurchasesLayout.setVerticalGroup(
            panelBtnPurchasesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabelPurchases, javax.swing.GroupLayout.DEFAULT_SIZE, 35, Short.MAX_VALUE)
        );

        panelBotones.add(panelBtnPurchases, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 70, 200, 35));

        panelBtnCustomers.setBackground(new java.awt.Color(140, 113, 97));

        jLabelCustomers.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        jLabelCustomers.setForeground(new java.awt.Color(255, 255, 255));
        jLabelCustomers.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/person.png"))); // NOI18N
        jLabelCustomers.setText("   Clientes");
        jLabelCustomers.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

        javax.swing.GroupLayout panelBtnCustomersLayout = new javax.swing.GroupLayout(panelBtnCustomers);
        panelBtnCustomers.setLayout(panelBtnCustomersLayout);
        panelBtnCustomersLayout.setHorizontalGroup(
            panelBtnCustomersLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelBtnCustomersLayout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addComponent(jLabelCustomers, javax.swing.GroupLayout.DEFAULT_SIZE, 169, Short.MAX_VALUE)
                .addContainerGap())
        );
        panelBtnCustomersLayout.setVerticalGroup(
            panelBtnCustomersLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabelCustomers, javax.swing.GroupLayout.DEFAULT_SIZE, 35, Short.MAX_VALUE)
        );

        panelBotones.add(panelBtnCustomers, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 200, 200, 35));

        panelBtnEmployees.setBackground(new java.awt.Color(140, 113, 97));

        jLabelEmployees.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        jLabelEmployees.setForeground(new java.awt.Color(255, 255, 255));
        jLabelEmployees.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/Employees.png"))); // NOI18N
        jLabelEmployees.setText("  Empleados");
        jLabelEmployees.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

        javax.swing.GroupLayout panelBtnEmployeesLayout = new javax.swing.GroupLayout(panelBtnEmployees);
        panelBtnEmployees.setLayout(panelBtnEmployeesLayout);
        panelBtnEmployeesLayout.setHorizontalGroup(
            panelBtnEmployeesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelBtnEmployeesLayout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addComponent(jLabelEmployees, javax.swing.GroupLayout.DEFAULT_SIZE, 169, Short.MAX_VALUE)
                .addContainerGap())
        );
        panelBtnEmployeesLayout.setVerticalGroup(
            panelBtnEmployeesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabelEmployees, javax.swing.GroupLayout.DEFAULT_SIZE, 35, Short.MAX_VALUE)
        );

        panelBotones.add(panelBtnEmployees, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 260, 200, 35));

        panelBtnSuppliers.setBackground(new java.awt.Color(140, 113, 97));

        jLabelSuppliers.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        jLabelSuppliers.setForeground(new java.awt.Color(255, 255, 255));
        jLabelSuppliers.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/design.png"))); // NOI18N
        jLabelSuppliers.setText("   Proveedores");
        jLabelSuppliers.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

        javax.swing.GroupLayout panelBtnSuppliersLayout = new javax.swing.GroupLayout(panelBtnSuppliers);
        panelBtnSuppliers.setLayout(panelBtnSuppliersLayout);
        panelBtnSuppliersLayout.setHorizontalGroup(
            panelBtnSuppliersLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelBtnSuppliersLayout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addComponent(jLabelSuppliers, javax.swing.GroupLayout.DEFAULT_SIZE, 169, Short.MAX_VALUE)
                .addContainerGap())
        );
        panelBtnSuppliersLayout.setVerticalGroup(
            panelBtnSuppliersLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabelSuppliers, javax.swing.GroupLayout.DEFAULT_SIZE, 35, Short.MAX_VALUE)
        );

        panelBotones.add(panelBtnSuppliers, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 320, 200, 35));

        panelBtnCategories.setBackground(new java.awt.Color(140, 113, 97));

        jLabelCategories.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        jLabelCategories.setForeground(new java.awt.Color(255, 255, 255));
        jLabelCategories.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/shoe-rack.png"))); // NOI18N
        jLabelCategories.setText("   Categorias");
        jLabelCategories.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

        javax.swing.GroupLayout panelBtnCategoriesLayout = new javax.swing.GroupLayout(panelBtnCategories);
        panelBtnCategories.setLayout(panelBtnCategoriesLayout);
        panelBtnCategoriesLayout.setHorizontalGroup(
            panelBtnCategoriesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelBtnCategoriesLayout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addComponent(jLabelCategories, javax.swing.GroupLayout.DEFAULT_SIZE, 169, Short.MAX_VALUE)
                .addContainerGap())
        );
        panelBtnCategoriesLayout.setVerticalGroup(
            panelBtnCategoriesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabelCategories, javax.swing.GroupLayout.DEFAULT_SIZE, 35, Short.MAX_VALUE)
        );

        panelBotones.add(panelBtnCategories, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 380, 200, 35));

        panelBtnReports.setBackground(new java.awt.Color(140, 113, 97));

        jLabelReports.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        jLabelReports.setForeground(new java.awt.Color(255, 255, 255));
        jLabelReports.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/Report.png"))); // NOI18N
        jLabelReports.setText("   Reportes");
        jLabelReports.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

        javax.swing.GroupLayout panelBtnReportsLayout = new javax.swing.GroupLayout(panelBtnReports);
        panelBtnReports.setLayout(panelBtnReportsLayout);
        panelBtnReportsLayout.setHorizontalGroup(
            panelBtnReportsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelBtnReportsLayout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addComponent(jLabelReports, javax.swing.GroupLayout.DEFAULT_SIZE, 169, Short.MAX_VALUE)
                .addContainerGap())
        );
        panelBtnReportsLayout.setVerticalGroup(
            panelBtnReportsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabelReports, javax.swing.GroupLayout.DEFAULT_SIZE, 35, Short.MAX_VALUE)
        );

        panelBotones.add(panelBtnReports, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 440, 200, 35));

        panelBtnSettings.setBackground(new java.awt.Color(140, 113, 97));

        jLabelSettings.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        jLabelSettings.setForeground(new java.awt.Color(255, 255, 255));
        jLabelSettings.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/Settings.png"))); // NOI18N
        jLabelSettings.setText("  Configuraciones");
        jLabelSettings.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

        javax.swing.GroupLayout panelBtnSettingsLayout = new javax.swing.GroupLayout(panelBtnSettings);
        panelBtnSettings.setLayout(panelBtnSettingsLayout);
        panelBtnSettingsLayout.setHorizontalGroup(
            panelBtnSettingsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelBtnSettingsLayout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addComponent(jLabelSettings, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        panelBtnSettingsLayout.setVerticalGroup(
            panelBtnSettingsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabelSettings, javax.swing.GroupLayout.DEFAULT_SIZE, 35, Short.MAX_VALUE)
        );

        panelBotones.add(panelBtnSettings, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 500, 200, 35));

        panelBtnSales.setBackground(new java.awt.Color(140, 113, 97));
        panelBtnSales.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

        jLabelSales.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        jLabelSales.setForeground(new java.awt.Color(255, 255, 255));
        jLabelSales.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/shoe-box.png"))); // NOI18N
        jLabelSales.setText("   Ventas");

        javax.swing.GroupLayout panelBtnSalesLayout = new javax.swing.GroupLayout(panelBtnSales);
        panelBtnSales.setLayout(panelBtnSalesLayout);
        panelBtnSalesLayout.setHorizontalGroup(
            panelBtnSalesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelBtnSalesLayout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addComponent(jLabelSales, javax.swing.GroupLayout.DEFAULT_SIZE, 169, Short.MAX_VALUE)
                .addContainerGap())
        );
        panelBtnSalesLayout.setVerticalGroup(
            panelBtnSalesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabelSales, javax.swing.GroupLayout.DEFAULT_SIZE, 35, Short.MAX_VALUE)
        );

        panelBotones.add(panelBtnSales, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 140, 200, 35));

        getContentPane().add(panelBotones, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 100, 200, 580));

        panelLogo.setBackground(new java.awt.Color(140, 113, 97));
        panelLogo.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabelLogo.setBackground(new java.awt.Color(140, 113, 97));
        jLabelLogo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/Zap.png"))); // NOI18N
        panelLogo.add(jLabelLogo, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 220, 150));

        getContentPane().add(panelLogo, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 200, 100));

        panelSuperior.setBackground(new java.awt.Color(140, 113, 97));
        panelSuperior.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        txtPV.setFont(new java.awt.Font("Times New Roman", 0, 48)); // NOI18N
        txtPV.setForeground(new java.awt.Color(255, 255, 255));
        txtPV.setText("Zapateria Revolución");
        panelSuperior.add(txtPV, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 0, 430, 100));

        btnLoginOut.setFont(new java.awt.Font("Times New Roman", 0, 18)); // NOI18N
        btnLoginOut.setText("Salir");
        btnLoginOut.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnLoginOut.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLoginOutActionPerformed(evt);
            }
        });
        panelSuperior.add(btnLoginOut, new org.netbeans.lib.awtextra.AbsoluteConstraints(890, 35, -1, 30));

        btnUser.setBackground(new java.awt.Color(140, 113, 97));
        btnUser.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/User.png"))); // NOI18N
        btnUser.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        panelSuperior.add(btnUser, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 10, 80, 77));

        label_name_employee.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        label_name_employee.setForeground(new java.awt.Color(255, 255, 255));
        panelSuperior.add(label_name_employee, new org.netbeans.lib.awtextra.AbsoluteConstraints(714, 20, 160, 30));

        label_name_rol.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        label_name_rol.setForeground(new java.awt.Color(255, 255, 255));
        panelSuperior.add(label_name_rol, new org.netbeans.lib.awtextra.AbsoluteConstraints(714, 56, 160, 30));

        getContentPane().add(panelSuperior, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 0, 1010, 100));

        jTabbedPane1.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N

        panelProducts.setBackground(new java.awt.Color(227, 218, 201));
        panelProducts.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel8.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));

        jLabelCode.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jLabelCode.setText("Código:");

        jLabelName.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jLabelName.setText("Nombre:");

        jLabelPrice.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jLabelPrice.setText("Precio de venta:");

        jLabelDescription.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jLabelDescription.setText("Descripción:");

        jLabelCategory.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jLabelCategory.setText("Categoria:");

        jLabelID.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jLabelID.setText("ID:");

        txtProductCode.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        txtProductCode.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtProductCodeActionPerformed(evt);
            }
        });

        txtProductName.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N

        txtProductPrice.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        txtProductPrice.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtProductPriceActionPerformed(evt);
            }
        });

        txtProductDescription.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        txtProductDescription.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtProductDescriptionActionPerformed(evt);
            }
        });

        txtID.setEditable(false);
        txtID.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        txtID.setEnabled(false);

        cmbProductCategory.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        cmbProductCategory.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        cmbProductCategory.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbProductCategoryActionPerformed(evt);
            }
        });

        btnRegisterProduct.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        btnRegisterProduct.setText("Register");
        btnRegisterProduct.setActionCommand("Registrar");
        btnRegisterProduct.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnRegisterProduct.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRegisterProductActionPerformed(evt);
            }
        });

        btnUpdateProduct.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        btnUpdateProduct.setText("Actualizar");
        btnUpdateProduct.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnUpdateProduct.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnUpdateProductActionPerformed(evt);
            }
        });

        btnDeleteProduct.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        btnDeleteProduct.setText("Borrar");
        btnDeleteProduct.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

        btnCancelProduct.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        btnCancelProduct.setText("Cancelar");
        btnCancelProduct.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnCancelProduct.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCancelProductActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel8Layout = new javax.swing.GroupLayout(jPanel8);
        jPanel8.setLayout(jPanel8Layout);
        jPanel8Layout.setHorizontalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel8Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabelPrice)
                    .addComponent(jLabelName)
                    .addComponent(jLabelCode))
                .addGap(15, 15, 15)
                .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtProductCode, javax.swing.GroupLayout.PREFERRED_SIZE, 165, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtProductName, javax.swing.GroupLayout.PREFERRED_SIZE, 165, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtProductPrice, javax.swing.GroupLayout.PREFERRED_SIZE, 165, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(0, 130, Short.MAX_VALUE)
                .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel8Layout.createSequentialGroup()
                        .addComponent(jLabelCategory)
                        .addGap(37, 37, 37))
                    .addGroup(jPanel8Layout.createSequentialGroup()
                        .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabelDescription)
                            .addComponent(jLabelID))
                        .addGap(15, 15, 15)))
                .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel8Layout.createSequentialGroup()
                        .addComponent(txtProductDescription, javax.swing.GroupLayout.PREFERRED_SIZE, 165, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(93, 93, 93)
                        .addComponent(btnRegisterProduct, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel8Layout.createSequentialGroup()
                        .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(txtID, javax.swing.GroupLayout.PREFERRED_SIZE, 166, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(cmbProductCategory, javax.swing.GroupLayout.PREFERRED_SIZE, 166, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(93, 93, 93)
                        .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(btnUpdateProduct, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnDeleteProduct, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addComponent(btnCancelProduct, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(25, Short.MAX_VALUE))
        );
        jPanel8Layout.setVerticalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel8Layout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabelCode, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtProductCode, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabelDescription, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtProductDescription, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnRegisterProduct, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(30, 30, 30)
                .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabelName, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(txtProductName, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabelCategory, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(cmbProductCategory, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btnUpdateProduct, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(30, 30, 30)
                .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabelPrice, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtProductPrice, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabelID, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtID, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnDeleteProduct, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 54, Short.MAX_VALUE)
                .addComponent(btnCancelProduct, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(23, 23, 23))
        );

        panelProducts.add(jPanel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(35, 20, 920, 270));
        jPanel8.getAccessibleContext().setAccessibleName("Productos");

        jLabelSearch.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jLabelSearch.setText("Buscar:");
        panelProducts.add(jLabelSearch, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 310, 60, 30));

        txtSearchProduct.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        panelProducts.add(txtSearchProduct, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 310, 160, 30));

        tableProducts.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Id", "Codigo", "Nombre", "Descripción", "Precio de venta", "Cantidad", "Categoria"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPaneProducts.setViewportView(tableProducts);

        panelProducts.add(jScrollPaneProducts, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 350, 920, 140));

        jTabbedPane1.addTab("Productos", panelProducts);

        panelShopping.setBackground(new java.awt.Color(227, 218, 201));
        panelShopping.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabelPurchasesProductCode.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jLabelPurchasesProductCode.setText("Codigo de Producto:");

        jLabelPurchasesProductName.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jLabelPurchasesProductName.setText("Producto:");

        jLabelPurchasesProductQuantity.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jLabelPurchasesProductQuantity.setText("Cantidad:");

        jLabelPurchasesSupplier.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jLabelPurchasesSupplier.setText("Proveedor:");

        txtPurchaseProductCode.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N

        txtPurchaseProductName.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N

        txtPurchaseProductQuantity.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N

        cmbPurchaseSuppliers.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        cmbPurchaseSuppliers.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

        jLabelPurchasePrice.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jLabelPurchasePrice.setText("Precio de compra:");

        jLabelPurchaseSubtotal.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jLabelPurchaseSubtotal.setText("Subtotal:");

        jLabelPurchaseID.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jLabelPurchaseID.setText("ID:");

        jLabelPurchaseTotalPay.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jLabelPurchaseTotalPay.setText("Total:");

        txtPurchasePrice.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N

        txtPurchaseSubtotal.setEditable(false);
        txtPurchaseSubtotal.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N

        txtPurchaseID.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        txtPurchaseID.setEnabled(false);

        txtPurchasesTotalPay.setEditable(false);
        txtPurchasesTotalPay.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        txtPurchasesTotalPay.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtPurchasesTotalPayActionPerformed(evt);
            }
        });

        btnAddProductToBuy.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        btnAddProductToBuy.setText("Agregar");
        btnAddProductToBuy.setAutoscrolls(true);
        btnAddProductToBuy.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnAddProductToBuy.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAddProductToBuyActionPerformed(evt);
            }
        });

        btnConfirmPurchase.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        btnConfirmPurchase.setText("Compra");
        btnConfirmPurchase.setAutoscrolls(true);
        btnConfirmPurchase.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

        btnRemovePurchase.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        btnRemovePurchase.setText("Borrar");
        btnRemovePurchase.setAutoscrolls(true);
        btnRemovePurchase.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

        btnNewPurchase.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        btnNewPurchase.setText("Nuevo");
        btnNewPurchase.setAutoscrolls(true);
        btnNewPurchase.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

        javax.swing.GroupLayout panelNewPurchasesLayout = new javax.swing.GroupLayout(panelNewPurchases);
        panelNewPurchases.setLayout(panelNewPurchasesLayout);
        panelNewPurchasesLayout.setHorizontalGroup(
            panelNewPurchasesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelNewPurchasesLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(panelNewPurchasesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabelPurchasesProductCode, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabelPurchasesProductName, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabelPurchasesProductQuantity, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabelPurchasesSupplier, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(15, 15, 15)
                .addGroup(panelNewPurchasesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtPurchaseProductCode, javax.swing.GroupLayout.PREFERRED_SIZE, 165, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtPurchaseProductName, javax.swing.GroupLayout.PREFERRED_SIZE, 165, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtPurchaseProductQuantity, javax.swing.GroupLayout.PREFERRED_SIZE, 165, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cmbPurchaseSuppliers, javax.swing.GroupLayout.PREFERRED_SIZE, 165, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(70, 70, 70)
                .addGroup(panelNewPurchasesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabelPurchasePrice, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabelPurchaseSubtotal, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabelPurchaseID, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabelPurchaseTotalPay, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(15, 15, 15)
                .addGroup(panelNewPurchasesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtPurchasePrice, javax.swing.GroupLayout.PREFERRED_SIZE, 165, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtPurchaseSubtotal, javax.swing.GroupLayout.PREFERRED_SIZE, 165, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtPurchaseID, javax.swing.GroupLayout.PREFERRED_SIZE, 165, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtPurchasesTotalPay, javax.swing.GroupLayout.PREFERRED_SIZE, 165, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(85, 85, 85)
                .addGroup(panelNewPurchasesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnNewPurchase, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnRemovePurchase, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnConfirmPurchase, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnAddProductToBuy, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(55, Short.MAX_VALUE))
        );
        panelNewPurchasesLayout.setVerticalGroup(
            panelNewPurchasesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelNewPurchasesLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(panelNewPurchasesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabelPurchasesProductCode)
                    .addComponent(txtPurchaseProductCode, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabelPurchasePrice)
                    .addComponent(txtPurchasePrice, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnAddProductToBuy, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(29, 29, 29)
                .addGroup(panelNewPurchasesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabelPurchasesProductName)
                    .addComponent(txtPurchaseProductName, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabelPurchaseSubtotal)
                    .addComponent(txtPurchaseSubtotal, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnConfirmPurchase, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(33, 33, 33)
                .addGroup(panelNewPurchasesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabelPurchasesProductQuantity)
                    .addComponent(txtPurchaseProductQuantity, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabelPurchaseID)
                    .addComponent(txtPurchaseID, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnRemovePurchase, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(32, 32, 32)
                .addGroup(panelNewPurchasesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabelPurchasesSupplier)
                    .addComponent(cmbPurchaseSuppliers, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabelPurchaseTotalPay)
                    .addComponent(txtPurchasesTotalPay, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnNewPurchase, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(75, Short.MAX_VALUE))
        );

        panelShopping.add(panelNewPurchases, new org.netbeans.lib.awtextra.AbsoluteConstraints(35, 20, 920, 310));

        TableShopping.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        TableShopping.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Producto", "Precio", "Cantidad", "Subtotal", "Total", "Proveedor"
            }
        ));
        jScrollPaneShoppping.setViewportView(TableShopping);

        panelShopping.add(jScrollPaneShoppping, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 350, 920, 140));

        jTabbedPane1.addTab("Compras", panelShopping);

        panelSales.setBackground(new java.awt.Color(227, 218, 201));
        panelSales.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "New Sale", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Times New Roman", 1, 14))); // NOI18N

        jLabelSalesProductCode.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jLabelSalesProductCode.setText("Codigo Producto:");

        jLabelSalesProductName.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jLabelSalesProductName.setText("Producto:");

        jLabelSalesQuantity.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jLabelSalesQuantity.setText("Cantidad:");

        jLabelSalesCustomerID.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jLabelSalesCustomerID.setText("ID Cliente:");

        jLabelSalesAmount.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jLabelSalesAmount.setText("Monto adeudo:");

        jLabelSalesID.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jLabelSalesID.setText("ID:");

        jLabelSalesPrice.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jLabelSalesPrice.setText("Precio:");

        jLabelSalesSubtotal.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jLabelSalesSubtotal.setText("Subtotal:");

        jLabelSalesStock.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jLabelSalesStock.setText("Stock:");

        jLabelSalesCustomerName.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jLabelSalesCustomerName.setText("Nombre Cliente:");

        txtSalesProductCode.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtSalesProductCodeActionPerformed(evt);
            }
        });

        txtSalesProductName.setEditable(false);

        txtSalesAmount.setEditable(false);

        txtSalesID.setEditable(false);

        txtSalesPrice.setEditable(false);

        txtSalesSubtotal.setEditable(false);

        txtSalesStock.setEditable(false);

        txtSalesCustomerName.setEditable(false);

        btnSalesAdd.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        btnSalesAdd.setText("Agregar");
        btnSalesAdd.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnSalesAdd.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSalesAddActionPerformed(evt);
            }
        });

        btnSalesBuy.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        btnSalesBuy.setText("Comprar");
        btnSalesBuy.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

        btnSalesDelete.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        btnSalesDelete.setText("Borrar");
        btnSalesDelete.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

        btnSalesNew.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        btnSalesNew.setText("Nuevo");
        btnSalesNew.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabelSalesAmount, javax.swing.GroupLayout.PREFERRED_SIZE, 95, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(15, 15, 15)
                        .addComponent(txtSalesAmount, javax.swing.GroupLayout.PREFERRED_SIZE, 165, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabelSalesProductCode, javax.swing.GroupLayout.PREFERRED_SIZE, 95, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(15, 15, 15)
                        .addComponent(txtSalesProductCode, javax.swing.GroupLayout.PREFERRED_SIZE, 165, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabelSalesProductName, javax.swing.GroupLayout.PREFERRED_SIZE, 95, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(15, 15, 15)
                        .addComponent(txtSalesProductName, javax.swing.GroupLayout.PREFERRED_SIZE, 165, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabelSalesCustomerID, javax.swing.GroupLayout.PREFERRED_SIZE, 95, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(15, 15, 15)
                        .addComponent(txtSalesCustomerID, javax.swing.GroupLayout.PREFERRED_SIZE, 165, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabelSalesQuantity, javax.swing.GroupLayout.PREFERRED_SIZE, 95, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(15, 15, 15)
                        .addComponent(txtSalesQuantity, javax.swing.GroupLayout.PREFERRED_SIZE, 165, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(100, 100, 100)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabelSalesID)
                    .addComponent(jLabelSalesPrice)
                    .addComponent(jLabelSalesSubtotal)
                    .addComponent(jLabelSalesStock)
                    .addComponent(jLabelSalesCustomerName))
                .addGap(5, 5, 5)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtSalesCustomerName, javax.swing.GroupLayout.PREFERRED_SIZE, 165, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtSalesID, javax.swing.GroupLayout.PREFERRED_SIZE, 165, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtSalesPrice, javax.swing.GroupLayout.PREFERRED_SIZE, 165, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtSalesSubtotal, javax.swing.GroupLayout.PREFERRED_SIZE, 165, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtSalesStock, javax.swing.GroupLayout.PREFERRED_SIZE, 165, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(100, 100, 100)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(btnSalesNew, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnSalesDelete, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnSalesBuy, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnSalesAdd, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(0, 0, 0)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabelSalesProductCode, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabelSalesID, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtSalesProductCode, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtSalesID, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnSalesAdd, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(30, 30, 30)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabelSalesProductName, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabelSalesPrice, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtSalesProductName, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtSalesPrice, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnSalesBuy, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(30, 30, 30)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabelSalesQuantity, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabelSalesSubtotal, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtSalesQuantity, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtSalesSubtotal, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnSalesDelete, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(30, 30, 30)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabelSalesCustomerID, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabelSalesStock, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtSalesCustomerID, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtSalesStock, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnSalesNew, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(30, 30, 30)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabelSalesAmount, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabelSalesCustomerName, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtSalesAmount, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtSalesCustomerName, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        panelSales.add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(35, 20, 920, 315));

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID Producto", "Nombre", "Cantidad", "Precio de venta", "Subtotal", "Cliente"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tableSales.setViewportView(jTable1);

        panelSales.add(tableSales, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 350, 910, 130));

        jTabbedPane1.addTab("Ventas", panelSales);

        panelCustomers.setBackground(new java.awt.Color(227, 218, 201));
        panelCustomers.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel10.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Customers", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Times New Roman", 1, 14))); // NOI18N

        jLabelCustomerId.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jLabelCustomerId.setText("Identificación:");

        jLabel6CustomerName.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jLabel6CustomerName.setText("Nombre:");

        jLabelCustomerAddress.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jLabelCustomerAddress.setText("Dirección:");

        jLabelCustomerPhoneNumber.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jLabelCustomerPhoneNumber.setText("Celular:");

        jLabelCustomerEmail.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jLabelCustomerEmail.setText("e-mail:");

        txtCustomerId.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        txtCustomerId.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtCustomerIdActionPerformed(evt);
            }
        });

        txtCustomerName.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        txtCustomerName.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtCustomerNameActionPerformed(evt);
            }
        });

        txtCustomerAddress.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N

        txtCustomerPhone.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N

        txtCustomerMail.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N

        btnCustomerRegister.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        btnCustomerRegister.setText("Registrar");
        btnCustomerRegister.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

        btnCustomerUpdate.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        btnCustomerUpdate.setText("Actualizar");
        btnCustomerUpdate.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnCustomerUpdate.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCustomerUpdateActionPerformed(evt);
            }
        });

        btnCustomerDelete.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        btnCustomerDelete.setText("Borrar");
        btnCustomerDelete.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnCustomerDelete.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCustomerDeleteActionPerformed(evt);
            }
        });

        btnCustomerCancel.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        btnCustomerCancel.setText("Cancelar");
        btnCustomerCancel.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

        javax.swing.GroupLayout jPanel10Layout = new javax.swing.GroupLayout(jPanel10);
        jPanel10.setLayout(jPanel10Layout);
        jPanel10Layout.setHorizontalGroup(
            jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel10Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabelCustomerAddress, javax.swing.GroupLayout.PREFERRED_SIZE, 95, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel6CustomerName, javax.swing.GroupLayout.PREFERRED_SIZE, 95, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabelCustomerId, javax.swing.GroupLayout.PREFERRED_SIZE, 95, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(15, 15, 15)
                .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(txtCustomerId, javax.swing.GroupLayout.PREFERRED_SIZE, 165, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtCustomerName, javax.swing.GroupLayout.PREFERRED_SIZE, 165, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtCustomerAddress, javax.swing.GroupLayout.PREFERRED_SIZE, 165, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(70, 70, 70)
                .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel10Layout.createSequentialGroup()
                        .addComponent(jLabelCustomerPhoneNumber, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(15, 15, 15)
                        .addComponent(txtCustomerPhone, javax.swing.GroupLayout.PREFERRED_SIZE, 165, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel10Layout.createSequentialGroup()
                        .addComponent(jLabelCustomerEmail, javax.swing.GroupLayout.PREFERRED_SIZE, 95, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(15, 15, 15)
                        .addComponent(txtCustomerMail, javax.swing.GroupLayout.PREFERRED_SIZE, 165, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 78, Short.MAX_VALUE)
                .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnCustomerRegister, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnCustomerCancel, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnCustomerDelete, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnCustomerUpdate, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(82, Short.MAX_VALUE))
        );
        jPanel10Layout.setVerticalGroup(
            jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel10Layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabelCustomerId, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtCustomerId, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnCustomerRegister, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabelCustomerPhoneNumber, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtCustomerPhone, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(30, 30, 30)
                .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6CustomerName, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtCustomerName, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabelCustomerEmail, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtCustomerMail, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnCustomerUpdate, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(30, 30, 30)
                .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabelCustomerAddress, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtCustomerAddress, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnCustomerDelete, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(30, 30, 30)
                .addComponent(btnCustomerCancel, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(30, Short.MAX_VALUE))
        );

        panelCustomers.add(jPanel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(35, 20, 920, 282));

        jLabelSearchCustomers.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jLabelSearchCustomers.setText("Buscar:");
        panelCustomers.add(jLabelSearchCustomers, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 310, 60, 30));

        txtSearchCustomer.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        panelCustomers.add(txtSearchCustomer, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 310, 160, 30));

        tableCustomers.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Identificacion", "Nombre", "Dirección", "Celular", "e-mail"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPaneCustomers.setViewportView(tableCustomers);

        panelCustomers.add(jScrollPaneCustomers, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 350, 920, 140));

        jTabbedPane1.addTab("Clientes", panelCustomers);

        panelEmployees.setBackground(new java.awt.Color(227, 218, 201));
        panelEmployees.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        panelEmployeesEdit.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Employees", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Times New Roman", 1, 14))); // NOI18N

        jLabelEmployeeId.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jLabelEmployeeId.setText("Identificacion:");

        jLabelEmployeeName.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jLabelEmployeeName.setText("Nombre:");

        jLabelEmployeeUser.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jLabelEmployeeUser.setText("Usuario:");

        jLabelEmployeeRole.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jLabelEmployeeRole.setText("Rol:");

        jLabelEmployeeAddress.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jLabelEmployeeAddress.setText("Dirección:");

        jLabelEmployeePhone.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jLabelEmployeePhone.setText("Celular:");

        jLabelEmployeeEmail.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jLabelEmployeeEmail.setText("e-mail:");

        jLabelEmployeePassword.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jLabelEmployeePassword.setText("Contraseña:");

        txtEmployeId.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N

        txtEmployeeName.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N

        txtEmployeeUser.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N

        cmbEmployeeRole.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        cmbEmployeeRole.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Administrator", "Assistant" }));
        cmbEmployeeRole.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

        txtEmployeeAddress.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N

        txtEmployeePhone.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N

        txtEmployeeEmail.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N

        txtEmployeePassword.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        txtEmployeePassword.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtEmployeePasswordActionPerformed(evt);
            }
        });

        btnEmployeeRegister.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        btnEmployeeRegister.setText("Registrar");
        btnEmployeeRegister.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

        btnEmployeeUpdate.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        btnEmployeeUpdate.setText("Actualizar");
        btnEmployeeUpdate.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnEmployeeUpdate.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEmployeeUpdateActionPerformed(evt);
            }
        });

        btnEmployeeDelete.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        btnEmployeeDelete.setText("Borrar");
        btnEmployeeDelete.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

        btnEmployeeCancel.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        btnEmployeeCancel.setText("Cancelar");
        btnEmployeeCancel.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

        javax.swing.GroupLayout panelEmployeesEditLayout = new javax.swing.GroupLayout(panelEmployeesEdit);
        panelEmployeesEdit.setLayout(panelEmployeesEditLayout);
        panelEmployeesEditLayout.setHorizontalGroup(
            panelEmployeesEditLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelEmployeesEditLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(panelEmployeesEditLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelEmployeesEditLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                        .addComponent(jLabelEmployeeId)
                        .addComponent(jLabelEmployeeName, javax.swing.GroupLayout.Alignment.LEADING))
                    .addComponent(jLabelEmployeeUser)
                    .addComponent(jLabelEmployeeRole))
                .addGap(15, 15, 15)
                .addGroup(panelEmployeesEditLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelEmployeesEditLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                        .addComponent(txtEmployeeName, javax.swing.GroupLayout.PREFERRED_SIZE, 165, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(txtEmployeId, javax.swing.GroupLayout.PREFERRED_SIZE, 165, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(txtEmployeeUser, javax.swing.GroupLayout.PREFERRED_SIZE, 165, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(cmbEmployeeRole, javax.swing.GroupLayout.PREFERRED_SIZE, 165, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(70, 70, 70)
                .addGroup(panelEmployeesEditLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabelEmployeePhone)
                    .addComponent(jLabelEmployeeAddress)
                    .addComponent(jLabelEmployeeEmail)
                    .addComponent(jLabelEmployeePassword))
                .addGap(15, 15, 15)
                .addGroup(panelEmployeesEditLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtEmployeeAddress, javax.swing.GroupLayout.PREFERRED_SIZE, 165, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtEmployeePhone, javax.swing.GroupLayout.PREFERRED_SIZE, 165, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtEmployeeEmail, javax.swing.GroupLayout.PREFERRED_SIZE, 165, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtEmployeePassword, javax.swing.GroupLayout.PREFERRED_SIZE, 165, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 106, Short.MAX_VALUE)
                .addGroup(panelEmployeesEditLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnEmployeeCancel, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnEmployeeDelete, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnEmployeeUpdate, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnEmployeeRegister, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(84, Short.MAX_VALUE))
        );
        panelEmployeesEditLayout.setVerticalGroup(
            panelEmployeesEditLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelEmployeesEditLayout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addGroup(panelEmployeesEditLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabelEmployeeId, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabelEmployeeAddress, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtEmployeId, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtEmployeeAddress, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnEmployeeRegister, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(30, 30, 30)
                .addGroup(panelEmployeesEditLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabelEmployeeName, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabelEmployeePhone, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtEmployeeName, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtEmployeePhone, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnEmployeeUpdate, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(30, 30, 30)
                .addGroup(panelEmployeesEditLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabelEmployeeUser, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabelEmployeeEmail, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtEmployeeUser, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtEmployeeEmail, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnEmployeeDelete, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(30, 30, 30)
                .addGroup(panelEmployeesEditLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelEmployeesEditLayout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(btnEmployeeCancel, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(34, 34, 34))
                    .addGroup(panelEmployeesEditLayout.createSequentialGroup()
                        .addGroup(panelEmployeesEditLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(cmbEmployeeRole, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabelEmployeePassword, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtEmployeePassword, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabelEmployeeRole, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
        );

        panelEmployees.add(panelEmployeesEdit, new org.netbeans.lib.awtextra.AbsoluteConstraints(35, 20, 920, 280));

        jLabelSearchEmployee.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jLabelSearchEmployee.setText("Buscar:");
        panelEmployees.add(jLabelSearchEmployee, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 310, -1, 30));

        txtSearchEmployee.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        panelEmployees.add(txtSearchEmployee, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 310, 160, 30));

        tableEmployees.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Identificación", "Nombre", "Usuario", "Dirección", "Celular", "e-mail", "Rol"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, true, true
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPaneEmployees.setViewportView(tableEmployees);

        panelEmployees.add(jScrollPaneEmployees, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 350, 910, 130));

        jTabbedPane1.addTab("Empleados", panelEmployees);

        panelSuppliers.setBackground(new java.awt.Color(227, 218, 201));
        panelSuppliers.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        panelSuppliersEdit.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Suppliers", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Times New Roman", 1, 14))); // NOI18N

        jLabelSupplierName.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jLabelSupplierName.setText("Nombre:");

        jLabelSupplierAddress.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jLabelSupplierAddress.setText("Dirección:");

        jLabelSupplierPhone.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jLabelSupplierPhone.setText("Celular:");

        jLabelSupplierEmail.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jLabelSupplierEmail.setText("e-mail:");

        jLabelSupplierDescription.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jLabelSupplierDescription.setText("Descripcion:");

        jLabelSupplierCity.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jLabelSupplierCity.setText("Ciudad:");

        jLabelSupplierID.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jLabelSupplierID.setText("ID:");

        txtSupplierName.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        txtSupplierName.setEnabled(false);

        txtSupplierAddress.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N

        txtSupplierPhone.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N

        txtSupplierEmail.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N

        txtSupplierDescription.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N

        txtSupplierID.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        txtSupplierID.setEnabled(false);
        txtSupplierID.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtSupplierIDActionPerformed(evt);
            }
        });

        cmbSupplierCity.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        cmbSupplierCity.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Mexico City", "Monterrey", "Queretaro", "Morelia", "Durango" }));
        cmbSupplierCity.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

        btnSupplierRegister.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        btnSupplierRegister.setText("Registrar");
        btnSupplierRegister.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

        btnSupplierUpdate.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        btnSupplierUpdate.setText("Actualizar");
        btnSupplierUpdate.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

        btnSupplierDelete.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        btnSupplierDelete.setText("Borrar");
        btnSupplierDelete.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

        btnSupplierCancel.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        btnSupplierCancel.setText("Cancelar");
        btnSupplierCancel.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

        javax.swing.GroupLayout panelSuppliersEditLayout = new javax.swing.GroupLayout(panelSuppliersEdit);
        panelSuppliersEdit.setLayout(panelSuppliersEditLayout);
        panelSuppliersEditLayout.setHorizontalGroup(
            panelSuppliersEditLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelSuppliersEditLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(panelSuppliersEditLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabelSupplierAddress, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabelSupplierPhone)
                    .addComponent(jLabelSupplierEmail, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabelSupplierName, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 18, Short.MAX_VALUE)
                .addGroup(panelSuppliersEditLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelSuppliersEditLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                        .addComponent(txtSupplierPhone, javax.swing.GroupLayout.PREFERRED_SIZE, 165, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(txtSupplierAddress, javax.swing.GroupLayout.PREFERRED_SIZE, 165, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(txtSupplierName, javax.swing.GroupLayout.PREFERRED_SIZE, 165, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(txtSupplierEmail, javax.swing.GroupLayout.PREFERRED_SIZE, 165, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(105, 105, 105)
                .addGroup(panelSuppliersEditLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(panelSuppliersEditLayout.createSequentialGroup()
                        .addGroup(panelSuppliersEditLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jLabelSupplierID, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabelSupplierCity, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabelSupplierDescription, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(15, 15, 15)
                        .addGroup(panelSuppliersEditLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(panelSuppliersEditLayout.createSequentialGroup()
                                .addComponent(txtSupplierID, javax.swing.GroupLayout.PREFERRED_SIZE, 165, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(btnSupplierDelete, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelSuppliersEditLayout.createSequentialGroup()
                                .addComponent(cmbSupplierCity, javax.swing.GroupLayout.PREFERRED_SIZE, 165, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(btnSupplierUpdate, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelSuppliersEditLayout.createSequentialGroup()
                                .addComponent(txtSupplierDescription, javax.swing.GroupLayout.PREFERRED_SIZE, 165, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(108, 108, 108)
                                .addComponent(btnSupplierRegister, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addComponent(btnSupplierCancel, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(29, Short.MAX_VALUE))
        );
        panelSuppliersEditLayout.setVerticalGroup(
            panelSuppliersEditLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelSuppliersEditLayout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addGroup(panelSuppliersEditLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabelSupplierName, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabelSupplierDescription, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtSupplierName, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtSupplierDescription, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnSupplierRegister, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(30, 30, 30)
                .addGroup(panelSuppliersEditLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabelSupplierAddress, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabelSupplierCity, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtSupplierAddress, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cmbSupplierCity, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnSupplierUpdate, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(30, 30, 30)
                .addGroup(panelSuppliersEditLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabelSupplierPhone, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabelSupplierID, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtSupplierID, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtSupplierPhone, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnSupplierDelete, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(30, 30, 30)
                .addGroup(panelSuppliersEditLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabelSupplierEmail, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtSupplierEmail, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnSupplierCancel, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(20, Short.MAX_VALUE))
        );

        panelSuppliers.add(panelSuppliersEdit, new org.netbeans.lib.awtextra.AbsoluteConstraints(35, 20, 920, 270));

        jLabelSuppliersSearch.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jLabelSuppliersSearch.setText("Buscar:");
        panelSuppliers.add(jLabelSuppliersSearch, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 310, -1, 30));

        txtSuppliersSearch.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        panelSuppliers.add(txtSuppliersSearch, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 310, 160, 30));

        tableSuppliers.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        tableSuppliers.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Nombre", "Descripcion", "Dirección", "Celular", "e-mail", "Ciudad"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPaneSuppliers.setViewportView(tableSuppliers);

        panelSuppliers.add(jScrollPaneSuppliers, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 350, 910, 130));

        jTabbedPane1.addTab("Proveedores", panelSuppliers);

        panelCategory.setBackground(new java.awt.Color(227, 218, 201));
        panelCategory.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        panelCategoryEdit.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Categories", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Times New Roman", 1, 14))); // NOI18N

        jLabelCategoryID.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jLabelCategoryID.setText("ID:");

        jLabelCategoryName.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jLabelCategoryName.setText("Nombre:");

        txtCategoryID.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N

        txtCategoryName.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N

        btnCategoryRegister.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        btnCategoryRegister.setText("Registrar");
        btnCategoryRegister.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

        btnCategoryUpdate.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        btnCategoryUpdate.setText("Actualizar");
        btnCategoryUpdate.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

        btnCategoryDelete.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        btnCategoryDelete.setText("Borrar");
        btnCategoryDelete.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

        btn_cancel_category.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        btn_cancel_category.setText("Cancelar");
        btn_cancel_category.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btn_cancel_category.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_cancel_categoryActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout panelCategoryEditLayout = new javax.swing.GroupLayout(panelCategoryEdit);
        panelCategoryEdit.setLayout(panelCategoryEditLayout);
        panelCategoryEditLayout.setHorizontalGroup(
            panelCategoryEditLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelCategoryEditLayout.createSequentialGroup()
                .addGroup(panelCategoryEditLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, panelCategoryEditLayout.createSequentialGroup()
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnCategoryDelete, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(panelCategoryEditLayout.createSequentialGroup()
                        .addGap(20, 20, 20)
                        .addGroup(panelCategoryEditLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabelCategoryID)
                            .addComponent(jLabelCategoryName))
                        .addGap(15, 15, 15)
                        .addGroup(panelCategoryEditLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(panelCategoryEditLayout.createSequentialGroup()
                                .addComponent(txtCategoryName, javax.swing.GroupLayout.PREFERRED_SIZE, 165, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 91, Short.MAX_VALUE)
                                .addComponent(btnCategoryUpdate, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(panelCategoryEditLayout.createSequentialGroup()
                                .addComponent(txtCategoryID, javax.swing.GroupLayout.PREFERRED_SIZE, 165, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(btnCategoryRegister, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                .addGap(61, 61, 61))
            .addGroup(panelCategoryEditLayout.createSequentialGroup()
                .addGap(344, 344, 344)
                .addComponent(btn_cancel_category, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        panelCategoryEditLayout.setVerticalGroup(
            panelCategoryEditLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelCategoryEditLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(panelCategoryEditLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabelCategoryID, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtCategoryID, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnCategoryRegister, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(40, 40, 40)
                .addGroup(panelCategoryEditLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabelCategoryName, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtCategoryName, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnCategoryUpdate, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(29, 29, 29)
                .addComponent(btnCategoryDelete, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 29, Short.MAX_VALUE)
                .addComponent(btn_cancel_category, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        panelCategory.add(panelCategoryEdit, new org.netbeans.lib.awtextra.AbsoluteConstraints(35, 20, 520, 270));

        jLabelCategorySearch.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jLabelCategorySearch.setText("Buscar:");
        panelCategory.add(jLabelCategorySearch, new org.netbeans.lib.awtextra.AbsoluteConstraints(580, 20, -1, 30));

        txtCategorySearch.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        panelCategory.add(txtCategorySearch, new org.netbeans.lib.awtextra.AbsoluteConstraints(660, 20, 290, 30));

        tableCategory.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        tableCategory.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Nombre"
            }
        ));
        jScrollPaneCategory.setViewportView(tableCategory);

        panelCategory.add(jScrollPaneCategory, new org.netbeans.lib.awtextra.AbsoluteConstraints(580, 80, 370, 210));

        jTabbedPane1.addTab("Categorias", panelCategory);

        panelReports.setBackground(new java.awt.Color(227, 218, 201));
        panelReports.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabelPurchaseHistory.setFont(new java.awt.Font("Times New Roman", 1, 24)); // NOI18N
        jLabelPurchaseHistory.setText("Historial de compras");
        panelReports.add(jLabelPurchaseHistory, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 250, -1, -1));

        tableAllPurchases.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Factura", "Proveedor", "Compras totales", "Fecha de compras"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, true
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPaneReports.setViewportView(tableAllPurchases);

        panelReports.add(jScrollPaneReports, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 290, 930, 210));

        jLabel1.setFont(new java.awt.Font("Times New Roman", 1, 24)); // NOI18N
        jLabel1.setText("Ventas Completadas");
        panelReports.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 20, -1, -1));

        tableAllSales.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Factura de venta", "Cliente", "Empleado", "Total", "Fecha de venta"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setViewportView(tableAllSales);

        panelReports.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 60, 930, 180));

        jTabbedPane1.addTab("Reportes", panelReports);

        panelProfile.setBackground(new java.awt.Color(227, 218, 201));
        panelProfile.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        panelProfileEdit.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Edit Profile", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Times New Roman", 1, 14))); // NOI18N

        jLabelProfileIdentification.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jLabelProfileIdentification.setText("Identificacion:");

        jLabelProfileName.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jLabelProfileName.setText("Nombre:");

        jLabelProfielAddress.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jLabelProfielAddress.setText("Dirección:");

        jLabelProfielPhone.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jLabelProfielPhone.setText("Celular:");

        jLabelProfileEmail.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jLabelProfileEmail.setText("e-mail:");

        jLabelProfileNewPassword.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jLabelProfileNewPassword.setText("Nueva contraseña:");

        jLabelProfileConfirmPassword.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jLabelProfileConfirmPassword.setText("Confirmar:");

        txtProfileIdentification.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        txtProfileIdentification.setEnabled(false);

        txtProfileName.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        txtProfileName.setEnabled(false);

        txtProfileAddress.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        txtProfileAddress.setEnabled(false);

        txtProfilePhone.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        txtProfilePhone.setEnabled(false);

        txtProfileEmail.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        txtProfileEmail.setEnabled(false);

        txtProfileNewPassword.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N

        txtProfileConfirmPassword.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N

        jButton1.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jButton1.setText("Actualizar");
        jButton1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

        javax.swing.GroupLayout panelProfileEditLayout = new javax.swing.GroupLayout(panelProfileEdit);
        panelProfileEdit.setLayout(panelProfileEditLayout);
        panelProfileEditLayout.setHorizontalGroup(
            panelProfileEditLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelProfileEditLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(panelProfileEditLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelProfileEditLayout.createSequentialGroup()
                        .addGroup(panelProfileEditLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(panelProfileEditLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelProfileEditLayout.createSequentialGroup()
                                    .addComponent(jLabelProfileIdentification, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGap(15, 15, 15)
                                    .addComponent(txtProfileIdentification, javax.swing.GroupLayout.PREFERRED_SIZE, 165, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGap(6, 6, 6))
                                .addGroup(panelProfileEditLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, panelProfileEditLayout.createSequentialGroup()
                                        .addComponent(jLabelProfileName, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(15, 15, 15)
                                        .addComponent(txtProfileName, javax.swing.GroupLayout.PREFERRED_SIZE, 165, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(panelProfileEditLayout.createSequentialGroup()
                                        .addComponent(jLabelProfielAddress, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addComponent(txtProfileAddress, javax.swing.GroupLayout.PREFERRED_SIZE, 165, javax.swing.GroupLayout.PREFERRED_SIZE))))
                            .addGroup(panelProfileEditLayout.createSequentialGroup()
                                .addComponent(jLabelProfileEmail, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(txtProfileEmail, javax.swing.GroupLayout.PREFERRED_SIZE, 165, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGroup(panelProfileEditLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(panelProfileEditLayout.createSequentialGroup()
                                .addGroup(panelProfileEditLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(panelProfileEditLayout.createSequentialGroup()
                                        .addGap(60, 60, 60)
                                        .addComponent(jLabelProfileNewPassword, javax.swing.GroupLayout.PREFERRED_SIZE, 116, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelProfileEditLayout.createSequentialGroup()
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(jLabelProfileConfirmPassword, javax.swing.GroupLayout.PREFERRED_SIZE, 116, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addGap(15, 15, 15)
                                .addGroup(panelProfileEditLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(txtProfileConfirmPassword, javax.swing.GroupLayout.PREFERRED_SIZE, 165, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtProfileNewPassword, javax.swing.GroupLayout.PREFERRED_SIZE, 165, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGroup(panelProfileEditLayout.createSequentialGroup()
                                .addGap(118, 118, 118)
                                .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 188, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addGroup(panelProfileEditLayout.createSequentialGroup()
                        .addComponent(jLabelProfielPhone, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(txtProfilePhone, javax.swing.GroupLayout.PREFERRED_SIZE, 165, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(248, Short.MAX_VALUE))
        );
        panelProfileEditLayout.setVerticalGroup(
            panelProfileEditLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelProfileEditLayout.createSequentialGroup()
                .addGroup(panelProfileEditLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelProfileEditLayout.createSequentialGroup()
                        .addGap(20, 20, 20)
                        .addGroup(panelProfileEditLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabelProfileIdentification, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtProfileIdentification, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabelProfileNewPassword, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(30, 30, 30)
                        .addGroup(panelProfileEditLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtProfileName, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabelProfileName, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabelProfileConfirmPassword, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtProfileConfirmPassword, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(panelProfileEditLayout.createSequentialGroup()
                        .addGap(24, 24, 24)
                        .addComponent(txtProfileNewPassword, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(30, 30, 30)
                .addGroup(panelProfileEditLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabelProfielAddress, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtProfileAddress, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(30, 30, 30)
                .addGroup(panelProfileEditLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtProfilePhone, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabelProfielPhone, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(30, 30, 30)
                .addGroup(panelProfileEditLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtProfileEmail, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabelProfileEmail, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(104, 104, 104))
        );

        panelProfile.add(panelProfileEdit, new org.netbeans.lib.awtextra.AbsoluteConstraints(35, 20, 920, 390));

        jTabbedPane1.addTab("Perfil", panelProfile);

        getContentPane().add(jTabbedPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 100, 1010, 580));
        jTabbedPane1.getAccessibleContext().setAccessibleName("Productos");

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnLoginOutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLoginOutActionPerformed

        if (evt.getSource() == btnLoginOut) {
            dispose();
            LoginView login = new LoginView();
            login.setVisible(true);
        }

    }//GEN-LAST:event_btnLoginOutActionPerformed

    private void txtProductDescriptionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtProductDescriptionActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtProductDescriptionActionPerformed

    private void btnRegisterProductActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegisterProductActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnRegisterProductActionPerformed

    private void txtProductCodeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtProductCodeActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtProductCodeActionPerformed

    private void txtProductPriceActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtProductPriceActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtProductPriceActionPerformed

    private void cmbProductCategoryActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbProductCategoryActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cmbProductCategoryActionPerformed

    private void txtPurchasesTotalPayActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtPurchasesTotalPayActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtPurchasesTotalPayActionPerformed

    private void btnAddProductToBuyActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddProductToBuyActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnAddProductToBuyActionPerformed

    private void btnCustomerUpdateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCustomerUpdateActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnCustomerUpdateActionPerformed

    private void txtCustomerIdActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtCustomerIdActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtCustomerIdActionPerformed

    private void txtCustomerNameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtCustomerNameActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtCustomerNameActionPerformed

    private void txtEmployeePasswordActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtEmployeePasswordActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtEmployeePasswordActionPerformed

    private void btnCancelProductActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCancelProductActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnCancelProductActionPerformed

    private void txtSupplierIDActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtSupplierIDActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtSupplierIDActionPerformed

    private void txtSalesProductCodeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtSalesProductCodeActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtSalesProductCodeActionPerformed

    private void btnUpdateProductActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUpdateProductActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnUpdateProductActionPerformed

    private void btnEmployeeUpdateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEmployeeUpdateActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnEmployeeUpdateActionPerformed

    private void btnCustomerDeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCustomerDeleteActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnCustomerDeleteActionPerformed

    private void btnSalesAddActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSalesAddActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnSalesAddActionPerformed

    private void btn_cancel_categoryActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_cancel_categoryActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btn_cancel_categoryActionPerformed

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
        java.awt.EventQueue.invokeLater(() -> new SystemView().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    public javax.swing.JTable TableShopping;
    public javax.swing.JButton btnAddProductToBuy;
    private javax.swing.JButton btnCancelProduct;
    public javax.swing.JButton btnCategoryDelete;
    public javax.swing.JButton btnCategoryRegister;
    public javax.swing.JButton btnCategoryUpdate;
    public javax.swing.JButton btnConfirmPurchase;
    public javax.swing.JButton btnCustomerCancel;
    public javax.swing.JButton btnCustomerDelete;
    public javax.swing.JButton btnCustomerRegister;
    public javax.swing.JButton btnCustomerUpdate;
    private javax.swing.JButton btnDeleteProduct;
    public javax.swing.JButton btnEmployeeCancel;
    public javax.swing.JButton btnEmployeeDelete;
    public javax.swing.JButton btnEmployeeRegister;
    public javax.swing.JButton btnEmployeeUpdate;
    public javax.swing.JButton btnLoginOut;
    public javax.swing.JButton btnNewPurchase;
    private javax.swing.JButton btnRegisterProduct;
    public javax.swing.JButton btnRemovePurchase;
    public javax.swing.JButton btnSalesAdd;
    public javax.swing.JButton btnSalesBuy;
    public javax.swing.JButton btnSalesDelete;
    public javax.swing.JButton btnSalesNew;
    public javax.swing.JButton btnSupplierCancel;
    public javax.swing.JButton btnSupplierDelete;
    public javax.swing.JButton btnSupplierRegister;
    public javax.swing.JButton btnSupplierUpdate;
    private javax.swing.JButton btnUpdateProduct;
    private javax.swing.JButton btnUser;
    public javax.swing.JButton btn_cancel_category;
    public javax.swing.JComboBox<String> cmbEmployeeRole;
    public javax.swing.JComboBox<Object> cmbProductCategory;
    public javax.swing.JComboBox<String> cmbPurchaseSuppliers;
    public javax.swing.JComboBox<String> cmbSupplierCity;
    public javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel6CustomerName;
    public javax.swing.JLabel jLabelCategories;
    private javax.swing.JLabel jLabelCategory;
    private javax.swing.JLabel jLabelCategoryID;
    private javax.swing.JLabel jLabelCategoryName;
    private javax.swing.JLabel jLabelCategorySearch;
    private javax.swing.JLabel jLabelCode;
    private javax.swing.JLabel jLabelCustomerAddress;
    private javax.swing.JLabel jLabelCustomerEmail;
    private javax.swing.JLabel jLabelCustomerId;
    private javax.swing.JLabel jLabelCustomerPhoneNumber;
    public javax.swing.JLabel jLabelCustomers;
    private javax.swing.JLabel jLabelDescription;
    private javax.swing.JLabel jLabelEmployeeAddress;
    private javax.swing.JLabel jLabelEmployeeEmail;
    private javax.swing.JLabel jLabelEmployeeId;
    private javax.swing.JLabel jLabelEmployeeName;
    private javax.swing.JLabel jLabelEmployeePassword;
    private javax.swing.JLabel jLabelEmployeePhone;
    private javax.swing.JLabel jLabelEmployeeRole;
    private javax.swing.JLabel jLabelEmployeeUser;
    public javax.swing.JLabel jLabelEmployees;
    private javax.swing.JLabel jLabelID;
    private javax.swing.JLabel jLabelLogo;
    private javax.swing.JLabel jLabelName;
    private javax.swing.JLabel jLabelPrice;
    public javax.swing.JLabel jLabelProducts;
    private javax.swing.JLabel jLabelProfielAddress;
    private javax.swing.JLabel jLabelProfielPhone;
    private javax.swing.JLabel jLabelProfileConfirmPassword;
    private javax.swing.JLabel jLabelProfileEmail;
    private javax.swing.JLabel jLabelProfileIdentification;
    private javax.swing.JLabel jLabelProfileName;
    private javax.swing.JLabel jLabelProfileNewPassword;
    private javax.swing.JLabel jLabelPurchaseHistory;
    private javax.swing.JLabel jLabelPurchaseID;
    private javax.swing.JLabel jLabelPurchasePrice;
    private javax.swing.JLabel jLabelPurchaseSubtotal;
    private javax.swing.JLabel jLabelPurchaseTotalPay;
    public javax.swing.JLabel jLabelPurchases;
    private javax.swing.JLabel jLabelPurchasesProductCode;
    private javax.swing.JLabel jLabelPurchasesProductName;
    private javax.swing.JLabel jLabelPurchasesProductQuantity;
    private javax.swing.JLabel jLabelPurchasesSupplier;
    public javax.swing.JLabel jLabelReports;
    public javax.swing.JLabel jLabelSales;
    private javax.swing.JLabel jLabelSalesAmount;
    private javax.swing.JLabel jLabelSalesCustomerID;
    private javax.swing.JLabel jLabelSalesCustomerName;
    private javax.swing.JLabel jLabelSalesID;
    private javax.swing.JLabel jLabelSalesPrice;
    private javax.swing.JLabel jLabelSalesProductCode;
    private javax.swing.JLabel jLabelSalesProductName;
    private javax.swing.JLabel jLabelSalesQuantity;
    private javax.swing.JLabel jLabelSalesStock;
    private javax.swing.JLabel jLabelSalesSubtotal;
    private javax.swing.JLabel jLabelSearch;
    private javax.swing.JLabel jLabelSearchCustomers;
    private javax.swing.JLabel jLabelSearchEmployee;
    public javax.swing.JLabel jLabelSettings;
    private javax.swing.JLabel jLabelSupplierAddress;
    private javax.swing.JLabel jLabelSupplierCity;
    private javax.swing.JLabel jLabelSupplierDescription;
    private javax.swing.JLabel jLabelSupplierEmail;
    private javax.swing.JLabel jLabelSupplierID;
    private javax.swing.JLabel jLabelSupplierName;
    private javax.swing.JLabel jLabelSupplierPhone;
    public javax.swing.JLabel jLabelSuppliers;
    private javax.swing.JLabel jLabelSuppliersSearch;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel10;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPaneCategory;
    private javax.swing.JScrollPane jScrollPaneCustomers;
    private javax.swing.JScrollPane jScrollPaneEmployees;
    private javax.swing.JScrollPane jScrollPaneProducts;
    private javax.swing.JScrollPane jScrollPaneReports;
    private javax.swing.JScrollPane jScrollPaneShoppping;
    private javax.swing.JScrollPane jScrollPaneSuppliers;
    public javax.swing.JTabbedPane jTabbedPane1;
    private javax.swing.JTable jTable1;
    public javax.swing.JLabel label_name_employee;
    public javax.swing.JLabel label_name_rol;
    private javax.swing.JPanel panelBotones;
    public javax.swing.JPanel panelBtnCategories;
    public javax.swing.JPanel panelBtnCustomers;
    public javax.swing.JPanel panelBtnEmployees;
    public javax.swing.JPanel panelBtnProducts;
    public javax.swing.JPanel panelBtnPurchases;
    public javax.swing.JPanel panelBtnReports;
    public javax.swing.JPanel panelBtnSales;
    public javax.swing.JPanel panelBtnSettings;
    public javax.swing.JPanel panelBtnSuppliers;
    private javax.swing.JPanel panelCategory;
    private javax.swing.JPanel panelCategoryEdit;
    private javax.swing.JPanel panelCustomers;
    private javax.swing.JPanel panelEmployees;
    private javax.swing.JPanel panelEmployeesEdit;
    private javax.swing.JPanel panelLogo;
    private javax.swing.JPanel panelNewPurchases;
    private javax.swing.JPanel panelProducts;
    private javax.swing.JPanel panelProfile;
    private javax.swing.JPanel panelProfileEdit;
    private javax.swing.JPanel panelReports;
    private javax.swing.JPanel panelSales;
    private javax.swing.JPanel panelShopping;
    private javax.swing.JPanel panelSuperior;
    private javax.swing.JPanel panelSuppliers;
    private javax.swing.JPanel panelSuppliersEdit;
    public javax.swing.JTable tableAllPurchases;
    public javax.swing.JTable tableAllSales;
    public javax.swing.JTable tableCategory;
    public javax.swing.JTable tableCustomers;
    public javax.swing.JTable tableEmployees;
    public javax.swing.JTable tableProducts;
    public javax.swing.JScrollPane tableSales;
    public javax.swing.JTable tableSuppliers;
    public javax.swing.JTextField txtCategoryID;
    public javax.swing.JTextField txtCategoryName;
    public javax.swing.JTextField txtCategorySearch;
    public javax.swing.JTextField txtCustomerAddress;
    public javax.swing.JTextField txtCustomerId;
    public javax.swing.JTextField txtCustomerMail;
    public javax.swing.JTextField txtCustomerName;
    public javax.swing.JTextField txtCustomerPhone;
    public javax.swing.JTextField txtEmployeId;
    public javax.swing.JTextField txtEmployeeAddress;
    public javax.swing.JTextField txtEmployeeEmail;
    public javax.swing.JTextField txtEmployeeName;
    public javax.swing.JPasswordField txtEmployeePassword;
    public javax.swing.JTextField txtEmployeePhone;
    public javax.swing.JTextField txtEmployeeUser;
    public javax.swing.JTextField txtID;
    private javax.swing.JLabel txtPV;
    public javax.swing.JTextField txtProductCode;
    public javax.swing.JTextField txtProductDescription;
    public javax.swing.JTextField txtProductName;
    public javax.swing.JTextField txtProductPrice;
    public javax.swing.JTextField txtProfileAddress;
    public javax.swing.JPasswordField txtProfileConfirmPassword;
    public javax.swing.JTextField txtProfileEmail;
    public javax.swing.JTextField txtProfileIdentification;
    public javax.swing.JTextField txtProfileName;
    public javax.swing.JPasswordField txtProfileNewPassword;
    public javax.swing.JTextField txtProfilePhone;
    public javax.swing.JTextField txtPurchaseID;
    public javax.swing.JTextField txtPurchasePrice;
    public javax.swing.JTextField txtPurchaseProductCode;
    public javax.swing.JTextField txtPurchaseProductName;
    public javax.swing.JTextField txtPurchaseProductQuantity;
    public javax.swing.JTextField txtPurchaseSubtotal;
    public javax.swing.JTextField txtPurchasesTotalPay;
    public javax.swing.JTextField txtSalesAmount;
    public javax.swing.JTextField txtSalesCustomerID;
    public javax.swing.JTextField txtSalesCustomerName;
    public javax.swing.JTextField txtSalesID;
    public javax.swing.JTextField txtSalesPrice;
    public javax.swing.JTextField txtSalesProductCode;
    public javax.swing.JTextField txtSalesProductName;
    public javax.swing.JTextField txtSalesQuantity;
    public javax.swing.JTextField txtSalesStock;
    public javax.swing.JTextField txtSalesSubtotal;
    public javax.swing.JTextField txtSearchCustomer;
    public javax.swing.JTextField txtSearchEmployee;
    public javax.swing.JTextField txtSearchProduct;
    public javax.swing.JTextField txtSupplierAddress;
    public javax.swing.JTextField txtSupplierDescription;
    public javax.swing.JTextField txtSupplierEmail;
    public javax.swing.JTextField txtSupplierID;
    public javax.swing.JTextField txtSupplierName;
    public javax.swing.JTextField txtSupplierPhone;
    public javax.swing.JTextField txtSuppliersSearch;
    // End of variables declaration//GEN-END:variables
}
