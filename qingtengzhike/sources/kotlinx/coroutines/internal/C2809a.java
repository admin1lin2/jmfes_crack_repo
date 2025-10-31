package kotlinx.coroutines.internal;

import kotlin.collections.C2657h;

/* renamed from: kotlinx.coroutines.internal.a */
/* loaded from: classes.dex */
public class C2809a<T> {

    /* renamed from: a */
    private Object[] f12604a = new Object[16];

    /* renamed from: b */
    private int f12605b;

    /* renamed from: c */
    private int f12606c;

    /* renamed from: b */
    private final void m14618b() {
        Object[] objArr = this.f12604a;
        int length = objArr.length;
        Object[] objArr2 = new Object[length << 1];
        C2657h.m14030g(objArr, objArr2, 0, this.f12605b, 0, 10, null);
        Object[] objArr3 = this.f12604a;
        int length2 = objArr3.length;
        int i6 = this.f12605b;
        C2657h.m14030g(objArr3, objArr2, length2 - i6, 0, i6, 4, null);
        this.f12604a = objArr2;
        this.f12605b = 0;
        this.f12606c = length;
    }

    /* renamed from: a */
    public final void m14619a(T t5) {
        Object[] objArr = this.f12604a;
        int i6 = this.f12606c;
        objArr[i6] = t5;
        int length = (objArr.length - 1) & (i6 + 1);
        this.f12606c = length;
        if (length == this.f12605b) {
            m14618b();
        }
    }

    /* renamed from: c */
    public final boolean m14620c() {
        return this.f12605b == this.f12606c;
    }

    /* renamed from: d */
    public final T m14621d() {
        int i6 = this.f12605b;
        if (i6 == this.f12606c) {
            return null;
        }
        Object[] objArr = this.f12604a;
        T t5 = (T) objArr[i6];
        objArr[i6] = null;
        this.f12605b = (i6 + 1) & (objArr.length - 1);
        if (t5 != null) {
            return t5;
        }
        throw new NullPointerException("null cannot be cast to non-null type T of kotlinx.coroutines.internal.ArrayQueue");
    }
}
