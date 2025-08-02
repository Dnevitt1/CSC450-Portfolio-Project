public class Main {

    static class counterUp extends Thread {
        public void run(){
            for(int i=0; i<=20; i++){
                System.out.println(i);
            }
        }
    }

    static class counterDown extends Thread{
        public void run(){
            for (int i=20; i>=0; i--){
                System.out.println(i);
            }
        }
    }

    public static void main (String [] args){
        counterUp upThread = new counterUp();
        counterDown downThread = new counterDown();

        upThread.start();

        try {
            upThread.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        downThread.start();
    }
}
