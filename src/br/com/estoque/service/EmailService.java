package br.com.estoque.service;

import java.util.List;
import java.util.Properties;
import javax.mail.Authenticator;
import javax.mail.Message;
import javax.mail.MessagingException;
import javax.mail.PasswordAuthentication;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;

import br.com.estoque.dao.UsuarioDao; 
import br.com.estoque.model.Toner;

public class EmailService {

    
    private final String meuEmail = "Seu email de disparo"; 
    private final String minhaSenha = "Sua senha de app";
    

    public void enviarAlerta(Toner toner) {
        
        
        UsuarioDao usuarioDao = new UsuarioDao();
        List<String> listaDestinatarios = usuarioDao.listarEmailsDestinatarios();
        
        
        if (listaDestinatarios.isEmpty()) {
            System.out.println("⚠️ Erro: Nenhum destinatário cadastrado na tabela tb_destinatario.");
            return;
        }

        
        Properties props = new Properties();
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.host", "smtp.gmail.com");
        props.put("mail.smtp.port", "587");

        Session session = Session.getInstance(props, new Authenticator() {
            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(meuEmail, minhaSenha);
            }
        });

        try {
            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress(meuEmail));
            
           
            String destinatariosUnidos = String.join(",", listaDestinatarios);
            
            
            message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(destinatariosUnidos));
            
            message.setSubject("⚠️ ALERTA DE ESTOQUE: " + toner.getNomeToner());
            
            String texto = "O sistema identificou estoque baixo!\n\n"
                         + "Produto: " + toner.getNomeToner() + "\n"
                         + "Setor: " + toner.getSetorImpressora() + "\n"
                         + "Quantidade Atual: " + toner.getQuantidade() + "\n"
                         + "Mínimo Ideal: " + toner.getMediaEstoque();
            
            message.setText(texto);

            Transport.send(message);
            
            
        } catch (MessagingException e) {
            System.out.println("❌ Erro ao enviar e-mail: " + e.getMessage());
            e.printStackTrace();
        }
    }
}