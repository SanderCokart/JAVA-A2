package oefening8;

public class Function {
    public String replaceAll(String input){

        String output = input.replaceAll("[^a-zA-Z]","");

        return output;
    }
}
