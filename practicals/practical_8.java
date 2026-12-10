class MyThread extends Thread{
    @Override 
    public void run(){
        for(int i =1; i<=5; i++){
            System.out.println(getName() + i);
            try{
                Thread.sleep(1000);
            }catch(InterruptedException e){
                System.out.println(e.getMessage());
            }
        }
    }
};

class NewTask implements Runnable{
    @Override 
     public void run(){
        for(int i =1; i<=5; i++){
            System.out.println(Thread.currentThread().getName() + i);
            try{
                Thread.sleep(1000);
            }catch(InterruptedException e){
                System.out.println(e.getMessage());
            }
        }
    }
}

public class practical_8{
    public static void main(String args[]){
        MyThread t1 = new MyThread();
        MyThread t2 = new MyThread();
        MyThread t3 = new MyThread();

        NewTask Task = new NewTask();
        Thread t4 = new Thread(Task);
        t4.setName("Thread-D");
        try{
            t1.join();
            t4.join();
        }catch(InterruptedException e){
            System.out.println(e.getMessage());
        }
        

        t1.setName("Thread-A");
        t1.setPriority(Thread.MAX_PRIORITY);
        System.out.println(t1.getPriority());
        t1.start();
        t2.setName("Thread-B");
        t2.setPriority(Thread.NORM_PRIORITY);
        System.out.println(t2.getPriority());
        t2.start();
        t3.setName("Thread-C");
        t3.setPriority(Thread.MIN_PRIORITY);
       System.out.println(t3.getPriority());
        t3.start();
        t4.start();
    }
}