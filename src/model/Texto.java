/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.Texto to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.util.List;
import java.util.ArrayList;
import java.util.LinkedList;

/**
 *
 * @author josue
 */
public class Texto {
    
    private static char[] exclude = {'_', '|'};
    
    public static String text(String text, boolean remove_char){
        
        var txt = "";
        
        if(text.length() >= 1){
            
            var line = false;
            var space = false;
            var digit = false;
            
            for(int i = 0; i < text.length(); i++){
                
                switch(text.charAt(i)){
                    
                    case ' ' ->{
                        
                        if(digit)
                        space = true;
                        
                    }//case ' '
                    
                    case '\t', '\f', '￿', '' ->{
                        
                        if(remove_char){
                            
                            if(digit)
                            space = true;
                            
                        } else {//if(remove_char)
                            
                            txt += text.charAt(i);
                            
                        }//if(remove_char)
                        
                    }//case '\t', '\f', '￿', ''
                    
                    case '\n' ->{
                        
                        if(digit)
                        line = true;
                        
                    }//case '\n'
                    
                    default -> {
                        
                        if(line){
                            
                            txt += "\n";
                            txt += text.charAt(i);
                            
                        } else if(space){//if(line)
                            
                            txt += " ";
                            txt += text.charAt(i);
                            
                        } else {//if(line)
                            
                            txt += text.charAt(i);
                            
                        }//if(line)
                        
                        digit = true;
                        space = false;
                        line = false;
                        
                    }//default
                    
                }//switch(text.charAt(i))
                
            }//for(int i = 0; i < text.length(); i++)
            
        }//if(text.length() >= 1)
        
        return txt;
        
    }//text(String text, boolean remove_char)
    
    public static String text(String text, char[] exclude){
        
        var value = "";
        
        if(text.length() >= 1 && exclude.length > 1){
            
            final var space = " ";
            
            String val = "";
            
            for(int p = 0; p < text.length(); p++){
                
                char ds = text.charAt(p);
                
                if(exclude.length == 1){
                    
                    if(ds == exclude[0]){
                        
                        val += space;
                        
                    } else {//if(ds == exclude[0])
                        
                        val += ds;
                        
                    }//if(ds == exclude[0])
                    
                } else {//if(exclude.length == 1)
                    
                    var proc = 0;
                    var loop = true;
                    
                    do{
                        
                        if(ds == exclude[proc]){
                            
                            val += space;
                            loop = false;
                            
                        }//if(ds == exclude[proc])
                        
                        proc++;
                        
                    }while(loop && proc > 0 && proc < exclude.length);
                    
                    if(loop) val += ds;
                    
                }//if(exclude.length == 1)
                
            }//for(int p = 0; p < text.length(); p++)
            
            value = text(val, true);
        
        }//if(text.length() >= 1 && exclude.length > 1)
        
        return value;
        
    }//text(String text, char[] exclude)
    
    public static String text(String text)
    {return text(text, exclude);}
    
    public static List<String> phrase(String text, boolean remove_char){
        
        List<String> tem = new ArrayList();
        
        if(text.length() >= 1){
            
            var txt = "";
            var space = false;
            
            var z = 0;
            
            do{
                
                switch(text.charAt(z)){
                    
                    case '\n', ' ' ->{
                        
                        if(space){
                            
                            tem.add(txt);
                            txt = "";
                            space = false;
                            
                        }//if(space)
                        
                    }//case '\n', ' '
                    
                    case '\t', '\f', '￿', '' ->{
                        
                        if(remove_char){
                            
                            if(space){
                                
                                tem.add(txt);
                                txt = "";
                                space = false;
                                
                            }//if(space)
                            
                        } else {//if(remove_char)
                            
                            txt += text.charAt(z);
                            space = true;
                            
                        }//if(remove_char)
                        
                    }//case '\t', '\f', '￿', ''
                    
                    default ->{
                        
                        txt += text.charAt(z);
                        space = true;
                        
                    }//default
                    
                }//switch(text.charAt(z))
                
                z++;
                
            }while(z > 0 && z < text.length()); 
            
            if(space) tem.add(txt);
            
        }//if(text.length() >= 1)
        
        //if(tem.isEmpty()) tem.add("");
        
        return tem;
        
    }//phrase(String text, boolean remove_char)
    
