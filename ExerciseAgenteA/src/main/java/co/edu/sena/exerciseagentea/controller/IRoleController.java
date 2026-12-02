/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package co.edu.sena.exerciseagentea.controller;

import co.edu.sena.exerciseagentea.model.Role;
import co.edu.sena.exerciseagentea.model.Shed;
import java.util.List;

/**
 * objetivo:controlador de rol
 * @author gilib
 * fecha: 22/10/2026
 */
public interface IRoleController {
    public Role find(int id) throws Exception;
    public List<Role> findAll() throws Exception;
}
