package com.example.eventflow.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.eventflow.dto.AnalyticsDTO;
import com.example.eventflow.dto.EventDTO;
import com.example.eventflow.service.EventService;

import jakarta.validation.Valid;

/**
 * REST Controller for Event operations
 * Provides API endpoints for event management
 */
@RestController
@RequestMapping("/api/events")
@CrossOrigin(origins = "*")
public class EventController {

    private static final Logger log = LoggerFactory.getLogger(EventController.class);
    private final EventService eventService;

    public EventController(EventService eventService) {
        this.eventService = eventService;
    }

    /**
     * Get all events
     * GET /api/events
     */
    @GetMapping
    public ResponseEntity<List<EventDTO>> getAllEvents() {
        log.info("GET /api/events - Fetch all events");
        List<EventDTO> events = eventService.getAllEvents();
        return ResponseEntity.ok(events);
    }

    /**
     * Get event by ID
     * GET /api/events/{id}
     */
    @GetMapping("/{id}")
    @SuppressWarnings("null")
    public ResponseEntity<EventDTO> getEventById(@PathVariable Long id) {
        log.info("GET /api/events/{} - Fetch event by ID", id);
        EventDTO event = eventService.getEventById(id);
        return ResponseEntity.ok(event);
    }

    /**
     * Create new event
     * POST /api/events
     */
    @PostMapping
    public ResponseEntity<EventDTO> createEvent(@Valid @RequestBody EventDTO eventDTO) {
        log.info("POST /api/events - Create new event: {}", eventDTO.getName());
        EventDTO createdEvent = eventService.createEvent(eventDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdEvent);
    }

    /**
     * Update existing event
     * PUT /api/events/{id}
     */
    @PutMapping("/{id}")
    @SuppressWarnings("null")
    public ResponseEntity<EventDTO> updateEvent(
            @PathVariable Long id,
            @Valid @RequestBody EventDTO eventDTO) {
        log.info("PUT /api/events/{} - Update event", id);
        EventDTO updatedEvent = eventService.updateEvent(id, eventDTO);
        return ResponseEntity.ok(updatedEvent);
    }

    /**
     * Delete event
     * DELETE /api/events/{id}
     */
    @DeleteMapping("/{id}")
    @SuppressWarnings("null")
    public ResponseEntity<Void> deleteEvent(@PathVariable Long id) {
        log.info("DELETE /api/events/{} - Delete event", id);
        eventService.deleteEvent(id);
        return ResponseEntity.noContent().build();
    }

    /**
     * Get events by status
     * GET /api/events/status/{status}
     */
    @GetMapping("/status/{status}")
    public ResponseEntity<List<EventDTO>> getEventsByStatus(@PathVariable String status) {
        log.info("GET /api/events/status/{} - Fetch events by status", status);
        List<EventDTO> events = eventService.getEventsByStatus(status);
        return ResponseEntity.ok(events);
    }

    /**
     * Get events by type
     * GET /api/events/type/{type}
     */
    @GetMapping("/type/{type}")
    public ResponseEntity<List<EventDTO>> getEventsByType(@PathVariable String type) {
        log.info("GET /api/events/type/{} - Fetch events by type", type);
        List<EventDTO> events = eventService.getEventsByType(type);
        return ResponseEntity.ok(events);
    }

    /**
     * Get upcoming events
     * GET /api/events/upcoming
     */
    @GetMapping("/upcoming")
    public ResponseEntity<List<EventDTO>> getUpcomingEvents() {
        log.info("GET /api/events/upcoming - Fetch upcoming events");
        List<EventDTO> events = eventService.getUpcomingEvents();
        return ResponseEntity.ok(events);
    }

    /**
     * Get events by month and year
     * GET /api/events/calendar/{year}/{month}
     */
    @GetMapping("/calendar/{year}/{month}")
    public ResponseEntity<List<EventDTO>> getEventsByMonthAndYear(
            @PathVariable int year,
            @PathVariable int month) {
        log.info("GET /api/events/calendar/{}/{} - Fetch events by month", year, month);
        List<EventDTO> events = eventService.getEventsByMonthAndYear(year, month);
        return ResponseEntity.ok(events);
    }

    /**
     * Search events
     * GET /api/events/search?q={query}
     */
    @GetMapping("/search")
    public ResponseEntity<List<EventDTO>> searchEvents(@RequestParam String q) {
        log.info("GET /api/events/search?q={} - Search events", q);
        List<EventDTO> events = eventService.searchEvents(q);
        return ResponseEntity.ok(events);
    }

    /**
     * Get analytics
     * GET /api/events/analytics
     */
    @GetMapping("/analytics")
    public ResponseEntity<AnalyticsDTO> getAnalytics() {
        log.info("GET /api/events/analytics - Fetch analytics");
        AnalyticsDTO analytics = eventService.getAnalytics();
        return ResponseEntity.ok(analytics);
    }

    /**
     * Exception handler
     */
    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<String> handleException(RuntimeException ex) {
        log.error("Error occurred: {}", ex.getMessage(), ex);
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ex.getMessage());
    }
}