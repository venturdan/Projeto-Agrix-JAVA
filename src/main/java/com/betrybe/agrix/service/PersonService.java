package com.betrybe.agrix.service;

import com.betrybe.agrix.entity.Person;
import com.betrybe.agrix.exception.PersonNotFoundException;
import com.betrybe.agrix.repository.PersonRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

/**
 * Service layer for managing Person entities.
 */
@Service
public class PersonService implements UserDetailsService {

  private final PersonRepository personRepository;

  /**
   * Constructs a PersonService with the specified repository.
   *
   * @param personRepository the repository for managing Person entities
   */
  @Autowired
  public PersonService(PersonRepository personRepository) {
    this.personRepository = personRepository;
  }

  /**
   * Retrieves a person by their ID.
   *
   * @param id the ID of the person
   * @return the person with the specified ID
   */
  public Person getPersonById(Long id) {
    return personRepository.findById(id)
        .orElseThrow(PersonNotFoundException::new);
  }

  /**
   * Retrieves a person by their username.
   *
   * @param username the username of the person
   * @return the person with the specified username
   */
  public Person getPersonByUsername(String username) {
    return personRepository.findByUsername(username)
        .orElseThrow(PersonNotFoundException::new);
  }

  /**
   * Creates and saves a new person with an encoded password.
   *
   * @param person the person to create
   * @return the created person
   */
  public Person create(Person person) {
    String encodedPassword = new BCryptPasswordEncoder().encode(person.getPassword());
    person.setPassword(encodedPassword);
    if (person.getRole() != null) {
      person.setRole(person.getRole().trim().toUpperCase());
    }
    return personRepository.save(person);
  }

  /**
   * Loads the user by username.
   *
   * @param username the username of the user
   * @return the UserDetails object
   * @throws UsernameNotFoundException if the username is not found
   */
  @Override
  public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
    return personRepository.findByUsername(username)
        .orElseThrow(() -> new UsernameNotFoundException(username));
  }
}
