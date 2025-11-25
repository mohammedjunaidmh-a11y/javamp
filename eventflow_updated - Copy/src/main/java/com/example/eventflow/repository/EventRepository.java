package com.example.eventflow.repository;

import com.example.eventflow.model.Event;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

/**
 * Repository interface for Event entity
 * Provides CRUD operations and custom queries
 */
@Repository
public interface EventRepository extends JpaRepository<Event, Long> {

    // Find events by status
    List<Event> findByStatus(String status);

    // Find events by type
    List<Event> findByType(String type);

    // Find events between dates
    List<Event> findByEventDateBetween(LocalDate startDate, LocalDate endDate);

    // Find upcoming events
    List<Event> findByEventDateAfterOrderByEventDateAsc(LocalDate date);

    // Find events by month and year
    @Query("SELECT e FROM Event e WHERE YEAR(e.eventDate) = :year AND MONTH(e.eventDate) = :month ORDER BY e.eventDate")
    List<Event> findByMonthAndYear(int year, int month);

    // Get total budget
    @Query("SELECT SUM(e.budget) FROM Event e")
    Double getTotalBudget();

    // Get total attendees
    @Query("SELECT SUM(e.attendees) FROM Event e")
    Integer getTotalAttendees();

    // Count events by status
    Long countByStatus(String status);

    // Search events by name
    List<Event> findByNameContainingIgnoreCase(String name);
}