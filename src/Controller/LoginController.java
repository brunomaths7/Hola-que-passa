    /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import Controller.Helper.LoginHelper;
import Model.DAO.UsuarioDAO;
import Model.Usuario;
import View.Login;
import View.MenuPrincipal;

/**
 *
 * @author bruno
 */
public class LoginController {
    private final Login view;
    private LoginHelper helper;
    
    public LoginController(Login view) { 
        this.view = view;
        this.helper = new LoginHelper(view);
        
    }
    
    public void entrarNoSistema(){
        
        //pegar um usuario da view
        
        Usuario usuario = helper.obterModelo();
        
        //pesquisar usuario no banco 
        UsuarioDAO usuarioDAO = new UsuarioDAO();
        Usuario usuarioAutenticado = usuarioDAO.selectPorNomeESenha(usuario);
        //se o usuario da view tiver o mesmo usuario e senha do usuario que veio do banco >> direcionar para o menu 
        // se não, mostrar uma mensagem ao usuario "usuario ou senha inválidos"
        if(usuarioAutenticado != null){
           MenuPrincipal menu = new MenuPrincipal();       
           menu.setVisible(true);
           this.view.dispose();
        } else {
            view.exibeMensagem("Usuario ou senha invalido");
            
        }
           
        
    }
    
    
    
    public void fizTarefa(){
        System.out.println("Busquei algo do banco de dados");
        
        this.view.exibeMensagem("Executei o fiz tarefa");
    }

  
}
