package androidx.core.view.accessibility;

import android.view.View;
import android.view.accessibility.AccessibilityRecord;

/* renamed from: androidx.core.view.accessibility.e0 */
/* loaded from: classes.dex */
public class C0638e0 {

    /* renamed from: androidx.core.view.accessibility.e0$a */
    static class a {
        /* renamed from: a */
        static int m3512a(AccessibilityRecord accessibilityRecord) {
            return accessibilityRecord.getMaxScrollX();
        }

        /* renamed from: b */
        static int m3513b(AccessibilityRecord accessibilityRecord) {
            return accessibilityRecord.getMaxScrollY();
        }

        /* renamed from: c */
        static void m3514c(AccessibilityRecord accessibilityRecord, int i6) {
            accessibilityRecord.setMaxScrollX(i6);
        }

        /* renamed from: d */
        static void m3515d(AccessibilityRecord accessibilityRecord, int i6) {
            accessibilityRecord.setMaxScrollY(i6);
        }
    }

    /* renamed from: androidx.core.view.accessibility.e0$b */
    static class b {
        /* renamed from: a */
        static void m3516a(AccessibilityRecord accessibilityRecord, View view, int i6) {
            accessibilityRecord.setSource(view, i6);
        }
    }

    /* renamed from: a */
    public static void m3509a(AccessibilityRecord accessibilityRecord, int i6) {
        a.m3514c(accessibilityRecord, i6);
    }

    /* renamed from: b */
    public static void m3510b(AccessibilityRecord accessibilityRecord, int i6) {
        a.m3515d(accessibilityRecord, i6);
    }

    /* renamed from: c */
    public static void m3511c(AccessibilityRecord accessibilityRecord, View view, int i6) {
        b.m3516a(accessibilityRecord, view, i6);
    }
}
