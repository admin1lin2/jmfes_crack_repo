package kotlin.coroutines.intrinsics;

import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.InterfaceC2681c;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.C2695f;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.RestrictedContinuationImpl;
import kotlin.jvm.internal.C2706h;
import kotlin.jvm.internal.C2711m;
import p041f4.C2446e;
import p041f4.C2449h;
import p097n4.InterfaceC3031l;
import p097n4.InterfaceC3035p;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class IntrinsicsKt__IntrinsicsJvmKt {
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static <T> InterfaceC2681c<C2449h> m14169a(final InterfaceC3031l<? super InterfaceC2681c<? super T>, ? extends Object> interfaceC3031l, InterfaceC2681c<? super T> completion) {
        C2706h.m14205f(interfaceC3031l, "<this>");
        C2706h.m14205f(completion, "completion");
        final InterfaceC2681c<?> m14187a = C2695f.m14187a(completion);
        if (interfaceC3031l instanceof BaseContinuationImpl) {
            return ((BaseContinuationImpl) interfaceC3031l).create(m14187a);
        }
        final CoroutineContext context = m14187a.getContext();
        return context == EmptyCoroutineContext.INSTANCE ? new RestrictedContinuationImpl(m14187a, interfaceC3031l) { // from class: kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt$createCoroutineUnintercepted$$inlined$createCoroutineFromSuspendFunction$IntrinsicsKt__IntrinsicsJvmKt$1
            final /* synthetic */ InterfaceC3031l $this_createCoroutineUnintercepted$inlined;
            private int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(m14187a);
                this.$this_createCoroutineUnintercepted$inlined = interfaceC3031l;
                C2706h.m14203d(m14187a, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            protected Object invokeSuspend(Object obj) {
                int i6 = this.label;
                if (i6 == 0) {
                    this.label = 1;
                    C2446e.m13275b(obj);
                    C2706h.m14203d(this.$this_createCoroutineUnintercepted$inlined, "null cannot be cast to non-null type kotlin.Function1<kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda$0>, kotlin.Any?>");
                    return ((InterfaceC3031l) C2711m.m14233d(this.$this_createCoroutineUnintercepted$inlined, 1)).invoke(this);
                }
                if (i6 != 1) {
                    throw new IllegalStateException("This coroutine had already completed".toString());
                }
                this.label = 2;
                C2446e.m13275b(obj);
                return obj;
            }
        } : new ContinuationImpl(m14187a, context, interfaceC3031l) { // from class: kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt$createCoroutineUnintercepted$$inlined$createCoroutineFromSuspendFunction$IntrinsicsKt__IntrinsicsJvmKt$2
            final /* synthetic */ InterfaceC3031l $this_createCoroutineUnintercepted$inlined;
            private int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(m14187a, context);
                this.$this_createCoroutineUnintercepted$inlined = interfaceC3031l;
                C2706h.m14203d(m14187a, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            protected Object invokeSuspend(Object obj) {
                int i6 = this.label;
                if (i6 == 0) {
                    this.label = 1;
                    C2446e.m13275b(obj);
                    C2706h.m14203d(this.$this_createCoroutineUnintercepted$inlined, "null cannot be cast to non-null type kotlin.Function1<kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda$0>, kotlin.Any?>");
                    return ((InterfaceC3031l) C2711m.m14233d(this.$this_createCoroutineUnintercepted$inlined, 1)).invoke(this);
                }
                if (i6 != 1) {
                    throw new IllegalStateException("This coroutine had already completed".toString());
                }
                this.label = 2;
                C2446e.m13275b(obj);
                return obj;
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public static <R, T> InterfaceC2681c<C2449h> m14170b(final InterfaceC3035p<? super R, ? super InterfaceC2681c<? super T>, ? extends Object> interfaceC3035p, final R r5, InterfaceC2681c<? super T> completion) {
        C2706h.m14205f(interfaceC3035p, "<this>");
        C2706h.m14205f(completion, "completion");
        final InterfaceC2681c<?> m14187a = C2695f.m14187a(completion);
        if (interfaceC3035p instanceof BaseContinuationImpl) {
            return ((BaseContinuationImpl) interfaceC3035p).create(r5, m14187a);
        }
        final CoroutineContext context = m14187a.getContext();
        return context == EmptyCoroutineContext.INSTANCE ? new RestrictedContinuationImpl(m14187a, interfaceC3035p, r5) { // from class: kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt$createCoroutineUnintercepted$$inlined$createCoroutineFromSuspendFunction$IntrinsicsKt__IntrinsicsJvmKt$3
            final /* synthetic */ Object $receiver$inlined;
            final /* synthetic */ InterfaceC3035p $this_createCoroutineUnintercepted$inlined;
            private int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(m14187a);
                this.$this_createCoroutineUnintercepted$inlined = interfaceC3035p;
                this.$receiver$inlined = r5;
                C2706h.m14203d(m14187a, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            protected Object invokeSuspend(Object obj) {
                int i6 = this.label;
                if (i6 == 0) {
                    this.label = 1;
                    C2446e.m13275b(obj);
                    C2706h.m14203d(this.$this_createCoroutineUnintercepted$inlined, "null cannot be cast to non-null type kotlin.Function2<R of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda$1, kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda$1>, kotlin.Any?>");
                    return ((InterfaceC3035p) C2711m.m14233d(this.$this_createCoroutineUnintercepted$inlined, 2)).invoke(this.$receiver$inlined, this);
                }
                if (i6 != 1) {
                    throw new IllegalStateException("This coroutine had already completed".toString());
                }
                this.label = 2;
                C2446e.m13275b(obj);
                return obj;
            }
        } : new ContinuationImpl(m14187a, context, interfaceC3035p, r5) { // from class: kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt$createCoroutineUnintercepted$$inlined$createCoroutineFromSuspendFunction$IntrinsicsKt__IntrinsicsJvmKt$4
            final /* synthetic */ Object $receiver$inlined;
            final /* synthetic */ InterfaceC3035p $this_createCoroutineUnintercepted$inlined;
            private int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(m14187a, context);
                this.$this_createCoroutineUnintercepted$inlined = interfaceC3035p;
                this.$receiver$inlined = r5;
                C2706h.m14203d(m14187a, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            protected Object invokeSuspend(Object obj) {
                int i6 = this.label;
                if (i6 == 0) {
                    this.label = 1;
                    C2446e.m13275b(obj);
                    C2706h.m14203d(this.$this_createCoroutineUnintercepted$inlined, "null cannot be cast to non-null type kotlin.Function2<R of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda$1, kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda$1>, kotlin.Any?>");
                    return ((InterfaceC3035p) C2711m.m14233d(this.$this_createCoroutineUnintercepted$inlined, 2)).invoke(this.$receiver$inlined, this);
                }
                if (i6 != 1) {
                    throw new IllegalStateException("This coroutine had already completed".toString());
                }
                this.label = 2;
                C2446e.m13275b(obj);
                return obj;
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: c */
    public static <T> InterfaceC2681c<T> m14171c(InterfaceC2681c<? super T> interfaceC2681c) {
        InterfaceC2681c<T> interfaceC2681c2;
        C2706h.m14205f(interfaceC2681c, "<this>");
        ContinuationImpl continuationImpl = interfaceC2681c instanceof ContinuationImpl ? (ContinuationImpl) interfaceC2681c : null;
        return (continuationImpl == null || (interfaceC2681c2 = (InterfaceC2681c<T>) continuationImpl.intercepted()) == null) ? interfaceC2681c : interfaceC2681c2;
    }
}
