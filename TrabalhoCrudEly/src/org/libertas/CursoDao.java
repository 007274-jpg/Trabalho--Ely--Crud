package org.libertas;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.LinkedList;

public class CursoDao {

    public void inserir(Curso c) {

        Conexao con = new Conexao();

        try {

            String sql = "INSERT INTO cursos(nome,carga_horaria,modalidade,valor) VALUES (?,?,?,?)";

            PreparedStatement prep = con.getConexao().prepareStatement(sql);

            prep.setString(1, c.getNome());
            prep.setInt(2, c.getCarga_horaria());
            prep.setString(3, c.getModalidade());
            prep.setDouble(4, c.getValor());

            prep.execute();

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            con.desconecta();
        }

    }

    public LinkedList<Curso> listar() {

        Conexao con = new Conexao();

        LinkedList<Curso> lista = new LinkedList<Curso>();

        try {

            String sql = "SELECT * FROM cursos";

            Statement st = con.getConexao().createStatement();

            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {

                Curso c = new Curso();

                c.setId_curso(rs.getInt("id_curso"));
                c.setNome(rs.getString("nome"));
                c.setCarga_horaria(rs.getInt("carga_horaria"));
                c.setModalidade(rs.getString("modalidade"));
                c.setValor(rs.getDouble("valor"));

                lista.add(c);

            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            con.desconecta();
        }

        return lista;

    }

    public void atualizar(Curso c) {

        Conexao con = new Conexao();

        try {

            String sql = "UPDATE cursos SET nome=?, carga_horaria=?, modalidade=?, valor=? WHERE id_curso=?";

            PreparedStatement prep = con.getConexao().prepareStatement(sql);

            prep.setString(1, c.getNome());
            prep.setInt(2, c.getCarga_horaria());
            prep.setString(3, c.getModalidade());
            prep.setDouble(4, c.getValor());
            prep.setInt(5, c.getId_curso());

            prep.execute();

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            con.desconecta();
        }

    }

    public void excluir(int id) {

        Conexao con = new Conexao();

        try {

            String sql = "DELETE FROM cursos WHERE id_curso=?";

            PreparedStatement prep = con.getConexao().prepareStatement(sql);

            prep.setInt(1, id);

            prep.execute();

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            con.desconecta();
        }

    }

}