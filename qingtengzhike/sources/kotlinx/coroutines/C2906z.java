package kotlinx.coroutines;

import kotlin.Result;
import kotlin.coroutines.InterfaceC2681c;
import p041f4.C2446e;
import p041f4.C2449h;
import p097n4.InterfaceC3031l;

/* renamed from: kotlinx.coroutines.z */
/* loaded from: classes.dex */
public final class C2906z {
    /* renamed from: a */
    public static final <T> Object m14961a(Object obj, InterfaceC2681c<? super T> interfaceC2681c) {
        if (obj instanceof C2897w) {
            Result.C2639a c2639a = Result.Companion;
            obj = C2446e.m13274a(((C2897w) obj).f12755a);
        }
        return Result.m17391constructorimpl(obj);
    }

    /* renamed from: b */
    public static final <T> Object m14962b(Object obj, InterfaceC2844k<?> interfaceC2844k) {
        Throwable m17394exceptionOrNullimpl = Result.m17394exceptionOrNullimpl(obj);
        return m17394exceptionOrNullimpl == null ? obj : new C2897w(m17394exceptionOrNullimpl, false, 2, null);
    }

    /* renamed from: c */
    public static final <T> Object m14963c(Object obj, InterfaceC3031l<? super Throwable, C2449h> interfaceC3031l) {
        Throwable m17394exceptionOrNullimpl = Result.m17394exceptionOrNullimpl(obj);
        return m17394exceptionOrNullimpl == null ? interfaceC3031l != null ? new C2900x(obj, interfaceC3031l) : obj : new C2897w(m17394exceptionOrNullimpl, false, 2, null);
    }

    /* renamed from: d */
    public static /* synthetic */ Object m14964d(Object obj, InterfaceC3031l interfaceC3031l, int i6, Object obj2) {
        if ((i6 & 1) != 0) {
            interfaceC3031l = null;
        }
        return m14963c(obj, interfaceC3031l);
    }
}
