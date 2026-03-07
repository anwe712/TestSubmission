package com.app.main;

import java.util.List;

import com.app.dao.CustomerDAO;
import com.app.dao.OrderDAO;
import com.app.dao.impl.CustomerDAOImpl;
import com.app.dao.impl.OrderDAOImpl;
import com.app.entity.Customer;
import com.app.entity.Order;

public class MainApp {

	public static void main(String[] args) {

		CustomerDAO customerDAO = new CustomerDAOImpl();
		OrderDAO orderDAO = new OrderDAOImpl();

		Customer customer1 = customerDAO.getCustomerById(1);
		if (customer1 != null) {
			System.out.println(customer1.getCustomerName());
			System.out.println(customer1.getEmail());
		} else {
			System.out.println("Customer not found");
		}

		List<Customer> customers = customerDAO.getAllCustomers();

		for (Customer c : customers) {
			System.out.println("ID: " + c.getId());
			System.out.println("Name: " + c.getCustomerName());
			System.out.println("Email: " + c.getEmail());
		}

		Customer customer2 = customerDAO.getCustomerByEmail("anu@gmail.com");

		if (customer2 != null) {
			System.out.println("Name: " + customer2.getCustomerName());
			System.out.println("Email: " + customer2.getEmail());
		}

		Order order = orderDAO.getOrderById(1);

		if (order != null) {
			System.out.println("Order Number: " + order.getOrderNumber());
			System.out.println("Product: " + order.getProductName());
			System.out.println("Price: " + order.getPrice());
		} else {
			System.out.println("Order not found");
		}
	}
}