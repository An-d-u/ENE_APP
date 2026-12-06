package dev.ene.companion.input

import org.junit.Assert.*
import org.junit.Test

class SttDraftTest {
    @Test fun unchangedDraftAppendsButEditedAndUndoneDraftRequiresReview() {
        val captured = SttDraft("scope", 3)
        assertEquals("예시\n가상의 결과", captured.append("scope", 3, "예시", "가상의 결과"))
        assertNull(captured.append("scope", 5, "예시", "가상의 결과"))
        assertNull(captured.append("another", 3, "예시", "가상의 결과"))
    }
    @Test fun combinedUtf8LimitIsCheckedBeforeAppending() {
        val text = "가".repeat(21844)
        assertEquals(text + "\nabc", SttDraft.appendText(text, "abc"))
        assertNull(SttDraft.appendText(text, "abcd"))
        assertEquals("가상", SttDraft("scope", 0).append("scope", 0, "", "가상"))
    }
}
