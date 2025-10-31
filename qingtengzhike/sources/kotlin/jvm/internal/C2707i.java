package kotlin.jvm.internal;

/* renamed from: kotlin.jvm.internal.i */
/* loaded from: classes.dex */
public final class C2707i implements InterfaceC2701c {

    /* renamed from: c */
    private final Class<?> f12452c;

    /* renamed from: f */
    private final String f12453f;

    public C2707i(Class<?> jClass, String moduleName) {
        C2706h.m14205f(jClass, "jClass");
        C2706h.m14205f(moduleName, "moduleName");
        this.f12452c = jClass;
        this.f12453f = moduleName;
    }

    @Override // kotlin.jvm.internal.InterfaceC2701c
    /* renamed from: b */
    public Class<?> mo14194b() {
        return this.f12452c;
    }

    public boolean equals(Object obj) {
        return (obj instanceof C2707i) && C2706h.m14200a(mo14194b(), ((C2707i) obj).mo14194b());
    }

    public int hashCode() {
        return mo14194b().hashCode();
    }

    public String toString() {
        return mo14194b().toString() + " (Kotlin reflection is not available)";
    }
}
