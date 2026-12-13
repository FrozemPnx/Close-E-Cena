/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Persistencia;

import java.io.Serializable;
import Gerenciamento.*;
/**
 *
 * @author Khali
 */
public class DadosSistema implements Serializable {

    private GerenciadorClientes gc = new GerenciadorClientes();
    private GerenciadorEquipamentos ge = new GerenciadorEquipamentos();
    private GerenciadorLocacoes gl = new GerenciadorLocacoes();

    public GerenciadorClientes getClientes() {
        return gc;
    }

    public GerenciadorEquipamentos getEquipamentos() {
        return ge;
    }

    public GerenciadorLocacoes getLocacoes() {
        return gl;
    }
}
