/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.Texto to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package xml_mf;

import confirm_cancel.*;
import form.*;
import model.*;
import xml_rw.*;
import file.*;

import static xml_rw.xml_config_file_cond.*;

import java.awt.Font;
import java.util.ArrayList;
import java.util.List;
import java.util.Arrays;

/**
 *
 * @author josue
 */
public class Action {
    
    public final static char[] exclude_document_function = {'<','>',':',';',
        '.',',','!','?', '{','}','[',']','(',')',
        '0','1','2','3','4','5','6','7','8','9',
        '"','\'','@','#','$','%','&','*','-','_',
        '|','/','\\'};
    
    public final static Domain[] session_option = {
        new Domain(0, "Selecione uma opção!"),
        new Domain(1, "Condicionar todo o texto."),
        new Domain(2, "Predefinir DATA/HORA"),
        new Domain(3, "Separar por frase."),
        new Domain(4, "Separar por textos."),
        new Domain(6, "Condicionar como frase."),
        new Domain(5, "Converter em Título."),
        new Domain(7, "Deixar tudo maiúscolo!")
    };
    
    public final static int max_session_option = 7;
    
    private static Font EditFont = new java.awt.Font("Verdana", 18, 0);
    
    private static Font[] MyFont(){
        
        java.awt.Font font[] = {
            new java.awt.Font("Impact", 12, 0),
            EditFont
        };
        
        return font;
        
    }//MyFont()
    
    private static String xml_config(){
        
        var file_name_path = "";
        
        if(Reg.java) file_name_path += "..\\";
        
        file_name_path += "java-command_xml.xml";
        
        return file_name_path;
        
    }//xml_config()
    
    private static boolean xml_val() {return Arq.Dir(xml_config(), true);}
    
    private static xml_config xml()
    {return new xml_config(new Arq(xml_config()).Read());}
    
    public static void Init(){
        
        Wait();
        
        /* 13:43 10/12/2026   **
        **                    **
        ** ------------------ **
        **                    **
        ** O código à baixo   **
        ** é o que deverá     **
        ** ser executado      **
        ** assim que o código **
        ** estiver pronto!    **
        
        try{
            
            Execute();
            
        }catch(Exception e){//throw
            
            if(Reg.java) System.err.println(e.getMessage());
            
            Wait();
            
        }//throw
        
        ** 13:44 10/12/2026   **
        **                    **
        ** ------------------ **
        **                    **
        ** O código à cima    **
        ** é o que deverá     **
        ** ser executado      **
        ** assim que o código **
        ** estiver pronto!    */
        
    }//Init()
    
    private static void Wait(){
        
        if(Arq.Dir(xml_config(), false)){
            
            List<String> msg = new ArrayList();
            
            for(String t : Arq.Folder(xml_config())){
                
                var demo = Texto.text(t, new char[]{'-','_',':'});
                
                if(demo.length() > 1 && !demo.equalsIgnoreCase("USERS")){
                    
                    if(Texto.ContChar(demo, '.') > 0){
                        
                        msg.add(Texto.substring(demo, '.', true).toUpperCase());
                        
                    } else if(Texto.arq(demo).length() > 1){//if(Texto.ContCh...
                        
                        msg.add(Texto.arq(demo).toUpperCase());
                        
                    } else {//if(Texto.ContChar(demo, '.') > 0)
                        
                        msg.add(demo.toUpperCase());
                        
                    }//if(Texto.ContChar(demo, '.') > 0)
                    
                }//if(demo.length() > 1 && !demo.equalsIgnoreCase("USERS"))
                
            }//for(String t : Arq.Folder(xml_config()))
            
            if(xml().Windows()){
                
                if(Arq.Dir("C:\\Users\\" + xml().UserWindows() + "\\Videos"))
                {msg.add("A pasta de vídeos existe!");}
                
                if(Arq.Dir("C:\\Users\\" + xml().UserWindows() + "\\Music"))
                {msg.add("A pasta de músicas existe!");}
                
                if(Arq.Dir("C:\\Users\\" + xml().UserWindows() + "\\Imagens"))
                {msg.add("A pasta de imagens existe!");}
                
            }//if(xml().Windows())
            
            if(controller.Msg(Hora.Good(), msg, true)){
                
                for(String text : msg) System.out.println(text);
                
                System.out.println();
                
                var tab = 0;
                
                for(String t : Arq.Folder(xml_config()))
                {if(t.length() > tab) {tab = t.length();}}
                
                tab++;
                tab++;
                
                for(String t : Arq.Folder(xml_config()))
                {Reg.Print("\"" + t.toUpperCase(), "\"", tab);}
                
                Read r = new Arq(xml_config()).Read();
                
                System.out.println();
                
                tab = 0;
                
                for(var id = 1; id <= r.Max(); id++){
                    
                    if(Texto.text(r.Read(id)).length() > tab)
                    {tab = Texto.text(r.Read(id)).length();}
                
                }//for(var id = 1; id <= r.Max(); id++)
                
                tab++;
                tab++;
                
                for(var id = 1; id <= r.Max(); id++)
                {Reg.Print("\"" + Texto.text(r.Read(id)), "\"", tab);}
                
                System.out.println();
                
            } else {//if(controller.Msg(msg.get(0), msg, true))
                
                for(String err : msg) System.err.println(err);
                
                for(var x = 0; x < msg.size(); x++){
                    
                    System.err.println(
                        "Item: "
                        + Reg.Numb(x+1, msg.size(), " de ")
                        + " --> "
                        + msg.get(x)
                    );
                    
                }//for(var x = 0; x < msg.size(); x++)
                
                System.exit(0);
                
            }//if(controller.Msg(msg.get(0), msg, true))
            
        } else {//if(Arq.Dir(xml_config(), false))
            
            controller.PrintKey();
            controller.p1s(new config());
            
        }//if(Arq.Dir(xml_config(), false))
        
    }//Wait()
    
    private static void Execute(){
            
        Arq a = new Arq(xml_config());
        
        if(a.Val()){
            
            xml_config x = new xml_config(a.Read());
            
            x.Save(a);
            
            var open = true;
            
            if(!x.learn().isEmpty()){
                
                var proc = 0;
                
                do{
                    
                    open = x.learn().get(proc).Cond() != xml_config_file_cond.not;
                    
                    proc++;
                    
                }while(open && proc > 0 && proc < x.learn().size());
                
            }//if(!x.learn().isEmpty())
            
            if(open){
                
                folder_xml(x);
                
            } else {//if(open)
                
                controller.p2(new DeletDocumentNot(x, MyFont()));
                
            }//if(open)
            
        } else {//if(a.Val())
            
            Err(a.Type(),a.Message());
            
        }//if(a.Val())
        
    }//Execute()
    
