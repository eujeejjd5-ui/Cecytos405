package interfaces;

import java.awt.EventQueue;
import java.awt.Image;
import java.awt.Toolkit;

import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableModel;
import entidades.DetalleVentas;
import entidades.Productos;
import entidades.Ventas;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.Locale;
import java.awt.event.ActionEvent;
import javax.swing.JTextField;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import java.text.NumberFormat;
import javax.swing.Timer;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.awt.Color;

public class PantallaVentas {

	private JFrame frmSistemaCecyPos;
	PantallaProductos pp=new PantallaProductos();
	Cobro C = new Cobro();
	private JButton btnProductos;
	private JButton btnSalir;
	private JButton btnAgregarProducto;
	private JButton btnBuscarProducto;
	private JScrollPane scrollPane;
	private JLabel lblTotal;
	private JLabel lblMxn;
	private JButton btnCobrar;
	private JTable table;
    String codigoBarras="";
    double total = 0.0;
    ArrayList<DetalleVentas> detalleVenta = new ArrayList<DetalleVentas>();
    Productos p = new Productos();
	DefaultTableModel model = new DefaultTableModel();
	private JTextField txtCodigoBarras;
	private int id_producto;
	private JLabel lblNombreCliente;
	private JTextField txtNombreCliente;
	
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					PantallaVentas window = new PantallaVentas();
					window.frmSistemaCecyPos.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	
	public PantallaVentas() {
		initialize();
	}

	
	private void initialize() {
		frmSistemaCecyPos = new JFrame();
		frmSistemaCecyPos.getContentPane().setFont(new Font("Microsoft YaHei UI", Font.PLAIN, 13));
		frmSistemaCecyPos.setIconImage(
				Toolkit.getDefaultToolkit().getImage(PantallaVentas.class.getResource("/img/Tienda.png")));
		frmSistemaCecyPos.setTitle("SISTEMA CECY POS 2026");
		frmSistemaCecyPos.setBounds(100, 100, 953, 598);
		frmSistemaCecyPos.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frmSistemaCecyPos.setLocationRelativeTo(null);
		frmSistemaCecyPos.getContentPane().setLayout(null);
		
		btnProductos = new JButton("Productos");
		btnProductos.setFont(new Font("Century", Font.BOLD, 14));
		btnProductos.setIcon(redimensionar (50, 50, "/img/Productos.png"));
		btnProductos.setVerticalTextPosition(SwingConstants.BOTTOM);
		btnProductos.setHorizontalTextPosition(SwingConstants.CENTER);
		btnProductos.setVerticalAlignment (SwingConstants.CENTER);
		btnProductos.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			pp.frmGestionProductos.setVisible(true)	;
				
			}
		});
		btnProductos.setBounds(683, 10, 118, 65);
		frmSistemaCecyPos.getContentPane().add(btnProductos);
		
		btnSalir = new JButton("Salir");
		btnSalir.setFont(new Font("Century", Font.BOLD, 14));
		btnSalir.setIcon(redimensionar (50,50 , "/img/Salir.png"));
		btnSalir.setVerticalTextPosition(SwingConstants.BOTTOM);
		btnSalir.setHorizontalTextPosition(SwingConstants.CENTER);
		btnSalir.setVerticalAlignment (SwingConstants.CENTER);
		btnSalir.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(JOptionPane.showConfirmDialog(null, "Estas seguro de salir","Salir",JOptionPane.YES_NO_OPTION)==0) {
					JOptionPane.showMessageDialog(null,"ADIOS");
					System.exit(0);
				}
				
			}
		});
		btnSalir.setBounds(811, 10, 118, 65);
		frmSistemaCecyPos.getContentPane().add(btnSalir);
		
		txtCodigoBarras = new JTextField();
		txtCodigoBarras.setBounds(171, 88, 370, 40);
		frmSistemaCecyPos.getContentPane().add(txtCodigoBarras);
		txtCodigoBarras.setColumns(10);
		
		JLabel lblCodigoBarras = new JLabel("Codigo de Barras:");
		lblCodigoBarras.setFont(new Font("Century", Font.BOLD, 14));
		lblCodigoBarras.setBounds(20, 88, 141, 40);
		frmSistemaCecyPos.getContentPane().add(lblCodigoBarras);
		
		btnAgregarProducto = new JButton("Agregar Producto");
		btnAgregarProducto.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				agregarProducto();
			}	    
		});
		btnAgregarProducto.setIcon(redimensionar (25, 25, "/img/Agregar.png"));
		btnAgregarProducto.setHorizontalTextPosition(SwingConstants.RIGHT);
		btnAgregarProducto.setHorizontalAlignment(SwingConstants.CENTER);
		btnAgregarProducto.setVerticalTextPosition(SwingConstants.CENTER);
		btnAgregarProducto.setVerticalAlignment(SwingConstants.CENTER);
		btnAgregarProducto.setFont(new Font("Century", Font.BOLD, 14));
		btnAgregarProducto.setBounds(549, 88, 167, 40);
		frmSistemaCecyPos.getContentPane().add(btnAgregarProducto);
		
		btnBuscarProducto = new JButton("Buscar Producto");
		btnBuscarProducto.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				for (Productos p : pp.listaProductos) {
			        if (p.getIdProducto() == id_producto) {
			           
			        }
			    }
			    return ;
			}

			public void incrementaCantidad(int idProducto) {
			    int index = -1;
			    for (int i = 0; i < detalleVenta.size(); i++) {
			        if (idProducto == detalleVenta.get(i).getIdProducto()) {
			            index = i;
			        }
			    }
			    detalleVenta.get(index).setCantidad(
			        detalleVenta.get(index).getCantidad() + 1
			    );
			}

			public boolean siEsta(int idProducto) {
			    boolean si = false;
			    for (DetalleVentas d : detalleVenta) {
			        if (d.getIdProducto() == idProducto) {
			            return true;
			        }
			    }
			    return false;
			}

			public static String aMoneda(double cantidad) {
			    Locale localeMexico = new Locale("es", "MX");
			    NumberFormat formatoMoneda = NumberFormat.getCurrencyInstance(localeMexico);
			    return formatoMoneda.format(cantidad);
			
			}
		});
		btnBuscarProducto.setIcon(redimensionar (25, 25, "/img/Buscar_producto.png"));
		btnBuscarProducto.setHorizontalTextPosition(SwingConstants.RIGHT);
		btnBuscarProducto.setHorizontalAlignment(SwingConstants.CENTER);
		btnBuscarProducto.setVerticalTextPosition(SwingConstants.CENTER);
		btnBuscarProducto.setVerticalAlignment(SwingConstants.CENTER);
		btnBuscarProducto.setFont(new Font("Century", Font.BOLD, 14));
		btnBuscarProducto.setBounds(726, 88, 167, 40);
		frmSistemaCecyPos.getContentPane().add(btnBuscarProducto);
		
		scrollPane = new JScrollPane();
		scrollPane.addKeyListener(new KeyAdapter() {
			@Override
			public void keyPressed(KeyEvent e) {
			}
		});
		scrollPane.setBounds(30, 139, 887, 240);
		frmSistemaCecyPos.getContentPane().add(scrollPane);
		
		table = new JTable();
		table.addKeyListener(new KeyAdapter() {
			@Override
			public void keyPressed(KeyEvent e) {
				int fila = table.getSelectedRow();
				if (fila != -1) {

				    if (e.getKeyCode() == KeyEvent.VK_PLUS ||  e.getKeyCode() == KeyEvent.VK_ADD) {
				    	cambiarCantidad(fila,1);

				        
				    } else if (e.getKeyCode() == KeyEvent.VK_MINUS ||  e.getKeyCode() == KeyEvent.VK_SUBTRACT) {
				    	cambiarCantidad(fila,-1);

				    }
				}
			}
		});
		txtCodigoBarras.addKeyListener(new KeyAdapter() {
			@Override
			public void keyPressed(KeyEvent e) {
				if (e.getKeyCode() == KeyEvent.VK_ENTER) {
					agregarProducto();
				}
			}
		});

		model.addColumn("CODIGO DE BARRAS");
		model.addColumn("NOMBRE");
		model.addColumn("PRECIO");
		model.addColumn("STOCK");
		model.addColumn("TOTAL");
		table.setModel(model);
		table.setDefaultEditor(Object.class , null);
		scrollPane.setViewportView(table);
		
		lblTotal = new JLabel("Total");
		lblTotal.setFont(new Font("Century", Font.BOLD, 25));
		lblTotal.setBounds(657, 413, 108, 40);
		frmSistemaCecyPos.getContentPane().add(lblTotal);
		
		lblMxn = new JLabel("$0.0 MXN");
		lblMxn.setHorizontalAlignment(SwingConstants.RIGHT);
		lblMxn.setFont(new Font("Century", Font.PLAIN, 25));
		lblMxn.setBounds(753, 415, 154, 40);
		frmSistemaCecyPos.getContentPane().add(lblMxn);
		
		btnCobrar = new JButton("Cobrar");
		btnCobrar.setBackground(new Color(240, 240, 240));
		btnCobrar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(total>0  && detalleVenta.size()>0) {
				C.setTotal(total);
				C.lblTotalPagar.setText(aMoneda(total));
				C.frmCobrar.setVisible(true)	;
				C.txtMonto.setRequestFocusEnabled(true);
				C.setVentas(PantallaVentas.this);
			}else {mensaje("NO HAS INGRESADO PRODUCTOS","ERROR");

			}
			}
		});
		btnCobrar.setIcon(redimensionar (32, 32, "/img/Cobrar.png"));
		btnCobrar.setVerticalTextPosition(SwingConstants.BOTTOM);
		btnCobrar.setHorizontalTextPosition(SwingConstants.CENTER);
		btnCobrar.setVerticalAlignment (SwingConstants.CENTER);
		btnCobrar.setFont(new Font("Century", Font.BOLD, 14));
		btnCobrar.setBounds(646, 474, 108, 56);
		frmSistemaCecyPos.getContentPane().add(btnCobrar);
		
		JLabel lblFechaHora = new JLabel("");
		lblFechaHora.setFont(new Font("Century", Font.BOLD, 14));
		lblFechaHora.setBounds(444, 10, 229, 21);
		frmSistemaCecyPos.getContentPane().add(lblFechaHora);
		
		lblNombreCliente = new JLabel("Cliente:");
		lblNombreCliente.setFont(new Font("Century", Font.BOLD, 14));
		lblNombreCliente.setBounds(20, 35, 108, 40);
		frmSistemaCecyPos.getContentPane().add(lblNombreCliente);
		
		txtNombreCliente = new JTextField();
		txtNombreCliente.setColumns(10);
		txtNombreCliente.setBounds(125, 41, 406, 21);
		frmSistemaCecyPos.getContentPane().add(txtNombreCliente);
		SimpleDateFormat formato = new SimpleDateFormat("EEEE dd/MM/yyyy HH:mm:ss", new Locale("es", "MX"));

		Timer timer = new Timer(1000, new ActionListener() {
		    @Override
		    public void actionPerformed(ActionEvent e) {
		        LocalDateTime ahora = LocalDateTime.now();
		        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy - HH:mm:ss");
		        String fechaHoraFormateada = ahora.format(formatter);
		        lblFechaHora.setText(fechaHoraFormateada);
		    }
		});
		timer.start();
	}
	public void cambiarCantidad(int index, int incremento) {
	    if (incremento == -1) {
	        if (detalleVenta.get(index).getCantidad() == 1) {
	            int op = JOptionPane.showConfirmDialog(null, "Estas seguro de eliminar producto?");
	            if (op == 0) {
	                detalleVenta.remove(index);
	            }
	        } else {
	            detalleVenta.get(index).setCantidad(
	                detalleVenta.get(index).getCantidad() - 1
	            );
	        }
	    } else {
	        if ((detalleVenta.get(index).getCantidad() + 1) >
	            buscarProducto(detalleVenta.get(index).getIdProducto()).getStock()) {

	            mensaje("YA NO SE PUEDE AGREGAR MAS CANTIDAD", "ERROR");
	        } else {
	            detalleVenta.get(index).setCantidad(
	                detalleVenta.get(index).getCantidad() + 1
	            );
	        }
	    }

	    actualizarDetalleVentas();
	    table.setRowSelectionInterval(index,index); 
	    table.scrollRectToVisible(table.getCellRect(index, 0, true));
	    table.requestFocusInWindow();
	}
	public void actualizarDetalleVentas() {
	    while (model.getRowCount() > 0) {
	        model.removeRow(0);
	    }

	    total = 0;

	    for (DetalleVentas d : detalleVenta) {
	        Productos p = buscarProducto(d.getIdProducto());

	        model.addRow(new Object[] {
	            p.getCodigoBarras(),
	            p.getNombre(),
	            p.getPrecioVenta(),
	            d.getCantidad(),
	            (p.getPrecioVenta() * d.getCantidad())
	        });

	        total += (p.getPrecioVenta() * d.getCantidad());
	    }

	    table.setModel(model);
	    lblMxn.setText("" + aMoneda(total));
	}

	public void agregarProducto() {

	    codigoBarras = txtCodigoBarras.getText();
	    
	    if (codigoBarras.length() == 0) {
	    	mensaje("NO HAS INGRESADO CODIGO DE BARRAS", "ERROR");
	        return;
	    }

	    int id = -1;

	    for (Productos p : pp.listaProductos) {

	        if (p.getCodigoBarras().equals(codigoBarras)) {

	            id = p.getIdProducto();
	        }
	    }

	    if (id == -1) {
	    	mensaje("NO EXISTE PRODUCTO", "ERROR");

	        return;
	    }

	    if (!siEsta(id)) {
	    	
           if(buscarProducto(id).getStock()> 0) {
	        detalleVenta.add(new DetalleVentas(id, 1));
	    } else {
	    	mensaje("PRODUCTO SIN STOCK", "ERROR");
	    }
	    }else {
	        incrementaCantidad(id);
	    }

	    while (model.getRowCount() > 0) {
	        model.removeRow(0);
	    }

	    total = 0;

	    for (DetalleVentas d : detalleVenta) {
	       
	        Productos p = buscarProducto(d.getIdProducto());

	        model.addRow(new Object[]{   p.getCodigoBarras(),p.getNombre(), p.getPrecioVenta(), d.getCantidad(),
	        		(p.getPrecioVenta() * d.getCantidad())  });

	        total += (p.getPrecioVenta() * d.getCantidad());
	    }

	    table.setModel(model);

	    lblMxn.setText("" + aMoneda(total));
	}

	public Productos buscarProducto(int idProducto) {

	    for (Productos p : pp.listaProductos) {

	        if (p.getIdProducto() == idProducto) {

	            return p;
	        }
	    }
	    return null;
	}

	public void incrementaCantidad(int idProducto) {

	    for (DetalleVentas d : detalleVenta) {
	    	if(idProducto == d.getIdProducto()){
	    		if((d.getCantidad()+1)>buscarProducto(idProducto).getStock()){
	    			mensaje("YA NO SE PUEDE AGREGAR MAS CANTIDAD" + "", "ERROR");
	    		}else {
	    			
             d.setCantidad(d.getCantidad()+1);		
	    		}
		}	   
	}
	}
	public boolean siEsta(int idProducto) {

	    for (DetalleVentas d : detalleVenta) {

	        if (d.getIdProducto() == idProducto) {

	            return true;
	        }
	    }

	    return false;
	}

	public static String aMoneda(double cantidad) {

	    Locale localeMexico = new Locale("es", "MX");

	    NumberFormat formatoMoneda = NumberFormat.getCurrencyInstance(localeMexico);

	    return formatoMoneda.format(cantidad);
	} 
	public void mensaje(String msj, String titulo) {
		 JOptionPane.showMessageDialog( null,msj,titulo,JOptionPane.QUESTION_MESSAGE,
			        redimensionar(32, 32, "/img/Rexy.png")
			        );
	}
	public void guardarVenta() {
		
		Ventas v= new Ventas(txtNombreCliente.getText(),"EFECTIVO", total);
		int idVenta = v.insertarVenta();
		System.out.println("ID VENTA: "+idVenta);
		for (DetalleVentas d : detalleVenta) {
			d.setIdVenta(idVenta);
			d.insertarDetalleVenta();
		}
		
		pp.cargarProductos();
		txtCodigoBarras.setText("");
		txtNombreCliente.setText("");
		lblMxn.setText(aMoneda(0));
		while (model.getRowCount()>0)
			model.removeRow(0);
		detalleVenta.clear();
		table.setModel(model);
		
	}
	public ImageIcon redimensionar(int w, int h, String ruta) {
		ImageIcon icono=new ImageIcon(PantallaVentas.class.getResource(ruta));
		Image imagenOriginal = icono.getImage();
		Image imagenEscalada = imagenOriginal.getScaledInstance(w, h, Image.SCALE_SMOOTH);
		ImageIcon iconRedimensionado = new ImageIcon(imagenEscalada);
		return iconRedimensionado;
	}
}