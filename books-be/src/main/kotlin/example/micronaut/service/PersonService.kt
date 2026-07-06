package example.micronaut.service

import example.micronaut.api.BookResponse
import example.micronaut.api.CreatePersonRequest
import example.micronaut.api.PersonResponse
import example.micronaut.domain.Book
import example.micronaut.domain.Person
import example.micronaut.repository.PersonRepository
import io.micronaut.transaction.annotation.Transactional
import jakarta.inject.Singleton

@Singleton
open class PersonService(
    private val personRepository: PersonRepository,
) {
    @Transactional
    open fun create(request: CreatePersonRequest): PersonResponse {
        val person = Person(
            firstName = request.firstName,
            lastName = request.lastName,
        )

        request.books.forEach { bookRequest ->
            person.addBook(
                Book(
                    title = bookRequest.title,
                    isbn = bookRequest.isbn,
                ),
            )
        }

        return personRepository.save(person).toResponse()
    }

    @Transactional(readOnly = true)
    open fun findAll(): List<PersonResponse> = personRepository.findAll().map { it.toResponse() }

    private fun Person.toResponse(): PersonResponse =
        PersonResponse(
            id = id,
            firstName = firstName,
            lastName = lastName,
            books = books.map { book ->
                BookResponse(
                    id = book.id,
                    title = book.title,
                    isbn = book.isbn,
                )
            },
        )
}
