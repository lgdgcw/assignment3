import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class PetRepository {

    // CREATE
    public static void addPet(Pet pet) {
        String sql = "INSERT INTO pets(name, type, age, adopted) VALUES (?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, pet.getName());
            ps.setString(2, pet.getType());
            ps.setInt(3, pet.getAge());
            ps.setBoolean(4, pet.isAdopted());
            ps.executeUpdate();
            System.out.println("Pet added");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // READ
    public static void getAllPets() {
        String sql = "SELECT * FROM pets";
        try (Connection conn = DBConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") + " | " +
                                rs.getString("name") + " | " +
                                rs.getString("type") + " | " +
                                rs.getInt("age") + " | " +
                                rs.getBoolean("adopted")
                );
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // UPDATE
    public static void adoptPet(int id) {
        String sql = "UPDATE pets SET adopted = true WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
            System.out.println("Pet adopted");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // DELETE
    public static void deletePet(int id) {
        String sql = "DELETE FROM pets WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
            System.out.println("Pet deleted");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
