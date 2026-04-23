package com.example.b3_ss14_it210.service;


import com.example.b3_ss14_it210.config.HibernateUtils;
import com.example.b3_ss14_it210.entity.Order;
import com.example.b3_ss14_it210.entity.Product;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.StaleObjectStateException;


public class FlashSaleService {

    public void buyNow(Long productId, int quantity) {
        Session session = HibernateUtils.getSessionFactory().openSession();
        Transaction tx = null;

        try {
            tx = session.beginTransaction();

            Product product = session.get(Product.class, productId);

            if (product == null) {
                throw new RuntimeException("Sản phẩm không tồn tại!");
            }

            if (product.getStock() < quantity) {
                throw new RuntimeException("Hết hàng!");
            }

            product.setStock(product.getStock() - quantity);
            session.update(product);

            Order order = new Order();
            order.setStatus("SUCCESS");
            order.setProductId(productId);
            order.setQuantity(quantity);

            session.save(order);

            tx.commit();

            System.out.println("Mua thành công!");

        } catch (StaleObjectStateException e) {
            if (tx != null) tx.rollback();
            System.out.println("Hệ thống đang bận, vui lòng thử lại sau!");

        } catch (Exception e) {
            if (tx != null) tx.rollback();
            System.out.println("Lỗi: " + e.getMessage());

        } finally {
            session.close();
        }
    }
}
