package androidx.core.graphics;

import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Build;
import androidx.core.util.C0618d;

/* renamed from: androidx.core.graphics.e */
/* loaded from: classes.dex */
public final class C0558e {

    /* renamed from: a */
    private static final ThreadLocal<C0618d<Rect, Rect>> f3205a = new ThreadLocal<>();

    /* renamed from: androidx.core.graphics.e$a */
    static class a {
        /* renamed from: a */
        static boolean m3156a(Paint paint, String str) {
            boolean hasGlyph;
            hasGlyph = paint.hasGlyph(str);
            return hasGlyph;
        }
    }

    /* renamed from: a */
    public static boolean m3154a(Paint paint, String str) {
        if (Build.VERSION.SDK_INT >= 23) {
            return a.m3156a(paint, str);
        }
        int length = str.length();
        if (length == 1 && Character.isWhitespace(str.charAt(0))) {
            return true;
        }
        float measureText = paint.measureText("\udfffd");
        float measureText2 = paint.measureText("m");
        float measureText3 = paint.measureText(str);
        float f6 = 0.0f;
        if (measureText3 == 0.0f) {
            return false;
        }
        if (str.codePointCount(0, str.length()) > 1) {
            if (measureText3 > measureText2 * 2.0f) {
                return false;
            }
            int i6 = 0;
            while (i6 < length) {
                int charCount = Character.charCount(str.codePointAt(i6)) + i6;
                f6 += paint.measureText(str, i6, charCount);
                i6 = charCount;
            }
            if (measureText3 >= f6) {
                return false;
            }
        }
        if (measureText3 != measureText) {
            return true;
        }
        C0618d<Rect, Rect> m3155b = m3155b();
        paint.getTextBounds("\udfffd", 0, 2, m3155b.f3333a);
        paint.getTextBounds(str, 0, length, m3155b.f3334b);
        return !m3155b.f3333a.equals(m3155b.f3334b);
    }

    /* renamed from: b */
    private static C0618d<Rect, Rect> m3155b() {
        ThreadLocal<C0618d<Rect, Rect>> threadLocal = f3205a;
        C0618d<Rect, Rect> c0618d = threadLocal.get();
        if (c0618d == null) {
            C0618d<Rect, Rect> c0618d2 = new C0618d<>(new Rect(), new Rect());
            threadLocal.set(c0618d2);
            return c0618d2;
        }
        c0618d.f3333a.setEmpty();
        c0618d.f3334b.setEmpty();
        return c0618d;
    }
}
