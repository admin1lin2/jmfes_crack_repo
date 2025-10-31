package androidx.core.util;

/* renamed from: androidx.core.util.f */
/* loaded from: classes.dex */
public class C0620f<T> implements InterfaceC0619e<T> {

    /* renamed from: a */
    private final Object[] f3335a;

    /* renamed from: b */
    private int f3336b;

    public C0620f(int i6) {
        if (i6 <= 0) {
            throw new IllegalArgumentException("The max pool size must be > 0");
        }
        this.f3335a = new Object[i6];
    }

    /* renamed from: c */
    private boolean m3355c(T t5) {
        for (int i6 = 0; i6 < this.f3336b; i6++) {
            if (this.f3335a[i6] == t5) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.core.util.InterfaceC0619e
    /* renamed from: a */
    public boolean mo80a(T t5) {
        if (m3355c(t5)) {
            throw new IllegalStateException("Already in the pool!");
        }
        int i6 = this.f3336b;
        Object[] objArr = this.f3335a;
        if (i6 >= objArr.length) {
            return false;
        }
        objArr[i6] = t5;
        this.f3336b = i6 + 1;
        return true;
    }

    @Override // androidx.core.util.InterfaceC0619e
    /* renamed from: b */
    public T mo81b() {
        int i6 = this.f3336b;
        if (i6 <= 0) {
            return null;
        }
        int i7 = i6 - 1;
        Object[] objArr = this.f3335a;
        T t5 = (T) objArr[i7];
        objArr[i7] = null;
        this.f3336b = i6 - 1;
        return t5;
    }
}