    private static List<String> Doc(){
        
        List<String> files = new ArrayList();
        
        if(xml().Windows()){
            
            var Documents = "C:\\Users\\";
            Documents += xml().UserWindows();
            Documents += "\\Documents\\";
            
            files.add(Documents);
            
        }//if(xml().Windows())
        
        if(!xml().learn().isEmpty()){
            
            Order<xml_config_one> data = new Order();
            
            for(xml_config_one x : xml().learn()){
                
                var t = x.Local();
                var folder = "";
                var file = "";
                
                for(var i = 0; i < t.length(); i++){
                    
                    switch(t.charAt(i)){
                        
                        case '\\', '/' ->{
                            
                            folder = file;
                            file = "";
                            
                        }//case '\\', '/'
                        
                        default -> file += t.charAt(i);
                        
                    }//switch(tema.charAt(i))
                    
                }//for(var i = 0; i < t.length(); i++)
                
                data.Add(x, file.isBlank() ? folder : file);
                
            }//for(xml_config_one x : xml().learn())
            
            for(xml_config_one j : data.Return()){
                
                var t = j.Local();
                var tema = "";
                var demo = "";
                var control = false;
                
                for(var i = 0; i < t.length(); i++){
                    
                    switch(t.charAt(i)){
                        
                        case '\\', '/' ->{
                            
                            if(!tema.isBlank()){
                                
                                tema += "\\";
                                control = false;
                                
                            }//if(!tema.isBlank())
                            
                            tema += demo;
                            demo = "";
                            
                        }//case '\\', '/'
                        
                        case ' ' -> {
                            
                            if(control) demo += " ";
                            
                        }//case ' '
                        
                        default -> {
                            
                            demo += t.charAt(i);
                            control = true;
                            
                        }//default
                        
                    }//switch(t.charAt(i))
                    
                }//for(var i = 0; i < tema.length(); i++)
                
                if(control) tema += "\\";
                
                files.add(tema);
                
            }//for(xml_config_one j : data.Return())
            
        }//if(!xml().learn().isEmpty())
        
        return files;
        
    }//Doc()
    
    private static void newFont(Font font){EditFont = font;}
    
    private static boolean newFont(String arq){
        
        if(
            Arq.Dir(arq, false) &&
            !Texto.text(arq, exclude_document_function).isBlank()
        )
        {
            
            final String[] otf = {"ttf", "otf","TTF", "OTF"};
            
            var file = "";
            
            for(var i = 0; i < arq.length(); i++){
                
                switch(arq.charAt(i)){
                    
                    case '.' -> file = "";
                    
                    default -> file += arq.charAt(i);
                    
                }//switch(ttf.charAt(i))
                
            }//for(var i = 0; i < ttf.length(); i++)
            
            var aply = false;
            
            if(!file.trim().isBlank() && otf.length > 1){
                
                var proc = 0;
                
                do{
                    
                    aply = file.equals(otf[proc]);
                    
                    proc++;
                    
                }while(!aply && proc > 0 && proc < otf.length);
                
            }//if(!file.trim().isBlank() && otf.length > 1)
            
            return aply;
            
        } else {//if(Arq.Dir(ttf, false) && !Texto.text(ttf, exclude_document_f...
            
            return false;
            
        }//if(Arq.Dir(ttf, false) && !Texto.text(ttf, exclude_document_function...
        
    }//newFont(String arq)
    
    public static void font_new(carregarFonte f){
        
        if(f.Val()){
            
            newFont(f.Font());
            
            controller.p1s(new folder_xml(xml(), MyFont()));
            
        } else {//if(f.Val())
            
            controller.p1s(
                new folder_xml(xml(), MyFont(), Texto.Join(f.msg(), ' ', true))
            );
            
        }//if(f.Val())
        
    }//font_new(carregarFonte f)
    
    public static void font_new(xml_document doc, carregarFonte f){
        
        if(f.Val()){
            
            newFont(f.Font());
            
            controller.p1s(new ReadWrite(doc, MyFont()));
            
        } else {//if(f.Val())
            
            controller.p1s(
                new ReadWrite(doc, MyFont(), Texto.Join(f.msg(), ' ', true))
            );
            
        }//if(f.Val())
        
    }//font_new(xml_document doc, carregarFonte f)
    
    public static void font_new(
        xml_document doc,
        xml_document_one one,
        carregarFonte f
    )
    {
        
        if(f.Val()){
            
            newFont(f.Font());
            
            controller.p3(new session(doc, one, MyFont()));
            
        } else {//if(f.Val())
            
            var dat = one;
            
            dat.setTitle(Texto.Join(f.msg(), ' ', true));
            
            controller.p3(new session(doc, dat, MyFont()));
            
        }//if(f.Val())
        
    }//font_new(xml_document doc, xml_document_one one, carregarFonte f)
    
    private static void End(){
        
        var left = controller.Dim(dimension.left);
        
        if(left < 0) left = 0;
        
        var top = controller.Dim(dimension.top);
        
        if(top < 0) top = 0;
        
        Dimension doc = new Dimension();
        
        var op1 = doc.Left() != left;
        var op2 = doc.Top() != top;
        
        if(op1 || op2) doc.Save(left, top);
        
        System.exit(0);
        
    }//End()
    
    public static void Exit(){
        
        Data d = new Data();
        Hora h = new Hora(true);
        
        if(Reg.java){
            
            System.out.println(d.DataCompleta(true));
            System.out.println(h.TimerGood(true));
            
            if(xml_val() && xml().Windows()){
                
                System.out.print("Ola: \"");
                System.out.print(xml().UserWindows().toUpperCase());
                System.out.print("\" ");
                
            }//if(arq.Val() && xml.Windows())
                
            System.out.print(Hora.Good());
            System.out.println("!");
            
            if(!xml().learn().isEmpty()){
                
                System.out.println();
                
                int ind = 0;
                
                var tot = 0;
                
                for(xml_config_one t : xml().learn())
                {if(Arq.Dir(t.Local())) tot++;}
                
                for(xml_config_one t : xml().learn()){
                    
                    if(Arq.Dir(t.Local())){
                        
                        ind++;
                        
                        System.out.print("Arquivo: ");
                        System.out.print(Reg.Numb(ind, tot, " de "));
                        System.out.print(": \"");
                        System.out.print(Arq.Files(t.Local()));
                        System.out.print("\" - [");
                        System.out.print(t.InsertData().DataAbreviada(true));
                        
                        if(!t.ModifyData().CompareTo(t.InsertData())){
                            
                            System.out.print("] [");
                            System.out.print(t.ModifyData().DataAbreviada(true));
                            
                        }//if(!t.ModifyData().CompareTo(t.InsertData()))
                        
                        System.out.print("] ");
                        
                        System.out.println(t.Title());
                        
                    }//if(Arq.Dir(t.Local()))
                    
                }//for(xml_config_one t : xml.learn())
                
            }//if(!xml.learn().isEmpty())
            
        }//if(Reg.java)
        
        End();
        
    }//Exit()
    
    public static void Exit(xml_document doc){
        
        if(Reg.java){
            
            Data d = new Data();
            Hora h = new Hora(true);
            
            System.out.println(d.DataCompleta(true));
            System.out.println(h.TimerGood(true));
            
            if(xml_val() && xml().Windows()){
                
                System.out.print("Ola: \"");
                System.out.print(xml().UserWindows().toUpperCase());
                System.out.print("\" ");
                
            }//if(arq.Val() && xml.Windows())
                
            System.out.print(Hora.Good());
            System.out.println("!");
            
            if(!doc.List().isEmpty()){
                
                System.out.println();
                System.out.println("_".repeat(doc.getTitle().length()));
                System.out.println(doc.getTitle());
                System.out.println();
                System.out.println("-".repeat(doc.getTitle().length()));
                System.out.println();
                
                for(int i = 0; i < doc.List().size(); i++){
                    
                    System.out.print("Título ");
                    System.out.print(Reg.Numb(i+1, doc.List().size(), " de "));
                    System.out.print(": ");
                    System.out.println(doc.List().get(i).getTitle());
                    
                }//for(int i = 0; i < doc.List().size(); i++)
                
            }//if(!doc.List().isEmpty())
            
        }//if(Reg.java)
        
        End();
        
    }//Exit(xml_document doc)
    
