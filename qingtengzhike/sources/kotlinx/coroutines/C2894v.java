package kotlinx.coroutines;

import kotlin.jvm.internal.C2704f;
import kotlin.jvm.internal.C2706h;
import p041f4.C2449h;
import p097n4.InterfaceC3031l;

/* renamed from: kotlinx.coroutines.v */
/* loaded from: classes.dex */
final class C2894v {

    /* renamed from: a */
    public final Object f12749a;

    /* renamed from: b */
    public final AbstractC2804i f12750b;

    /* renamed from: c */
    public final InterfaceC3031l<Throwable, C2449h> f12751c;

    /* renamed from: d */
    public final Object f12752d;

    /* renamed from: e */
    public final Throwable f12753e;

    /* JADX WARN: Multi-variable type inference failed */
    public C2894v(Object obj, AbstractC2804i abstractC2804i, InterfaceC3031l<? super Throwable, C2449h> interfaceC3031l, Object obj2, Throwable th) {
        this.f12749a = obj;
        this.f12750b = abstractC2804i;
        this.f12751c = interfaceC3031l;
        this.f12752d = obj2;
        this.f12753e = th;
    }

    public /* synthetic */ C2894v(Object obj, AbstractC2804i abstractC2804i, InterfaceC3031l interfaceC3031l, Object obj2, Throwable th, int i6, C2704f c2704f) {
        this(obj, (i6 & 2) != 0 ? null : abstractC2804i, (i6 & 4) != 0 ? null : interfaceC3031l, (i6 & 8) != 0 ? null : obj2, (i6 & 16) != 0 ? null : th);
    }

    /* renamed from: b */
    public static /* synthetic */ C2894v m14942b(C2894v c2894v, Object obj, AbstractC2804i abstractC2804i, InterfaceC3031l interfaceC3031l, Object obj2, Throwable th, int i6, Object obj3) {
        if ((i6 & 1) != 0) {
            obj = c2894v.f12749a;
        }
        if ((i6 & 2) != 0) {
            abstractC2804i = c2894v.f12750b;
        }
        AbstractC2804i abstractC2804i2 = abstractC2804i;
        if ((i6 & 4) != 0) {
            interfaceC3031l = c2894v.f12751c;
        }
        InterfaceC3031l interfaceC3031l2 = interfaceC3031l;
        if ((i6 & 8) != 0) {
            obj2 = c2894v.f12752d;
        }
        Object obj4 = obj2;
        if ((i6 & 16) != 0) {
            th = c2894v.f12753e;
        }
        return c2894v.m14943a(obj, abstractC2804i2, interfaceC3031l2, obj4, th);
    }

    /* renamed from: a */
    public final C2894v m14943a(Object obj, AbstractC2804i abstractC2804i, InterfaceC3031l<? super Throwable, C2449h> interfaceC3031l, Object obj2, Throwable th) {
        return new C2894v(obj, abstractC2804i, interfaceC3031l, obj2, th);
    }

    /* renamed from: c */
    public final boolean m14944c() {
        return this.f12753e != null;
    }

    /* renamed from: d */
    public final void m14945d(C2850m<?> c2850m, Throwable th) {
        AbstractC2804i abstractC2804i = this.f12750b;
        if (abstractC2804i != null) {
            c2850m.m14770n(abstractC2804i, th);
        }
        InterfaceC3031l<Throwable, C2449h> interfaceC3031l = this.f12751c;
        if (interfaceC3031l == null) {
            return;
        }
        c2850m.m14771p(interfaceC3031l, th);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2894v)) {
            return false;
        }
        C2894v c2894v = (C2894v) obj;
        return C2706h.m14200a(this.f12749a, c2894v.f12749a) && C2706h.m14200a(this.f12750b, c2894v.f12750b) && C2706h.m14200a(this.f12751c, c2894v.f12751c) && C2706h.m14200a(this.f12752d, c2894v.f12752d) && C2706h.m14200a(this.f12753e, c2894v.f12753e);
    }

    public int hashCode() {
        Object obj = this.f12749a;
        int hashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        AbstractC2804i abstractC2804i = this.f12750b;
        int hashCode2 = (hashCode + (abstractC2804i == null ? 0 : abstractC2804i.hashCode())) * 31;
        InterfaceC3031l<Throwable, C2449h> interfaceC3031l = this.f12751c;
        int hashCode3 = (hashCode2 + (interfaceC3031l == null ? 0 : interfaceC3031l.hashCode())) * 31;
        Object obj2 = this.f12752d;
        int hashCode4 = (hashCode3 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Throwable th = this.f12753e;
        return hashCode4 + (th != null ? th.hashCode() : 0);
    }

    public String toString() {
        return "CompletedContinuation(result=" + this.f12749a + ", cancelHandler=" + this.f12750b + ", onCancellation=" + this.f12751c + ", idempotentResume=" + this.f12752d + ", cancelCause=" + this.f12753e + ')';
    }
}
