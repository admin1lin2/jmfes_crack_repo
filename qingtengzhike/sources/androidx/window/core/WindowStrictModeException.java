package androidx.window.core;

import kotlin.jvm.internal.C2706h;

/* loaded from: classes.dex */
public final class WindowStrictModeException extends Exception {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WindowStrictModeException(String message) {
        super(message);
        C2706h.m14205f(message, "message");
    }
}
