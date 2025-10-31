package androidx.navigation;

import android.os.Bundle;
import kotlin.jvm.internal.C2706h;

/* renamed from: androidx.navigation.d */
/* loaded from: classes.dex */
public final class C1058d {

    /* renamed from: a */
    private final AbstractC1069n<Object> f4630a;

    /* renamed from: b */
    private final boolean f4631b;

    /* renamed from: c */
    private final boolean f4632c;

    /* renamed from: d */
    private final Object f4633d;

    /* renamed from: androidx.navigation.d$a */
    public static final class a {

        /* renamed from: a */
        private AbstractC1069n<Object> f4634a;

        /* renamed from: b */
        private boolean f4635b;

        /* renamed from: c */
        private Object f4636c;

        /* renamed from: d */
        private boolean f4637d;

        /* renamed from: a */
        public final C1058d m5633a() {
            AbstractC1069n<Object> abstractC1069n = this.f4634a;
            if (abstractC1069n == null) {
                abstractC1069n = AbstractC1069n.f4683c.m5725c(this.f4636c);
            }
            return new C1058d(abstractC1069n, this.f4635b, this.f4636c, this.f4637d);
        }

        /* renamed from: b */
        public final a m5634b(Object obj) {
            this.f4636c = obj;
            this.f4637d = true;
            return this;
        }

        /* renamed from: c */
        public final a m5635c(boolean z5) {
            this.f4635b = z5;
            return this;
        }

        /* renamed from: d */
        public final <T> a m5636d(AbstractC1069n<T> type) {
            C2706h.m14205f(type, "type");
            this.f4634a = type;
            return this;
        }
    }

    public C1058d(AbstractC1069n<Object> type, boolean z5, Object obj, boolean z6) {
        C2706h.m14205f(type, "type");
        if (!(type.m5686c() || !z5)) {
            throw new IllegalArgumentException((type.mo5685b() + " does not allow nullable values").toString());
        }
        if ((!z5 && z6 && obj == null) ? false : true) {
            this.f4630a = type;
            this.f4631b = z5;
            this.f4633d = obj;
            this.f4632c = z6;
            return;
        }
        throw new IllegalArgumentException(("Argument with type " + type.mo5685b() + " has null value but is not nullable.").toString());
    }

    /* renamed from: a */
    public final AbstractC1069n<Object> m5628a() {
        return this.f4630a;
    }

    /* renamed from: b */
    public final boolean m5629b() {
        return this.f4632c;
    }

    /* renamed from: c */
    public final boolean m5630c() {
        return this.f4631b;
    }

    /* renamed from: d */
    public final void m5631d(String name, Bundle bundle) {
        C2706h.m14205f(name, "name");
        C2706h.m14205f(bundle, "bundle");
        if (this.f4632c) {
            this.f4630a.mo5689f(bundle, name, this.f4633d);
        }
    }

    /* renamed from: e */
    public final boolean m5632e(String name, Bundle bundle) {
        C2706h.m14205f(name, "name");
        C2706h.m14205f(bundle, "bundle");
        if (!this.f4631b && bundle.containsKey(name) && bundle.get(name) == null) {
            return false;
        }
        try {
            this.f4630a.mo5684a(bundle, name);
            return true;
        } catch (ClassCastException unused) {
            return false;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !C2706h.m14200a(C1058d.class, obj.getClass())) {
            return false;
        }
        C1058d c1058d = (C1058d) obj;
        if (this.f4631b != c1058d.f4631b || this.f4632c != c1058d.f4632c || !C2706h.m14200a(this.f4630a, c1058d.f4630a)) {
            return false;
        }
        Object obj2 = this.f4633d;
        Object obj3 = c1058d.f4633d;
        return obj2 != null ? C2706h.m14200a(obj2, obj3) : obj3 == null;
    }

    public int hashCode() {
        int hashCode = ((((this.f4630a.hashCode() * 31) + (this.f4631b ? 1 : 0)) * 31) + (this.f4632c ? 1 : 0)) * 31;
        Object obj = this.f4633d;
        return hashCode + (obj != null ? obj.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(C1058d.class.getSimpleName());
        sb.append(" Type: " + this.f4630a);
        sb.append(" Nullable: " + this.f4631b);
        if (this.f4632c) {
            sb.append(" DefaultValue: " + this.f4633d);
        }
        String sb2 = sb.toString();
        C2706h.m14204e(sb2, "sb.toString()");
        return sb2;
    }
}
