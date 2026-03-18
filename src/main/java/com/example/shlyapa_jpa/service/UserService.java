package com.example.shlyapa_jpa.service;

import com.example.shlyapa_jpa.model.User;
import com.example.shlyapa_jpa.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public void demonstrateCRUD() {
        System.out.println("=== Демонстрация CRUD ===");

        // 1. Создание
        User user = new User("Анна", "anna@test.com");
        User saved = userRepository.save(user);
        System.out.println("Сохранён: " + saved);

        // 2. Получение по ID
        Optional<User> opt = userRepository.findById(saved.getId());
        if (opt.isPresent()) {
            User found = opt.get();
            System.out.println("Найден: " + found);

            // 3. Редактирование
            found.setName("Анна Сидорова");
            userRepository.save(found);
            System.out.println("Обновлён: " + found);
        } else {
            System.out.println("Пользователь не найден!");
        }

        // 4. Все пользователи
        List<User> all = userRepository.findAll();
        System.out.println("Всего пользователей: " + all.size());

        // 5. Удаление
        userRepository.deleteById(saved.getId());
        System.out.println("Удалён ID: " + saved.getId());
    }
}