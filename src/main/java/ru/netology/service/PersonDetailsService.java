package ru.netology.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import ru.netology.exception.UserNotFoundException;
import ru.netology.entity.Person;
import ru.netology.entity.UserPrincipal;
import ru.netology.repository.PersonRepository;

@Service
public class PersonDetailsService implements UserDetailsService {

    @Autowired
    private PersonRepository registerRepository;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        Person persons = registerRepository.findByEmail(email)
                .orElseThrow(() -> new UserNotFoundException(String.format("Пользователь %s не найден!", email)));
        return new UserPrincipal(persons);
    }
}