    public final static void Err(String type, String message){
        
        var no_user_form = true;
        
        if(Texto.text(message, exclude_document_function).length() > 10){
        
            List<String> tok = new ArrayList();
            
            String toc = "";
            
            for(String t : Texto.phrase(message)){
                
                var new_t = false;
                
                if(t.length() > 1){
                    
                    final char[] end = {'.', ',', ';', ':'};
                    
                    var proc_end = 0;
                    
                    do{
                        
                        new_t = t.charAt(t.length()-1) == end[proc_end];
                        
                        proc_end++;
                        
                    }while(!new_t && proc_end > 0 && proc_end < end.length);
                    
                    if(!new_t){
                        
                        final char[] into = {'\'','"', '[', '(', '{'};
                        
                        var proc = 0;
                        
                        do{
                            
                            new_t = t.charAt(0) == end[proc_end];
                            
                            proc++;
                            
                        }while(!new_t && proc > 0 && proc < into.length);
                        
                    }//if(!new_t)
                    
                }//if(t.length() > 1)
                
                if(new_t){
                    
                    tok.add(toc);
                    toc = "";
                    
                } else {//if(new_t)
                    
                    if(!toc.isBlank()) toc += " ";
                    
                    toc += t;
                    
                }//if(new_t)
                
            }//for(String t : Texto.phrase(message))
            
            var tl = Hora.Good();
            tl += " - \"";
            tl += type.toUpperCase();
            tl += "\"";
            
            no_user_form = !controller.Msg(tl, tok, true);
        
        }//if(Texto.text(message, exclude_document_function).length() > 10)
        
        if(no_user_form){
            
            if(Reg.java){
                
                String print[] = {
                    new Data().DataAbreviada(true),
                    new Hora(true).TimerGood(true),
                    Hora.Good()
                };
                
                String println[] = {
                    type,
                    "Hove um erro no código do projeto!",
                    message
                };
                
                var tab = 0;
                
                for(String max : print)
                {tab = max.length() > tab ? max.length() : tab;}
                
                tab++;
                
                for(var i = 0; i < print.length && i < println.length; i++)
                {System.err.println(Reg.Tab(print[i],println[i],tab));}
                
            }//if(Reg.java)
            
            System.exit(0);
            
        }//if(no_user_form)
        
    }//Err(String message)
    
    private static String Document(String input){
        
        var text = Texto.text(
            input, new char[] {
                '~', '/','\\','|','_',
                '^', '`', '´'
            }
        );
        
        var cond1 = text.length() > 1;
        var cond2 = Texto.text(input, exclude_document_function).length() > 2;
        var cond = cond1 && cond2;
        
        if(cond && Texto.phrase(text, true).size() == 1){
            
            return text.toUpperCase();
            
        } else if(cond){//if(cond && Texto.phrase(text, true).size() == 1)
            
            return Texto.title(text);
            
        } else {//if(cond && Texto.phrase(text, true).size() == 1)
            
            return new Data().Load() + " - " + new Hora(true).Timer();
            
        }//if(cond && Texto.phrase(text, true).size() == 1)
        
    }//Document(String input)
    
    public final static String OverrideTitle(xml_document doc, boolean title){
        
        var c = doc.CreateDate();
        var m = doc.ModifyDate();
        var equal = c.CompareTo(m, true);
        
        var t = Texto.title(doc.getTitle());
        
        var val = "";
        
        if(title && !t.isBlank()){
            
            if(equal) val += "[";
            
            val += c.DataAbreviada(equal);
            
            if(equal){
                
                val += "]";
                
            } else {//if(equal)
                
                val += " --> ";
                
                val += m.DataAbreviada(true);
                
                val += " -->";
                
            }//if(equal)
            
            val += " ";
            val += t;
            
        } else if(!t.isBlank()){//if(title && !t.isBlank())
            
            var max_str = 32;
            
            if(equal){
                
                val += c.DataAbreviada(false);
                val += " ";
                
                max_str = 21;
            
            }//if(equal)
            
            var tm = Texto.phrase(t, exclude_document_function);
            
            if(tm.get(0).length() < max_str){
                
                var i = 0;
                var cont_char = 0;
                
                boolean loop;
                
                do{
                    
                    if(i > 0) val += " ";
                    
                    val += tm.get(i);
                    
                    cont_char += tm.get(i).length();
                    
                    loop = cont_char <= max_str;
                    
                    i++;
                    
                }while(loop && i > 0 && i < tm.size());
                
            } else {//if(tm.get(0).length() < max_str)
                
                var p = tm.get(0).toUpperCase();
                
                var i = 0;
                
                do{
                    
                    val += p.toUpperCase().charAt(i);
                    
                    i++;
                    
                }while(i > 0 && i < max_str && i < p.length());
                
            }//if(tm.get(0).length() < max_str)

        } else if(title){//if(title && !t.isBlank())
            
            val += new Data().DataAbreviada(equal);
            val += "! Documento sem título!";
            
        } else {//if(title && !t.isBlank())
            
            val += doc.ModifyDate().DataAbreviada(true);
            
        }//if(title && !t.isBlank())
        
        return val;
        
    }//OverrideTitle(xml_document doc, boolean title)
    
    private static int month_ComboBox(String text){
        
        int value = -1;
        
        if(Texto.arq(text).length() > 2){
            
            final Domain month[] = {
                new Domain(1,"jan"),
                new Domain(2,"fev"),
                new Domain(2,"feb"),
                new Domain(3,"mar"),
                new Domain(4,"abr"),
                new Domain(5,"mai"),
                new Domain(5,"may"),
                new Domain(6,"jun"),
                new Domain(7,"jul"),
                new Domain(8,"ago"),
                new Domain(9,"set"),
                new Domain(10,"out"),
                new Domain(11,"nov"),
                new Domain(12,"dez"),
                new Domain(12,"dec")
            };
            
            var tx = "";
            
            var dm = Texto.arq(text);
            
            var proc = 0;
            
            for(int i = 0; i < dm.length(); i++){
                
                var in_loop = true;
                
                do{
                    
                    var charAt = tx.isBlank() ? 0 : tx.length()-1;
                    
                    if(charAt < month[proc].Text().length()){
                        
                        if(month[proc].Text().charAt(charAt) == dm.charAt(i)){
                            
                            tx += month[proc].Text().charAt(charAt);
                            in_loop = false;
                            
                        }//if(month[proc].Text().charAt(charAt) == dm.charAt(i))
                        
                    }//if(charAt < dm.length())
                    
                    proc++;
                    
                }while(in_loop && proc > 0 && proc < month.length);
                
            }//for(int i = 0; i < Texto.arq(text).length(); i++)
            
            proc = 0;
            var loop = true;
            
            do{
                
                if(tx.equalsIgnoreCase(month[proc].Text())){
                    
                    value = month[proc].index();
                    loop = false;
                    
                }//if(tx.equalsIgnoreCase(month[proc].Text()))
                
                proc++;
                
            }while(loop && proc > 0 && proc < month.length);
            
        }//if(Texto.arq(text).length() > 2)
        
        return value;
        
    }//month_ComboBox(String text)
    
