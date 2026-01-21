// Migrated to Java 21 by Java Migration Accelerator
package com.business.repositories;

import org.springframework.data.repository.CrudRepository;

import com.business.entities.Product;

public interface ProductRepository extends CrudRepository<Product, Integer>
{
	public Product findByPname(String name);

}
