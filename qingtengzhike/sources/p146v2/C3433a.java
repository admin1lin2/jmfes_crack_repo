package p146v2;

import android.content.Context;
import android.graphics.Color;
import androidx.core.graphics.C0525a;
import p004a3.C0012b;
import p088m2.C2969c;
import p128s2.C3322a;

/* renamed from: v2.a */
/* loaded from: classes.dex */
public class C3433a {

    /* renamed from: f */
    private static final int f14356f = (int) Math.round(5.1000000000000005d);

    /* renamed from: a */
    private final boolean f14357a;

    /* renamed from: b */
    private final int f14358b;

    /* renamed from: c */
    private final int f14359c;

    /* renamed from: d */
    private final int f14360d;

    /* renamed from: e */
    private final float f14361e;

    public C3433a(Context context) {
        this(C0012b.m96b(context, C2969c.elevationOverlayEnabled, false), C3322a.m16667b(context, C2969c.elevationOverlayColor, 0), C3322a.m16667b(context, C2969c.elevationOverlayAccentColor, 0), C3322a.m16667b(context, C2969c.colorSurface, 0), context.getResources().getDisplayMetrics().density);
    }

    public C3433a(boolean z5, int i6, int i7, int i8, float f6) {
        this.f14357a = z5;
        this.f14358b = i6;
        this.f14359c = i7;
        this.f14360d = i8;
        this.f14361e = f6;
    }

    /* renamed from: f */
    private boolean m16999f(int i6) {
        return C0525a.m3059k(i6, 255) == this.f14360d;
    }

    /* renamed from: a */
    public float m17000a(float f6) {
        if (this.f14361e <= 0.0f || f6 <= 0.0f) {
            return 0.0f;
        }
        return Math.min(((((float) Math.log1p(f6 / r0)) * 4.5f) + 2.0f) / 100.0f, 1.0f);
    }

    /* renamed from: b */
    public int m17001b(int i6, float f6) {
        int i7;
        float m17000a = m17000a(f6);
        int alpha = Color.alpha(i6);
        int m16675j = C3322a.m16675j(C0525a.m3059k(i6, 255), this.f14358b, m17000a);
        if (m17000a > 0.0f && (i7 = this.f14359c) != 0) {
            m16675j = C3322a.m16674i(m16675j, C0525a.m3059k(i7, f14356f));
        }
        return C0525a.m3059k(m16675j, alpha);
    }

    /* renamed from: c */
    public int m17002c(int i6, float f6) {
        return (this.f14357a && m16999f(i6)) ? m17001b(i6, f6) : i6;
    }

    /* renamed from: d */
    public int m17003d(float f6) {
        return m17002c(this.f14360d, f6);
    }

    /* renamed from: e */
    public boolean m17004e() {
        return this.f14357a;
    }
}