    private static String session_ComboBox_op1_line(String line){
        
        /* Consulta Web:                                              **
        ** W3Schools Online Web Tutorials                             **
        ** https://www.w3schools.com/                                 **
        **                                                            **
        ** ---------------------------------------------------------- **
        **                                                            **
        ** HTML UTF 8 Characters                                      **
        ** https://www.w3schools.com/charsets/default.asp             **
        **                                                            **
        ** ---------------------------------------------------------- **
        **                                                            **
        ** Nomes de entidades HTML5 por                               **
        ** https://www.w3schools.com/charsets/ref html entities l.asp **
        **                                                            **
        ** ---------------------------------------------------------- **
        **                                                            **
        ** Nomes de entidades HTML5 por                               **
        ** https://www.w3schools.com/charsets/ref html entities r.asp **
        **                                                            **
        ** ---------------------------------------------------------- **
        **                                                            **
        ** LDUQUO: "&#8220;"                                          **
        ** https://www.w3schools.com/charsets/tryit.asp?deci=8220     **
        **                                                            **
        ** ---------------------------------------------------------- **
        **                                                            **
        ** RDUQUO: "&#8221;"                                          **
        ** https://www.w3schools.com/charsets/tryit.asp?deci=8221     **
        **                                                            **
        ** ---------------------------------------------------------- **
        **                                                            **
        ** session ComboBox op1 line(String line)                     */
        
        List<String> val = new ArrayList();
        
        final String left = "{{#8220}}";
        final String right = "{{#8221}}";
        
        var tema = Texto.phrase(line, true);
        
        if(tema.size() == 1){
            
            var text = tema.get(0);
            
            if(text.length() == 1){
                
                if(!Texto.OnlyChar(text, new char[]{'"','\'', '_','-'}))
                {val.add(text);}
                
            }//if(text.length() == 1)
            
            if(text.length() > 1){
                
                var cont = Texto.ContChar(text, '"') > 0;
                
                var txt = cont ? left : "";
                
                final var t = Texto.remove(text, '"');
                
                if(t.length() == 1) txt += t;
                
                if(t.length() > 1){
                    
                    for(var i = 0; i < t.length(); i++){
                        
                        switch(t.charAt(i)){
                            
                            case '\'' ->{
                                
                                if(!cont && i == 0) txt += left;
                                
                                if(!cont && i == t.length()-1) txt += right;
                                
                                if(i > 0 && i < t.length()-1) txt += "'";
                                
                            }//case '\''
                            
                            default -> txt += t.charAt(i);
                            
                        }//switch(t.charAt(i))
                        
                    }//for(var i = 0; i < text.length(); i++)
                    
                }//if(t.length() > 1)
                
                if(cont) txt += right;
                
                val.add(txt);
                
            }//if(text.length() > 1)
            
        }//if(tema.size() == 1)
        
        if(tema.size() > 1){
            
            var cont = 0;
            var quot = false;
            
            for(var x = 0; x < tema.size(); x++){
                
                final var txt = tema.get(x);
                
                if(Texto.OnlyChar(txt, new char[]{'"','\''})){
                    
                    cont = 1;
                    
                } else if(txt.length() == 1){//if(Texto.OnlyChar(txt, new cha...
                    
                    val.add(txt);
                    
                } else {//if(Texto.OnlyChar(txt, new char[]{'"','\''}))
                    
                    cont += Texto.ContChar(txt, '"');
                    
                    if(txt.charAt(0) == '\'') cont++;
                    
                    if(txt.charAt(txt.length()-1) == '\'') cont++;
                    
                    var text = "";
                    
                    if(cont > 0 && !quot) text += left;
                    
                    var duo = false;
                    
                    var t = Texto.remove(txt, '"');
                    
                    if(t.length() == 1){
                        
                        if(t.equalsIgnoreCase("'") && cont > 0){
                            
       /* W3Schools Online Web Tutorials                                      **
       **                                                                     **
       ** ------------------------------------------------------------------- **
       **                                                                     **
       ** UTF-8 Enclosed Ideographics                                         **
       ** https://www.w3schools.com/charsets/ref_utf_enclosed_ideographic.asp **
       **                                                                     **
       ** ------------------------------------------------------------------- **
       **                                                                     **
       ** &#127529;                                                           **
       ** https://www.w3schools.com/charsets/tryit.asp?deci=127529            */
                            
                            text += "{{#127529}}";
                            
                        } else if(t.equalsIgnoreCase("'")){//if(t.equalsIgnor...
                            
                            text += "|";
                            
                        } else {//if(t.equalsIgnoreCase("'") && cont > 0)
                            
                            text += t;
                            
                        }//if(t.equalsIgnoreCase("'") && cont > 0)
                        
                    }//if(t.length() == 1)
                    
                    if(t.length() > 1){
                        
                        for(var y = 0; y < t.length(); y++){
                            
                            switch(t.charAt(y)){
                                
                                case '\'' -> {if(y > 0) {duo = true;}}
                                
                                default ->{
                                    
                                    if(duo){
                                        
                                        text += "'";
                                        duo = false;
                                        
                                    }//if(duo)
                                    
                                    text += t.charAt(y);
                                    
                                }//default
                                
                            }//switch(txt.charAt(y))
                            
                        }//for(var y = 0; y < t.length(); y++)
                        
                    }//if(t.length() > 1)
                    
                    switch(cont){
                        
                        case 0 ->{
                            
                            if(x == tema.size()-1 && quot)
                            {text += right;}
                            
                        }//case 0
                        
                        case 1 -> {
                            
                            if(quot){
                                
                                text += right;
                                quot = false;
                                
                            } else {//if(quot)
                                
                                quot = true;
                                
                            }//if(quot)
                            
                        }//case 1
                        
                        default ->{
                            
                            text += right;
                            quot = false;
                            
                        }//default
                        
                    }//switch(cont)
                    
                    val.add(text);
                    
                    cont = 0;
                    
                }//if(Texto.OnlyChar(txt, new char[]{'"','\''}))
                
            }//for(String txt : tema)
            
        }//if(tema.size() > 1)
        
        return new Link(line).Val() ? line : Texto.Join(val, ' ', true);
        
    }//session_ComboBox_op1_line(String line)
    
