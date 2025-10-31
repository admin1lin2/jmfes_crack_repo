package p020c5;

import android.support.v4.media.session.PlaybackStateCompat;
import kotlin.jvm.internal.C2704f;
import kotlin.jvm.internal.C2706h;
import okhttp3.C3112t;
import p063i5.InterfaceC2559e;

/* renamed from: c5.a */
/* loaded from: classes.dex */
public final class C1385a {

    /* renamed from: c */
    public static final a f6142c = new a(null);

    /* renamed from: a */
    private final InterfaceC2559e f6143a;

    /* renamed from: b */
    private long f6144b;

    /* renamed from: c5.a$a */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(C2704f c2704f) {
            this();
        }
    }

    public C1385a(InterfaceC2559e source) {
        C2706h.m14205f(source, "source");
        this.f6143a = source;
        this.f6144b = PlaybackStateCompat.ACTION_SET_REPEAT_MODE;
    }

    /* renamed from: a */
    public final C3112t m7597a() {
        C3112t.a aVar = new C3112t.a();
        while (true) {
            String m7598b = m7598b();
            if (m7598b.length() == 0) {
                return aVar.m15813d();
            }
            aVar.m15811b(m7598b);
        }
    }

    /* renamed from: b */
    public final String m7598b() {
        String mo13695r = this.f6143a.mo13695r(this.f6144b);
        this.f6144b -= mo13695r.length();
        return mo13695r;
    }
}
