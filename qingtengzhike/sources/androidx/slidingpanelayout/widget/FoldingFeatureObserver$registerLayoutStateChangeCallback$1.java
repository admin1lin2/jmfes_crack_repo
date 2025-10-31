package androidx.slidingpanelayout.widget;

import android.app.Activity;
import androidx.slidingpanelayout.widget.FoldingFeatureObserver;
import androidx.window.layout.C1324w;
import androidx.window.layout.InterfaceC1314m;
import androidx.window.layout.InterfaceC1320s;
import kotlin.coroutines.InterfaceC2681c;
import kotlin.coroutines.intrinsics.C2689b;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.InterfaceC2693d;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.InterfaceC2769e0;
import kotlinx.coroutines.flow.C2778c;
import kotlinx.coroutines.flow.InterfaceC2776a;
import kotlinx.coroutines.flow.InterfaceC2777b;
import p041f4.C2446e;
import p041f4.C2449h;
import p097n4.InterfaceC3035p;

@InterfaceC2693d(m14178c = "androidx.slidingpanelayout.widget.FoldingFeatureObserver$registerLayoutStateChangeCallback$1", m14179f = "FoldingFeatureObserver.kt", m14180l = {97}, m14181m = "invokeSuspend")
/* loaded from: classes.dex */
final class FoldingFeatureObserver$registerLayoutStateChangeCallback$1 extends SuspendLambda implements InterfaceC3035p<InterfaceC2769e0, InterfaceC2681c<? super C2449h>, Object> {
    final /* synthetic */ Activity $activity;
    int label;
    final /* synthetic */ FoldingFeatureObserver this$0;

    /* renamed from: androidx.slidingpanelayout.widget.FoldingFeatureObserver$registerLayoutStateChangeCallback$1$a */
    public static final class C1136a implements InterfaceC2777b<InterfaceC1314m> {

        /* renamed from: c */
        final /* synthetic */ FoldingFeatureObserver f5211c;

        public C1136a(FoldingFeatureObserver foldingFeatureObserver) {
            this.f5211c = foldingFeatureObserver;
        }

