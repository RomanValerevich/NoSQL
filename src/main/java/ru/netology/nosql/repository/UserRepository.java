package ru.netology.nosql.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import ru.netology.nosql.model.User;


@Repository
public interface UserRepository extends MongoRepository<User, String> {
}
