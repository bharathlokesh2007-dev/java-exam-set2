class main{
    public static void main(String[] args) {
        int n = 100;
        int o = 80;
        int p = 90;
        int min;
        if(n < o && n < p)
        {
            min = n;
        }
        else if(o < p && o < p)
        {
            min = o;
        }
        else
        {
            min = p;
        }
        System.out.println(min);
    }
}