    private static List<String> session_ComboBox(
        Domain d,
        List<String> value,
        int row
    )
    {
        
        if(value.isEmpty()){
            
            return new ArrayList();
            
        } else if(d.index() == 1){//if(value.isEmpty())
            
            List<String> val = new ArrayList();
            
            if(value.size() == 1){
                
                var txt = value.get(0);
                
                if(!Texto.OnlyChar(txt, '-'))
                {val.add(session_ComboBox_op1_line(txt));}
                
            }//if(value.size() == 1)
            
            if(value.size() > 1){
                
                for(String txt : value){
                    
                    if(!Texto.OnlyChar(txt, '-'))
                    {val.add(session_ComboBox_op1_line(txt));}
                    
                }//for(String txt : value)
                
            }//if(value.size() > 1)
            
            return val;
            
        } else {//if(value.isEmpty())
            
            List<String> val = new ArrayList();
            
            for(var i = 0; i < value.size(); i++){
                
                if(
                    i == row &&
                    !new Link(value.get(i)).Val() &&
                    !Texto.text(value.get(i)).isBlank()
                )
                {
                    
                    String t = value.get(i);
                    
                    switch(d.index()){
                        
                        case 2 -> {
                            
                            var data = new Data(t.trim());
                            
                            if(data.Val()){
                                
                                val.add(data.Load());
                                
                            } else {//if(data.Val())
                                
                                final var init = -1;
                                
                                var year = init;
                                var month = init;
                                var day = init;
                                
                                for(String tm : Texto.phrase(t, true)){
                                    
                                    var dat = month_ComboBox(tm);
                                    
                                    var n = new Num(tm);
                                    
                                    if(
                                        year == init &&
                                        n.Val() &&
                                        n.Num() > 1972 &&
                                        n.Num() <= new Data()
                                            .getDate()
                                            .getYear() + 1
                                    ) year = n.Num();
                                    
                                    if(
                                        day == init &&
                                        n.Val() &&
                                        n.Num() > 0 &&
                                        n.Num() <= 31
                                    ) day = n.Num();
                                    
                                    if(month == init && dat > 0) month = dat;
                                    
                                }//while(loop && cont > 0 && cont < tm.size());
                                
                                if(
                                    init != year &&
                                    init != month &&
                                    init != day
                                )
                                {
                                    
                                    Data code = new Data(year, month, day);
                                    
                                    if(code.Val()){
                                        
                                        val.add(code.Load());
                                        
                                    } else {//if(code.Val())
                                        
                                        val.add(t);
                                        
                                    }//if(code.Val())
                                    
                                } else {//if(year != init && month != init &&...
                                    
                                    val.add(t);
                                    
                                }//if(year != init && month != init && day !=...
                                
                            }//if(data.Val())
                            
                        }//case 2
                        
                        case 3, 4 -> {
                            
                            var line = false;
                            
                            var rd = "";
                            
                            for(String r : Texto.phrase(t)){
                                
                                switch(r.charAt(0)){
                                    
                                    case '{', '[', '(' -> {
                                        
                                        if(!rd.isBlank()){
                                            
                                            val.add(rd);
                                            rd = r;
                                            
                                        }//if(!rd.isBlank())
                                        
                                    }//case '{', '[', '('
                                    
                                    case '"', '\'' -> {
                                        
                                        switch(d.index()){
                                            
                                            case 3 ->{
                                                
                                                if(!rd.isBlank()) rd += " ";
                                                rd += r;
                                                line = true;
                                                
                                            }//case 3
                                            
                                            case 4 ->{

                                                if(!rd.isBlank()){
                                                    
                                                    val.add(rd);
                                                    rd = r;
                                                    
                                                }//if(!rd.isBlank())
                                                
                                            }//case 4
                                            
                                        }//switch(dimension.index())
                                        
                                    }//case '"', '\''
                                    
                                    default ->{
                                        
                                        if(!rd.isBlank()) rd += " ";
                                        rd += r;
                                        line = true;
                                        
                                    }//default
                                    
                                }//switch(r.charAt(0))
                                
                                if(line){
                                    
                                    switch(r.charAt(r.length()-1)){
                                        
                                        case '.' -> {
                                            
                                            if(r.length() > 3){
                                                
                                                val.add(rd);
                                                rd = "";
                                                
                                            }//if(r.length() > 3)
                                            
                                        }//case '.'
                                        
                                        case ',',
                                             '>',
                                             '}',
                                             ']',
                                             ')',
                                             '"',
                                             '\'' ->{
                                            
                                            if(d.index() == 4){
                                                
                                                val.add(rd);
                                                rd = "";
                                                
                                            }//if(dimension.index() == 4)
                                            
                                        }//cases
                                        
                                        case '?',
                                             '!',
                                             ';',
                                             ':' -> {
                                            
                                            val.add(rd);
                                            rd = "";
                                            
                                        }//cases
                                             
                                    }//switch(r.charAt(r.length()-1))
                                    
                                }//for(String r : Texto.phrase(t))
                                
                            }//if(line)
                            
                            if(!rd.isBlank()) val.add(rd);
                            
                        }//case 3, 4
                        
                        case 5 -> {
                            
                            if(
                                Texto.text(
                                    t,
                                    exclude_document_function
                                ).length() > 1
                            )
                            {
                                
                                var tema = Texto.phrase(t, true);
                                
                                if(tema.size() > 1){
                                    
                                    var text = "";
                                    
                                    var cap = true;
                                    
                                    for(String txt : tema){
                                        
                                        if(cap){
                                            
                                            text += Texto.capitalize(txt);
                                            cap = false;
                                            
                                        } else {//if(cap)
                                            
                                            text += " ";
                                            text += txt.toLowerCase();
                                            
                                        }//if(cap)
                                        
                                    }//for(String txt : tema)
                                    
                                    val.add(text);
                                    
                                } else {//if(tema.size() > 1)
                                    
                                    val.add(Texto.capitalize(t));
                                    
                                }//if(tema.size() > 1)
                                
                            } else {//if(Texto.text(t, exclude_document_funct...
                                
                                val.add(t);
                                
                            }//if(Texto.text(t, exclude_document_function).le...
                            
                        }//case 5
                        
                        case 6 -> val.add(Texto.title(t));
                        
                        case 7 -> val.add(t.toUpperCase());
                        
                        default -> val.add(t);
                        
                    }//switch(dimension.index())
                    
                } else {//if(i == row && !new Link(value.get(i)).Val() &&...
                    
                    val.add(value.get(i));
                    
                }//if(i == row && !new Link(value.get(i)).Val() && !Texto.text(...
                
            }//for(var i = 0; i < value.getText().size(); i++)
            
            return val;
            
        }//if(value.isEmpty())
        
    }//session_ComboBox
    
    public static void session_combobox(
        Domain menu,
        xml_document doc,
        xml_document_one one,
        int row
    )
    {
        
        var dat = one;
        
        dat.setText(
            session_ComboBox(
                menu,
                one.getText(),
                row
            )
        );
        
        controller.p3(
            new session(
                doc,
                dat,
                MyFont()
            )
        );
        
    }//session_combobox
    
    private static void session_save(
        xml_document doc,
        xml_document_one one,
        String title
    )
    {
        
        var valid = false;
        
        Data d = new Data();
        Hora h = new Hora(true);
        
        if(Arq.Dir(doc.Local(), true)){
            
            Arq arq = new Arq(doc.Local());
            
            doc.Del(one.getTitle());
            
            one.setTitle(Document(title));
            
            doc.Add(one, true);
            
            var e = doc.Save(arq);
            
            if(e.Val()){
                
                valid = true;
                
                if(Reg.java){
                    
                    System.out.print("Salvo: ");
                    System.out.print(d.DataAbreviada(true));
                    System.out.print(" - ");
                    System.out.print(h.TimerGood(false));
                    System.out.print(" - ");
                    System.out.print(one.getTitle());
                    
                }//if(Reg.java)
                
            } else {//if(e.Val())
                
                Err(e.Type(), e.Message());
                
            }//if(e.Val())
            
        } else {//if(Arq.Dir(doc.Local(), true))
            
            final var win = "C:\\Users\\"
                + xml().Documents()
                + "\\Documents\\";
            
            String con;
            
            if(xml().Windows() && Arq.Dir(win)){
                
                con = win;
                
            } else if(Reg.java){//if(xml().Windows() && Arq.Dir(win))
                
                con = "..\\";
                
            } else {//if(xml().Windows() && Arq.Dir(win))
                
                con = "";
                
            }//if(xml().Windows() && Arq.Dir(win))
            
            con += "Arq - ";
            con += d.Load();
            con += " - ";
            con += Reg.Numb(h.Hour());
            con += "h";
            con += Reg.Numb(h.Min());
            con += "m";
            
            if(h.Sec() > 0){
                
                con += Reg.Numb(h.Sec());
                con += "s";
                
            }//if(h.Sec() > 0)
            
            var t = Texto.phrase(Texto.arq_no_extension(doc.getTitle()), true);
            
            if(!t.isEmpty()){
                
                final var m = 20;
                
                con += " - ";
                
                if(t.size() > 1){
                    
                    var x = 0;
                    var c = 0;
                    
                    do{
                        
                        if(x > 0) con += " ";
                        
                        con += t.get(x);
                        
                        c += t.get(x).length();
                        
                        x++;
                        
                    }while(c < m && x > 0 && x < t.size());
                    
                } else if(t.get(0).length() > m){//if(t.size() > 1)
                    
                    con += t.get(0);
                    
                } else {//if(t.size() > 1)
                    
                    con += t.get(0);
                    
                }//if(t.size() > 1)
                
            }//if(!t.isEmpty())
            
            con += ".xml";
            
            doc.Del(one.getTitle());
            
            one.setTitle(Document(title));
            
            doc.Add(one, true);
            
            var e = doc.Save(new Arq(con));
            
            if(e.Val()){
                
                valid = true;
                
                if(Reg.java){
                    
                    System.out.print(h.TimerGood(false));
                    System.out.print(" - Arquivo: \"");
                    System.out.print(doc.getTitle());
                    System.out.println("\" salvo!");
                    
                }//if(Reg.java)
                
            } else {//if(e.Val())
                
                Err(e.Type(), e.Message());
                
            }//if(e.Val())
            
        }//if(Arq.Dir(doc.Local(), true))
        
        if(valid){
            
            var read = xml().learn();
            
            List<String> node = new ArrayList();
            
            for(xml_config_one o : read) node.add(o.Local());
            
            var cod = Order.Proc(node, doc.Local());
            
            if(!read.isEmpty() && cod >= 0 && cod < read.size()){
                
                xml().Del(cod);
                
                xml_config_one rew = xml().learn().get(cod);
                
                rew.newTitle(one.getTitle());

                rew.Update();
                
                xml().Add(rew);

            } else {//if(!read.isEmpty() && cod >= 0 && cod < read.size())
                
                xml().Add(
                    new xml_config_one(
                        doc.getTitle(),
                        doc.Local()
                    )
                );
                
            }//if(!read.isEmpty() && cod >= 0 && cod < read.size())

            var ok = xml().Save(new Arq(xml_config()));

            if(ok.Val()){
                
                controller.p1s(new ReadWrite(doc, MyFont()));
                
            } else {//if(ok.Val())
                
                Err(ok.Type(), ok.Message());
                
            }//if(ok.Val())

        }//if(valid)
        
    }//session_save
    
