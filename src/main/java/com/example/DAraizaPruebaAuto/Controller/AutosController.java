/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.DAraizaPruebaAuto.Controller;
import org.springframework.ui.Model;
import com.example.DAraizaPruebaAuto.DAO.AutomovilDAOImplementation;
import com.example.DAraizaPruebaAuto.ML.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

/**
 *
 * @author digis
 */

@Controller
@RequestMapping("GetAll")
public class AutosController {
    
    @Autowired
    private AutomovilDAOImplementation automovilDAOImplementation;
    
    @GetMapping
    public String Autos(Model model){
        Result result = new Result();
        
        result = automovilDAOImplementation.GetAll();
        model.addAttribute("agencia", result.objects);
       
        
        return ("GetAll");
    }
    
}