        @Override // kotlinx.coroutines.flow.InterfaceC2777b
        public Object emit(InterfaceC1314m interfaceC1314m, InterfaceC2681c<? super C2449h> interfaceC2681c) {
            FoldingFeatureObserver.InterfaceC1135a interfaceC1135a;
            C2449h c2449h;
            Object m14176d;
            InterfaceC1314m interfaceC1314m2 = interfaceC1314m;
            interfaceC1135a = this.f5211c.f5206d;
            if (interfaceC1135a == null) {
                c2449h = null;
            } else {
                interfaceC1135a.mo6690a(interfaceC1314m2);
                c2449h = C2449h.f11828a;
            }
            m14176d = C2689b.m14176d();
            return c2449h == m14176d ? c2449h : C2449h.f11828a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FoldingFeatureObserver$registerLayoutStateChangeCallback$1(FoldingFeatureObserver foldingFeatureObserver, Activity activity, InterfaceC2681c<? super FoldingFeatureObserver$registerLayoutStateChangeCallback$1> interfaceC2681c) {
        super(2, interfaceC2681c);
        this.this$0 = foldingFeatureObserver;
        this.$activity = activity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final InterfaceC2681c<C2449h> create(Object obj, InterfaceC2681c<?> interfaceC2681c) {
        return new FoldingFeatureObserver$registerLayoutStateChangeCallback$1(this.this$0, this.$activity, interfaceC2681c);
    }

    @Override // p097n4.InterfaceC3035p
    public final Object invoke(InterfaceC2769e0 interfaceC2769e0, InterfaceC2681c<? super C2449h> interfaceC2681c) {
        return ((FoldingFeatureObserver$registerLayoutStateChangeCallback$1) create(interfaceC2769e0, interfaceC2681c)).invokeSuspend(C2449h.f11828a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object m14176d;
        InterfaceC1320s interfaceC1320s;
        m14176d = C2689b.m14176d();
        int i6 = this.label;
        if (i6 == 0) {
            C2446e.m13275b(obj);
            interfaceC1320s = this.this$0.f5203a;
            final InterfaceC2776a<C1324w> mo7365a = interfaceC1320s.mo7365a(this.$activity);
            final FoldingFeatureObserver foldingFeatureObserver = this.this$0;
            InterfaceC2776a m14528c = C2778c.m14528c(new InterfaceC2776a<InterfaceC1314m>() { // from class: androidx.slidingpanelayout.widget.FoldingFeatureObserver$registerLayoutStateChangeCallback$1$invokeSuspend$$inlined$mapNotNull$1

                /* renamed from: androidx.slidingpanelayout.widget.FoldingFeatureObserver$registerLayoutStateChangeCallback$1$invokeSuspend$$inlined$mapNotNull$1$2, reason: invalid class name */
                public static final class AnonymousClass2 implements InterfaceC2777b<C1324w> {

                    /* renamed from: c */
                    final /* synthetic */ InterfaceC2777b f5209c;

                    /* renamed from: f */
                    final /* synthetic */ FoldingFeatureObserver f5210f;

                    @InterfaceC2693d(m14178c = "androidx.slidingpanelayout.widget.FoldingFeatureObserver$registerLayoutStateChangeCallback$1$invokeSuspend$$inlined$mapNotNull$1$2", m14179f = "FoldingFeatureObserver.kt", m14180l = {138}, m14181m = "emit")
                    /* renamed from: androidx.slidingpanelayout.widget.FoldingFeatureObserver$registerLayoutStateChangeCallback$1$invokeSuspend$$inlined$mapNotNull$1$2$1, reason: invalid class name */
                    public static final class AnonymousClass1 extends ContinuationImpl {
                        Object L$0;
                        int label;
                        /* synthetic */ Object result;

                        public AnonymousClass1(InterfaceC2681c interfaceC2681c) {
                            super(interfaceC2681c);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            this.result = obj;
                            this.label |= Integer.MIN_VALUE;
                            return AnonymousClass2.this.emit(null, this);
                        }
                    }

                    public AnonymousClass2(InterfaceC2777b interfaceC2777b, FoldingFeatureObserver foldingFeatureObserver) {
                        this.f5209c = interfaceC2777b;
                        this.f5210f = foldingFeatureObserver;
                    }

                    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
                    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
                    @Override // kotlinx.coroutines.flow.InterfaceC2777b
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct code enable 'Show inconsistent code' option in preferences
                    */
                    public java.lang.Object emit(androidx.window.layout.C1324w r5, kotlin.coroutines.InterfaceC2681c r6) {
                        /*
                            r4 = this;
                            boolean r0 = r6 instanceof androidx.slidingpanelayout.widget.C1134x48a494f1.AnonymousClass2.AnonymousClass1
                            if (r0 == 0) goto L13
                            r0 = r6
                            androidx.slidingpanelayout.widget.FoldingFeatureObserver$registerLayoutStateChangeCallback$1$invokeSuspend$$inlined$mapNotNull$1$2$1 r0 = (androidx.slidingpanelayout.widget.C1134x48a494f1.AnonymousClass2.AnonymousClass1) r0
                            int r1 = r0.label
                            r2 = -2147483648(0xffffffff80000000, float:-0.0)
                            r3 = r1 & r2
                            if (r3 == 0) goto L13
                            int r1 = r1 - r2
                            r0.label = r1
                            goto L18
                        L13:
                            androidx.slidingpanelayout.widget.FoldingFeatureObserver$registerLayoutStateChangeCallback$1$invokeSuspend$$inlined$mapNotNull$1$2$1 r0 = new androidx.slidingpanelayout.widget.FoldingFeatureObserver$registerLayoutStateChangeCallback$1$invokeSuspend$$inlined$mapNotNull$1$2$1
                            r0.<init>(r6)
                        L18:
                            java.lang.Object r6 = r0.result
                            java.lang.Object r1 = kotlin.coroutines.intrinsics.C2688a.m14175d()
                            int r2 = r0.label
                            r3 = 1
                            if (r2 == 0) goto L31
                            if (r2 != r3) goto L29
                            p041f4.C2446e.m13275b(r6)
                            goto L4a
                        L29:
                            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                            r5.<init>(r6)
                            throw r5
                        L31:
                            p041f4.C2446e.m13275b(r6)
                            kotlinx.coroutines.flow.b r6 = r4.f5209c
                            androidx.window.layout.w r5 = (androidx.window.layout.C1324w) r5
                            androidx.slidingpanelayout.widget.FoldingFeatureObserver r2 = r4.f5210f
                            androidx.window.layout.m r5 = androidx.slidingpanelayout.widget.FoldingFeatureObserver.m6682a(r2, r5)
                            if (r5 != 0) goto L41
                            goto L4a
                        L41:
                            r0.label = r3
                            java.lang.Object r5 = r6.emit(r5, r0)
                            if (r5 != r1) goto L4a
                            return r1
                        L4a:
                            f4.h r5 = p041f4.C2449h.f11828a
                            return r5
                        */
                        throw new UnsupportedOperationException("Method not decompiled: androidx.slidingpanelayout.widget.C1134x48a494f1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.c):java.lang.Object");
                    }
                }

                @Override // kotlinx.coroutines.flow.InterfaceC2776a
                /* renamed from: a */
                public Object mo6689a(InterfaceC2777b<? super InterfaceC1314m> interfaceC2777b, InterfaceC2681c interfaceC2681c) {
                    Object m14176d2;
                    Object mo6689a = InterfaceC2776a.this.mo6689a(new AnonymousClass2(interfaceC2777b, foldingFeatureObserver), interfaceC2681c);
                    m14176d2 = C2689b.m14176d();
                    return mo6689a == m14176d2 ? mo6689a : C2449h.f11828a;
                }
            });
            C1136a c1136a = new C1136a(this.this$0);
            this.label = 1;
            if (m14528c.mo6689a(c1136a, this) == m14176d) {
                return m14176d;
            }
        } else {
            if (i6 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C2446e.m13275b(obj);
        }
        return C2449h.f11828a;
    }
}
