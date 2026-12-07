/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author jhoel
 */
import java.sql.Statement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class EmpleadosDAO {

    Conexion conexion = new Conexion();

    public boolean guardarEmpleado(Empleados emp) {

        String sql =
        "INSERT INTO empleados(nombre, documento, area, cargo, salario, fecha_ingreso) VALUES(?,?,?,?,?,?)";

        try {

            Connection con = conexion.conectar();

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, emp.getNombre());
            ps.setInt(2, emp.getDocumento());
            ps.setString(3, emp.getArea());
            ps.setString(4, emp.getCargo());
            ps.setDouble(5, emp.getSalario());
            ps.setString(6, emp.getFechaI());

            ps.executeUpdate();

            return true;

        } catch (Exception e) {

            System.out.println(e.getMessage());

            return false;
        }
    }
    
    public boolean eliminarEmpleado(int documento) {

    String sql = "DELETE FROM empleados WHERE documento = ?";

    try {

        Connection con = conexion.conectar();

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, documento);

        ps.executeUpdate();

        return true;

    } catch (Exception e) {

        System.out.println(e.getMessage());

        return false;
    }
    }
    
    public boolean eliminarTodos() {

    String sql = "DELETE FROM empleados";

    try {

        Connection con = conexion.conectar();

        PreparedStatement ps = con.prepareStatement(sql);

        ps.executeUpdate();

        return true;

    } catch (Exception e) {

        System.out.println(e.getMessage());

        return false;
    }
    }
    
    public ArrayList<Empleados> listarEmpleados() {

    ArrayList<Empleados> lista = new ArrayList<>();

    try {

        Connection con = conexion.conectar();

        Statement st = con.createStatement();

        ResultSet rs = st.executeQuery("SELECT * FROM empleados");

        while (rs.next()) {

            Empleados emp = new Empleados();

            emp.setNombre(rs.getString("nombre"));
            emp.setDocumento(rs.getInt("documento"));
            emp.setArea(rs.getString("area"));
            emp.setCargo(rs.getString("cargo"));
            emp.setSalario(rs.getDouble("salario"));
            emp.setFechaI(rs.getString("fecha_ingreso"));

            lista.add(emp);
        }

    } catch (Exception e) {

        System.out.println(e.getMessage());
    }

    return lista;
    }
}