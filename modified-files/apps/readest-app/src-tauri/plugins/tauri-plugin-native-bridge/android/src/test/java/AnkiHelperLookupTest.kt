package com.readest.native_bridge

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

/**
 * The rich AnkiHelper handoff must only be selected when the lookup target
 * is known; a system chooser leaves the target unknown until the user taps.
 */
class AnkiHelperLookupTest {
    private val ankiHelper = LookupHandler(ANKI_HELPER_PACKAGE, ANKI_HELPER_ACTIVITY)
    private val eudic = LookupHandler("com.eusoft.eudic", ".LookupActivity")

    @Test
    fun explicitAnkiHelperChoice_isUpgraded() {
        assertEquals(
            ankiHelper,
            ankiHelperTarget(LookupDispatch.DispatchExplicit(ankiHelper), listOf(ankiHelper, eudic)),
        )
    }

    @Test
    fun soleAnkiHelperHandler_isUpgraded() {
        assertEquals(
            ankiHelper,
            ankiHelperTarget(LookupDispatch.DispatchImplicit, listOf(ankiHelper)),
        )
    }

    @Test
    fun otherExplicitDictionary_isNotUpgraded() {
        assertNull(
            ankiHelperTarget(LookupDispatch.DispatchExplicit(eudic), listOf(ankiHelper, eudic)),
        )
    }

    @Test
    fun chooserWithAnkiHelper_isNotUpgraded() {
        assertNull(
            ankiHelperTarget(
                LookupDispatch.DispatchChooser(exclude = emptyList()),
                listOf(ankiHelper, eudic),
            ),
        )
    }

    @Test
    fun implicitWithMultipleDictionaries_isNotUpgraded() {
        assertNull(
            ankiHelperTarget(LookupDispatch.DispatchImplicit, listOf(ankiHelper, eudic)),
        )
    }
}