    private static void session_open_file(
        xml_document doc,
        Read r
    ){
        
        var sub = 0;
        
        for(var x = 1; x <= r.Max(); x++){
            
            if(new Action_session_open(r.Read(x)).Val(true)) sub++;
            
        }//for(var x = 1; x <= r.Max(); x++)
        
        List<String> txt = new ArrayList();
        
        var t = "";
        
        switch(sub){
            
            case 0 ->{
                
                var t1 = Texto.substring(r.Arq(), new char[] {'\\','/'}, false);
                
                var t2 = Texto.substring(t1, '.', true);
                
                if(Texto.phrase(t2).size() > 1){
                    
                    t = Texto.title(t2);
                    
                } else {//if(Texto.phrase(t2).size() > 1)
                    
                    t = t2.toUpperCase();
                    
                }//if(Texto.phrase(t2).size() > 1)
                
                txt.addAll(Arrays.asList(r.Read().split("\n")));
                
                controller.p3(
                    new session(
                        doc,
                        new Object_xml_document_one(txt, t).Doc(),
                        MyFont()
                    )
                );
                
            }//case 0
            
            case 1 ->{
                
                var x = 1;
                
                do{
                    
                    Action_session_open o = new Action_session_open(r.Read(x));
                    
                    if(o.Val(false)){
                        
                        if(o.Val(true)){
                            
                            t = o.Text(true);
                            
                        } else {//if(o.Val(true))
                            
                            txt.add(o.Text(true));
                            
                        }//if(o.Val(true))
                        
                    }//if(o.Val(false))
                    
                    x++;
                    
                }while(x > 1 && x <= r.Max());
                
                controller.p3(
                    new session(
                        doc,
                        new Object_xml_document_one(txt, t).Doc(),
                        MyFont()
                    )
                );
                
            }//case 1
            
            default -> {
                
                var t1 = Texto.substring(r.Arq(), new char[] {'\\','/'}, false);
                
                var t2 = Texto.substring(t1, '.', true);
                
                if(Texto.phrase(t2).size() > 1){
                    
                    t = Texto.title(t2);
                    
                } else {//if(Texto.phrase(t2).size() > 1)
                    
                    t = t2.toUpperCase();
                    
                }//if(Texto.phrase(t2).size() > 1)
                
                var dat = doc;
                
                var x = 1;
                
                do{
                    
                    Action_session_open o = new Action_session_open(r.Read(x));
                    
                    if(o.Val(false)){
                        
                        if(o.Val(true) && !txt.isEmpty()){
                            
                            txt.add(o.Text(true));
                            
                            dat.Add(
                                new Object_xml_document_one(txt, t).Doc(),
                                true
                            );
                            
                            t = o.Text(true);
                            
                            txt.clear();
                            
                        } else {//if(o.Val(true) && !txt.isEmpty())
                            
                            txt.add(o.Text(true));
                            
                        }//if(o.Val(true) && !txt.isEmpty())
                        
                    }//if(o.Val(false))
                    
                    x++;
                    
                }while(x > 1 && x <= r.Max());
                
                if(!txt.isEmpty()){
                    
                    dat.Add(
                        new Object_xml_document_one(txt, t).Doc(),
                        true
                    );
                    
                    txt.clear();
                    
                }//if(!txt.isEmpty())
                
                Arq a = new Arq(doc.Local());
                
                if(a.Val()){
                    
                    Exec b = dat.Save(a);
                    
                    if(b.Val()){
                        
                        controller.p1s(new ReadWrite(dat, MyFont()));
                        
                    } else {//if(b.Val())
                        
                        Err(b.Type(),b.Message());
                        
                    }//if(b.Val())
                    
                } else {//if(a.Val())
                    
                    Err(a.Type(),a.Message());
                    
                }//if(a.Val())
                
            }//default
            
        }//switch(sub)
        
    }//session_open
    
    private static void session_open(
        xml_document doc,
        xml_document_one one,
        String title,
        Read r
    )
    {
        
        if(r.Max() <= 100){
            
            var next = true;
            
            var num = 1;
            
            do{
                
                var text = Texto.text(r.Read(num), exclude_document_function);
                
                if(text.length() >= 3){
                    
                    session_open_file(doc, r);
                    next = false;
                    
                }//if(text.length() >= 3)
                
                num++;
                
            }while(next && num > 1 && num <= r.Max());
            
            if(next) session_save(doc, one, title);
            
        } else {//if(r.Max() <= 100)
            
            session_save(doc, one, title);
            
        }//if(r.Max() <= 100)
        
    }//session_open
    
