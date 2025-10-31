package androidx.emoji2.text;

import android.os.Build;
import android.text.TextPaint;
import androidx.core.graphics.C0558e;
import androidx.emoji2.text.C0852e;

/* renamed from: androidx.emoji2.text.d */
/* loaded from: classes.dex */
class C0851d implements C0852e.d {

    /* renamed from: b */
    private static final ThreadLocal<StringBuilder> f3661b = new ThreadLocal<>();

    /* renamed from: a */
    private final TextPaint f3662a;

    C0851d() {
        TextPaint textPaint = new TextPaint();
        this.f3662a = textPaint;
        textPaint.setTextSize(10.0f);
    }

    /* renamed from: b */
    private static StringBuilder m4426b() {
        ThreadLocal<StringBuilder> threadLocal = f3661b;
        if (threadLocal.get() == null) {
            threadLocal.set(new StringBuilder());
        }
        return threadLocal.get();
    }

    @Override // androidx.emoji2.text.C0852e.d
    /* renamed from: a */
    public boolean mo4427a(CharSequence charSequence, int i6, int i7, int i8) {
        int i9 = Build.VERSION.SDK_INT;
        if (i9 < 23 && i8 > i9) {
            return false;
        }
        StringBuilder m4426b = m4426b();
        m4426b.setLength(0);
        while (i6 < i7) {
            m4426b.append(charSequence.charAt(i6));
            i6++;
        }
        return C0558e.m3154a(this.f3662a, m4426b.toString());
    }
}
