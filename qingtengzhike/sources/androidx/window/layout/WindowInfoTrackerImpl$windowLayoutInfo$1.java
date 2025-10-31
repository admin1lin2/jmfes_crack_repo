package androidx.window.layout;

import android.app.Activity;
import kotlin.coroutines.InterfaceC2681c;
import kotlin.coroutines.jvm.internal.InterfaceC2693d;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.C2706h;
import kotlinx.coroutines.flow.InterfaceC2777b;
import p041f4.C2449h;
import p097n4.InterfaceC3035p;
import p142u4.InterfaceC3412e;

@InterfaceC2693d(m14178c = "androidx.window.layout.WindowInfoTrackerImpl$windowLayoutInfo$1", m14179f = "WindowInfoTrackerImpl.kt", m14180l = {54, 55}, m14181m = "invokeSuspend")
/* loaded from: classes.dex */
final class WindowInfoTrackerImpl$windowLayoutInfo$1 extends SuspendLambda implements InterfaceC3035p<InterfaceC2777b<? super C1324w>, InterfaceC2681c<? super C2449h>, Object> {
    final /* synthetic */ Activity $activity;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ WindowInfoTrackerImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WindowInfoTrackerImpl$windowLayoutInfo$1(WindowInfoTrackerImpl windowInfoTrackerImpl, Activity activity, InterfaceC2681c<? super WindowInfoTrackerImpl$windowLayoutInfo$1> interfaceC2681c) {
        super(2, interfaceC2681c);
        this.this$0 = windowInfoTrackerImpl;
        this.$activity = activity;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public static final void m7367f(InterfaceC3412e interfaceC3412e, C1324w info) {
        C2706h.m14204e(info, "info");
        interfaceC3412e.mo16945a(info);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final InterfaceC2681c<C2449h> create(Object obj, InterfaceC2681c<?> interfaceC2681c) {
        WindowInfoTrackerImpl$windowLayoutInfo$1 windowInfoTrackerImpl$windowLayoutInfo$1 = new WindowInfoTrackerImpl$windowLayoutInfo$1(this.this$0, this.$activity, interfaceC2681c);
        windowInfoTrackerImpl$windowLayoutInfo$1.L$0 = obj;
        return windowInfoTrackerImpl$windowLayoutInfo$1;
    }

    @Override // p097n4.InterfaceC3035p
    public final Object invoke(InterfaceC2777b<? super C1324w> interfaceC2777b, InterfaceC2681c<? super C2449h> interfaceC2681c) {
        return ((WindowInfoTrackerImpl$windowLayoutInfo$1) create(interfaceC2777b, interfaceC2681c)).invokeSuspend(C2449h.f11828a);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0072 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x007e A[Catch: all -> 0x00a1, TRY_LEAVE, TryCatch #0 {all -> 0x00a1, blocks: (B:11:0x0064, B:16:0x0076, B:18:0x007e), top: B:10:0x0064 }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0095  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0093 -> B:10:0x0064). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.C2688a.m14175d()
            int r1 = r9.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L39
            if (r1 == r3) goto L27
            if (r1 != r2) goto L1f
            java.lang.Object r1 = r9.L$2
            u4.f r1 = (p142u4.InterfaceC3413f) r1
            java.lang.Object r4 = r9.L$1
            androidx.core.util.a r4 = (androidx.core.util.InterfaceC0615a) r4
            java.lang.Object r5 = r9.L$0
            kotlinx.coroutines.flow.b r5 = (kotlinx.coroutines.flow.InterfaceC2777b) r5
            p041f4.C2446e.m13275b(r10)     // Catch: java.lang.Throwable -> La3
            r10 = r5
            goto L63
        L1f:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L27:
            java.lang.Object r1 = r9.L$2
            u4.f r1 = (p142u4.InterfaceC3413f) r1
            java.lang.Object r4 = r9.L$1
            androidx.core.util.a r4 = (androidx.core.util.InterfaceC0615a) r4
            java.lang.Object r5 = r9.L$0
            kotlinx.coroutines.flow.b r5 = (kotlinx.coroutines.flow.InterfaceC2777b) r5
            p041f4.C2446e.m13275b(r10)     // Catch: java.lang.Throwable -> La3
            r6 = r5
            r5 = r9
            goto L76
        L39:
            p041f4.C2446e.m13275b(r10)
            java.lang.Object r10 = r9.L$0
            kotlinx.coroutines.flow.b r10 = (kotlinx.coroutines.flow.InterfaceC2777b) r10
            kotlinx.coroutines.channels.BufferOverflow r1 = kotlinx.coroutines.channels.BufferOverflow.DROP_OLDEST
            r4 = 4
            r5 = 10
            r6 = 0
            u4.e r1 = p142u4.C3414g.m16961b(r5, r1, r6, r4, r6)
            androidx.window.layout.u r4 = new androidx.window.layout.u
            r4.<init>()
            androidx.window.layout.WindowInfoTrackerImpl r5 = r9.this$0
            androidx.window.layout.q r5 = androidx.window.layout.WindowInfoTrackerImpl.m7364b(r5)
            android.app.Activity r6 = r9.$activity
            androidx.window.layout.v r7 = new androidx.window.layout.v
            r7.<init>()
            r5.mo7380b(r6, r7, r4)
            u4.f r1 = r1.iterator()     // Catch: java.lang.Throwable -> La3
        L63:
            r5 = r9
        L64:
            r5.L$0 = r10     // Catch: java.lang.Throwable -> La1
            r5.L$1 = r4     // Catch: java.lang.Throwable -> La1
            r5.L$2 = r1     // Catch: java.lang.Throwable -> La1
            r5.label = r3     // Catch: java.lang.Throwable -> La1
            java.lang.Object r6 = r1.mo16933a(r5)     // Catch: java.lang.Throwable -> La1
            if (r6 != r0) goto L73
            return r0
        L73:
            r8 = r6
            r6 = r10
            r10 = r8
        L76:
            java.lang.Boolean r10 = (java.lang.Boolean) r10     // Catch: java.lang.Throwable -> La1
            boolean r10 = r10.booleanValue()     // Catch: java.lang.Throwable -> La1
            if (r10 == 0) goto L95
            java.lang.Object r10 = r1.next()     // Catch: java.lang.Throwable -> La1
            androidx.window.layout.w r10 = (androidx.window.layout.C1324w) r10     // Catch: java.lang.Throwable -> La1
            r5.L$0 = r6     // Catch: java.lang.Throwable -> La1
            r5.L$1 = r4     // Catch: java.lang.Throwable -> La1
            r5.L$2 = r1     // Catch: java.lang.Throwable -> La1
            r5.label = r2     // Catch: java.lang.Throwable -> La1
            java.lang.Object r10 = r6.emit(r10, r5)     // Catch: java.lang.Throwable -> La1
            if (r10 != r0) goto L93
            return r0
        L93:
            r10 = r6
            goto L64
        L95:
            androidx.window.layout.WindowInfoTrackerImpl r10 = r5.this$0
            androidx.window.layout.q r10 = androidx.window.layout.WindowInfoTrackerImpl.m7364b(r10)
            r10.mo7379a(r4)
            f4.h r10 = p041f4.C2449h.f11828a
            return r10
        La1:
            r10 = move-exception
            goto La5
        La3:
            r10 = move-exception
            r5 = r9
        La5:
            androidx.window.layout.WindowInfoTrackerImpl r0 = r5.this$0
            androidx.window.layout.q r0 = androidx.window.layout.WindowInfoTrackerImpl.m7364b(r0)
            r0.mo7379a(r4)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.window.layout.WindowInfoTrackerImpl$windowLayoutInfo$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
