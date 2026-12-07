/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.Texto to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package xml_mf;

import form.*;
import model.*;
import file.*;

import form.pag2;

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
        
        if(Hora.code(20, 58, 45, true)){//if Hora
            
            txt += new Hora(true).TimerGood(true);
            
        } else if(Hora.code(18, 59, 30, true)){//if Hora
            
            txt += new Hora(true).TimerGood(false);
            
        } else if(Hora.code(12, 00, 59, true)){//if Hora
            
            txt += new Hora(true).Timer();
            
        } else if(Hora.code(7, 30, 30, true)){//if Hora
            
            txt += new Hora(true).TimerGood(false);
            
        } else {//if Hora
            
            txt += new Hora(false).Timer();
            
        }//if Hora
        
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
            
            var ted = Texto.phrase(txt, new char[]{'\\','\'', '_', '-', '>'});
            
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
                        
                        print += t;
                        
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
            
            var space = false;
            
            var com = false;
            var con = true;
            
            for(var i = 0; i < line.length(); i++){
                
                switch(line.charAt(i)){
                    
                    case ' ' -> space = true;
                    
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
                        
                        if(space){
                            
                            txt += " ";
                            space = false;
                            
                        }//if(space)
                        
                        txt += line.charAt(i);
                        com = true;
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
        
        List<String> dom = new ArrayList();
        
        if(text.size() == 1){
            
            dom.add("// " + Texto.text(text.get(0)));
            
        }//if(text.size() == 1)
        
        if(text.size() > 1){
            
            var max = 0;
            
            for(String t : text){{if(t.length() > max) max = t.length();}}
            
            for(var i = 0; i < text.size(); i++){
                
                final var initial = i == 0 ? "/* " : "** ";
                final var ended = i == text.size()-1 ? "*/" : "**";
                
                var value = text.get(i);
                
                if(Texto.OnlyChar(text.get(i), new char[]{'_','-'})){
                    
                    dom.add(
                        Reg.Tab(
                            initial,
                            ended,
                            max + initial.length() + 1
                        )
                    );
                    
                    dom.add(
                        Reg.Tab(
                            initial + "-".repeat(max),
                            ended,
                            max + initial.length() + 1
                        )
                    );
                    
                    dom.add(
                        Reg.Tab(
                            initial,
                            ended,
                            max + initial.length() + 1
                        )
                    );
                    
                } else {//if(Texto.OnlyChar(text.get(i), new char[]{'_','-'}))
                    
                    dom.add(
                        Reg.Tab(
                            initial + value,
                            ended,
                            max + initial.length() + 1
                        )
                    );
                    
                }//if(Texto.OnlyChar(text.get(i), new char[]{'_','-'}))
                
            }//for(var i = 0; i < text.size(); i++)
            
        }//if(text.size() > 1)
        
        if(!dom.isEmpty()){
            
            if(Reg.coppy(Texto.Join(dom, "\n", false))){
                
                for(String print : dom) System.out.println(print);
                
            }//if(Reg.coppy(val))
            
        }//if(val.length() > 1)
        
        this.Exit(true);
        
    }//option2()
    
    private String Option_3_7(int line){
        
        if(line == 0){
            
            return "Criar comentário!";
            
        } else {//if(line == 0)
            
            return "Criar comentário na linha " + Reg.Numb(line);
            
        }//if(line == 0)
    
    }//Option_3_7(int line)
    
    private void option3_7(int tab){
        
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
        
        List<String> dom = new ArrayList();
        
        if(text.size() == 1){
            
            dom.add(" ".repeat(tab) + "// " + Texto.text(text.get(0)));
            
        }//if(text.size() == 1)
        
        if(text.size() > 1){
            
            var max = 0;
            
            for(String t : text){{if(t.length() > max) max = t.length();}}
            
            for(var i = 0; i < text.size(); i++){
                
                final var initial = i == 0 ? "/* " : "** ";
                final var ended = i == text.size()-1 ? "*/" : "**";
                
                var value = text.get(i);
                
                if(Texto.OnlyChar(text.get(i), new char[]{'_','-'})){
                    
                    dom.add(
                        " ".repeat(tab) +
                        Reg.Tab(
                            initial,
                            ended,
                            max + initial.length() + 1
                        )
                    );
                    
                    dom.add(
                        " ".repeat(tab) +
                        Reg.Tab(
                            initial + "-".repeat(max),
                            ended,
                            max + initial.length() + 1
                        )
                    );
                    
                    dom.add(
                        " ".repeat(tab) +
                        Reg.Tab(
                            initial,
                            ended,
                            max + initial.length() + 1
                        )
                    );
                    
                } else {//if(Texto.OnlyChar(text.get(i), new char[]{'_','-'}))
                    
                    dom.add(
                        " ".repeat(tab) +
                        Reg.Tab(
                            initial + value,
                            ended,
                            max + initial.length() + 1
                        )
                    );
                    
                }//if(Texto.OnlyChar(text.get(i), new char[]{'_','-'}))
                
            }//for(var i = 0; i < text.size(); i++)
            
        }//if(text.size() > 1)
        
        if(!dom.isEmpty()){
            
            if(Reg.coppy(Texto.Join(dom, "\n", false))){
                
                for(String print : dom) System.out.println(print);
                
            }//if(Reg.coppy(val))
            
        }//if(val.length() > 1)
        
        this.Exit(true);
        
    }//option3_7(int tab)
    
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
    
    private String OptionEndAdd(String phrase){
        
        if(new Link(phrase).Val()){
            
            return phrase;
            
        } else {//if(new Link(phrase).Val())
            
            return Texto.text(phrase, new char[]{'|','_','´','`','^','~'});
            
        }//if(new Link(phrase).Val())
        
    }//InsertText(String phrase)
    
    private void optionEnd(){
        
        List<String> text = new ArrayList();
        
        if(this.tema.size() == 1)
        {if(Texto.text(this.tema.get(0)).length() > 1)
        {text.add(Texto.text(this.tema.get(0), true));}}
        
        if(this.tema.size() > 1){
            
            var add = "";
            
            var line = false;
            
            for(var insert = 0; insert < this.tema.size(); insert++){
                
                final var txt = this.tema.get(insert);
                
                if(Texto.text(txt).isBlank()){
                    
                    line = true;
                    
                } else {//if(Texto.text(txt).isBlank())
                    
                    if(line){text.add(""); line = false;}
                    
                    var tem = Texto.phrase(txt, true);
                    
                    if(tem.size() == 1) text.add(tem.get(0));
                    
                    if(tem.size() > 1){
                        
                        for(String t : tem){
                            
                            var option1 = this.line(t);
                            
                            var option2 = Texto.OnlyChar(
                                t, new char[]{'/','\\','_','-','*'}
                            );
                            
                            if(option1 || option2){
                                
                                if(!add.isBlank()){
                                    
                                    if(!this.OptionEndAdd(add).isBlank())
                                    {text.add(this.OptionEndAdd(add));}
                                    
                                    add = "";
                                    
                                }//if(!add.isBlank())
                                
                            } else {//if(option1 || option2)
                                
                                if(!add.isBlank()) add += " ";
                                
                                add += t;
                                
                            }//if(option1 || option2)
                            
                        }//for(String t : tem)
                        
                    }//if(tem.size() > 1)
                
                }//if(Texto.text(txt).isBlank())
                
                if(!add.isBlank()){
                    
                    if(insert == this.tema.size()-1){
                        
                        text.add(Texto.remove(this.OptionEndAdd(add), '"'));
                        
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
                    
                }//if(Arq.Dir(mod))
                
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
            
            Exec save = new Arq(arqs).Save(text);
            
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
        
    }//optionEnd()
    
    private void Export(Domain option){
        
        switch(option.index()){
            
            case 0 -> this.Exit(false);
            
            case 1 -> this.option1();
            
            case 2 -> this.option2();
            
            case 3 -> this.option3_7(4*1);
            
            case 4 -> this.option3_7(4*2);
            
            case 5 -> this.option3_7(4*3);
            
            case 6 -> this.option3_7(4*4);
            
            case 7 -> this.option3_7(4*5);
            
            case 8 -> this.optionEnd();
            
        }//switch(option.index())
        
    }//Export(Domain option)

    @Override
    public String Title(boolean title)
    {return new Link(Reg.http).page(!title);}
    
    @Override
    public java.util.List<Domain> ListMode() {
        
        List<Domain> d = new ArrayList();
        
        d.add(new Domain(0,"Sair"));
        d.add(new Domain(1,"Criar git COMMIT"));
        d.add(new Domain(2,this.Option_3_7(0)));
        d.add(new Domain(3,this.Option_3_7(1)));
        d.add(new Domain(4,this.Option_3_7(2)));
        d.add(new Domain(5,this.Option_3_7(3)));
        d.add(new Domain(6,this.Option_3_7(4)));
        d.add(new Domain(7,this.Option_3_7(5)));
        d.add(new Domain(8,"Criar arquivo de texto"));
        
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