    private static void session_submit(
        xml_document doc,
        xml_document_one one,
        String title,
        boolean confirm
    ){
        
        if(confirm){
            
            var cond1 = Texto.text(title).length() >= 3;
            
            var cond2 = Texto.text(title).length() <= 15 || Texto.contains(
                title,
                new char[]{'\\','/'}
            );
            
            boolean acept;
            
            if(cond1 && cond2){
                
                acept = true;
                
                if(!one.getText().isEmpty()){
                    
                    var t = one.getText();
                    
                    var proc = 0;
                    
                    do{
                        
                        acept = Texto.text(
                            t.get(proc),
                            exclude_document_function
                        ).isBlank();
                        
                        proc++;
                        
                    }while(acept && proc > 0 && proc < t.size());
                    
                }//if(!one.getText().isEmpty())
                
            } else {//if(cond1 && cond2)
                
                acept = false;
                
            }//if(cond1 && cond2)
            
            if(acept){
                
                var next = true;
                
                final String[] ext = {"txt", "md", "MD", "TXT", "ini"};
                
                var address_complete_files = Texto.contains(
                    title,
                    new char[] {'/','\\'}
                );
                
                var x = 0;
                
                do{
                    
                    if(address_complete_files){
                        
                        var sub = "";
                        
                        List<String> node = new ArrayList();
                        
                        for(var y = 0; y < title.length(); y++){
                            
                            var ds = title.charAt(y);
                            
                            switch(ds){
                                
                                case '\\', '/' -> {
                                    
                                    if(!Texto.arq_no_extension(sub).isBlank())
                                    {node.add(Texto.arq_no_extension(sub));}
                                    
                                    sub = "";
                                    
                                }//case '\\', '/'
                                
                                default -> sub += ds;
                                
                            }//switch(ds)
                            
                        }//for(var y = 0; y < title.length(); y++)
                        
                        if(node.size() > 1){
                            
                            var demo = "";
                            
                            for(var y = 0; y < node.size(); y++){
                                
                                if(y > 0) demo += "\\";
                                
                                demo += Texto.arq_no_extension(node.get(y));
                                
                            }//for(var y = 0; y < node.size(); y++)
                            
                            demo += ".";
                            demo += ext[x];
                            
                            if(Arq.Dir(demo, false)){
                                
                                if(Reg.MegaByte(demo, false)){
                                    
                                    session_open(
                                        doc,
                                        one,
                                        title,
                                        new Arq(demo).Read()
                                    );
                                    
                                    next = false;
                                    
                                }//if(Reg.MegaByte(demo, false))
                                
                            }//if(Arq.Dir(demo, false))
                            
                        } else {//if(node.size() > 1)
                            
                            session_save(doc, one, title);
                            
                            next = false;
                            
                        }//if(node.size() > 1)
                        
                    } else {//if(address_complete_files)
                        
                        var y = 0;
                        
                        do{
                            
                            var tema = Doc().get(y);
                            tema += Texto.arq_no_extension(title);
                            tema += ".";
                            tema += ext[x];
                            
                            if(Arq.Dir(tema, false)){
                                
                                if(Reg.MegaByte(tema, false)){
                                    
                                    session_open(
                                        doc,
                                        one,
                                        title,
                                        new Arq(tema).Read()
                                    );
                                    
                                    next = false;
                                    
                                }//if(Reg.MegaByte(tema, false))
                                
                            }//if(Arq.Dir(tema, false))
                            
                            y++;
                            
                        }while(next && y > 0 && y < Doc().size());
                        
                    }//if(address_complete_files)
                    
                    x++;
                    
                }while(next && x > 0 && x < ext.length);
                
                if(next) session_save(doc, one, title);
                
            } else {//if(acept)
                
                session_save(doc, one, title);
                
            }//if(acept)
            
        } else {//if(confirm)
            
            session_save(doc, one, title);
            
        }//if(confirm)
        
    }//session_submit
    
    public static void session_confirm(
        xml_document doc,
        xml_document_one one,
        String title
    )
    {
        
        if(newFont(title)){
            
            controller.p2(new newFont(doc, one, Arq.Files(title), MyFont()));
            
        } else {//if(newFont(title))
            
            session_submit(doc, one, title, true);
            
        }//if(newFont(title))
        
    }//session_confirm
    
    private static void session_save_temp(
        xml_document doc,
        xml_document_one one,
        String title
    ){
        
        final var t = Texto.text(one.getTitle(), true);
        
        var node = "~";
            
        if(t.charAt(0) == '~'){
            
            node += Texto.AddRepeat(t.substring(1));
            
        } else {//if(t.charAt(0) == '~')
            
            node += t;
            
        }//if(t.charAt(0) == '~')
        
        one.setTitle(node);
        
        session_submit(doc, one, title, false);
        
    }//session_save_temp
    
    private static String TextNew(xml_document_one val){
        
        final char code[] = {'_','-',':',';'};
        
        List<String> demo = new ArrayList();
        
        if(val.getText().size() == 1){
            
            var txt = val.getText().get(0);
            
            if(Texto.phrase(val.getText().get(0), code).size() == 1){
                
                demo.add(Texto.phrase(txt, code).get(0));
                
            }//if(Texto.phrase(val.getText().get(0), code).size() == 1)
            
            if(Texto.phrase(txt, code).size() > 1){
                
                for(String t : Texto.phrase(txt, code)) demo.add(t);
                
            }//if(Texto.phrase(txt, code).size() > 1)
            
        }//if(val.getText().size() == 1)
        
        if(val.getText().size() > 1){
            
            for(String txt : val.getText()){
                
                if(Texto.phrase(val.getText().get(0), code).size() == 1){
                    
                    demo.add(Texto.phrase(txt, code).get(0));
                    
                }//if(Texto.phrase(val.getText().get(0), code).size() == 1)
                
                if(Texto.phrase(txt, code).size() > 1){
                    
                    for(String t : Texto.phrase(txt, code)) demo.add(t);
                    
                }//if(Texto.phrase(txt, code).size() > 1)
                
            }//for(String txt : val.getText())
            
        }//if(val.getText().size() > 1)
        
        if(val.getUrl().size() == 1){
            
            xml_document_link cod = val.getUrl().get(0);
            
            if(cod.lnk().Link(true).size() > 1){
                
                for(String txt : cod.lnk().Link(true))
                {demo.add(txt);}
                
            }//if(cod.lnk().Link(true).size() > 1)
            
            if(Texto.phrase(cod.name(), code).size() == 1)
            {demo.add(Texto.phrase(cod.name(), code).get(0));}
            
            if(Texto.phrase(cod.name(), code).size() > 1){
                
                for(String txt : Texto.phrase(cod.name(), code))
                {demo.add(txt);}
                
            }//if(Texto.phrase(cod.name(), code).size() > 1)
            
        }//if(val.getUrl().size() == 1)
        
        if(val.getUrl().size() > 1){
            
            for(xml_document_link cod : val.getUrl()){
                
                if(cod.lnk().Link(true).size() > 1){
                    
                    for(String txt : cod.lnk().Link(true))
                    {demo.add(txt);}
                    
                }//if(cod.lnk().Link(true).size() > 1)
                
                if(Texto.phrase(cod.name(), code).size() == 1)
                {demo.add(Texto.phrase(cod.name(), code).get(0));}
                
                if(Texto.phrase(cod.name(), code).size() > 1){
                    
                    for(String txt : Texto.phrase(cod.name(), code))
                    {demo.add(txt);}
                    
                }//if(Texto.phrase(cod.name(), code).size() > 1)
                
            }//for(xml_document_link cod : val.getUrl())
            
        }//if(val.getUrl().size() > 1)
        
        if(demo.isEmpty()){
            
            return "";
            
        } else {//if(demo.isEmpty())
            
            var value = "";
            
            if(demo.size() == 1){
                
                value += Texto.arq(demo.get(0));
            
            } else {//if(demo.size() == 1)
                
                for(String txt : demo) value += Texto.arq(txt);
                
            }//if(demo.size() == 1)
            
            return value;
            
        }//if(demo.isEmpty())
        
    }//TextNew(xml_document_one val)
    
