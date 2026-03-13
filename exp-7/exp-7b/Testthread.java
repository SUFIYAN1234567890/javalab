class Testthread {
  public static void main(String args[]){
    Goodmorning gm=new Goodmorning();
    Hellothread ht=new Hellothread();
    Welcomethread wt=new Welcomethread();
          gm.start();
          ht.start();
          wt.start();
    }
  }



