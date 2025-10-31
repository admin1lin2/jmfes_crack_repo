package kotlinx.coroutines.flow;

import kotlin.Result;
import kotlin.coroutines.InterfaceC2681c;
import kotlin.coroutines.intrinsics.C2689b;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.C2695f;
import kotlin.jvm.internal.C2706h;
import kotlinx.coroutines.C2850m;
import kotlinx.coroutines.C2856o;
import kotlinx.coroutines.InterfaceC2860p0;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.internal.AbstractC2785a;
import kotlinx.coroutines.flow.internal.C2786b;
import p041f4.C2449h;

/* loaded from: classes.dex */
public class SharedFlowImpl<T> extends AbstractC2785a<C2794m> implements InterfaceC2781f<T>, InterfaceC2776a {

    /* renamed from: h */
    private final int f12549h;

    /* renamed from: i */
    private final int f12550i;

    /* renamed from: j */
    private final BufferOverflow f12551j;

    /* renamed from: k */
    private Object[] f12552k;

    /* renamed from: l */
    private long f12553l;

    /* renamed from: m */
    private long f12554m;

    /* renamed from: n */
    private int f12555n;

    /* renamed from: o */
    private int f12556o;

    /* renamed from: kotlinx.coroutines.flow.SharedFlowImpl$a */
    private static final class C2774a implements InterfaceC2860p0 {

        /* renamed from: c */
        public final SharedFlowImpl<?> f12557c;

        /* renamed from: f */
        public long f12558f;

        /* renamed from: g */
        public final Object f12559g;

        /* renamed from: h */
        public final InterfaceC2681c<C2449h> f12560h;

        /* JADX WARN: Multi-variable type inference failed */
        public C2774a(SharedFlowImpl<?> sharedFlowImpl, long j6, Object obj, InterfaceC2681c<? super C2449h> interfaceC2681c) {
            this.f12557c = sharedFlowImpl;
            this.f12558f = j6;
            this.f12559g = obj;
            this.f12560h = interfaceC2681c;
        }

        @Override // kotlinx.coroutines.InterfaceC2860p0
        /* renamed from: a */
        public void mo14521a() {
            this.f12557c.m14510v(this);
        }
    }

    /* renamed from: kotlinx.coroutines.flow.SharedFlowImpl$b */
    public /* synthetic */ class C2775b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f12561a;

