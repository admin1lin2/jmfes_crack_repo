package p123r3;

/* renamed from: r3.a */
/* loaded from: classes.dex */
public class C3302a {

    /* renamed from: a */
    private final float f14158a;

    /* renamed from: b */
    private final float f14159b;

    public C3302a(float f6, float f7) {
        this.f14158a = f6;
        this.f14159b = f7;
    }

    /* renamed from: a */
    public float m16622a() {
        return this.f14159b;
    }

    /* renamed from: b */
    public float m16623b() {
        return this.f14158a;
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3302a)) {
            return false;
        }
        C3302a c3302a = (C3302a) obj;
        return this.f14158a == c3302a.f14158a && this.f14159b == c3302a.f14159b;
    }

    public int hashCode() {
        return Float.floatToIntBits(this.f14158a) ^ Float.floatToIntBits(this.f14159b);
    }

    public String toString() {
        return this.f14158a + "x" + this.f14159b;
    }
}
