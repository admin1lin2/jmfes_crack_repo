package androidx.core.view.accessibility;

import android.view.accessibility.AccessibilityEvent;

/* renamed from: androidx.core.view.accessibility.b */
/* loaded from: classes.dex */
public final class C0631b {

    /* renamed from: androidx.core.view.accessibility.b$a */
    static class a {
        /* renamed from: a */
        static int m3399a(AccessibilityEvent accessibilityEvent) {
            return accessibilityEvent.getContentChangeTypes();
        }

        /* renamed from: b */
        static void m3400b(AccessibilityEvent accessibilityEvent, int i6) {
            accessibilityEvent.setContentChangeTypes(i6);
        }
    }

    /* renamed from: a */
    public static int m3397a(AccessibilityEvent accessibilityEvent) {
        return a.m3399a(accessibilityEvent);
    }

    /* renamed from: b */
    public static void m3398b(AccessibilityEvent accessibilityEvent, int i6) {
        a.m3400b(accessibilityEvent, i6);
    }
}
