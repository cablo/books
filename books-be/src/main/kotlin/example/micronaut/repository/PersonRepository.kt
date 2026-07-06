package example.micronaut.repository

import example.micronaut.domain.Person
import io.micronaut.data.annotation.Repository
import io.micronaut.data.jpa.repository.JpaRepository

@Repository
interface PersonRepository : JpaRepository<Person, Long>
