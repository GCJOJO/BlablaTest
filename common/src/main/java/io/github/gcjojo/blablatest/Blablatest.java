package io.github.gcjojo.blablatest;

import io.github.gcjojo.blablalib.dialogues.DialogueManager;
import io.github.gcjojo.blablatest.dialogues.actions.MyVeryCoolAction;

public final class Blablatest {
    public static final String MOD_ID = "blablatest";

    public static void init() {
        DialogueManager.registerCustomAction("my_cool_action", MyVeryCoolAction.class);
    }
}