    public static List<String> phrase(String text, char[] exclude){
        
        var value = new ArrayList();
        
        if(text.length() >= 1 && exclude.length > 1){
            
            final var space = " ";
            
            String val = "";
            
            for(int p = 0; p < text.length(); p++){
                
                char ds = text.charAt(p);
                
                if(exclude.length == 1){
                    
                    if(ds == exclude[0]){
                        
                        val += space;
                        
                    } else {//if(ds == exclude[0])
                        
                        val += ds;
                        
                    }//if(ds == exclude[0])
                    
                } else {//if(exclude.length == 1)
                    
                    var proc = 0;
                    var loop = true;
                    
                    do{
                        
                        if(ds == exclude[proc]){
                            
                            val += space;
                            loop = false;
                            
                        }//if(ds == exclude[proc])
                        
                        proc++;
                        
                    }while(loop && proc > 0 && proc < exclude.length);
                    
                    if(loop) val += ds;
                    
                }//if(exclude.length == 1)
                
            }//for(int p = 0; p < text.length(); p++)
            
            value.addAll(phrase(val, true));
        
        }//if(text.length() >= 1 && exclude.length > 1)
        
        return value;
        
    }//phrase(String text, char[] exclude)
    
    public static List<String> phrase(String text)
    {return phrase(text, exclude);}
    
    public static String capitalize(String phrase){
        
        var txt = "";
        
        if(phrase.length() > 1){
            
            var cap = true;
            
            for(int p = 0; p < phrase.length(); p++){
                
                if(cap){
                    
                    switch(phrase.charAt(p)){
                        
                        case '￿', '' -> {}
                        
                        case ' ',
                            '\t',
                            '\n',
                            '\f',
                            '\\',
                            '\'',
                            '"',
                            '/',
                            '(',
                            ')',
                            '[',
                            ']',
                            '{',
                            '}',
                            '0',
                            '1',
                            '2',
                            '3',
                            '4',
                            '5',
                            '6',
                            '7',
                            '8',
                            '9',
                            '-',
                            '_'
                        -> txt += phrase.charAt(p);
                        
                        default ->{
                            
                            txt += phrase.toUpperCase().charAt(p);
                            cap = false;
                            
                        }//default
                        
                    }//switch(phrase.charAt(p))
                    
                } else {//if(cap)
                    
                    txt += phrase.toLowerCase().charAt(p);
                    
                }//if(cap)
                
            }//for(int p = 0; p < phrase.length(); p++)
            
        }//if(phrase.length() > 1)
        
        return txt;
        
    }//capitalize(String phrase)
    
