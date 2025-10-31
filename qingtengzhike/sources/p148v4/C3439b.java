package p148v4;

import kotlin.Result;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.InterfaceC2681c;
import kotlin.coroutines.intrinsics.C2689b;
import kotlin.coroutines.jvm.internal.C2695f;
import kotlin.jvm.internal.C2711m;
import kotlinx.coroutines.C2855n1;
import kotlinx.coroutines.C2897w;
import kotlinx.coroutines.internal.C2838x;
import kotlinx.coroutines.internal.ThreadContextKt;
import p041f4.C2446e;
import p097n4.InterfaceC3031l;
import p097n4.InterfaceC3035p;

/* renamed from: v4.b */
/* loaded from: classes.dex */
public final class C3439b {
    /* renamed from: a */
    public static final <T> void m17015a(InterfaceC3031l<? super InterfaceC2681c<? super T>, ? extends Object> interfaceC3031l, InterfaceC2681c<? super T> interfaceC2681c) {
        Object m13274a;
        Object m14176d;
        InterfaceC2681c m14187a = C2695f.m14187a(interfaceC2681c);
        try {
            CoroutineContext context = interfaceC2681c.getContext();
            Object m14617c = ThreadContextKt.m14617c(context, null);
            try {
                m13274a = ((InterfaceC3031l) C2711m.m14233d(interfaceC3031l, 1)).invoke(m14187a);
                m14176d = C2689b.m14176d();
                if (m13274a == m14176d) {
                    return;
                }
            } finally {
                ThreadContextKt.m14615a(context, m14617c);
            }
        } catch (Throwable th) {
            Result.C2639a c2639a = Result.Companion;
            m13274a = C2446e.m13274a(th);
        }
        m14187a.resumeWith(Result.m17391constructorimpl(m13274a));
    }

    /* renamed from: b */
    public static final <R, T> void m17016b(InterfaceC3035p<? super R, ? super InterfaceC2681c<? super T>, ? extends Object> interfaceC3035p, R r5, InterfaceC2681c<? super T> interfaceC2681c) {
        Object m13274a;
        Object m14176d;
        InterfaceC2681c m14187a = C2695f.m14187a(interfaceC2681c);
        try {
            CoroutineContext context = interfaceC2681c.getContext();
            Object m14617c = ThreadContextKt.m14617c(context, null);
            try {
                m13274a = ((InterfaceC3035p) C2711m.m14233d(interfaceC3035p, 2)).invoke(r5, m14187a);
                m14176d = C2689b.m14176d();
                if (m13274a == m14176d) {
                    return;
                }
            } finally {
                ThreadContextKt.m14615a(context, m14617c);
            }
        } catch (Throwable th) {
            Result.C2639a c2639a = Result.Companion;
            m13274a = C2446e.m13274a(th);
        }
        m14187a.resumeWith(Result.m17391constructorimpl(m13274a));
    }

    /* renamed from: c */
    public static final <T, R> Object m17017c(C2838x<? super T> c2838x, R r5, InterfaceC3035p<? super R, ? super InterfaceC2681c<? super T>, ? extends Object> interfaceC3035p) {
        Object c2897w;
        Object m14176d;
        Object m14818W;
        Object m14176d2;
        try {
            c2897w = ((InterfaceC3035p) C2711m.m14233d(interfaceC3035p, 2)).invoke(r5, c2838x);
        } catch (Throwable th) {
            c2897w = new C2897w(th, false, 2, null);
        }
        m14176d = C2689b.m14176d();
        if (c2897w == m14176d || (m14818W = c2838x.m14818W(c2897w)) == C2855n1.f12675b) {
            m14176d2 = C2689b.m14176d();
            return m14176d2;
        }
        if (m14818W instanceof C2897w) {
            throw ((C2897w) m14818W).f12755a;
        }
        return C2855n1.m14848h(m14818W);
    }
}
