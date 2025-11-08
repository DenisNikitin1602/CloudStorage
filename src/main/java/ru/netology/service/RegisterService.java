package ru.netology.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import ru.netology.exception.RegistrationException;
import ru.netology.entity.Person;
import ru.netology.entity.Role;
import ru.netology.repository.PersonRepository;

@Service
public class RegisterService {
    @Autowired
    private PersonRepository registerRepository;
    @Autowired
    private PasswordEncoder encoder;

    private int count;

    public Person register(Person person) {
        registerRepository.findByEmail(person.getEmail())
                .ifPresent(s -> {
                    throw new RegistrationException(String
                            .format("Пользователь с логином %s уже зарегистрирован!", person.getEmail()));
                });
        person.setPassword(encoder.encode(person.getPassword()));
        if (count == 0) {
            person.setRole(Role.ADMIN);
            count++;
            return registerRepository.save(person);
        }
        person.setRole(Role.USER);
        return registerRepository.save(person);
    }
}
