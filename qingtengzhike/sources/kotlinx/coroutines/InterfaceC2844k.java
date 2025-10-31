package kotlinx.coroutines;

import kotlin.coroutines.InterfaceC2681c;
import p041f4.C2449h;
import p097n4.InterfaceC3031l;

/* renamed from: kotlinx.coroutines.k */
/* loaded from: classes.dex */
public interface InterfaceC2844k<T> extends InterfaceC2681c<T> {

    /* renamed from: kotlinx.coroutines.k$a */
    public static final class a {
        /* renamed from: a */
        public static /* synthetic */ Object m14735a(InterfaceC2844k interfaceC2844k, Object obj, Object obj2, int i6, Object obj3) {
            if (obj3 != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: tryResume");
            }
            if ((i6 & 2) != 0) {
                obj2 = null;
            }
            return interfaceC2844k.mo14729a(obj, obj2);
        }
    }

    /* renamed from: a */
    Object mo14729a(T t5, Object obj);

    /* renamed from: b */
    Object mo14730b(T t5, Object obj, InterfaceC3031l<? super Throwable, C2449h> interfaceC3031l);

    /* renamed from: d */
    void mo14731d(InterfaceC3031l<? super Throwable, C2449h> interfaceC3031l);

    /* renamed from: i */
    void mo14732i(T t5, InterfaceC3031l<? super Throwable, C2449h> interfaceC3031l);

    /* renamed from: k */
    Object mo14733k(Throwable th);

    /* renamed from: m */
    void mo14734m(Object obj);
}