    public static String title(String text){
        
        var txt = "";
        
        String[] articles = {
            "no",
            "na",
            "nos",
            "nas",
            "um",
            "uma",
            "uns",
            "umas",
            "dois",
            "duas",
            "de",
            "do",
            "da",
            "dos",
            "das",
            "pôs",
            "pos",
            "após",
            "apos",
            "os",
            "as",
            "às",
            "em",
            "ue",
            "ué",
            "uè",
            "uê"
        };
        
        if(phrase(text).size() > 1){
            
            var note = true;
            
            for(String p : phrase(text)){
                
                if(note){
                    
                    txt += capitalize(p);
                    note = false;
                    
                } else if(p.length() == 1){//if(note)
                    
                    txt += " ";
                    txt += p.toLowerCase();
                    
                } else {//if(note)
                    
                    txt += " ";
                    
                    boolean article = true;
                    int t = 0;
                    
                    var node = "";
                    
                    for(int i = 0; i < p.length(); i++){
                        
                        switch(p.toLowerCase().charAt(i)){
                            
                            case ':',
                                 ';',
                                 ',',
                                 '.',
                                 '!',
                                 '?',
                                 '-' ->{}
                            
                            default -> node += p.toLowerCase().charAt(i);
                            
                        }//switch(p.toLowerCase().charAt(i))
                        
                    }//for(int i = 0; i < p.length(); i++)
                    
                    do{
                        
                        if(node.equalsIgnoreCase(articles[t])){

                            txt += p.toLowerCase();
                            article = false;

                        }//if(p.equalsIgnoreCase(articles[t]))

                        t++;

                    }while(t > 0 && t < articles.length && article);

                    if(article)
                    {txt += capitalize(p);}

                }//if(note)

            }//for(String p : phease(true))
            
        }//if(phrase(text).size() > 1)
        
        return txt;
        
    }//title(String text)
    
    public static String arq(String text){
        
        var txt = "";
        
        var space = false;
        var demo = true;
        
        if(!phrase(text).isEmpty()){
            
            for(String p : phrase(text)){
                
                if(space){
                    
                    if(demo) txt += "_";
                    
                } else {//if(line)
                    
                    space = true;
                    
                }//if(line)
                
                for(int i = 0; i < p.length(); i++){
                    
                    switch(p.toLowerCase().charAt(i)){
                        
                        case 'a',
                             'à',
                             'á',
                             'ã',
                             'â',
                             'ä',
                             'ª' -> {
                            
                            txt += "a";
                            demo = true;
                            
                        }
                        
                        case 'c',
                             'ç' -> {
                            
                            txt += "c";
                            demo = true;
                            
                        }
                        
                        case 'e',
                             'é',
                             'è',
                             'ê',
                             'ë' -> {
                            
                            txt += "e";
                            demo = true;
                            
                        }
                        
                        case 'i',
                             'í',
                             'ì',
                             'î',
                             'ï' -> {
                            
                            txt += "i";
                            demo = true;
                            
                        }
                        
                        case 'o',
                             'ó',
                             'ò',
                             'õ',
                             'ô',
                             'ö',
                             'º' -> {
                            
                            txt += "o";
                            demo = true;
                            
                        }
                        
                        case 'u',
                             'ú',
                             'ù',
                             'û',
                             'ü' -> {
                            
                            txt += "u";
                            demo = true;
                            
                        }
                        
                        case 'y',
                             'ý' -> {
                            
                            txt += "y";
                            demo = true;
                            
                        }
                        
                        case '_',
                            '\n',
                            '\t',
                            '\f',
                            '\\',
                            '\'',
                             '"',
                             '-',
                             '/',
                             '|',
                             ':',
                             ';',
                             '?',
                             '!',
                             '@',
                             '#',
                             '*',
                             '&',
                             '$',
                             '§',
                             '₢',
                             '%',
                             '¨',
                             '+',
                             '=',
                             '`',
                             '´',
                             '^',
                             '~',
                             '<',
                             '>',
                             '.',
                             ',',
                             '¹',
                             '²',
                             '³',
                             '£',
                             '¢',
                             '¬',
                             '[',
                             ']',
                             '{',
                             '}',
                             '(',
                             ')',
                             '￿',
                             '' -> {
                            
                            if(i > 0 && i < p.length()-1 && demo) txt += "-";
                            demo = false;
                            
                        }//case

                        default -> {

                            txt += p.toLowerCase().charAt(i);
                            demo = true;

                        }//default

                    }//switch(p.charAt(i))

                }//for(int i = 0; i < p.length(); i++)

            }//for(String p : phrase(true))

        }//if(!phrase(text).isEmpty())

        return txt;
        
    }//arq(String text)
    
