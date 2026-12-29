package com.minar.birday.utils

import com.minar.birday.persistence.LocalDateTypeConverter
import com.minar.birday.utilities.getAgeRange
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Test
import java.time.LocalDate


class AgeRangeUnitTest {

    @After
    fun resetLeapRule() {
        LocalDateTypeConverter.useFebruary28 = false
    }

    @Test
    fun changes_range_on_the_birthday_instead_of_new_year() {
        val born = LocalDate.of(1996, 12, 31)
        assertEquals("20", getAgeRange(born, LocalDate.of(2026, 12, 30)))
        assertEquals("30", getAgeRange(born, LocalDate.of(2026, 12, 31)))
        assertEquals("30", getAgeRange(born, LocalDate.of(2027, 1, 1)))
    }

    @Test
    fun february_29_follows_the_selected_birthday() {
        val born = LocalDate.of(2000, 2, 29)
        val february28 = LocalDate.of(2030, 2, 28)
        LocalDateTypeConverter.useFebruary28 = false
        assertEquals("20", getAgeRange(born, february28))
        assertEquals("30", getAgeRange(born, february28.plusDays(1)))

        LocalDateTypeConverter.useFebruary28 = true
        assertEquals("30", getAgeRange(born, february28))
    }
}
