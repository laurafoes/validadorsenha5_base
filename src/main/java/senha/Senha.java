package senha;

public class Senha {

    private String senha;

    /**
     * Construtor sem argumento.
     */
    public Senha() {
        this("");
    }

    /**
     * Construtor com argumento.
     *
     * @param senha Um senha.     
     */
    public Senha(String senha) {
        setSenha(senha);
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    /**
     * Verifica se o senha é válida.
     *
     * @return Um lógico se é ou não uma senha válida.
     */
    public boolean eValida() {   
        // if senha lenght = 8;
        if (this.senha == null || this.senha.length()<8){
                return false;
        }
        
        // if contém caractere maiusculo;
        else if (!this.senha.matches(".*[A-Z].*")) {
            return false;
        }
        
        // if contem um numero;
        else if (!this.senha.matches(".*[0-9].*")) {
            return false;
        }
        
        // if contem caractere especial;
        else if (!this.senha.matches(".*[!@#$%^&*()_+\\-={}\\[\\]|;:'\",.<>/?].*")) {
            return false;
        }
    
        return true;
    }   
 }
