package androidx.window.layout;

import android.graphics.Rect;
import androidx.window.core.C1291b;
import androidx.window.layout.InterfaceC1314m;
import kotlin.jvm.internal.C2704f;
import kotlin.jvm.internal.C2706h;

/* renamed from: androidx.window.layout.n */
/* loaded from: classes.dex */
public final class C1315n implements InterfaceC1314m {

    /* renamed from: d */
    public static final a f5994d = new a(null);

    /* renamed from: a */
    private final C1291b f5995a;

    /* renamed from: b */
    private final b f5996b;

    /* renamed from: c */
    private final InterfaceC1314m.b f5997c;

    /* renamed from: androidx.window.layout.n$a */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(C2704f c2704f) {
            this();
        }

        /* renamed from: a */
        public final void m7391a(C1291b bounds) {
            C2706h.m14205f(bounds, "bounds");
            if (!((bounds.m7311d() == 0 && bounds.m7308a() == 0) ? false : true)) {
                throw new IllegalArgumentException("Bounds must be non zero".toString());
            }
            if (!(bounds.m7309b() == 0 || bounds.m7310c() == 0)) {
                throw new IllegalArgumentException("Bounding rectangle must start at the top or left window edge for folding features".toString());
            }
        }
    }

    /* renamed from: androidx.window.layout.n$b */
    public static final class b {

        /* renamed from: b */
        public static final a f5998b = new a(null);

        /* renamed from: c */
        private static final b f5999c = new b("FOLD");

        /* renamed from: d */
        private static final b f6000d = new b("HINGE");

        /* renamed from: a */
        private final String f6001a;

        /* renamed from: androidx.window.layout.n$b$a */
        public static final class a {
            private a() {
            }

            public /* synthetic */ a(C2704f c2704f) {
                this();
            }

            /* renamed from: a */
            public final b m7394a() {
                return b.f5999c;
            }

            /* renamed from: b */
            public final b m7395b() {
                return b.f6000d;
            }
        }

        private b(String str) {
            this.f6001a = str;
        }

        public String toString() {
            return this.f6001a;
        }
    }

    public C1315n(C1291b featureBounds, b type, InterfaceC1314m.b state) {
        C2706h.m14205f(featureBounds, "featureBounds");
        C2706h.m14205f(type, "type");
        C2706h.m14205f(state, "state");
        this.f5995a = featureBounds;
        this.f5996b = type;
        this.f5997c = state;
        f5994d.m7391a(featureBounds);
    }

    @Override // androidx.window.layout.InterfaceC1314m
    /* renamed from: a */
    public InterfaceC1314m.a mo7388a() {
        return this.f5995a.m7311d() > this.f5995a.m7308a() ? InterfaceC1314m.a.f5988d : InterfaceC1314m.a.f5987c;
    }

    @Override // androidx.window.layout.InterfaceC1314m
    /* renamed from: b */
    public boolean mo7389b() {
        b bVar = this.f5996b;
        b.a aVar = b.f5998b;
        if (C2706h.m14200a(bVar, aVar.m7395b())) {
            return true;
        }
        return C2706h.m14200a(this.f5996b, aVar.m7394a()) && C2706h.m14200a(m7390c(), InterfaceC1314m.b.f5992d);
    }

    /* renamed from: c */
    public InterfaceC1314m.b m7390c() {
        return this.f5997c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!C2706h.m14200a(C1315n.class, obj == null ? null : obj.getClass())) {
            return false;
        }
        if (obj == null) {
            throw new NullPointerException("null cannot be cast to non-null type androidx.window.layout.HardwareFoldingFeature");
        }
        C1315n c1315n = (C1315n) obj;
        return C2706h.m14200a(this.f5995a, c1315n.f5995a) && C2706h.m14200a(this.f5996b, c1315n.f5996b) && C2706h.m14200a(m7390c(), c1315n.m7390c());
    }

    @Override // androidx.window.layout.InterfaceC1309h
    public Rect getBounds() {
        return this.f5995a.m7313f();
    }

    public int hashCode() {
        return (((this.f5995a.hashCode() * 31) + this.f5996b.hashCode()) * 31) + m7390c().hashCode();
    }

    public String toString() {
        return ((Object) C1315n.class.getSimpleName()) + " { " + this.f5995a + ", type=" + this.f5996b + ", state=" + m7390c() + " }";
    }
}
