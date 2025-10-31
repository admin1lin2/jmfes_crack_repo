package p006a5;

import kotlin.jvm.internal.C2704f;
import kotlin.jvm.internal.C2706h;

/* renamed from: a5.a */
/* loaded from: classes.dex */
public abstract class AbstractC0023a {

    /* renamed from: a */
    private final String f153a;

    /* renamed from: b */
    private final boolean f154b;

    /* renamed from: c */
    private C0026d f155c;

    /* renamed from: d */
    private long f156d;

    public AbstractC0023a(String name, boolean z5) {
        C2706h.m14205f(name, "name");
        this.f153a = name;
        this.f154b = z5;
        this.f156d = -1L;
    }

    public /* synthetic */ AbstractC0023a(String str, boolean z5, int i6, C2704f c2704f) {
        this(str, (i6 & 2) != 0 ? true : z5);
    }

    /* renamed from: a */
    public final boolean m137a() {
        return this.f154b;
    }

    /* renamed from: b */
    public final String m138b() {
        return this.f153a;
    }

    /* renamed from: c */
    public final long m139c() {
        return this.f156d;
    }

    /* renamed from: d */
    public final C0026d m140d() {
        return this.f155c;
    }

    /* renamed from: e */
    public final void m141e(C0026d queue) {
        C2706h.m14205f(queue, "queue");
        C0026d c0026d = this.f155c;
        if (c0026d == queue) {
            return;
        }
        if (!(c0026d == null)) {
            throw new IllegalStateException("task is in multiple queues".toString());
        }
        this.f155c = queue;
    }

    /* renamed from: f */
    public abstract long mo142f();

    /* renamed from: g */
    public final void m143g(long j6) {
        this.f156d = j6;
    }

    public String toString() {
        return this.f153a;
    }
}
