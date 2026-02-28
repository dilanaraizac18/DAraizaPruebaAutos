/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.DAraizaPruebaAuto.DAO;

import com.example.DAraizaPruebaAuto.ML.Agencia;
import com.example.DAraizaPruebaAuto.ML.Automovil;
import com.example.DAraizaPruebaAuto.ML.Result;
import java.sql.ResultSet;
import java.util.ArrayList;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.CallableStatementCallback;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

/**
 *
 * @author digis
 */
@Repository
public class AutomovilDAOImplementation implements IAutomovil{

    @Autowired
    private JdbcTemplate jdbcTemplace;
    @Override
    public Result GetAll() {
        Result result = new Result();
        
        try{
            jdbcTemplace.execute("{CALL AutosAgenciaGetAllSP(?)}", (CallableStatementCallback<Boolean> ) callableStatement->{
                    callableStatement.registerOutParameter(1, java.sql.Types.REF_CURSOR);
                    callableStatement.execute();
                    
                    ResultSet resultSet = (ResultSet) callableStatement.getObject(1);
                    
                    
                    result.objects = new ArrayList<>();
                    
                    while(resultSet.next()){
                        Agencia agencia = new Agencia();
                        

                    int idAgencia = resultSet.getInt("idAgencia");
                    agencia.setNombreAgencia(resultSet.getString("NombreAgencia"));
                    agencia.setUbicacion(resultSet.getString("Ubicacion"));
                    agencia.setCorreo(resultSet.getString("Correo"));
                    agencia.setNumeroTelefonico(resultSet.getString("NumeroTelefonico"));
                    
                    
                    
                    Automovil auto = new Automovil();
                   agencia.automovil = new Automovil();
                   agencia.automovil.setIdAuto(resultSet.getInt("idAuto"));
                   agencia.automovil.setNombreModelo(resultSet.getString("NombreModelo"));
                   agencia.automovil.setMarca(resultSet.getString("Marca"));
                    
//                        ((Agencia) (result.objects.get(result.objects.size()))).Automoviles.add(auto);
                    
                        result.objects.add(agencia);
            
                    }
            
                    return true;
            });
           
        }catch(Exception ex){
            result.correct = false;
            result.errorMessage = ex.getLocalizedMessage();
            result.ex = ex;
        }
        
        
        
        return result;
    }
    
}
