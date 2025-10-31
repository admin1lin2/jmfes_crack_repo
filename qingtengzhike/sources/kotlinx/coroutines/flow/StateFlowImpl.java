package kotlinx.coroutines.flow;

import kotlin.coroutines.InterfaceC2681c;
import kotlin.jvm.internal.C2706h;
import kotlinx.coroutines.flow.internal.AbstractC2785a;
import kotlinx.coroutines.flow.internal.C2790f;
import kotlinx.coroutines.internal.C2840z;
import p041f4.C2449h;

/* loaded from: classes.dex */
final class StateFlowImpl<T> extends AbstractC2785a<C2797p> implements InterfaceC2782g<T>, InterfaceC2776a {
    private volatile /* synthetic */ Object _state;

    /* renamed from: h */
    private int f12562h;

    public StateFlowImpl(Object obj) {
        this._state = obj;
    }

    /* renamed from: m */
    private final boolean m14522m(Object obj, Object obj2) {
        int i6;
        C2797p[] m14544j;
        m14544j();
        synchronized (this) {
            Object obj3 = this._state;
            if (obj != null && !C2706h.m14200a(obj3, obj)) {
                return false;
            }
            if (C2706h.m14200a(obj3, obj2)) {
                return true;
            }
            this._state = obj2;
            int i7 = this.f12562h;
            if ((i7 & 1) != 0) {
                this.f12562h = i7 + 2;
                return true;
            }
            int i8 = i7 + 1;
            this.f12562h = i8;
            C2797p[] m14544j2 = m14544j();
            C2449h c2449h = C2449h.f11828a;
            while (true) {
                C2797p[] c2797pArr = m14544j2;
                if (c2797pArr != null) {
                    int length = c2797pArr.length;
                    int i9 = 0;
                    while (i9 < length) {
                        C2797p c2797p = c2797pArr[i9];
                        i9++;
                        if (c2797p != null) {
                            c2797p.m14561f();
                        }
                    }
                }
                synchronized (this) {
                    i6 = this.f12562h;
                    if (i6 == i8) {
                        this.f12562h = i8 + 1;
                        return true;
                    }
                    m14544j = m14544j();
                    C2449h c2449h2 = C2449h.f11828a;
                }
                m14544j2 = m14544j;
                i8 = i6;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x00b4, code lost:
    
        if (kotlin.jvm.internal.C2706h.m14200a(r11, r12) == false) goto L41;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00b0 A[Catch: all -> 0x0073, TryCatch #0 {all -> 0x0073, blocks: (B:13:0x003e, B:14:0x00a6, B:18:0x00b0, B:20:0x00d1, B:22:0x00d7, B:26:0x00b6, B:29:0x00bd, B:34:0x00ab, B:39:0x005c, B:41:0x006f, B:42:0x0097), top: B:7:0x0024 }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00d7 A[Catch: all -> 0x0073, TRY_LEAVE, TryCatch #0 {all -> 0x0073, blocks: (B:13:0x003e, B:14:0x00a6, B:18:0x00b0, B:20:0x00d1, B:22:0x00d7, B:26:0x00b6, B:29:0x00bd, B:34:0x00ab, B:39:0x005c, B:41:0x006f, B:42:0x0097), top: B:7:0x0024 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00cf A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00ab A[Catch: all -> 0x0073, TryCatch #0 {all -> 0x0073, blocks: (B:13:0x003e, B:14:0x00a6, B:18:0x00b0, B:20:0x00d1, B:22:0x00d7, B:26:0x00b6, B:29:0x00bd, B:34:0x00ab, B:39:0x005c, B:41:0x006f, B:42:0x0097), top: B:7:0x0024 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0026  */
    /* JADX WARN: Type inference failed for: r12v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v2, types: [kotlinx.coroutines.flow.internal.c] */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v7, types: [java.lang.Object] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x00d5 -> B:14:0x00a6). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x00e7 -> B:14:0x00a6). Please report as a decompilation issue!!! */
    @Override // kotlinx.coroutines.flow.InterfaceC2792k, kotlinx.coroutines.flow.InterfaceC2776a
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object mo6689a(kotlinx.coroutines.flow.InterfaceC2777b<? super T> r11, kotlin.coroutines.InterfaceC2681c<?> r12) {
        /*
            Method dump skipped, instructions count: 241
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.StateFlowImpl.mo6689a(kotlinx.coroutines.flow.b, kotlin.coroutines.c):java.lang.Object");
    }

    @Override // kotlinx.coroutines.flow.InterfaceC2781f
    /* renamed from: c */
    public boolean mo14517c(T t5) {
        setValue(t5);
        return true;
    }

    @Override // kotlinx.coroutines.flow.InterfaceC2777b
    public Object emit(T t5, InterfaceC2681c<? super C2449h> interfaceC2681c) {
        setValue(t5);
        return C2449h.f11828a;
    }

    @Override // kotlinx.coroutines.flow.InterfaceC2782g, kotlinx.coroutines.flow.InterfaceC2795n
    public T getValue() {
        C2840z c2840z = C2790f.f12578a;
        T t5 = (T) this._state;
        if (t5 == c2840z) {
            return null;
        }
        return t5;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlinx.coroutines.flow.internal.AbstractC2785a
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public C2797p mo14518f() {
        return new C2797p();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlinx.coroutines.flow.internal.AbstractC2785a
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public C2797p[] mo14519g(int i6) {
        return new C2797p[i6];
    }

    @Override // kotlinx.coroutines.flow.InterfaceC2782g
    public void setValue(T t5) {
        if (t5 == null) {
            t5 = (T) C2790f.f12578a;
        }
        m14522m(null, t5);
    }
}
