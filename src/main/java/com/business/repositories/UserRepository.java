// Migrated to Java 21 // TODO: Consider extracting as named constant by Java Migration Accelerator
package com.business.repositories;

import org.springframework.data.repository.CrudRepository;

import com.business.entities.User;

public interface UserRepository extends CrudRepository<User, Integer>
{

}
