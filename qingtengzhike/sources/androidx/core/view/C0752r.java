package androidx.core.view;

import android.graphics.Rect;
import android.view.Gravity;

/* renamed from: androidx.core.view.r */
/* loaded from: classes.dex */
public final class C0752r {

    /* renamed from: androidx.core.view.r$a */
    static class a {
        /* renamed from: a */
        static void m4036a(int i6, int i7, int i8, Rect rect, int i9, int i10, Rect rect2, int i11) {
            Gravity.apply(i6, i7, i8, rect, i9, i10, rect2, i11);
        }

        /* renamed from: b */
        static void m4037b(int i6, int i7, int i8, Rect rect, Rect rect2, int i9) {
            Gravity.apply(i6, i7, i8, rect, rect2, i9);
        }

        /* renamed from: c */
        static void m4038c(int i6, Rect rect, Rect rect2, int i7) {
            Gravity.applyDisplay(i6, rect, rect2, i7);
        }
    }

    /* renamed from: a */
    public static void m4034a(int i6, int i7, int i8, Rect rect, Rect rect2, int i9) {
        a.m4037b(i6, i7, i8, rect, rect2, i9);
    }

    /* renamed from: b */
    public static int m4035b(int i6, int i7) {
        return Gravity.getAbsoluteGravity(i6, i7);
    }
}
