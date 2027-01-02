package com.minar.birday.utils

import com.google.gson.GsonBuilder
import com.minar.birday.model.Event
import com.minar.birday.utilities.LocalDateJsonSerializer
import com.minar.birday.utilities.eventToResult
import com.minar.birday.utilities.normalizeEvent
import com.minar.birday.utilities.resultToEvent
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import java.time.LocalDate


private val date = LocalDate.of(1990, 5, 4)

private fun event(name: String) = Event(id = 0, name = name, originalDate = date)

class ArchiveUnitTest {
    private val gson = GsonBuilder()
        .registerTypeAdapter(LocalDate::class.java, LocalDateJsonSerializer().nullSafe())
        .excludeFieldsWithoutExposeAnnotation()
        .create()

    @Test
    fun archived_survives_every_copy() {
        val event = event("Mario").copy(archived = true)
        assertTrue(eventToResult(event).archived)
        assertTrue(resultToEvent(eventToResult(event)).archived)
        assertTrue(normalizeEvent(event).archived)
        assertFalse(eventToResult(event("Mario")).archived)
        assertFalse(resultToEvent(eventToResult(event("Mario"))).archived)
        assertFalse(normalizeEvent(event("Mario")).archived)
    }

    @Test
    fun archived_travels_in_the_json() {
        val json = gson.toJson(event("Mario").copy(archived = true))
        assertTrue(gson.fromJson(json, Event::class.java).archived)
    }

    @Test
    fun json_without_the_field_is_not_archived() {
        val json = """{"type":"BIRTHDAY","name":"Mario","surname":"Rossi","yearMatter":true,"originalDate":"1990-05-04","notes":""}"""
        assertFalse(gson.fromJson(json, Event::class.java).archived)
    }
}
