/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.Texto to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package xml_mf;

import command_xml.init;
import form.*;
import model.*;
import file.*;

import form.pag2;
import static form.pag2.*;

import java.awt.Font;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Arrays;
import java.util.List;

/**
 *
 * @author josue
 */
public class commit implements Painel_2{
    
    private List<String> tema;
    
    public commit(String value){
        
        this.tema = new ArrayList();
        this.tema.addAll(Arrays.asList(value.split("\n")));
        
    }//commit(String text)
    
    private boolean line(String phrase){
        
        var ok = false;
        var invalid = false;
        var novalid = 0;
        
        var letter = false;
        
        for(int x = 0; x < phrase.length(); x++){
            
            switch(phrase.charAt(x)){
                
                case '1',
                     '2',
                     '3',
                     '4',
                     '5',
                     '6',
                     '7',
                     '8',
                     '9',
                     '0' -> {letter = true;}
                     
                case '-' -> {if(letter) ok = true; novalid++;}
                
                default -> {invalid = true;}
                
            }//switch(phease.charAt(x))
            
        }//for(int x = 0; x < phease.length(); x++)
        
        if(invalid) ok = false;
        
        var cod1 = phrase.equals("--");
        var cod2 = phrase.equals("-->");
        var cod3 = phrase.equals("->");
        var cod = cod1 || cod2 || cod3;
        
        var valid = ok && novalid == 1;
        
        return cod ? true : valid;
        
    }//line(String phrase)
    
    private String option1_line(String text){
        
        var txt = "";
        
        var tem = Texto.phrase(text, true);
        
        if(tem.size() == 1){
            
            var doc = tem.get(0);
            
            var cod = new Link(doc);
            
            if(cod.Val()){
                
                txt += cod.page(true);
                
            } else {//if(cod.Val())
                
                txt += doc;
                
            }//if(cod.Val())
            
        }//if(tem.size() == 1)
        
        if(tem.size() > 1){
            
            var space = false;
            
            for(String doc : tem){
                
                if(space){
                    
                    txt += " ";
                    
                } else {//if(space)
                    
                    space = true;
                    
                }//if(space)
                
                var cod = new Link(doc);
                
                if(cod.Val()){
                    
                    txt += cod.page(true);
                    
                } else {//if(cod.Val())
                    
                    txt += doc;
                    
                }//if(cod.Val())
                
            }//for(String doc : tem)
            
        }//if(tem.size() > 1)
        
        return txt;
        
    }//option1_line(String text)
    
    private void option1(){
        
        final var arrow = " --> ";
        
        var txt = "git commit -m \"";
        
        txt += new Data().DataAbreviada(true);
        txt += " -- ";
        
        Hora pg = new Hora(true);
        
        if(Hora.code(21, 0, 0, true)){
            
            txt += pg.TimerGood(true);
            
        } else if(Hora.code(18, 59, 30, true)){//if(Hora.code(21, 0, 0, true))
            
            txt += pg.TimerGood(false);
            
        } else {//if(Hora.code(21, 0, 0, true))
            
            txt += pg.Timer();
            
        }//if(Hora.code(21, 0, 0, true))
        
        if(this.tema.size() == 1){
            
            txt += arrow;
            
            txt += this.option1_line(this.tema.get(0));
            
        }//if(this.tema.size() == 1)
        
        if(this.tema.size() > 1){
            
            txt += arrow;
            
            var space = false;
            
            for(String doc : this.tema){
                
                if(doc.length() > 1){
                    
                    if(space){
                        
                        txt += " ";
                        
                    } else {//if(space)
                        
                        space = true;
                        
                    }//if(space)
                    
                    txt += this.option1_line(doc);
                    
                }
                
            }//for(String doc : this.tema)
            
        }//if(this.tema.size() > 1)
        
        txt += "\"";
        
        Reg.coppy(txt);
        
        System.exit(0);
        
    }//option1()
    
    private void Export(Domain option){
        
        switch(option.index()){
            
            case 1 -> this.option1();
            
            case 2 -> this.Exit();
            
        }//switch(option.index())
        
    }//Export(Domain option)

    @Override
    public String Title(boolean title)
    {return new Link(Reg.http).page(!title);}

    @Override
    public java.util.List<Domain> ListMode() {
        
        List<Domain> d = new ArrayList();
        
        d.add(new Domain(1,"Criar git COMMIT"));
        d.add(new Domain(2,"Sair"));
        
        return d;
        
    }
    
    public void Exit(){System.exit(0);}

    @Override
    public Font ListFont() {return new java.awt.Font("Times New Roman",0,18);}

    @Override
    public Font FontTitle() {return new java.awt.Font("Impact", 0, 18);}

    @Override
    public boolean SelectionMultiple() {return false;}

    @Override
    public void Command(pag2 op, List<Domain> value) {
        
        switch(op){
            
            case confirm, enter ->{
                
                var proc = 0;
                var loop = true;
                
                do{
                    
                    Domain doc = value.get(proc);
                    
                    if(doc.Select()){
                        
                        this.Export(doc);
                        
                        loop = false;
                        
                    }//if(doc.Select())
                    
                    proc++;
                    
                }while(loop && proc > 0 && proc < value.size());
                
                if(loop) this.Exit();
                
            }//case confirm, enter
            
            case cancel -> this.Exit();
            
        }//switch(op)
        
    }
    
}//commit