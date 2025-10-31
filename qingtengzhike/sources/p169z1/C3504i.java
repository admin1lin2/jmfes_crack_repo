package p169z1;

/* renamed from: z1.i */
/* loaded from: classes.dex */
public class C3504i {

    /* renamed from: a */
    private Class<?> f14564a;

    /* renamed from: b */
    private Class<?> f14565b;

    /* renamed from: c */
    private Class<?> f14566c;

    public C3504i() {
    }

    public C3504i(Class<?> cls, Class<?> cls2, Class<?> cls3) {
        m17333a(cls, cls2, cls3);
    }

    /* renamed from: a */
    public void m17333a(Class<?> cls, Class<?> cls2, Class<?> cls3) {
        this.f14564a = cls;
        this.f14565b = cls2;
        this.f14566c = cls3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C3504i c3504i = (C3504i) obj;
        return this.f14564a.equals(c3504i.f14564a) && this.f14565b.equals(c3504i.f14565b) && C3506k.m17341c(this.f14566c, c3504i.f14566c);
    }

    public int hashCode() {
        int hashCode = ((this.f14564a.hashCode() * 31) + this.f14565b.hashCode()) * 31;
        Class<?> cls = this.f14566c;
        return hashCode + (cls != null ? cls.hashCode() : 0);
    }

    public String toString() {
        return "MultiClassKey{first=" + this.f14564a + ", second=" + this.f14565b + '}';
    }
}
