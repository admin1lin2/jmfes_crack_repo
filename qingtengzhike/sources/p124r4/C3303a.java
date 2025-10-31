package p124r4;

import kotlin.collections.AbstractC2672w;
import kotlin.jvm.internal.C2704f;
import p062i4.C2554c;
import p104o4.InterfaceC3064a;

/* renamed from: r4.a */
/* loaded from: classes.dex */
public class C3303a implements Iterable<Integer>, InterfaceC3064a {

    /* renamed from: h */
    public static final a f14160h = new a(null);

    /* renamed from: c */
    private final int f14161c;

    /* renamed from: f */
    private final int f14162f;

    /* renamed from: g */
    private final int f14163g;

    /* renamed from: r4.a$a */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(C2704f c2704f) {
            this();
        }

        /* renamed from: a */
        public final C3303a m16628a(int i6, int i7, int i8) {
            return new C3303a(i6, i7, i8);
        }
    }

    public C3303a(int i6, int i7, int i8) {
        if (i8 == 0) {
            throw new IllegalArgumentException("Step must be non-zero.");
        }
        if (i8 == Integer.MIN_VALUE) {
            throw new IllegalArgumentException("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
        }
        this.f14161c = i6;
        this.f14162f = C2554c.m13618b(i6, i7, i8);
        this.f14163g = i8;
    }

    /* renamed from: a */
    public final int m16624a() {
        return this.f14161c;
    }

    /* renamed from: b */
    public final int m16625b() {
        return this.f14162f;
    }

    /* renamed from: c */
    public final int m16626c() {
        return this.f14163g;
    }

    @Override // java.lang.Iterable
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public AbstractC2672w iterator() {
        return new C3304b(this.f14161c, this.f14162f, this.f14163g);
    }

    public boolean equals(Object obj) {
        if (obj instanceof C3303a) {
            if (!isEmpty() || !((C3303a) obj).isEmpty()) {
                C3303a c3303a = (C3303a) obj;
                if (this.f14161c != c3303a.f14161c || this.f14162f != c3303a.f14162f || this.f14163g != c3303a.f14163g) {
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (((this.f14161c * 31) + this.f14162f) * 31) + this.f14163g;
    }

    public boolean isEmpty() {
        if (this.f14163g > 0) {
            if (this.f14161c > this.f14162f) {
                return true;
            }
        } else if (this.f14161c < this.f14162f) {
            return true;
        }
        return false;
    }

    public String toString() {
        StringBuilder sb;
        int i6;
        if (this.f14163g > 0) {
            sb = new StringBuilder();
            sb.append(this.f14161c);
            sb.append("..");
            sb.append(this.f14162f);
            sb.append(" step ");
            i6 = this.f14163g;
        } else {
            sb = new StringBuilder();
            sb.append(this.f14161c);
            sb.append(" downTo ");
            sb.append(this.f14162f);
            sb.append(" step ");
            i6 = -this.f14163g;
        }
        sb.append(i6);
        return sb.toString();
    }
}
