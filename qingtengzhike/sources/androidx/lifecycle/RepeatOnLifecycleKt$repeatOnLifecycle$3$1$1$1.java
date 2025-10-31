package androidx.lifecycle;

import androidx.lifecycle.Lifecycle;
import kotlin.Result;
import kotlin.coroutines.InterfaceC2681c;
import kotlin.coroutines.intrinsics.C2689b;
import kotlin.coroutines.jvm.internal.InterfaceC2693d;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.C2706h;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.C2772f0;
import kotlinx.coroutines.C2801h;
import kotlinx.coroutines.InterfaceC2769e0;
import kotlinx.coroutines.InterfaceC2800g1;
import kotlinx.coroutines.InterfaceC2844k;
import p041f4.C2446e;
import p041f4.C2449h;
import p097n4.InterfaceC3035p;
import p154w4.InterfaceC3460a;

/* loaded from: classes.dex */
final class RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1 implements InterfaceC0990l {

    /* renamed from: c */
    final /* synthetic */ Lifecycle.Event f4300c;

    /* renamed from: f */
    final /* synthetic */ Ref$ObjectRef<InterfaceC2800g1> f4301f;

    /* renamed from: g */
    final /* synthetic */ InterfaceC2769e0 f4302g;

    /* renamed from: h */
    final /* synthetic */ Lifecycle.Event f4303h;

    /* renamed from: i */
    final /* synthetic */ InterfaceC2844k<C2449h> f4304i;

    /* renamed from: j */
    final /* synthetic */ InterfaceC3460a f4305j;

    /* renamed from: k */
    final /* synthetic */ InterfaceC3035p<InterfaceC2769e0, InterfaceC2681c<? super C2449h>, Object> f4306k;

    @InterfaceC2693d(m14178c = "androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1", m14179f = "RepeatOnLifecycle.kt", m14180l = {171, 110}, m14181m = "invokeSuspend")
    /* renamed from: androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1 */
    static final class C09621 extends SuspendLambda implements InterfaceC3035p<InterfaceC2769e0, InterfaceC2681c<? super C2449h>, Object> {
        final /* synthetic */ InterfaceC3035p<InterfaceC2769e0, InterfaceC2681c<? super C2449h>, Object> $block;
        final /* synthetic */ InterfaceC3460a $mutex;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C09621(InterfaceC3460a interfaceC3460a, InterfaceC3035p<? super InterfaceC2769e0, ? super InterfaceC2681c<? super C2449h>, ? extends Object> interfaceC3035p, InterfaceC2681c<? super C09621> interfaceC2681c) {
            super(2, interfaceC2681c);
            this.$mutex = interfaceC3460a;
            this.$block = interfaceC3035p;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final InterfaceC2681c<C2449h> create(Object obj, InterfaceC2681c<?> interfaceC2681c) {
            return new C09621(this.$mutex, this.$block, interfaceC2681c);
        }

        @Override // p097n4.InterfaceC3035p
        public final Object invoke(InterfaceC2769e0 interfaceC2769e0, InterfaceC2681c<? super C2449h> interfaceC2681c) {
            return ((C09621) create(interfaceC2769e0, interfaceC2681c)).invokeSuspend(C2449h.f11828a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object m14176d;
            InterfaceC3460a interfaceC3460a;
            InterfaceC3035p<InterfaceC2769e0, InterfaceC2681c<? super C2449h>, Object> interfaceC3035p;
            InterfaceC3460a interfaceC3460a2;
            Throwable th;
            m14176d = C2689b.m14176d();
            int i6 = this.label;
            try {
                if (i6 == 0) {
                    C2446e.m13275b(obj);
                    interfaceC3460a = this.$mutex;
                    interfaceC3035p = this.$block;
                    this.L$0 = interfaceC3460a;
                    this.L$1 = interfaceC3035p;
                    this.label = 1;
                    if (interfaceC3460a.m17067a(null, this) == m14176d) {
                        return m14176d;
                    }
                } else {
                    if (i6 != 1) {
                        if (i6 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        interfaceC3460a2 = (InterfaceC3460a) this.L$0;
                        try {
                            C2446e.m13275b(obj);
                            C2449h c2449h = C2449h.f11828a;
                            interfaceC3460a2.m17068b(null);
                            return C2449h.f11828a;
                        } catch (Throwable th2) {
                            th = th2;
                            interfaceC3460a2.m17068b(null);
                            throw th;
                        }
                    }
                    interfaceC3035p = (InterfaceC3035p) this.L$1;
                    InterfaceC3460a interfaceC3460a3 = (InterfaceC3460a) this.L$0;
                    C2446e.m13275b(obj);
                    interfaceC3460a = interfaceC3460a3;
                }
                RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1$1$1 repeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1$1$1 = new RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1$1$1(interfaceC3035p, null);
                this.L$0 = interfaceC3460a;
                this.L$1 = null;
                this.label = 2;
                if (C2772f0.m14478b(repeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1$1$1, this) == m14176d) {
                    return m14176d;
                }
                interfaceC3460a2 = interfaceC3460a;
                C2449h c2449h2 = C2449h.f11828a;
                interfaceC3460a2.m17068b(null);
                return C2449h.f11828a;
            } catch (Throwable th3) {
                interfaceC3460a2 = interfaceC3460a;
                th = th3;
                interfaceC3460a2.m17068b(null);
                throw th;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r9v5, types: [T, kotlinx.coroutines.g1] */
    @Override // androidx.lifecycle.InterfaceC0990l
    /* renamed from: d */
    public final void mo217d(InterfaceC0992n interfaceC0992n, Lifecycle.Event event) {
        ?? m14579b;
        C2706h.m14205f(interfaceC0992n, "<anonymous parameter 0>");
        C2706h.m14205f(event, "event");
        if (event == this.f4300c) {
            Ref$ObjectRef<InterfaceC2800g1> ref$ObjectRef = this.f4301f;
            m14579b = C2801h.m14579b(this.f4302g, null, null, new C09621(this.f4305j, this.f4306k, null), 3, null);
            ref$ObjectRef.element = m14579b;
            return;
        }
        if (event == this.f4303h) {
            InterfaceC2800g1 interfaceC2800g1 = this.f4301f.element;
            if (interfaceC2800g1 != null) {
                InterfaceC2800g1.a.m14572a(interfaceC2800g1, null, 1, null);
            }
            this.f4301f.element = null;
        }
        if (event == Lifecycle.Event.ON_DESTROY) {
            InterfaceC2844k<C2449h> interfaceC2844k = this.f4304i;
            Result.C2639a c2639a = Result.Companion;
            interfaceC2844k.resumeWith(Result.m17391constructorimpl(C2449h.f11828a));
        }
    }
}
