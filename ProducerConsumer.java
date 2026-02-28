class SharedBuffer{
    int data;
    boolean available=false;
    synchronized void produce(int value){
        while(available){
            try{wait();}
            catch(Exception e){}
        }
        data=value;
        available=true;
        System.out.println("Prouced:"+data);
        notify();
    }

    synchronized void consume()
    {
        while(!available){
            try{wait();}
            catch(Exception e){}

        }
        System.out.println("Consumed:"+data);
        available=false;
        notify();

    }
}

class Producer extends Thread{
    SharedBuffer buffer;
    Producer(SharedBuffer b){
        buffer=b;
    }
    public void run(){
        for(int i=1;i<=5;i++){
            buffer.produce(i);
            try{Thread.sleep(500);}
            catch(Exception e){}
        }
    }
}

class Consumer extends Thread{
    SharedBuffer buffer;
    Consumer(SharedBuffer b){
        buffer=b;
    }
    public void run(){
        for(int i=1;i<=5;i++){
            buffer.consume();
            try{Thread.sleep(1000);}
            catch(Exception e){}
            
        }
    }
}

public class ProducerConsumer{
    public static void main(String[] args) {
        SharedBuffer b=new SharedBuffer();
        new Producer(b).start();
        new Consumer(b).start();
    }
}