
package concurrency;

import model.Order;
import model.OrderStatus;

public class KitchenWorker implements Runnable {

    private KitchenQueue queue;



    public KitchenWorker(
            KitchenQueue queue) {

        this.queue = queue;



    }

    @Override
    public void run() {

        while (!Thread.currentThread().isInterrupted()) {

            Order order = queue.getNextOrder();

            if (order == null) {
                break;
            }

            

            order.setStatus(OrderStatus.ACCEPTED);


            order.setStatus(OrderStatus.PREPARING);


            try {

                Thread.sleep(3000);

            } catch (InterruptedException e) {

                Thread.currentThread().interrupt();

                break;

            }

            order.setStatus(OrderStatus.READY);


          

        }

    }
}
