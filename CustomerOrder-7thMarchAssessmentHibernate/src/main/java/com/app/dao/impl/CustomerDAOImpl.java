package com.app.dao.impl;

import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.TypedQuery;

import com.app.dao.CustomerDAO;
import com.app.entity.Customer;
import com.app.util.JPAUtil;

public class CustomerDAOImpl implements CustomerDAO {

	EntityManager entitymanager = JPAUtil.getEntityManager();

	@Override
	public String saveCustomer(Customer customer) {

		entitymanager.getTransaction().begin();
		entitymanager.persist(customer);
		entitymanager.getTransaction().commit();

		return "Customer Saved";
	}

	@Override
	public String updateCustomer(Customer customer) {

		entitymanager.getTransaction().begin();
		entitymanager.merge(customer);
		entitymanager.getTransaction().commit();

		return "updated!!!!!!!!!!!";
	}

	@Override
	public String deleteCustomerById(int id) {

		Customer c = entitymanager.find(Customer.class, id);

		if (c != null) {
			entitymanager.getTransaction().begin();
			entitymanager.remove(c);
			entitymanager.getTransaction().commit();
			return "Customer deleted";
		}

		return "Not Found";
	}

	@Override
	public Customer getCustomerById(int id) {
		return entitymanager.find(Customer.class, id);
	}

	@Override
	public List<Customer> getAllCustomers() {

		String jpql = "SELECT x FROM Customer x";

		TypedQuery<Customer> query = entitymanager.createQuery(jpql, Customer.class);

		return query.getResultList();
	}

	@Override
	public Customer getCustomerByEmail(String email) {
//jpql query for email fetching 
		String jpql = "SELECT x FROM Customer x WHERE x.email = :email";

		TypedQuery<Customer> query = entitymanager.createQuery(jpql, Customer.class);

		query.setParameter("email", email);

		return query.getSingleResult();
	}
}
