package com.talenthub;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class Database
{
    public static final String URL = "jdbc:mysql://localhost:3306/talenthub";
    private static final String USER = "root";
    private static final String PASSWORD = "0311092224Ivy!"; 
    
	public Connection Connect() throws SQLException
	{
		return DriverManager.getConnection(URL, USER, PASSWORD);
	}
	
	public boolean Registriraj(String ime, String prezime, String email, String lozinka, String vjestine)
	{
        String sql = "INSERT INTO freelancer (ime, prezime, email, lozinka, vjestine) VALUES (?, ?, ?, ?, ?)";
        
        try (Connection conn = Connect(); 
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, ime);
            stmt.setString(2, prezime);
            stmt.setString(3, email);
            stmt.setString(4, lozinka);
            stmt.setString(5, vjestine);
            
            int rowsInserted = stmt.executeUpdate();
            return rowsInserted > 0; // true ako je uspješno unesen
            
        } catch (SQLException e) {
            e.printStackTrace(); 
            return false;
        }
	}
	
   public boolean Prijava(String email, String lozinka) 
   {
        String sql = "SELECT * FROM freelancer WHERE email = ? AND lozinka = ?";
        
        try (Connection conn = Connect(); 
             PreparedStatement stmt = conn.prepareStatement(sql))
        {
            
            stmt.setString(1, email);
            stmt.setString(2, lozinka);
            
            try (ResultSet rs = stmt.executeQuery())
            {
                if (rs.next())
                {
                  
                    return true;
                }
            }
            
        } catch (SQLException e) 
        {
            e.printStackTrace();
        }
        return false;
    }
   
   public List<Freelancer> Pretrazi(String keyword) {
	    List<Freelancer> freelanceri = new ArrayList<>();
	    String sql = "SELECT * FROM freelancer WHERE ime LIKE ? OR prezime LIKE ? OR vjestine LIKE ?";
	    
	    try (Connection conn = Connect();
	         PreparedStatement stmt = conn.prepareStatement(sql)) {
	        
	        String likePattern = "%" + keyword + "%";
	        stmt.setString(1, likePattern);
	        stmt.setString(2, likePattern);
	        stmt.setString(3, likePattern);

	        try (ResultSet rs = stmt.executeQuery()) {
	            while (rs.next()) {
	                Freelancer f = new Freelancer(
	                        rs.getInt("id"),
	                        rs.getString("ime"),
	                        rs.getString("prezime"),
	                        rs.getString("email"),
	                        rs.getString("lozinka"),
	                        rs.getString("vjestine")
	                );
	                freelanceri.add(f);
	            }
	        }

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	    return freelanceri;
	}


}
