/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.Texto to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package xml_mf;

import form.*;
import model.*;
import file.*;

import form.pag2;
import static form.pag2.*;

import java.awt.Font;

import java.util.ArrayList;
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
    
    public void Exit(boolean user){
        
        var d = new Hora(true).TimerGood(false);
        
        var h = "Hoje é ";
        h += new Data().DataCompleta(true);
        
        var max = d.length() > h.length() ? d.length() : h.length();
        
        max++;
        
        if(user) System.out.println();
        
        System.out.println("_".repeat(max + Hora.Good().length()));
        Reg.Print(d, Hora.Good(), max);
        Reg.Print(h, Hora.Good(), max);
        System.out.println("-".repeat(max + Hora.Good().length()));
        
        System.exit(0);
    
    }//Exit(boolean user)
    
    private String option1_line(String text){
        
        final var quot = "\\\"";
        
        var txt = "";
        
        var tem = Texto.phrase(text, true);
        
        if(tem.size() == 1){
            
            var doc = tem.get(0);
            
            var lnk = new Link(doc);
            
            if(lnk.Val()){
                
                    txt += quot;
                    
                    if(lnk.dat(false).length() > 5){
                        
                        txt += lnk.dat(false);
                        
                    } else {//if(lnk.dat(false).length() > 5)
                        
                        txt += lnk.page(true);
                        
                    }//if(lnk.dat(false).length() > 5)
                    
                    txt += quot;
                
            } else {//if(cod.Val())
                
                var letter = false;
                    
                for(var i = 0; i < doc.length(); i++){
                    
                    switch(doc.charAt(i)){
                        
                        case '\\' -> txt += "/";
                        
                        case '!', '?', '.' ->
                        {if(letter) txt += doc.charAt(i);}
                        
                        default ->{
                            
                            txt += doc.charAt(i);
                            
                            letter = true;
                            
                        }//default
                        
                    }//switch(t.charAt(i))
                    
                }//for(var i = 0; i < doc.length(); i++)
                
            }//if(cod.Val())
            
        }//if(tem.size() == 1)
        
        if(tem.size() > 1){
            
            var space = false;
            
            var amp = false;
            
            for(String doc : tem){
                
                if(space){
                    
                    txt += " ";
                    
                } else {//if(space)
                    
                    space = true;
                    
                }//if(space)
                
                var lnk = new Link(doc);
                
                if(lnk.Val()){
                    
                    txt += quot;
                    
                    if(lnk.dat(false).length() > 5){
                        
                        txt += lnk.dat(false);
                        
                    } else {//if(lnk.dat(false).length() > 5)
                        
                        txt += lnk.page(true);
                        
                    }//if(lnk.dat(false).length() > 5)
                    
                    txt += quot;
                    
                } else if(Texto.text(doc, new char[]{'\'','"'}).isBlank()){
                    
                    amp = !amp;
                    
                } else {//if(cod.Val())
                    
                    var cont = Texto.ContChar(doc, '"');
                    
                    if(doc.length() > 1){
                        
                        if(doc.charAt(0) == '\'') cont++;
                        
                        if(doc.charAt(doc.length()-1) == '\'') cont++;
                        
                    }//if(doc.length() > 1)
                    
                    if(cont > 0 && !amp) txt += quot;
                    
                    var letter = false;
                    
                    var t = Texto.remove(doc, '"');
                    
                    if(t.length() == 1) txt += t;
                    
                    if(t.length() > 1){
                        
                        for(var i = 0; i < t.length(); i++){
                            
                            switch(t.charAt(i)){
                                
                                case '\'' -> {
                                    
                                    if(i > 0 && i < t.length()-1) txt += "'";
                                    
                                }//case '\''
                                
                                case '\\' -> txt += "/";
                                
                                case '!', '?', '.' ->
                                {if(letter) txt += t.charAt(i);}
                                
                                default ->{
                                    
                                    txt += t.charAt(i);
                                    letter = true;
                                    
                                }//default
                                
                            }//switch(t.charAt(i))
                            
                        }//for(var i = 0; i < doc.length(); i++)
                        
                    }//if(t.length() > 1)
                    
                    if(cont == 1){
                        
                        if(amp){
                            
                            txt += quot;
                            amp = false;
                            
                        } else {//if(amp)
                            
                            amp = true;
                            
                        }//if(amp)
                        
                    }//if(cont == 1)
                    
                    if(cont > 1){
                        
                        txt += quot;
                        amp = false;
                        
                    }//if(cont > 1)
                    
                }//if(cod.Val())
                
            }//for(String doc : tem)
            
            if(amp) txt += quot;
            
        }//if(tem.size() > 1)
        
        return txt;
        
    }//option1_line(String text)
    
    private void option1(){
        
        List<String> text = new ArrayList();
        
        if(this.tema.size() == 1){
            
            var txt = this.tema.get(0);
            
            if(Texto.text(txt).length() > 1) text.add(txt);
            
        }//if(this.tema.size() == 1)
        
        if(this.tema.size() > 1){
            
            for(String txt : this.tema){
                
                if(Texto.text(txt).length() > 1) text.add(txt);
                
            }//for(String txt : this.tema)
            
        }//if(this.tema.size() > 1)
        
        final var arrow = " -- Nesse COMMIT --> ";
        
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
        
        if(text.size() == 1){
            
            txt += arrow;
            
            txt += this.option1_line(this.tema.get(0));
            
        }//if(text.size() == 1)
        
        if(text.size() > 1){
            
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
                    
                }//if(doc.length() > 1)
                
            }//for(String doc : this.tema)
            
        }//if(text.size() > 1)
        
        txt += "\"";
        
        if(Reg.coppy(txt)){
            
            var ted = Texto.phrase(txt, true);
            
            if(ted.size() == 1) System.out.println(ted.get(0));
            
            if(ted.size() > 1){
                
                var max = 50;
                
                var cont = 0;
                
                var space = false;
                
                var print = "";
                
                for(String t : ted){
                    
                    if(space){
                        
                        print += " ";
                        
                    } else {//if(space)
                        
                        space = true;
                        
                    }//if(space)
                    
                    cont += t.length();
                    
                    if(cont > max){
                        
                        System.out.println(print);
                        print = "";
                        cont = 0;
                        space = false;
                        
                    } else {//if(cont > max)
                        
                        print += t;
                        
                    }//if(cont > max)
                    
                }//for(String t : ted)
                
                if(!print.isBlank()) System.out.println(print);
                
            }//if(ted.size() > 1)
            
        }//if(Reg.coppy(txt))
        
        this.Exit(true);
        
    }//option1()
    
    private String option2_line(String line){
        
        if(line.length() > 1){
            
            var txt = "";
            
            var space = 0;
            
            var com = false;
            var con = true;
            
            for(var i = 0; i < line.length(); i++){
                
                switch(line.charAt(i)){
                    
                    case ' ', '_' -> space++;
                    
                    case '/', '\\' -> {
                        
                        if(com){
                            
                            txt += line.charAt(i);
                            con = false;
                            
                        }//if(com)
                        
                    }//case '/', '\\'
                    
                    case '*' -> {
                        
                        if(con){
                            
                            txt += "*";
                            com = false;
                            
                        }//if(con)
                    
                    }//case '*'
                    
                    default ->{
                        
                        if(space > 0){
                            
                            txt += " ".repeat(space);
                            
                            space = 0;
                            
                            com = false;
                            
                        } else {//if(space > 0)
                            
                            com = true;
                            
                        }//if(space > 0)
                        
                        txt += line.charAt(i);
                        con = true;
                        
                    }//default
                    
                }//switch(line.charAt(i))
                
            }//for(var i = 0; i < line.length(); i++)
            
            return txt;
            
        } else if(line.length() == 1){//if(line.length() > 1)
            
            return line;
            
        } else {//if(line.length() > 1)
            
            return "";
            
        }//if(line.length() > 1)
        
    }//option2_line(String line)
    
    private void option2(){
        
        List<String> text = new ArrayList();
        
        if(this.tema.size() == 1){
            
            var txt = this.tema.get(0);
            
            if(Texto.text(txt).length() > 1) text.add(option2_line(txt));
            
        }//if(this.tema.size() == 1)
        
        if(tema.size() > 1){
            
            var line_blank = false;
            
            for(String txt : this.tema){
                
                if(Texto.text(txt).length() > 1){
                    
                    if(line_blank){
                        
                        text.add("");
                        line_blank = false;
                        
                    }//if(line_blank)
                    
                    text.add(option2_line(txt));
                    
                } else {//if(Texto.text(txt).length() > 1)
                    
                    line_blank = true;
                    
                }//if(Texto.text(txt).length() > 1)
                
            }//for(String txt : this.tema)
            
        }//if(tema.size() > 1)
        
        var val = "";
        
        if(text.size() == 1){
            
            val += "//";
            val += Texto.text(text.get(0));
            
        }//if(text.size() == 1)
        
        if(text.size() > 1){
            
            var max = 0;
            
            for(String t : text){{if(t.length() > max) max = t.length();}}
            
            for(var i = 0; i < text.size(); i++){
                
                if(i == 0){
                    
                    val += "/*";
                    
                } else {//if(i == 0)
                    
                    val += "\n**";
                    
                }//if(i == 0)
                
                val += " ";
                
                String txt1;
                String txt2;
                
                if(text.get(i).isBlank()){
                    
                    txt1 = "-".repeat(max);
                    
                } else {//if(text.get(i).isBlank())
                    
                    txt1 = text.get(i);
                    
                }//if(text.get(i).isBlank())
                
                if(i == text.size()-1){
                    
                    txt2 = "*/";
                    
                } else {//if(i == text.size()-1)
                    
                    txt2 = "**";
                    
                }//if(i == text.size()-1)
                
                val += Reg.Tab(txt1, txt2, max+1);
                
            }//for(var i = 0; i < text.size(); i++)
            
        }//if(text.size() > 1)
        
        if(val.length() > 1){
            
            if(Reg.coppy(val)){
                
                String[] println = val.split("\n");
                
                for(String print : println) System.out.println(print);
                
            }//if(Reg.coppy(val))
            
        }//if(val.length() > 1)
        
        this.Exit(true);
        
    }//option2()
    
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
        var cod4 = phrase.equals("//");
        var cod5 = phrase.equals("/*");
        var cod6 = phrase.equals("**");
        var cod7 = phrase.equals("*/");
        var cod = cod1 || cod2 || cod3 || cod4 || cod5 || cod6 || cod7;
        
        var valid = ok && novalid == 1;
        
        return cod ? true : valid;
        
    }//line(String phrase)
    
    public boolean CharNull(String value){
        
        if(value.isBlank()){
            
            return false;
            
        } else {//if(value.isBlank())
            
            var cond = true;
            
            var x = 0;
            
            do{
                
                final char[] option = {'_','-'};
                
                var y = 0;
                var loop = true;
                
                do{
                    
                    loop = option[y] != value.charAt(x);
                    
                    y++;
                    
                }while(loop && y > 0 && y < option.length);
                
                if(loop) cond = false;
                
                x++;
                
            }while(cond && x > 0 && x < value.length());
            
            return cond;
            
        }//if(value.isBlank())
        
    }//CharNull(String value)
    
    private void option3(){
        
        List<String> text = new ArrayList();
        
        if(this.tema.size() == 1)
        {if(Texto.text(this.tema.get(0)).length() > 1)
        {text.add(Texto.text(this.tema.get(0), new char[]{'_','|'}));}}
        
        if(this.tema.size() > 1){
            
            var add = "";
            
            var multi_space = false;
            
            for(var insert = 0; insert < this.tema.size(); insert++){
                
                final var txt = this.tema.get(insert);
                
                if(multi_space && txt.length() > 1){
                    
                    var i = 0;
                    var loop = true;
                    
                    do{
                        
                        if(txt.charAt(i) == ' '){
                            
                            add += " ";
                            
                        } else {//if(txt.charAt(i) == ' ')
                            
                            loop = false;
                            
                        }//if(txt.charAt(i) == ' ')
                        
                        i++;
                        
                    }while(loop && i > 0 && i < txt.length());
                    
                }//if(multi_space)
                
                if(Texto.text(txt).length() > 1){
                    
                    var tem = Texto.phrase(txt, true);
                    
                    if(tem.size() == 1) text.add(tem.get(0));
                    
                    if(tem.size() > 1){
                        
                        var space = false;
                        
                        for(String t : tem){
                            
                            if(space){
                                
                                add += " ";
                                
                            } else {//if(space)
                                
                                space = true;
                                
                            }//if(space)
                            
                            if(this.line(t)){
                                
                                if(!add.isBlank()){
                                    
                                    text.add(add);
                                    add = "";
                                    
                                }//if(!add.isBlank())
                                
                                multi_space = false;
                                
                            } else if(this.CharNull(t)){//if(this.line(t))
                                
                                if(!add.isBlank()){
                                    
                                    text.add(add);
                                    add = "";
                                    
                                }//if(!add.isBlank())
                                
                                multi_space = true;
                                
                            } else {//if(this.line(t))
                                
                                add += t;
                                multi_space = true;
                                
                            }//if(this.line(t))
                            
                        }//for(String t : tem)
                        
                    }//if(tem.size() > 1)
                
                }//if(Texto.text(txt).length() > 1)
                
                if(!add.isBlank()){
                    
                    if(insert == this.tema.size()-1){
                        
                        text.add(Texto.remove(add, '"'));
                        
                    } else {//if(insert == this.tema.size()-1)
                        
                        text.add(add);
                        
                    }//if(insert == this.tema.size()-1)
                    
                    add = "";
                    
                }//if(!add.isBlank())
            
            }//for(var insert = 0; insert < this.tema.size(); insert++)
            
        }//if(this.tema.size() > 1)
        
        if(text.isEmpty()){
            
            this.Exit(false);
            
        } else {//if(text.isEmpty())
            
            final var ext = ".txt";
            
            List<String> f = new ArrayList();
            
            if(Arq.Dir("README.md", false))
            {f.addAll(Arq.Folder("README.md"));}
            
            if(f.isEmpty())
            {if(Arq.Dir("README.MD", false))
            {f.addAll(Arq.Folder("README.MD"));}}
            
            var arqs = "";
            
            if(f.size() > 1){
                
                var mod = "";
                
                final String[] win = {"c:","users","","documents"};
                
                var i = 0;
                var loop = true;
                
                do{
                    
                    var option1 = f.get(i).equalsIgnoreCase(win[i]);
                    
                    var option2 = win[i].isBlank();
                    
                    if(option1 || option2){
                        
                        mod += f.get(i);
                        mod += "\\";
                        
                    } else {//if(option1 || option2)
                        
                        loop = false;
                        
                    }//if(option1 || option2)
                    
                    i++;
                    
                }while(loop && i > 0 && i < f.size() && i < win.length);
                
                if(Arq.Dir(mod)){
                    
                    System.out.println(mod);
                    System.out.println(Arq.Files("README.md"));
                    System.out.println(Arq.Files("README.MD"));
                    arqs += mod;
                    
                }
                
            }//if(f.size() > 1)
            
            if(arqs.isBlank() && Reg.java) arqs += "..\\";
            
            arqs += new Data().Load();
            arqs += "_";
            
            Hora hs = new Hora(true);
            
            arqs += Reg.Numb(hs.Hour());
            arqs += "-";
            arqs += Reg.Numb(hs.Min());
            
            if(Arq.Dir(arqs + ext, false)){
                
                arqs += "-";
                arqs += Reg.Numb(hs.Min());
                
            }//if(Arq.Dir(arqs + ".txt", false))
            
            arqs += ext;
            
            Exec save = new Arq(arqs).Insert(text);
            
            if(save.Val()){
                
                System.out.println(Arq.Files(arqs));
                
                if(!text.isEmpty()){
                    
                    var i = 0;
                    
                    do{
                        
                        System.out.print(Reg.Numb(i+1, text.size(), "-"));
                        
                        var tct = Texto.text(text.get(i));
                        
                        if(tct.isBlank()){
                            
                            System.out.println(" -");
                            
                        } else {//if(tct.isBlank())
                            
                            System.out.print(" - ");
                            System.out.println(tct);
                            
                        }//if(tct.isBlank())
                        
                        i++;
                        
                    }while(i > 0 && i < text.size());
                    
                }
                
                Exit(true);
                
            } else {//if(save.Val())
                
                System.err.println(save.Type());
                System.err.println(save.Message());
                
                System.exit(0);
                
            }//if(save.Val())
            
        }//if(text.isEmpty())
        
    }//option3()
    
    private void Export(Domain option){
        
        switch(option.index()){
            
            case 1 -> this.option1();
            
            case 2 -> this.option2();
            
            case 3 -> this.option3();
            
            case 4 -> this.Exit(false);
            
        }//switch(option.index())
        
    }//Export(Domain option)

    @Override
    public String Title(boolean title)
    {return new Link(Reg.http).page(!title);}

    @Override
    public java.util.List<Domain> ListMode() {
        
        List<Domain> d = new ArrayList();
        
        d.add(new Domain(1,"Criar git COMMIT"));
        d.add(new Domain(2,"Criar comentário!"));
        d.add(new Domain(3,"Criar arquivo de texto"));
        d.add(new Domain(4,"Sair"));
        
        return d;
        
    }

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
                
                if(loop) this.Exit(false);
                
            }//case confirm, enter
            
            case cancel -> this.Exit(false);
            
        }//switch(op)
        
    }
    
}//commit