    private static boolean minus(String text, String less_than){
        
        long min = 0L;
        long max = 0L;
        
        char[] alphabet = {
            '_',
            '0',
            '1',
            '2',
            '3',
            '4',
            '5',
            '6',
            '7',
            '8',
            '9',
            'a',
            'b',
            'c',
            'd',
            'e',
            'f',
            'g',
            'h',
            'i',
            'j',
            'k',
            'l',
            'm',
            'n',
            'o',
            'p',
            'q',
            'r',
            's',
            't',
            'u',
            'w',
            'y',
            'x',
            'z'
        };
        
        for(int smaller = 0; smaller < text.length(); smaller++){
            
            int sum = 0;
            boolean loop = true;
            
            do{
                
                if(text.charAt(smaller) == alphabet[sum]){
                    
                    min = (min * (long)alphabet.length) + (long)sum;
                    loop = false;
                    
                }//if(text.charAt(smaller) == alphabet[sum])
                
                sum++;
                
            }while(sum > 0 && sum < alphabet.length && loop);
            
            if(loop) min = (min*(long)alphabet.length) + (long)alphabet.length;
            
        }//for(int smaller = 0; smaller < text.length(); smaller++)
        
        for(int bigger = 0; bigger < less_than.length(); bigger++){
            
            int sum = 0;
            boolean loop = true;
            
            do{
                
                if(less_than.charAt(bigger) == alphabet[sum]){
                    
                    max = (max * (long)alphabet.length) + (long)sum;
                    loop = false;
                    
                }//if(less_than.charAt(bigger) == alphabet[sum])
                
                sum++;
                
            }while(sum > 0 && sum < alphabet.length && loop);
            
            if(loop) max = (max*(long)alphabet.length) + (long)alphabet.length;
            
        }//for(int bigger = 0; bigger < less_than.length(); bigger++)
        
        return min < max;
        
    }//minus(String text, String less_than)
    
    public static boolean min(String text,String less_than){
        
        try{
            
            return minus(text,less_than);
            
        }catch(Exception e){
            
            return false;
            
        }
        
    }//min(String text,String less_than)
    
    private static String txtLocal(String loc){
        
        var txt = "";
        var i = 0;
        var l = 0;
        var val = true;
        var space = false;
        
        do{
            
            switch(loc.charAt(i)){
                
                case ' ' ->{
                    
                    if(i > 0 && !txt.isBlank()){
                        
                        space = true;
                        
                    }//if(i > 0 && !Texto.isBlank())
                    
                }//case ' '
                
                case '\n',
                     '\f',
                     '\t',
                     '\\',
                     '|',
                     '/',
                     ':',
                     '<',
                     '>',
                     '{',
                     '}',
                     '[',
                     ']',
                     'ª',
                     'º',
                     '\'',
                     '"',
                     '￿',
                     '' -> {
                    
                    if(l >= 2){
                        
                        val = false;
                        
                    } else {//if(Texto.length() >= 2)
                        
                        txt += "_";
                        
                    }//if(Texto.length() >= 2)
                    
                }//cases
                
                default ->{
                    
                    l++;
                    
                    if(space){
                        
                        txt += " ";
                        space = false;
                        
                    }//if(space)
                    
                    txt += loc.charAt(i);
                    
                }//default
                
            }//switch(loc.charAt(i))
            
            i++;
            
        }while(i > 0 && i < loc.length() && val);
        
        if(i >= 2 && i <= 10 && l > 1){
            
            return txt;
            
        } else {//if(i >= 2)
            
            return "run";
            
        }//if(i >= 2)
        
    }//txtLocal(String loc)
    
    public static String Local(String text){
        
        return text.trim().isBlank() ? "" : txtLocal(text.trim());
        
    }//Local(String loc)
    
