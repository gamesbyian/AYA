package dev.aya.android

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class AyaDocumentTest {
    @Test fun hasVersionGuideAndSourceHint() {
        val result = AyaDocument.render(AyaRequest("ExampleHost", "0.3", "Feature X", "Settings"))
        assertTrue(result.contains("Installed version: 0.3"))
        assertTrue(result.contains("Current screen (host supplied): Settings"))
        assertTrue(result.contains("Feature X"))
        assertTrue(result.contains("First check that the reference covers"))
    }

    @Test fun absentScreenOmitted() {
        val result = AyaDocument.render(AyaRequest("AYA", "1", "Guide"))
        assertFalse(result.contains("Current screen (host supplied):"))
        assertTrue(result.contains("Help me understand and use this application."))
    }

    @Test fun explicitQuestionIncludedInAttachmentAndExtractedText() {
        val question = "Where is Export?"
        val result = AyaDocument.render(AyaRequest("AYA", "1", "Guide", question = question))
        assertTrue(result.contains(question))
        assertTrue(AyaDocument.shareMessageFromPayload(result).contains(question))
        assertTrue(AyaDocument.shareMessageFromPayload(result).startsWith("Message from: AYA"))
    }

    @Test fun questionCanBeMultilineAndRetainsNewlines() {
        val question = "Why did it fail?\nI was using remote mode."
        val result = AyaDocument.render(AyaRequest("AYA", "1", "Guide", question = question))
        assertTrue(AyaDocument.shareMessageFromPayload(result).contains(question))
        assertTrue(AyaDocument.shareMessageFromPayload(result).startsWith("Message from: AYA"))
    }

    @Test fun headingsInsideMultilineQuestionSurviveMessageExtraction() {
        val question = "Why does sync stop?\n## Observations\nI tried Wi-Fi and mobile data.\n### Details\nIt says timeout."
        val result = AyaDocument.render(AyaRequest("AYA", "1", "Guide", question = question))
        assertTrue(AyaDocument.shareMessageFromPayload(result).contains(question))
        assertTrue(AyaDocument.shareMessageFromPayload(result).startsWith("Message from: AYA"))
    }

    @Test fun finalReviewEditsControlExtraTextNotOriginalQuestion() {
        val initial = AyaDocument.render(AyaRequest("AYA", "1", "Guide", question = "Secret example removed"))
        val edited = initial.replace("Secret example removed", "How do I import?")
        assertTrue(AyaDocument.shareMessageFromPayload(edited).contains("How do I import?"))
        assertFalse(AyaDocument.shareMessageFromPayload(edited).contains("Secret example removed"))
    }

    @Test fun removingQuestionHeadingNeverRestoresThePriorQuestion() {
        val initial = AyaDocument.render(AyaRequest("AYA", "1", "Guide", question = "old question"))
        val edited = initial.replace("## Application task brief\n", "")
        assertFalse(AyaDocument.shareMessageFromPayload(edited).contains("old question"))
        assertTrue(AyaDocument.shareMessageFromPayload(edited).startsWith("See the attached"))
    }

    @Test fun longQuestionStaysInDocumentButUsesAttachmentMessage() {
        val question = "x".repeat(4200)
        val result = AyaDocument.render(AyaRequest("AYA", "1", "Guide", question = question))
        assertTrue(result.contains(question))
        assertTrue(AyaDocument.shareMessageFromPayload(result).startsWith("See the attached reviewed AYA document"))
    }

    @Test fun originDistinguishesPrefillActualInputSelectionAndMixedEdits() {
        val draft = AyaRequest("ExampleHost", "1", "Guide", question = "Default")
        fun brief(origin: AyaInputOrigin) =
            AyaDocument.shareMessageFromPayload(AyaDocument.render(draft.copy(questionOrigin = origin)))
        assertTrue(brief(AyaInputOrigin.HOST_SUPPLIED).contains("human authorship unestablished"))
        assertTrue(brief(AyaInputOrigin.USER_ENTERED).contains("User-entered text in the initial draft"))
        assertTrue(brief(AyaInputOrigin.USER_SELECTION).contains("Explicit user selection"))
        assertTrue(brief(AyaInputOrigin.MIXED_OR_UNKNOWN).contains("Edited/mixed or unknown attribution"))
        assertTrue(brief(AyaInputOrigin.USER_ENTERED).contains("Review edits may make attribution mixed or unknown"))
        assertTrue(brief(AyaInputOrigin.HOST_SUPPLIED).contains("working Continue/Submit"))
        assertTrue(brief(AyaInputOrigin.HOST_SUPPLIED).contains("numbered text questionnaire"))
    }

    @Test fun absentInputAndLargeCompactNeverClaimUserAuthorshipOrTruncate() {
        val empty = AyaDocument.render(AyaRequest("Host", "1", "Guide"))
        assertTrue(empty.contains("No separate user question was supplied"))
        assertTrue(empty.contains("The person may not have written or read"))
        val huge = AyaDocument.render(AyaRequest("Host", "1", "Guide", question = "x".repeat(5000)))
        assertEquals(null, AyaDocument.textOnlyMessageFromPayload(huge))
    }

    @Test fun nullCharacterRemoved() {
        val result = AyaDocument.render(AyaRequest("AYA", "1", "Gu\u0000ide"))
        assertTrue(result.contains("Guide"))
        assertFalse(result.contains("\u0000"))
    }

    @Test(expected = IllegalArgumentException::class)
    fun rejectsEmptyGuide() { AyaDocument.render(AyaRequest("AYA", "1", " ")) }

    @Test(expected = IllegalArgumentException::class)
    fun rejectsEmptyVersion() { AyaDocument.render(AyaRequest("AYA", " ", "Guide")) }
}
