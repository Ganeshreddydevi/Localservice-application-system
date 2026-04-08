package localservice.pack;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class LocalServiceDao {

    @Autowired
    JdbcTemplate jdbcTemplate;

    public List<LocalService> getAllServices(){

        String sql = "SELECT * FROM localservice";

        return jdbcTemplate.query(sql, (rs,rowNum)->{

            LocalService s = new LocalService();

            s.setId(rs.getInt("id"));
            s.setName(rs.getString("name"));
            s.setCategory(rs.getString("category"));
            s.setLocation(rs.getString("location"));
            s.setPhone(rs.getString("phone"));
            s.setDescription(rs.getString("description"));

            return s;

        });
    }

    public int saveService(LocalService s){

        String sql="INSERT INTO localservice(name,category,location,phone,description) VALUES(?,?,?,?,?)";

        return jdbcTemplate.update(sql,
                s.getName(),
                s.getCategory(),
                s.getLocation(),
                s.getPhone(),
                s.getDescription());
    }

    public LocalService getServiceById(int id){

        String sql="SELECT * FROM localservice WHERE id=?";

        return jdbcTemplate.queryForObject(sql,new Object[]{id},(rs,rowNum)->{

            LocalService s=new LocalService();

            s.setId(rs.getInt("id"));
            s.setName(rs.getString("name"));
            s.setCategory(rs.getString("category"));
            s.setLocation(rs.getString("location"));
            s.setPhone(rs.getString("phone"));
            s.setDescription(rs.getString("description"));

            return s;
        });
    }

    public int updateService(LocalService s){

        String sql="UPDATE localservice SET name=?,category=?,location=?,phone=?,description=? WHERE id=?";

        return jdbcTemplate.update(sql,
                s.getName(),
                s.getCategory(),
                s.getLocation(),
                s.getPhone(),
                s.getDescription(),
                s.getId());
    }

    public int deleteService(int id){

        String sql="DELETE FROM localservice WHERE id=?";

        return jdbcTemplate.update(sql,id);
    }
    
    
    
    public List<LocalService> searchService(String category,String location){

    	String sql="SELECT * FROM localservice WHERE category LIKE ? OR location LIKE ?";

    	return jdbcTemplate.query(sql,
    	new Object[]{"%"+category+"%","%"+location+"%"},
    	(rs,rowNum)->{

    	LocalService s=new LocalService();

    	s.setId(rs.getInt("id"));
    	s.setName(rs.getString("name"));
    	s.setCategory(rs.getString("category"));
    	s.setLocation(rs.getString("location"));
    	s.setPhone(rs.getString("phone"));
    	s.setDescription(rs.getString("description"));

    	return s;

    	});

    	}
}