    public static String AddRepeat(String repeated){
        
        var value = "";
        
        if(repeated.contains("_")){
            
            var before = "";
            var after = "";
            var divide = false;
            
            for(var i = 0; i < repeated.length(); i++){
                
                var ds = repeated.charAt(i);
                
                switch(ds){
                    
                    case '_' -> {
                        
                        if(divide){
                            
                            before += "_";
                            before += after;
                            after = "";
                            
                        } else {//if(divide)
                            
                            divide = true;
                            
                        }//if(divide)
                        
                    }//case '_'
                    
                    default -> {
                        
                        if(divide)
                        {after += ds;}
                        else
                        {before += ds;}
                        
                    }//default
                    
                }//switch(ds)
                
            }//for(var i = 0; i < repeated.length(); i++)
            
            var numeral = new Num(after);
            
            if(numeral.Val() && numeral.Num() > 0 && numeral.Num() <= 100){
                
                value += before;
                value += "_";
                value += Reg.Numb(numeral.Num()+1, 100);
                
            } else {//if(numeral.Val() && numeral.Num() > 0 && numeral.Num()...
                
                value += before;
                value += "_";
                value += after;
                value += "_001";
                
            }//if(numeral.Val() && numeral.Num() > 0 && numeral.Num() <= 100)
            
        } else {//if(repeated.contains("_"))
            
            value += repeated;
            value += "_001";
            
        }//if(repeated.contains("_"))
        
        return value;
        
    }//AddRepeat(String repeated)
    
    public static String arq_no_extension(String file_name){
        
        var tema = text(file_name);
        
        var t = "";
        
        if(!tema.isBlank()){
            
            final char[] acept_char = {
                ' ',
                '.',
                '-',
                '_',
                '0',
                '1',
                '2',
                '3',
                '4',
                '5',
                '6',
                '7',
                '8',
                '9',
                'a',
                'à',
                'á',
                'ã',
                'â',
                'b',
                'c',
                'ç',
                'd',
                'e',
                'é',
                'è',
                'ê',
                'f',
                'g',
                'h',
                'i',
                'í',
                'ì',
                'î',
                'j',
                'k',
                'l',
                'm',
                'n',
                'o',
                'ó',
                'ò',
                'ô',
                'õ',
                'p',
                'q',
                'r',
                's',
                't',
                'u',
                'ú',
                'ù',
                'û',
                'v',
                'w',
                'y',
                'ý',
                'x',
                'z'
            };
            
            for(var x = 0; x < tema.length(); x++){
                
                var y = 0;
                var loop = true;
                
                do{
                    
                    if(tema.toLowerCase().charAt(x) == acept_char[y]){
                        
                        t += tema.charAt(x);
                        
                        loop = false;
                        
                    }//if(tema.toLowerCase().charAt(x) == acept_char[y])
                    
                    y++;
                    
                }while(loop && y > 0 && y < acept_char.length);
                
            }//for(var x = 0; x < tema.length(); x++)
            
        }//if(!tema.isBlank())
        
        if(t.isBlank()){
            
            return "";
            
        } else {//if(t.isBlank())
            
            var val = "";
            
            var c = char_specific.other;
            
            for(var i = 0; i < t.length(); i++){
                
                switch(t.charAt(i)){
                    
                    case '.' -> c = char_specific.point;
                    
                    case '-' -> c = char_specific.hyphen;
                    
                    case '_' -> c = char_specific.underline;
                    
                    default -> {
                        
                        switch(c){
                            
                            case point, hyphen -> val += "-";
                            
                            case underline -> val += "_";
                            
                        }//switch(c)
                        
                        c = char_specific.other;
                        
                        val += t.charAt(i);
                        
                    }//default
                    
                }//switch(t.charAt(i))
                
            }//for(var i = 0; i < t.length(); i++)
            
            return val;
            
        }//if(t.isBlank())
        
    }//arq_no_extension(String file_name)
    
