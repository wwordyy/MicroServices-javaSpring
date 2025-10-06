package org.example.orderservice.service;

import jakarta.mail.MessagingException;
import org.aspectj.weaver.ast.Or;
import org.example.orderservice.dto.ProductClientDTO.ProductDTO;
import org.example.orderservice.model.Cheque;
import org.example.orderservice.model.Order;
import org.example.orderservice.repository.ChequeRepo;
import org.example.orderservice.repository.ProductInBasketRepo;
import org.example.orderservice.util.Calculate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@Transactional(readOnly = true)
public class ChequeService {

    private final ChequeRepo chequeRepo;
    private final OrderService orderService;
    private final EmailService emailService;

    @Autowired
    public ChequeService(ChequeRepo chequeRepo, OrderService orderService, EmailService emailService) {
        this.chequeRepo = chequeRepo;
        this.orderService = orderService;
        this.emailService = emailService;
    }


    @Transactional
    public Cheque save(Cheque cheque) {
        return chequeRepo.save(cheque);
    }

    public Cheque createCheque(int orderId) {
        Optional<Order> order = orderService.findById(orderId);

        if (!order.isPresent()) {
           return null; // Заглушка, надо заменить на обработку ошибки
        }


        int idBasket = order.get().getBasket().getId();
        long sumOrder = Calculate.getSumOrder(idBasket);

        Cheque cheque = order.get().getCheque();

        cheque.setCheckIssueDate(LocalDateTime.now());
        cheque.setTotalPrice(sumOrder);
        cheque.setOrder(order.get());

        chequeRepo.save(cheque);


        return chequeRepo.save(cheque);
    }



    public void sendEmail(String emailAddress, Cheque cheque) {
        try {
            String subject = "Thank you for your purchase by TechnoMir!";

            emailService.sendEmail(emailAddress, subject, compilationContent(cheque));
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }

    private String compilationContent(Cheque cheque) {

        StringBuilder content = new StringBuilder();

        content.append("В магазине TechnoMir была совершена покупка на сумму: ");
        content.append(cheque.getTotalPrice());
        content.append("₽");
        content.append("\n");
        content.append("Время покупки: ");
        content.append(cheque.getCheckIssueDate());
        content.append("\n");
        content.append("Номер заказа: ");
        content.append(cheque.getOrder().getOrderNumber());
        content.append("\n");
        content.append("Спасибо за покупку!");

        return content.toString();
    }
}

