package com.customer.Customer.repository;


import com.customer.Customer.entity.User;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;




@Repository
public interface UserRepository extends JpaRepository<User,Long>  {

    boolean existsByUsername(String username);

    boolean existsByEmail(String email);


    User findByUsername(String username);
}