    public static boolean contains(String text, char[] contains){
        
        var contain = text.length() > contains.length && contains.length > 1;
        
        if(contain){
            
            var x = 0;
            
            do{
                
                var y = 0;
                
                do{
                    
                    contain = text.charAt(x) == contains[y];
                    
                    y++;
                    
                }while(!contain && y > 0 && y < contains.length);
                
                x++;
                
            }while(!contain && x > 0 && x < text.length());
            
        }//if(contain)
        
        return contain;
        
    }//contains(String text, char[] contain)
    
    public static int indexOf(String text, char proc, boolean first){
        
        final var init = -1;
        
        var value = init;
        
        if(text.length() > 1){
            
            if(first){
                
                var x = 0;
                
                do{
                    
                    if(text.charAt(x) == proc) value = x;
                    
                    x++;
                    
                }while(value == init && x > 0 && x < text.length());
                
            } else {//if(first)
                
                final var last = text.length()-1;
                
                var x = last;
                
                do{
                    
                    if(text.charAt(x) == proc) value = x;
                    
                    x--;
                    
                }while(value == init && x >= 0 && x < last);
                
            }//if(first)
            
        }//if(text.length() > 1)
        
        return value;
        
    }//indexOf(String text, char proc, boolean first)
    
    public static int ContChar(String text, char proc){
        
        int value = 0;
        
        if(text.length() > 1){
            
            for(var x = 0; x < text.length(); x++){
                
                if(text.charAt(x) == proc) value++;
                
            }//for(var x = 0; x < text.length(); x++)
            
        }//if(text.length() > 1)
        
        return value;
        
    }//ContChar(String text, char proc)
    
    public static String remove(String txt, char remove){
        
        if(txt.length() >= 1){
            
            var value = "";
            
            for(int i = 0; i < txt.length(); i++){
                
                if(txt.charAt(i) != remove) value += txt.charAt(i);
                
            }//for(int i = 0; i < txt.length(); i++)
            
            return value;
            
        } else {//if(txt.length() > 1)
            
            return "Texto.remove(String txt, char remove)";
            
        }//if(txt.length() >= 1)
        
    }//remove(String txt, char remove)
    
    public static String substring(String text, char separator, boolean first){
        
        String val = text(text);
        
        if(val.length() > 1){
            
            var txt = "";
            
            if(first){
                
                var add = 0;
                var loop = true;
                
                do{
                    
                    if(val.charAt(add) == separator){
                        
                        loop = false;
                        
                    } else {//if(val.charAt(add) == separator)
                        
                        txt += val.charAt(add);
                        
                    }//if(val.charAt(add) == separator)
                    
                    add++;
                    
                }while(loop && add > 0 && add < val.length());
                
            } else {//if(first)
                
                var clear = false;
                
                for(var add = 0; add < val.length(); add++){
                    
                    if(val.charAt(add) == separator){
                        
                        clear = true;
                        
                    } else if(val.charAt(add) == ' '){//if(val.charAt(add) ==...
                        
                        if(!txt.isBlank()) txt += " ";
                        
                    } else {//if(val.charAt(add) == separator)
                        
                        if(clear){
                            
                            txt = "";
                            
                            clear = false;
                            
                        }//if(clear)
                        
                        txt += val.charAt(add);
                        
                    }//if(val.charAt(add) == separator)
                    
                }//for(var add = 0; add < val.length(); add++)
                
            }//if(first)
            
            return txt;
            
        } else {//if(val.length() > 1)
            
            return "";
            
        }//if(val.length() > 1)
        
    }//substring(String text, char separator, boolean first)
    
