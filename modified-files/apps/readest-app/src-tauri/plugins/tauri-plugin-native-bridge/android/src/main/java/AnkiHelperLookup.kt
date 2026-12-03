package com.readest.native_bridge

internal const val ANKI_HELPER_PACKAGE = "com.mmjang.ankihelper"
internal const val ANKI_HELPER_ACTIVITY = "com.mmjang.ankihelper.ui.popup.PopupActivity"
internal const val ANKI_HELPER_TARGET_WORD_EXTRA = "com.mmjang.ankihelper.target_word"

/**
 * Resolve the lookup target that should receive the richer AnkiHelper
 * handoff (full sentence + target word).
 *
 * Only a known target can be upgraded: an explicit choice in Settings, a
 * remembered chooser pick, or the sole installed handler. A system
 * disambiguation dialog [LookupDispatch.DispatchChooser] cannot tell us
 * which app the user will tap, so it keeps the plain `ACTION_PROCESS_TEXT`
 * contract.
 */
internal fun ankiHelperTarget(dispatch: LookupDispatch, handlers: List<LookupHandler>): LookupHandler? {
    val explicit = (dispatch as? LookupDispatch.DispatchExplicit)?.handler
    if (explicit?.packageName == ANKI_HELPER_PACKAGE) return explicit

    val single = handlers.singleOrNull()
    if (dispatch is LookupDispatch.DispatchImplicit && single?.packageName == ANKI_HELPER_PACKAGE) {
        return single
    }
    return null
}
