package androidx.emoji2.text;

import android.annotation.SuppressLint;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import p008b0.C1331a;

/* renamed from: androidx.emoji2.text.g */
/* loaded from: classes.dex */
public class C0854g {

    /* renamed from: d */
    private static final ThreadLocal<C1331a> f3698d = new ThreadLocal<>();

    /* renamed from: a */
    private final int f3699a;

    /* renamed from: b */
    private final C0860m f3700b;

    /* renamed from: c */
    private volatile int f3701c = 0;

    C0854g(C0860m c0860m, int i6) {
        this.f3700b = c0860m;
        this.f3699a = i6;
    }

    /* renamed from: g */
    private C1331a m4456g() {
        ThreadLocal<C1331a> threadLocal = f3698d;
        C1331a c1331a = threadLocal.get();
        if (c1331a == null) {
            c1331a = new C1331a();
            threadLocal.set(c1331a);
        }
        this.f3700b.m4507d().m7441j(c1331a, this.f3699a);
        return c1331a;
    }

    /* renamed from: a */
    public void m4457a(Canvas canvas, float f6, float f7, Paint paint) {
        Typeface m4510g = this.f3700b.m4510g();
        Typeface typeface = paint.getTypeface();
        paint.setTypeface(m4510g);
        canvas.drawText(this.f3700b.m4506c(), this.f3699a * 2, 2, f6, f7, paint);
        paint.setTypeface(typeface);
    }

    /* renamed from: b */
    public int m4458b(int i6) {
        return m4456g().m7430h(i6);
    }

    /* renamed from: c */
    public int m4459c() {
        return m4456g().m7431i();
    }

    @SuppressLint({"KotlinPropertyAccess"})
    /* renamed from: d */
    public int m4460d() {
        return this.f3701c;
    }

    /* renamed from: e */
    public short m4461e() {
        return m4456g().m7433k();
    }

    /* renamed from: f */
    public int m4462f() {
        return m4456g().m7434l();
    }

    /* renamed from: h */
    public short m4463h() {
        return m4456g().m7435m();
    }

    /* renamed from: i */
    public short m4464i() {
        return m4456g().m7436n();
    }

    /* renamed from: j */
    public boolean m4465j() {
        return m4456g().m7432j();
    }

    @SuppressLint({"KotlinPropertyAccess"})
    /* renamed from: k */
    public void m4466k(boolean z5) {
        this.f3701c = z5 ? 2 : 1;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(", id:");
        sb.append(Integer.toHexString(m4462f()));
        sb.append(", codepoints:");
        int m4459c = m4459c();
        for (int i6 = 0; i6 < m4459c; i6++) {
            sb.append(Integer.toHexString(m4458b(i6)));
            sb.append(" ");
        }
        return sb.toString();
    }
}