    public static String substring(
        String text,
        char[] separator,
        boolean first
    )
    {
        
        String val = text(text, true);
        
        if(val.length() > 1 && separator.length > 1){
            
            var txt = "";
            
            if(first){
                
                var add = 0;
                var loop = true;
                
                do{
                    
                    var in_loop = true;
                    var proc = 0;
                    
                    do{
                        
                        in_loop = val.charAt(add) == separator[proc];
                        
                        proc++;
                        
                    }while(in_loop && proc > 0 && proc < separator.length);
                    
                    if(in_loop){
                        
                        loop = false;
                        
                    } else {//if(in_loop)
                        
                        txt += val.charAt(add);
                        
                    }//if(in_loop)
                    
                    add++;
                    
                }while(loop && add > 0 && add < val.length());
                
            } else {//if(first)
                
                var clear = false;
                
                for(var add = 0; add < val.length(); add++){
                    
                    var in_loop = true;
                    var proc = 0;
                    
                    do{
                        
                        in_loop = val.charAt(add) == separator[proc];
                        
                        proc++;
                        
                    }while(in_loop && proc > 0 && proc < separator.length);
                    
                    if(in_loop){
                        
                        clear = true;
                        
                    } else if(val.charAt(add) == ' '){//if(in_loop)
                        
                        if(!txt.isBlank()) txt += " ";
                        
                    } else {//if(in_loop)
                        
                        if(clear){
                            
                            txt = "";
                            
                            clear = false;
                            
                        }//if(clear)
                        
                        txt += val.charAt(add);
                        
                    }//if(in_loop)
                    
                }//for(var add = 0; add < val.length(); add++)
                
            }//if(first)
            
            return txt;
            
        } else {//if(val.length() > 1 && separator.length > 1)
            
            return "";
            
        }//if(val.length() > 1 && separator.length > 1)
        
    }//substring(String text, char[] separator, boolean first)
    
    public static LinkedList<String> Split(
        String text,
        char[] split,
        boolean InsertEnd
    )
    {
        
        //https://www.w3schools.com/java/java_linkedlist.asp
        LinkedList<String> value = new LinkedList();
        
        if(text.length() > 1 && split.length > 1){
            
            var txt = "";
            
            for(var x = 0; x < text.length(); x++){
                
                var y = 0;
                var character = false;
                
                do{
                    
                    character = split[y] == text.charAt(x);
                    
                    y++;
                    
                }while(!character && y > 0 && y < split.length);
                
                if(character){
                    
                    var doc = text(txt, false);
                    
                    if(!doc.isBlank()) value.addLast(doc);
                    
                    txt = "";
                    
                } else {//if(character)
                    
                    txt += text.charAt(x);
                    
                }//if(character)
                
            }//for(var x = 0; x < text.length(); x++)
            
            if(InsertEnd && !text(txt, false).isBlank())
            {value.addLast(text(txt, false));}
            
        }//if(text.length() > 1 && split.length > 1)
        
        return value;
        
    }//Split(String text, char[] split, boolean InsertEnd)
    
    public static LinkedList<String> Split(
        String text,
        char split,
        boolean InsertEnd
    )
    {
        
        //https://www.w3schools.com/java/java_linkedlist.asp
        LinkedList<String> value = new LinkedList();
        
        if(text.length() > 1){
            
            var txt = "";
            
            for(var x = 0; x < text.length(); x++){
                
                if(text.charAt(x) == split){
                    
                    var doc = text(txt, false);
                    
                    if(!doc.isBlank()) value.addLast(doc);
                    
                    txt = "";
                    
                } else {//if(text.charAt(x) == split)
                    
                    txt += text.charAt(x);
                    
                }//if(text.charAt(x) == split)
                
            }//for(var x = 0; x < text.length(); x++)
            
            if(InsertEnd && !text(txt, false).isBlank())
            {value.addLast(text(txt, false));}
            
        }//if(text.length() > 1)
        
        return value;
        
    }//Split(String text, char split, boolean InsertEnd)
    
