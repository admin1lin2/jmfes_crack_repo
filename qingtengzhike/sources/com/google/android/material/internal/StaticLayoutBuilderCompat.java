package com.google.android.material.internal;

import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;
import androidx.core.util.C0622h;
import java.lang.reflect.Constructor;

/* loaded from: classes.dex */
final class StaticLayoutBuilderCompat {

    /* renamed from: n */
    static final int f7957n;

    /* renamed from: o */
    private static boolean f7958o;

    /* renamed from: p */
    private static Constructor<StaticLayout> f7959p;

    /* renamed from: q */
    private static Object f7960q;

    /* renamed from: a */
    private CharSequence f7961a;

    /* renamed from: b */
    private final TextPaint f7962b;

    /* renamed from: c */
    private final int f7963c;

    /* renamed from: e */
    private int f7965e;

    /* renamed from: l */
    private boolean f7972l;

    /* renamed from: d */
    private int f7964d = 0;

    /* renamed from: f */
    private Layout.Alignment f7966f = Layout.Alignment.ALIGN_NORMAL;

    /* renamed from: g */
    private int f7967g = Integer.MAX_VALUE;

    /* renamed from: h */
    private float f7968h = 0.0f;

    /* renamed from: i */
    private float f7969i = 1.0f;

    /* renamed from: j */
    private int f7970j = f7957n;

    /* renamed from: k */
    private boolean f7971k = true;

    /* renamed from: m */
    private TextUtils.TruncateAt f7973m = null;

    static class StaticLayoutBuilderCompatException extends Exception {
        StaticLayoutBuilderCompatException(Throwable th) {
            super("Error thrown initializing StaticLayout " + th.getMessage(), th);
        }
    }

    static {
        f7957n = Build.VERSION.SDK_INT >= 23 ? 1 : 0;
    }

    private StaticLayoutBuilderCompat(CharSequence charSequence, TextPaint textPaint, int i6) {
        this.f7961a = charSequence;
        this.f7962b = textPaint;
        this.f7963c = i6;
        this.f7965e = charSequence.length();
    }

    /* renamed from: b */
    private void m9638b() {
        if (f7958o) {
            return;
        }
        try {
            f7960q = this.f7972l && Build.VERSION.SDK_INT >= 23 ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR;
            Class cls = Integer.TYPE;
            Class cls2 = Float.TYPE;
            Constructor<StaticLayout> declaredConstructor = StaticLayout.class.getDeclaredConstructor(CharSequence.class, cls, cls, TextPaint.class, cls, Layout.Alignment.class, TextDirectionHeuristic.class, cls2, cls2, Boolean.TYPE, TextUtils.TruncateAt.class, cls, cls);
            f7959p = declaredConstructor;
            declaredConstructor.setAccessible(true);
            f7958o = true;
        } catch (Exception e6) {
            throw new StaticLayoutBuilderCompatException(e6);
        }
    }

    /* renamed from: c */
    public static StaticLayoutBuilderCompat m9639c(CharSequence charSequence, TextPaint textPaint, int i6) {
        return new StaticLayoutBuilderCompat(charSequence, textPaint, i6);
    }

    /* renamed from: a */
    public StaticLayout m9640a() {
        StaticLayout.Builder obtain;
        StaticLayout build;
        if (this.f7961a == null) {
            this.f7961a = "";
        }
        int max = Math.max(0, this.f7963c);
        CharSequence charSequence = this.f7961a;
        if (this.f7967g == 1) {
            charSequence = TextUtils.ellipsize(charSequence, this.f7962b, max, this.f7973m);
        }
        int min = Math.min(charSequence.length(), this.f7965e);
        this.f7965e = min;
        if (Build.VERSION.SDK_INT < 23) {
            m9638b();
            try {
                return (StaticLayout) ((Constructor) C0622h.m3361f(f7959p)).newInstance(charSequence, Integer.valueOf(this.f7964d), Integer.valueOf(this.f7965e), this.f7962b, Integer.valueOf(max), this.f7966f, C0622h.m3361f(f7960q), Float.valueOf(1.0f), Float.valueOf(0.0f), Boolean.valueOf(this.f7971k), null, Integer.valueOf(max), Integer.valueOf(this.f7967g));
            } catch (Exception e6) {
                throw new StaticLayoutBuilderCompatException(e6);
            }
        }
        if (this.f7972l && this.f7967g == 1) {
            this.f7966f = Layout.Alignment.ALIGN_OPPOSITE;
        }
        obtain = StaticLayout.Builder.obtain(charSequence, this.f7964d, min, this.f7962b, max);
        obtain.setAlignment(this.f7966f);
        obtain.setIncludePad(this.f7971k);
        obtain.setTextDirection(this.f7972l ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR);
        TextUtils.TruncateAt truncateAt = this.f7973m;
        if (truncateAt != null) {
            obtain.setEllipsize(truncateAt);
        }
        obtain.setMaxLines(this.f7967g);
        float f6 = this.f7968h;
        if (f6 != 0.0f || this.f7969i != 1.0f) {
            obtain.setLineSpacing(f6, this.f7969i);
        }
        if (this.f7967g > 1) {
            obtain.setHyphenationFrequency(this.f7970j);
        }
        build = obtain.build();
        return build;
    }

    /* renamed from: d */
    public StaticLayoutBuilderCompat m9641d(Layout.Alignment alignment) {
        this.f7966f = alignment;
        return this;
    }

    /* renamed from: e */
    public StaticLayoutBuilderCompat m9642e(TextUtils.TruncateAt truncateAt) {
        this.f7973m = truncateAt;
        return this;
    }

    /* renamed from: f */
    public StaticLayoutBuilderCompat m9643f(int i6) {
        this.f7970j = i6;
        return this;
    }

    /* renamed from: g */
    public StaticLayoutBuilderCompat m9644g(boolean z5) {
        this.f7971k = z5;
        return this;
    }

    /* renamed from: h */
    public StaticLayoutBuilderCompat m9645h(boolean z5) {
        this.f7972l = z5;
        return this;
    }

    /* renamed from: i */
    public StaticLayoutBuilderCompat m9646i(float f6, float f7) {
        this.f7968h = f6;
        this.f7969i = f7;
        return this;
    }

    /* renamed from: j */
    public StaticLayoutBuilderCompat m9647j(int i6) {
        this.f7967g = i6;
        return this;
    }

    /* renamed from: k */
    public StaticLayoutBuilderCompat m9648k(InterfaceC1716w interfaceC1716w) {
        return this;
    }
}
