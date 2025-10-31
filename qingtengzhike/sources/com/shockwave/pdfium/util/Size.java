package com.shockwave.pdfium.util;

/* loaded from: classes.dex */
public class Size {

    /* renamed from: a */
    private final int f11204a;

    /* renamed from: b */
    private final int f11205b;

    public Size(int i6, int i7) {
        this.f11204a = i6;
        this.f11205b = i7;
    }

    /* renamed from: a */
    public int m12473a() {
        return this.f11205b;
    }

    /* renamed from: b */
    public int m12474b() {
        return this.f11204a;
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Size)) {
            return false;
        }
        Size size = (Size) obj;
        return this.f11204a == size.f11204a && this.f11205b == size.f11205b;
    }

    public int hashCode() {
        int i6 = this.f11205b;
        int i7 = this.f11204a;
        return i6 ^ ((i7 >>> 16) | (i7 << 16));
    }

    public String toString() {
        return this.f11204a + "x" + this.f11205b;
    }
}
