package ru.netology.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import ru.netology.exception.UserNotFoundException;
import ru.netology.entity.Person;
import ru.netology.entity.Role;
import ru.netology.repository.PersonRepository;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@ExtendWith(MockitoExtension.class)
class MyUserDetailsServiceTest {

    @InjectMocks
    private PersonDetailsService personDetailsService;

    @Mock
    private PersonRepository registerRepository;

    private Person person;

    @BeforeEach
    void setUp() {
        person = Person.builder().Id(1)
                .email("emailTest@com")
                .password("passwordTest")
                .role(Role.USER)
                .build();
    }

    @Test
    void loadUserByUsername() {
        Mockito.when(registerRepository.findByEmail(person.getEmail())).thenReturn(Optional.of(person));

        var personTest = personDetailsService.loadUserByUsername(person.getEmail());

        assertNotNull(personTest);
        assertEquals("emailTest@com", person.getEmail());
    }

    @DisplayName("Отсутствие person в БД.")
    @Test
    void loadUserByUsernameThrows() {
        Mockito.when(registerRepository.findByEmail(Mockito.anyString())).thenReturn(Optional.empty());

        assertThrows(UserNotFoundException.class, () -> personDetailsService.loadUserByUsername(person.getEmail()),
                "Пользователь %s не найден!");
    }
}