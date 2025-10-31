package p148v4;

import kotlin.Result;
import kotlin.coroutines.InterfaceC2681c;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlinx.coroutines.internal.C2821g;
import p041f4.C2446e;
import p041f4.C2449h;
import p097n4.InterfaceC3031l;
import p097n4.InterfaceC3035p;

/* renamed from: v4.a */
/* loaded from: classes.dex */
public final class C3438a {
    /* renamed from: a */
    private static final void m17010a(InterfaceC2681c<?> interfaceC2681c, Throwable th) {
        Result.C2639a c2639a = Result.Companion;
        interfaceC2681c.resumeWith(Result.m17391constructorimpl(C2446e.m13274a(th)));
        throw th;
    }

    /* renamed from: b */
    public static final void m17011b(InterfaceC2681c<? super C2449h> interfaceC2681c, InterfaceC2681c<?> interfaceC2681c2) {
        InterfaceC2681c m14171c;
        try {
            m14171c = IntrinsicsKt__IntrinsicsJvmKt.m14171c(interfaceC2681c);
            Result.C2639a c2639a = Result.Companion;
            C2821g.m14671c(m14171c, Result.m17391constructorimpl(C2449h.f11828a), null, 2, null);
        } catch (Throwable th) {
            m17010a(interfaceC2681c2, th);
        }
    }

    /* renamed from: c */
    public static final <T> void m17012c(InterfaceC3031l<? super InterfaceC2681c<? super T>, ? extends Object> interfaceC3031l, InterfaceC2681c<? super T> interfaceC2681c) {
        InterfaceC2681c m14169a;
        InterfaceC2681c m14171c;
        try {
            m14169a = IntrinsicsKt__IntrinsicsJvmKt.m14169a(interfaceC3031l, interfaceC2681c);
            m14171c = IntrinsicsKt__IntrinsicsJvmKt.m14171c(m14169a);
            Result.C2639a c2639a = Result.Companion;
            C2821g.m14671c(m14171c, Result.m17391constructorimpl(C2449h.f11828a), null, 2, null);
        } catch (Throwable th) {
            m17010a(interfaceC2681c, th);
        }
    }

    /* renamed from: d */
    public static final <R, T> void m17013d(InterfaceC3035p<? super R, ? super InterfaceC2681c<? super T>, ? extends Object> interfaceC3035p, R r5, InterfaceC2681c<? super T> interfaceC2681c, InterfaceC3031l<? super Throwable, C2449h> interfaceC3031l) {
        InterfaceC2681c m14170b;
        InterfaceC2681c m14171c;
        try {
            m14170b = IntrinsicsKt__IntrinsicsJvmKt.m14170b(interfaceC3035p, r5, interfaceC2681c);
            m14171c = IntrinsicsKt__IntrinsicsJvmKt.m14171c(m14170b);
            Result.C2639a c2639a = Result.Companion;
            C2821g.m14670b(m14171c, Result.m17391constructorimpl(C2449h.f11828a), interfaceC3031l);
        } catch (Throwable th) {
            m17010a(interfaceC2681c, th);
        }
    }

    /* renamed from: e */
    public static /* synthetic */ void m17014e(InterfaceC3035p interfaceC3035p, Object obj, InterfaceC2681c interfaceC2681c, InterfaceC3031l interfaceC3031l, int i6, Object obj2) {
        if ((i6 & 4) != 0) {
            interfaceC3031l = null;
        }
        m17013d(interfaceC3035p, obj, interfaceC2681c, interfaceC3031l);
    }
}