    public static String Join(List<String> value, String join, boolean one){
        
        var string = "";
            
        List<String> demo = new ArrayList();
        
        if(value.size() == 1){
            
            var insert = value.get(0);
            
            var add = one ? text(insert, false) : insert;
            
            if(!add.isBlank()) demo.add(add);
            
        }//if(value.size() == 1)
        
        if(value.size() > 1){
            
            for(String insert : value){
                
                var add = one ? text(insert, false) : insert;
                
                if(!add.isBlank()) demo.add(add);
                
            }//for(String insert : value)
            
        }//if(value.size() > 1)
        
        if(demo.size() == 1) string = demo.get(0);
        
        if(demo.size() > 1){
            
            var split = false;
            
            for(String insert : demo){
                
                if(split){
                    
                    string += join;
                    
                } else {//if(split)
                    
                    split = true;
                    
                }//if(split)
                
                string += insert;
                
            }//for(String insert : demo)
            
        }//if(demo.size() > 1)
        
        return string;
        
    }//Join(List<String> value, String join)
    
    public static String Join(List<String> value, char join, boolean one){
        
        var string = "";
            
        List<String> demo = new ArrayList();
        
        if(value.size() == 1){
            
            var insert = value.get(0);
            
            String add;
            
            if(one){
                
                add = text(remove(insert, join), false);
                
            } else {//if(one)
                
                add = remove(insert, join);
                
            }//if(one)
            
            if(!add.isBlank()) demo.add(add);
            
        }//if(value.size() == 1)
        
        if(value.size() > 1){
            
            for(String insert : value){
                
                String add;
                
                if(one){
                    
                    add = text(remove(insert, join), false);
                    
                } else {//if(one)
                    
                    add = remove(insert, join);
                    
                }//if(one)
                
                if(!add.isBlank()) demo.add(add);
                
            }//for(String insert : value)
            
        }//if(value.size() > 1)
        
        if(demo.size() == 1) string = demo.get(0);
        
        if(demo.size() > 1){
            
            var split = false;
            
            for(String insert : demo){
                
                if(split){
                    
                    string += join;
                    
                } else {//if(split)
                    
                    split = true;
                    
                }//if(split)
                
                string += insert;
                
            }//for(String insert : demo)
            
        }//if(demo.size() > 1)
        
        return string;
        
    }//String Join(List<String> value, char join)
    
    public static String[] Converter(List<String> array){
        
        if(array.isEmpty()){
            
            return new String[] {};
            
        } else if(array.size() == 1){//if(array.size() > 1)
            
            return new String[] {array.get(0)};
            
        } else {//if(array.isEmpty())
            
            final var max = array.size();
            
            String[] value = new String[max];
            
            for(int i = 0; i < max; i++) value[i] = array.get(i);
            
            return value;
            
        }//if(array.isEmpty())
        
    }//Converter(List<String> from)
    
    public static boolean OnlyChar(String text, char only){
        
        if(text.isBlank()){
            
            return true;
            
        } else {//if(text.isBlank())
            
            var i = 0;
            var value = true;
            
            do{
                
                if(text.charAt(i) != ' ') value = text.charAt(i) == only;
                
                i++;
                
            }while(i > 0 && i < text.length() && value);
            
            return value;
            
        }//if(text.isBlank())
        
    }//OnlyChar(String text, char only)
    
    public static boolean OnlyChar(String text, char[] only){
        
        if(text.length() > 1 && only.length > 1){
            
            var value = true;
            var x = 0;
            
            do{
                
                if(text.charAt(x) != ' '){
                    
                    var character_not_found = true;
                    var y = 0;
                    
                    do{
                        
                        if(text.charAt(x) == only[y]){
                            
                            character_not_found = false;
                            
                        }//if(text.charAt(x) == only[y])
                        
                        y++;
                        
                    }while(y > 0 && y < only.length && character_not_found);
                    
                    if(character_not_found) value = false;
                    
                }//if(text.charAt(x) != ' ')
                
                x++;
                
            }while(x > 0 && x < text.length() && value);
            
            return value;
            
        } else {//if(text.length() > 1 && only.length > 1)
            
            return true;
            
        }//if(text.length() > 1 && only.length > 1)
        
    }//OnlyChar(String text, char[] only)
    
}//Texto