        static {
            int[] iArr = new int[BufferOverflow.values().length];
            iArr[BufferOverflow.SUSPEND.ordinal()] = 1;
            iArr[BufferOverflow.DROP_LATEST.ordinal()] = 2;
            iArr[BufferOverflow.DROP_OLDEST.ordinal()] = 3;
            f12561a = iArr;
        }
    }

    public SharedFlowImpl(int i6, int i7, BufferOverflow bufferOverflow) {
        this.f12549h = i6;
        this.f12550i = i7;
        this.f12551j = bufferOverflow;
    }

    /* renamed from: B */
    private final void m14482B() {
        Object[] objArr = this.f12552k;
        C2706h.m14202c(objArr);
        C2793l.m14552f(objArr, m14488H(), null);
        this.f12555n--;
        long m14488H = m14488H() + 1;
        if (this.f12553l < m14488H) {
            this.f12553l = m14488H;
        }
        if (this.f12554m < m14488H) {
            m14513y(m14488H);
        }
    }

    /* renamed from: C */
    static /* synthetic */ Object m14483C(SharedFlowImpl sharedFlowImpl, Object obj, InterfaceC2681c interfaceC2681c) {
        Object m14176d;
        if (sharedFlowImpl.mo14517c(obj)) {
            return C2449h.f11828a;
        }
        Object m14484D = sharedFlowImpl.m14484D(obj, interfaceC2681c);
        m14176d = C2689b.m14176d();
        return m14484D == m14176d ? m14484D : C2449h.f11828a;
    }

    /* renamed from: D */
    private final Object m14484D(T t5, InterfaceC2681c<? super C2449h> interfaceC2681c) {
        InterfaceC2681c m14171c;
        InterfaceC2681c<C2449h>[] interfaceC2681cArr;
        C2774a c2774a;
        Object m14176d;
        Object m14176d2;
        m14171c = IntrinsicsKt__IntrinsicsJvmKt.m14171c(interfaceC2681c);
        C2850m c2850m = new C2850m(m14171c, 1);
        c2850m.m14777z();
        InterfaceC2681c<C2449h>[] interfaceC2681cArr2 = C2786b.f12573a;
        synchronized (this) {
            if (m14494N(t5)) {
                Result.C2639a c2639a = Result.Companion;
                c2850m.resumeWith(Result.m17391constructorimpl(C2449h.f11828a));
                interfaceC2681cArr = m14486F(interfaceC2681cArr2);
                c2774a = null;
            } else {
                C2774a c2774a2 = new C2774a(this, m14492L() + m14488H(), t5, c2850m);
                m14485E(c2774a2);
                this.f12556o++;
                if (this.f12550i == 0) {
                    interfaceC2681cArr2 = m14486F(interfaceC2681cArr2);
                }
                interfaceC2681cArr = interfaceC2681cArr2;
                c2774a = c2774a2;
            }
        }
        if (c2774a != null) {
            C2856o.m14849a(c2850m, c2774a);
        }
        int length = interfaceC2681cArr.length;
        int i6 = 0;
        while (i6 < length) {
            InterfaceC2681c<C2449h> interfaceC2681c2 = interfaceC2681cArr[i6];
            i6++;
            if (interfaceC2681c2 != null) {
                Result.C2639a c2639a2 = Result.Companion;
                interfaceC2681c2.resumeWith(Result.m17391constructorimpl(C2449h.f11828a));
            }
        }
        Object m14775w = c2850m.m14775w();
        m14176d = C2689b.m14176d();
        if (m14775w == m14176d) {
            C2695f.m14189c(interfaceC2681c);
        }
        m14176d2 = C2689b.m14176d();
        return m14775w == m14176d2 ? m14775w : C2449h.f11828a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: E */
    public final void m14485E(Object obj) {
        int m14492L = m14492L();
        Object[] objArr = this.f12552k;
        if (objArr == null) {
            objArr = m14493M(null, 0, 2);
        } else if (m14492L >= objArr.length) {
            objArr = m14493M(objArr, m14492L, objArr.length * 2);
        }
        C2793l.m14552f(objArr, m14488H() + m14492L, obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:3:0x0008, code lost:
    
        r1 = ((kotlinx.coroutines.flow.internal.AbstractC2785a) r11).f12570c;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v6, types: [java.lang.Object, java.lang.Object[]] */
    /* renamed from: F */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final kotlin.coroutines.InterfaceC2681c<p041f4.C2449h>[] m14486F(kotlin.coroutines.InterfaceC2681c<p041f4.C2449h>[] r12) {
        /*
            r11 = this;
            int r0 = r12.length
            int r1 = kotlinx.coroutines.flow.internal.AbstractC2785a.m14539b(r11)
            if (r1 != 0) goto L8
            goto L4b
        L8:
            kotlinx.coroutines.flow.internal.c[] r1 = kotlinx.coroutines.flow.internal.AbstractC2785a.m14540d(r11)
            if (r1 != 0) goto Lf
            goto L4b
        Lf:
            int r2 = r1.length
            r3 = 0
        L11:
            if (r3 >= r2) goto L4b
            r4 = r1[r3]
            int r3 = r3 + 1
            if (r4 == 0) goto L11
            kotlinx.coroutines.flow.m r4 = (kotlinx.coroutines.flow.C2794m) r4
            kotlin.coroutines.c<? super f4.h> r5 = r4.f12584b
            if (r5 != 0) goto L20
            goto L11
        L20:
            long r6 = r11.m14496P(r4)
            r8 = 0
            int r10 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r10 >= 0) goto L2b
            goto L11
        L2b:
            int r6 = r12.length
            if (r0 < r6) goto L3f
            int r6 = r12.length
            r7 = 2
            int r6 = r6 * 2
            int r6 = java.lang.Math.max(r7, r6)
            java.lang.Object[] r12 = java.util.Arrays.copyOf(r12, r6)
            java.lang.String r6 = "copyOf(this, newSize)"
            kotlin.jvm.internal.C2706h.m14204e(r12, r6)
        L3f:
            r6 = r12
            kotlin.coroutines.c[] r6 = (kotlin.coroutines.InterfaceC2681c[]) r6
            int r7 = r0 + 1
            r6[r0] = r5
            r0 = 0
            r4.f12584b = r0
            r0 = r7
            goto L11
        L4b:
            kotlin.coroutines.c[] r12 = (kotlin.coroutines.InterfaceC2681c[]) r12
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.SharedFlowImpl.m14486F(kotlin.coroutines.c[]):kotlin.coroutines.c[]");
    }

    /* renamed from: G */
    private final long m14487G() {
        return m14488H() + this.f12555n;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: H */
    public final long m14488H() {
        return Math.min(this.f12554m, this.f12553l);
    }

    /* renamed from: I */
    private final Object m14489I(long j6) {
        Object m14551e;
        Object[] objArr = this.f12552k;
        C2706h.m14202c(objArr);
        m14551e = C2793l.m14551e(objArr, j6);
        return m14551e instanceof C2774a ? ((C2774a) m14551e).f12559g : m14551e;
    }

    /* renamed from: J */
    private final long m14490J() {
        return m14488H() + this.f12555n + this.f12556o;
    }

    /* renamed from: K */
    private final int m14491K() {
        return (int) ((m14488H() + this.f12555n) - this.f12553l);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: L */
    public final int m14492L() {
        return this.f12555n + this.f12556o;
    }

    /* renamed from: M */
    private final Object[] m14493M(Object[] objArr, int i6, int i7) {
        Object m14551e;
        int i8 = 0;
        if (!(i7 > 0)) {
            throw new IllegalStateException("Buffer size overflow".toString());
        }
        Object[] objArr2 = new Object[i7];
        this.f12552k = objArr2;
        if (objArr == null) {
            return objArr2;
        }
        long m14488H = m14488H();
        while (i8 < i6) {
            int i9 = i8 + 1;
            long j6 = i8 + m14488H;
            m14551e = C2793l.m14551e(objArr, j6);
            C2793l.m14552f(objArr2, j6, m14551e);
            i8 = i9;
        }
        return objArr2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: N */
    public final boolean m14494N(T t5) {
        if (m14543i() == 0) {
            return m14495O(t5);
        }
        if (this.f12555n >= this.f12550i && this.f12554m <= this.f12553l) {
            int i6 = C2775b.f12561a[this.f12551j.ordinal()];
            if (i6 == 1) {
                return false;
            }
            if (i6 == 2) {
                return true;
            }
        }
        m14485E(t5);
        int i7 = this.f12555n + 1;
        this.f12555n = i7;
        if (i7 > this.f12550i) {
            m14482B();
        }
        if (m14491K() > this.f12549h) {
            m14498R(this.f12553l + 1, this.f12554m, m14487G(), m14490J());
        }
        return true;
    }

    /* renamed from: O */
    private final boolean m14495O(T t5) {
        if (this.f12549h == 0) {
            return true;
        }
        m14485E(t5);
        int i6 = this.f12555n + 1;
        this.f12555n = i6;
        if (i6 > this.f12549h) {
            m14482B();
        }
        this.f12554m = m14488H() + this.f12555n;
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: P */
    public final long m14496P(C2794m c2794m) {
        long j6 = c2794m.f12583a;
        if (j6 < m14487G()) {
            return j6;
        }
        if (this.f12550i <= 0 && j6 <= m14488H() && this.f12556o != 0) {
            return j6;
        }
        return -1L;
    }

    /* renamed from: Q */
    private final Object m14497Q(C2794m c2794m) {
        Object obj;
        InterfaceC2681c<C2449h>[] interfaceC2681cArr = C2786b.f12573a;
        synchronized (this) {
            long m14496P = m14496P(c2794m);
            if (m14496P < 0) {
                obj = C2793l.f12582a;
            } else {
                long j6 = c2794m.f12583a;
                Object m14489I = m14489I(m14496P);
                c2794m.f12583a = m14496P + 1;
                interfaceC2681cArr = m14515S(j6);
                obj = m14489I;
            }
        }
        int length = interfaceC2681cArr.length;
        int i6 = 0;
        while (i6 < length) {
            InterfaceC2681c<C2449h> interfaceC2681c = interfaceC2681cArr[i6];
            i6++;
            if (interfaceC2681c != null) {
                Result.C2639a c2639a = Result.Companion;
                interfaceC2681c.resumeWith(Result.m17391constructorimpl(C2449h.f11828a));
            }
        }
        return obj;
    }

    /* renamed from: R */
    private final void m14498R(long j6, long j7, long j8, long j9) {
        long min = Math.min(j7, j6);
        for (long m14488H = m14488H(); m14488H < min; m14488H = 1 + m14488H) {
            Object[] objArr = this.f12552k;
            C2706h.m14202c(objArr);
            C2793l.m14552f(objArr, m14488H, null);
        }
        this.f12553l = j6;
        this.f12554m = j7;
        this.f12555n = (int) (j8 - min);
        this.f12556o = (int) (j9 - j8);
    }

    /* renamed from: u */
    private final Object m14509u(C2794m c2794m, InterfaceC2681c<? super C2449h> interfaceC2681c) {
        InterfaceC2681c m14171c;
        Object m14176d;
        Object m14176d2;
        m14171c = IntrinsicsKt__IntrinsicsJvmKt.m14171c(interfaceC2681c);
        C2850m c2850m = new C2850m(m14171c, 1);
        c2850m.m14777z();
        synchronized (this) {
            if (m14496P(c2794m) < 0) {
                c2794m.f12584b = c2850m;
            } else {
                Result.C2639a c2639a = Result.Companion;
                c2850m.resumeWith(Result.m17391constructorimpl(C2449h.f11828a));
            }
            C2449h c2449h = C2449h.f11828a;
        }
        Object m14775w = c2850m.m14775w();
        m14176d = C2689b.m14176d();
        if (m14775w == m14176d) {
            C2695f.m14189c(interfaceC2681c);
        }
        m14176d2 = C2689b.m14176d();
        return m14775w == m14176d2 ? m14775w : C2449h.f11828a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: v */
    public final void m14510v(C2774a c2774a) {
        Object m14551e;
        synchronized (this) {
            if (c2774a.f12558f < m14488H()) {
                return;
            }
            Object[] objArr = this.f12552k;
            C2706h.m14202c(objArr);
            m14551e = C2793l.m14551e(objArr, c2774a.f12558f);
            if (m14551e != c2774a) {
                return;
            }
            C2793l.m14552f(objArr, c2774a.f12558f, C2793l.f12582a);
            m14511w();
            C2449h c2449h = C2449h.f11828a;
        }
    }

    /* renamed from: w */
    private final void m14511w() {
        Object m14551e;
        if (this.f12550i != 0 || this.f12556o > 1) {
            Object[] objArr = this.f12552k;
            C2706h.m14202c(objArr);
            while (this.f12556o > 0) {
                m14551e = C2793l.m14551e(objArr, (m14488H() + m14492L()) - 1);
                if (m14551e != C2793l.f12582a) {
                    return;
                }
                this.f12556o--;
                C2793l.m14552f(objArr, m14488H() + m14492L(), null);
            }
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:0|1|(2:3|(7:5|6|(3:(6:(1:(1:11)(2:42|43))(1:44)|12|13|14|15|(3:16|(4:26|(1:28)(1:34)|29|(2:31|32)(1:33))(3:18|19|(2:21|22)(1:24))|25))(4:45|46|47|48)|38|39)(5:54|55|56|(2:58|(1:60))|62)|49|50|15|(3:16|(0)(0)|25)))|65|6|(0)(0)|49|50|15|(3:16|(0)(0)|25)) */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00d3, code lost:
    
        r10 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00d4, code lost:
    
        r5 = r8;
        r8 = r10;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00c2 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00ab A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /* renamed from: x */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static /* synthetic */ java.lang.Object m14512x(kotlinx.coroutines.flow.SharedFlowImpl r8, kotlinx.coroutines.flow.InterfaceC2777b r9, kotlin.coroutines.InterfaceC2681c r10) {
        /*
            Method dump skipped, instructions count: 223
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.SharedFlowImpl.m14512x(kotlinx.coroutines.flow.SharedFlowImpl, kotlinx.coroutines.flow.b, kotlin.coroutines.c):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:3:0x0007, code lost:
    
        r0 = ((kotlinx.coroutines.flow.internal.AbstractC2785a) r9).f12570c;
     */
    /* renamed from: y */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void m14513y(long r10) {
        /*
            r9 = this;
            int r0 = kotlinx.coroutines.flow.internal.AbstractC2785a.m14539b(r9)
            if (r0 != 0) goto L7
            goto L29
        L7:
            kotlinx.coroutines.flow.internal.c[] r0 = kotlinx.coroutines.flow.internal.AbstractC2785a.m14540d(r9)
            if (r0 != 0) goto Le
            goto L29
        Le:
            int r1 = r0.length
            r2 = 0
        L10:
            if (r2 >= r1) goto L29
            r3 = r0[r2]
            int r2 = r2 + 1
            if (r3 == 0) goto L10
            kotlinx.coroutines.flow.m r3 = (kotlinx.coroutines.flow.C2794m) r3
            long r4 = r3.f12583a
            r6 = 0
            int r8 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r8 < 0) goto L10
            int r6 = (r4 > r10 ? 1 : (r4 == r10 ? 0 : -1))
            if (r6 >= 0) goto L10
            r3.f12583a = r10
            goto L10
        L29:
            r9.f12554m = r10
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.SharedFlowImpl.m14513y(long):void");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlinx.coroutines.flow.internal.AbstractC2785a
    /* renamed from: A, reason: merged with bridge method [inline-methods] */
    public C2794m[] mo14519g(int i6) {
        return new C2794m[i6];
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0025, code lost:
    
        r4 = ((kotlinx.coroutines.flow.internal.AbstractC2785a) r22).f12570c;
     */
    /* renamed from: S */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final kotlin.coroutines.InterfaceC2681c<p041f4.C2449h>[] m14515S(long r23) {
        /*
            Method dump skipped, instructions count: 277
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.SharedFlowImpl.m14515S(long):kotlin.coroutines.c[]");
    }

    /* renamed from: T */
    public final long m14516T() {
        long j6 = this.f12553l;
        if (j6 < this.f12554m) {
            this.f12554m = j6;
        }
        return j6;
    }

    @Override // kotlinx.coroutines.flow.InterfaceC2792k, kotlinx.coroutines.flow.InterfaceC2776a
    /* renamed from: a */
    public Object mo6689a(InterfaceC2777b<? super T> interfaceC2777b, InterfaceC2681c<?> interfaceC2681c) {
        return m14512x(this, interfaceC2777b, interfaceC2681c);
    }

    @Override // kotlinx.coroutines.flow.InterfaceC2781f
    /* renamed from: c */
    public boolean mo14517c(T t5) {
        int i6;
        boolean z5;
        InterfaceC2681c<C2449h>[] interfaceC2681cArr = C2786b.f12573a;
        synchronized (this) {
            i6 = 0;
            if (m14494N(t5)) {
                interfaceC2681cArr = m14486F(interfaceC2681cArr);
                z5 = true;
            } else {
                z5 = false;
            }
        }
        int length = interfaceC2681cArr.length;
        while (i6 < length) {
            InterfaceC2681c<C2449h> interfaceC2681c = interfaceC2681cArr[i6];
            i6++;
            if (interfaceC2681c != null) {
                Result.C2639a c2639a = Result.Companion;
                interfaceC2681c.resumeWith(Result.m17391constructorimpl(C2449h.f11828a));
            }
        }
        return z5;
    }

    @Override // kotlinx.coroutines.flow.InterfaceC2777b
    public Object emit(T t5, InterfaceC2681c<? super C2449h> interfaceC2681c) {
        return m14483C(this, t5, interfaceC2681c);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlinx.coroutines.flow.internal.AbstractC2785a
    /* renamed from: z, reason: merged with bridge method [inline-methods] */
    public C2794m mo14518f() {
        return new C2794m();
    }
}
