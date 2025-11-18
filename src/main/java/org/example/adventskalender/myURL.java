package org.example.adventskalender;

public class myURL {
    private String _url = "";
    private static final myURL instance = new myURL();

    private myURL() {

    }

    public void SetUrl(String url)
    {_url = url;}

    public String GetUrl()
    {return _url;}

    public static myURL getInstance()
    {
        return instance;
    }

}
