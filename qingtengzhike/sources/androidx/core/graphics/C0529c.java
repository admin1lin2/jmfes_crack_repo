package androidx.core.graphics;

import android.graphics.Insets;
import android.graphics.Rect;

/* renamed from: androidx.core.graphics.c */
/* loaded from: classes.dex */
public final class C0529c {

    /* renamed from: e */
    public static final C0529c f3173e = new C0529c(0, 0, 0, 0);

    /* renamed from: a */
    public final int f3174a;

    /* renamed from: b */
    public final int f3175b;

    /* renamed from: c */
    public final int f3176c;

    /* renamed from: d */
    public final int f3177d;

    /* renamed from: androidx.core.graphics.c$a */
    static class a {
        /* renamed from: a */
        static Insets m3068a(int i6, int i7, int i8, int i9) {
            Insets of;
            of = Insets.of(i6, i7, i8, i9);
            return of;
        }
    }

    private C0529c(int i6, int i7, int i8, int i9) {
        this.f3174a = i6;
        this.f3175b = i7;
        this.f3176c = i8;
        this.f3177d = i9;
    }

    /* renamed from: a */
    public static C0529c m3063a(C0529c c0529c, C0529c c0529c2) {
        return m3064b(Math.max(c0529c.f3174a, c0529c2.f3174a), Math.max(c0529c.f3175b, c0529c2.f3175b), Math.max(c0529c.f3176c, c0529c2.f3176c), Math.max(c0529c.f3177d, c0529c2.f3177d));
    }

    /* renamed from: b */
    public static C0529c m3064b(int i6, int i7, int i8, int i9) {
        return (i6 == 0 && i7 == 0 && i8 == 0 && i9 == 0) ? f3173e : new C0529c(i6, i7, i8, i9);
    }

    /* renamed from: c */
    public static C0529c m3065c(Rect rect) {
        return m3064b(rect.left, rect.top, rect.right, rect.bottom);
    }

    /* renamed from: d */
    public static C0529c m3066d(Insets insets) {
        int i6;
        int i7;
        int i8;
        int i9;
        i6 = insets.left;
        i7 = insets.top;
        i8 = insets.right;
        i9 = insets.bottom;
        return m3064b(i6, i7, i8, i9);
    }

    /* renamed from: e */
    public Insets m3067e() {
        return a.m3068a(this.f3174a, this.f3175b, this.f3176c, this.f3177d);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0529c.class != obj.getClass()) {
            return false;
        }
        C0529c c0529c = (C0529c) obj;
        return this.f3177d == c0529c.f3177d && this.f3174a == c0529c.f3174a && this.f3176c == c0529c.f3176c && this.f3175b == c0529c.f3175b;
    }

    public int hashCode() {
        return (((((this.f3174a * 31) + this.f3175b) * 31) + this.f3176c) * 31) + this.f3177d;
    }

    public String toString() {
        return "Insets{left=" + this.f3174a + ", top=" + this.f3175b + ", right=" + this.f3176c + ", bottom=" + this.f3177d + '}';
    }
}
