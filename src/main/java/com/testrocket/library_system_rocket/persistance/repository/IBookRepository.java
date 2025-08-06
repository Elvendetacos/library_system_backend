package com.testrocket.library_system_rocket.persistance.repository;

import com.testrocket.library_system_rocket.persistance.model.Book;
import org.apache.ibatis.annotations.*;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface IBookRepository {

    @Insert("INSERT INTO BOOKS(book_id, title, author, category_id, description, total_copies, available_copies, pages, publication_date) " +
            "VALUES (seq_book_id.NEXTVAL, #{title}, #{author}, #{categoryId}, #{description}, #{totalCopies}, #{availableCopies}, #{pages}, #{publicationDate})")
    @SelectKey(statement = "SELECT seq_book_id.CURRVAL FROM DUAL", keyProperty = "bookId", before = false, resultType = Long.class)
    int save(Book book);

    @Update("UPDATE BOOKS SET title=#{title}, author=#{author}, category_id=#{categoryId}, description=#{description}, " +
            "total_copies=#{totalCopies}, available_copies=#{availableCopies}, pages=#{pages}, " +
            "publication_date=#{publicationDate} WHERE book_id=#{bookId}")
    int update(Book book);

    @Select("SELECT * FROM BOOKS")
    List<Book> findAll();

    @Select("SELECT * FROM BOOKS WHERE book_id = #{bookId}")
    Book findById(@Param("bookId") Long bookId);

    @Select("SELECT b.*, c.name as category_name, c.description as category_description " +
            "FROM BOOKS b LEFT JOIN Category c ON b.category_id = c.category_id " +
            "WHERE b.book_id = #{bookId}")
    Book findByIdWithCategory(@Param("bookId") Long bookId);

    @Select("SELECT * FROM BOOKS WHERE category_id = #{categoryId}")
    List<Book> findByCategoryId(@Param("categoryId") Long categoryId);

    @Select("SELECT * FROM BOOKS WHERE author = #{author}")
    List<Book> findByAuthor(@Param("author") String author);

    @Update("UPDATE BOOKS SET available_copies = available_copies - 1 WHERE book_id = #{bookId} AND available_copies > 0")
    int decreaseAvailableCopies(@Param("bookId") Long bookId);

    @Update("UPDATE BOOKS SET available_copies = available_copies + 1 WHERE book_id = #{bookId}")
    int increaseAvailableCopies(@Param("bookId") Long bookId);

    @Delete("DELETE FROM BOOKS WHERE book_id = #{bookId}")
    int deleteById(@Param("bookId") Long bookId);
}
