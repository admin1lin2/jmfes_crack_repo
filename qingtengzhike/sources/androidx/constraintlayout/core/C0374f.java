package androidx.constraintlayout.core;

/* renamed from: androidx.constraintlayout.core.f */
/* loaded from: classes.dex */
class C0374f<T> implements InterfaceC0373e<T> {

    /* renamed from: a */
    private final Object[] f1677a;

    /* renamed from: b */
    private int f1678b;

    C0374f(int i6) {
        if (i6 <= 0) {
            throw new IllegalArgumentException("The max pool size must be > 0");
        }
        this.f1677a = new Object[i6];
    }

    @Override // androidx.constraintlayout.core.InterfaceC0373e
    /* renamed from: a */
    public boolean mo1636a(T t5) {
        int i6 = this.f1678b;
        Object[] objArr = this.f1677a;
        if (i6 >= objArr.length) {
            return false;
        }
        objArr[i6] = t5;
        this.f1678b = i6 + 1;
        return true;
    }

    @Override // androidx.constraintlayout.core.InterfaceC0373e
    /* renamed from: b */
    public T mo1637b() {
        int i6 = this.f1678b;
        if (i6 <= 0) {
            return null;
        }
        int i7 = i6 - 1;
        Object[] objArr = this.f1677a;
        T t5 = (T) objArr[i7];
        objArr[i7] = null;
        this.f1678b = i6 - 1;
        return t5;
    }

    @Override // androidx.constraintlayout.core.InterfaceC0373e
    /* renamed from: c */
    public void mo1638c(T[] tArr, int i6) {
        if (i6 > tArr.length) {
            i6 = tArr.length;
        }
        for (int i7 = 0; i7 < i6; i7++) {
            T t5 = tArr[i7];
            int i8 = this.f1678b;
            Object[] objArr = this.f1677a;
            if (i8 < objArr.length) {
                objArr[i8] = t5;
                this.f1678b = i8 + 1;
            }
        }
    }
}
