class Me{
    public static void main(String[]args){
       /*String s1 = "The quick brown fox jumped over the lazy dog";
       System.out.println(s1.length());
       char[]a=s1.toCharArray();
       System.out.println(a.length);
       System.out.println(a);     
      System.out.println(a[0]); 
       System.out.println(a[a.length-1]);
            System.out.println(s1.indexOf('T'));
            System.out.println(s1.indexOf('g'));
            */
           String s1= "washington";
           String s2=new String("washington");
           String s3= "WASHIONGTON";
           System.out.println(s1.equals(s2));
           System.out.println(s1.equals(s3));
           System.out.println(s1.equalsIgnoreCase(s3));

           System.out.println(s1.toLowerCase());
            System.out.println(s3.toLowerCase());
             System.out.println(s1.toLowerCase().equals(s3.toLowerCase()));

             System.out.println(s1.toUpperCase());
            System.out.println(s3.toUpperCase());
    }
}