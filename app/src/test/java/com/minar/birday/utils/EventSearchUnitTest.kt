package com.minar.birday.utils

import com.minar.birday.persistence.escapeLike
import org.junit.Assert.assertEquals
import org.junit.Test

class EventSearchUnitTest {
    @Test
    fun escapes_like_wildcards_and_backslashes() {
        assertEquals("""50\%\_off""", escapeLike("50%_off"))
        assertEquals("""\\\%\\\_\\""", escapeLike("""\%\_\"""))
    }

    @Test
    fun preserves_plain_and_empty_search_text() {
        assertEquals("Ada Lovelace", escapeLike("Ada Lovelace"))
        assertEquals("", escapeLike(""))
    }
}
