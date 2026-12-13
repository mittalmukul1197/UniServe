
// package concurrency;

// import model.Order;
// import model.OrderStatus;

// public class KitchenWorker implements Runnable {

//     private KitchenQueue queue;



//     public KitchenWorker(
//             KitchenQueue queue) {

//         this.queue = queue;



//     }

//     @Override
//     public void run() {

//         while (!Thread.currentThread().isInterrupted()) {

//             Order order = queue.getNextOrder();

//             if (order == null) {
//                 break;
//             }

            

//             order.setStatus(OrderStatus.ACCEPTED);


//             order.setStatus(OrderStatus.PREPARING);


//             try {

//                 Thread.sleep(3000);

//             } catch (InterruptedException e) {

//                 Thread.currentThread().interrupt();

//                 break;

//             }

//             order.setStatus(OrderStatus.READY);


          

//         }

//     }
// }



package concurrency;

import model.Order;
import model.OrderStatus;
import repository.OrderRepository;

public class KitchenWorker implements Runnable {

    private KitchenQueue queue;
    private OrderRepository orderRepository;

    public KitchenWorker(
            KitchenQueue queue,
            OrderRepository orderRepository) {

        this.queue = queue;
        this.orderRepository = orderRepository;
    }

    @Override
    public void run() {

        while (!Thread.currentThread().isInterrupted()) {

            Order order = queue.getNextOrder();

            if (order == null) {
                break;
            }

            order.setStatus(OrderStatus.ACCEPTED);
            orderRepository.updateStatus(
                order.getOrderId(), "ACCEPTED"
            );

            System.out.println(
                "Order " + order.getOrderId() + " Accepted"
            );

            order.setStatus(OrderStatus.PREPARING);
            orderRepository.updateStatus(
                order.getOrderId(), "PREPARING"
            );

            System.out.println(
                "Order " + order.getOrderId() + " Preparing"
            );

            try {
                Thread.sleep(3000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }

            order.setStatus(OrderStatus.READY);
            orderRepository.updateStatus(
                order.getOrderId(), "READY"
            );

            System.out.println(
                "Order " + order.getOrderId() + " Ready!"
            );
        }
    }
}