    public static void session_cancel(
        xml_document doc,
        xml_document_one one,
        String title
    )
    {
            
        List<String> demo = new ArrayList();
        
        int id;
        
        if(doc.List().isEmpty()){
            
            id = -1;
            
        }else if(doc.List().size() == 1){//if(doc.List().isEmpty())
            
            id = 0;
            
        } else {//if(doc.List().isEmpty())
            
            for(xml_document_one x : doc.List())
            {demo.add(x.getTitle());}

            id = Order.Proc(demo, title);

        }//if(doc.List().isEmpty())
        
        boolean no_save_temp;
        
        if(id >= 0 && id < doc.List().size() && !doc.List().isEmpty()){
            
            no_save_temp = TextNew(doc.List().get(id)).equals(TextNew(one));
            
        } else {//if(id >= 0 && id < doc.List().size() && !doc.List().isEmpty())
            
            no_save_temp = false;
            
        }//if(id >= 0 && id < doc.List().size() && !doc.List().isEmpty())
        
        // Não criar item temporário?
        if(no_save_temp){
            
            controller.p1s(
                new ReadWrite(
                    doc,
                    MyFont(),
                    Texto.text(title, true)
                )
            );
            
        } else {//if(no_save_temp)
            
            session_save_temp(doc, one, title);
            
        }//if(no_save_temp)
        
    }//session_cancel
    
    public static void session(xml_document doc, xml_document_one one){
        
        if(xml_val()){
            
            controller.p3(new session(doc, one, MyFont()));
            
        } else {//if(xml_val())
            
            Exit(doc);
            
        }//if(xml_val())
    
    }//session(xml_document doc, xml_document_one one)
    
    public static void ReadWrite_submit(xml_document doc, String input){
            
        xml_document_one novo = new xml_document_one();
        
        novo.setTitle(
            Texto.text(
                input,
                exclude_document_function
            ).isBlank() ? "" : Texto.title(input)
        );
        
        // Abrir o MENU de opções!
        controller.p2(new DocumentView(doc, novo, MyFont()));
        
    }//ReadWrite_submit(xml_document doc,String input)
    
    public static void ReadWrite_submit(
        xml_document doc,
        xml_document_one one,
        String input
    )
    {
        
        if(
            Texto.text(
                input,
                exclude_document_function
            ).isBlank()
        )
        {
            
            if(newFont(input)){
                
                controller.p2(new newFont(doc, Arq.Files(input), MyFont()));
                
            } else {//if(newFont(input))
                
                session(doc, one);
                
            }//if(newFont(input))
            
        } else {//if(Texto.text...
            
            ReadWrite_submit(doc, input);
            
        }//if(Texto.text...
        
    }//ReadWrite_submit(xml_document doc, xml_document_one one, String input)
    
    public static void ReadWrite(xml_document doc){
        
        if(xml_val()){
            
            xml_config x = xml();
            
            var id = x.Proc(doc.getTitle());
            
            if(x.learn().isEmpty() && id >= 0 && id < x.learn().size()){
                
                xml_config_one save = x.learn().get(id);
                
                save.Update();
                
                x.Del(id);
                
                x.Add(save);
                
            } else {//if(x.learn().isEmpty() && id >= 0 && id < x.learn()...
                
                x.Add(new xml_config_one(doc.getTitle(), doc.Local()));
                
            }//if(x.learn().isEmpty() && id >= 0 && id < x.learn().size()
            
            Exec com = x.Save(new Arq(Action.xml_config()));
            
            if(com.Val()){
                
                xml_document edit = doc;
                
                if(doc.Write()) edit.Update();
                
                controller.p1s(new ReadWrite(edit, MyFont()));
                
            } else {//if(com.Val())
                
                Err(com.Type(),com.Message());
                
            }//if(com.Val())
            
        } else {//if(xml_val())
            
            Exit(doc);
            
        }//if(xml_val())
    
    }//ReadWrite(xml_document doc)
    
    public static void folder_xml_submit(String input){
        
        /* Nesta linha de código:                     **
        ** A função deverá ser acionada quando houver **
        ** um texto escrito no formulário:            **
        ** "Folder XML"                               **
        **                                            **
        ** ------------------------------------------ **
        **                                            **
        ** A sua função deverá ser:                   **
        ** Criar um arquivo na pasta                  **
        ** Documentos ou na pasta principal           **
        ** Se não houver:                             **
        ** 'BARRA' OU 'contra-barra' no texto.        **
        **                                            **
        ** ------------------------------------------ **
        **                                            **
        ** Caso haja:                                 **
        ** Deverá verificar se o texto                **
        ** digitado no formulário:                    **
        ** CORRESPONDE À UM ENDEREÇO DE ARQUIVO       **
        ** e se esse endereço não entra na pasta      **
        ** desse projeto Java...                      */
        
    }//folder_xml_submit(String input)
    
    private static void folder_xml_submit(xml_document doc){
        
        var direct = true;
        
        if(!doc.List().isEmpty()){
            
            var x = 0;
            
            do{
                
                direct = doc.List().get(x).getTitle().charAt(0) != '~';
                
                x++;
                
            }while(direct && x > 0 && x < doc.List().size());
            
        }//if(!doc.List().isEmpty())
        
        if(direct){
            
            controller.p1s(new ReadWrite(doc, MyFont()));
            
        } else {//if(direct)
            
            controller.p2(new DeleteSaveTemp(doc, MyFont()));
            
        }//if(direct)
        
    }//folder_xml_submit(xml_document doc)
    
    public static void folder_xml_submit(Domain menu, String input){
        
        if(newFont(Texto.text(input, true)) && xml_val()){
            
            controller.p2(new newFont(xml(), Arq.Files(input), MyFont()));
            
        } else if(
            menu.index() >= 0 &&
            menu.index() < xml().learn().size() &&
            !xml().learn().isEmpty() &&
            Texto.text(input, exclude_document_function).isBlank() &&
            xml_val()
        )
        {
            
            xml_config_one id = xml().learn().get(menu.index());
            
            switch(id.Cond()){
                
                case write ->{
                    
                    Arq cod = new Arq(id.Local());
                    
                    if(cod.Val()){
                    
                        folder_xml_submit(
                            new xml_document(
                                cod.Read(),
                                Arq.Dir(id.Local(), true)
                            )
                        );
                        
                    } else {//if(cod.Val())
                        
                        Err(cod.Type(), cod.Message());
                        
                    }//if(cod.Val())
                    
                }//case write
                
                case readonly ->{
                    
                    Arq cod = new Arq(id.Local());
                    
                    if(cod.Val()){
                    
                        folder_xml_submit(
                            new xml_document(
                                cod.Read(),
                                false
                            )
                        );
                        
                    } else {//if(cod.Val())
                        
                        Err(cod.Type(), cod.Message());
                        
                    }//if(cod.Val())
                    
                }//case readonly
                
                case not ->{
                    
                    controller.p2(new DeletDocumentNot(xml(), MyFont()));
                    
                }//case not
                
            }//switch(id.Cond())
            
        } else if(xml_val()){//if(newFont(input))
            
            folder_xml_submit(input);
            
        } else {//if(newFont(input))
            
            Exit();
            
        }//if(newFont(input))
        
    }//folder_xml_submit(Domain menu, String input)
    
    public static void folder_xml(xml_config xml_val){
        
        Arq reset = new Arq(xml_config());
        
        if(reset.Val()){
            
            var user = xml_val.Save(reset);
            
            if(user.Val()){
                
                controller.p1s(new folder_xml(xml_val,MyFont()));
                
            } else {//if(user.Val())
                
                Err(user.Type(), user.Message());
                
            }//if(user.Val())
            
        } else {//if(reset.Val())
            
            Err(reset.Type(), reset.Message());
            
        }//if(reset.Val())
        
    }//folder_xml(xml_config xml)
    
    public static void folder_xml(){
        
        Arq reset = new Arq(xml_config());
        
        if(xml_val()){
            
            controller.p1s(new folder_xml(xml(),MyFont()));
            
        } else {//if(xml_val())
            
            Err(reset.Type(), reset.Message());
            
        }//if(xml_val())
        
    }//folder_xml()
    
}//Action