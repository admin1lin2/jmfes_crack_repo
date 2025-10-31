package androidx.core.util;

/* renamed from: androidx.core.util.g */
/* loaded from: classes.dex */
public class C0621g<T> extends C0620f<T> {

    /* renamed from: c */
    private final Object f3337c;

    public C0621g(int i6) {
        super(i6);
        this.f3337c = new Object();
    }

    @Override // androidx.core.util.C0620f, androidx.core.util.InterfaceC0619e
    /* renamed from: a */
    public boolean mo80a(T t5) {
        boolean mo80a;
        synchronized (this.f3337c) {
            mo80a = super.mo80a(t5);
        }
        return mo80a;
    }

    @Override // androidx.core.util.C0620f, androidx.core.util.InterfaceC0619e
    /* renamed from: b */
    public T mo81b() {
        T t5;
        synchronized (this.f3337c) {
            t5 = (T) super.mo81b();
        }
        return t5;
    }
}
