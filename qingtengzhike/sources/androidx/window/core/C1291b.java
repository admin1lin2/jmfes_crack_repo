package androidx.window.core;

import android.graphics.Rect;
import kotlin.jvm.internal.C2706h;

/* renamed from: androidx.window.core.b */
/* loaded from: classes.dex */
public final class C1291b {

    /* renamed from: a */
    private final int f5928a;

    /* renamed from: b */
    private final int f5929b;

    /* renamed from: c */
    private final int f5930c;

    /* renamed from: d */
    private final int f5931d;

    public C1291b(int i6, int i7, int i8, int i9) {
        this.f5928a = i6;
        this.f5929b = i7;
        this.f5930c = i8;
        this.f5931d = i9;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1291b(Rect rect) {
        this(rect.left, rect.top, rect.right, rect.bottom);
        C2706h.m14205f(rect, "rect");
    }

    /* renamed from: a */
    public final int m7308a() {
        return this.f5931d - this.f5929b;
    }

    /* renamed from: b */
    public final int m7309b() {
        return this.f5928a;
    }

    /* renamed from: c */
    public final int m7310c() {
        return this.f5929b;
    }

    /* renamed from: d */
    public final int m7311d() {
        return this.f5930c - this.f5928a;
    }

    /* renamed from: e */
    public final boolean m7312e() {
        return m7308a() == 0 && m7311d() == 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!C2706h.m14200a(C1291b.class, obj == null ? null : obj.getClass())) {
            return false;
        }
        if (obj == null) {
            throw new NullPointerException("null cannot be cast to non-null type androidx.window.core.Bounds");
        }
        C1291b c1291b = (C1291b) obj;
        return this.f5928a == c1291b.f5928a && this.f5929b == c1291b.f5929b && this.f5930c == c1291b.f5930c && this.f5931d == c1291b.f5931d;
    }

    /* renamed from: f */
    public final Rect m7313f() {
        return new Rect(this.f5928a, this.f5929b, this.f5930c, this.f5931d);
    }

    public int hashCode() {
        return (((((this.f5928a * 31) + this.f5929b) * 31) + this.f5930c) * 31) + this.f5931d;
    }

    public String toString() {
        return ((Object) C1291b.class.getSimpleName()) + " { [" + this.f5928a + ',' + this.f5929b + ',' + this.f5930c + ',' + this.f5931d + "] }";
    }
}
