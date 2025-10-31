package androidx.navigation;

import androidx.navigation.C1066k;
import kotlin.jvm.internal.C2706h;
import kotlin.text.C2749s;
import p041f4.C2449h;
import p097n4.InterfaceC3031l;

/* renamed from: androidx.navigation.l */
/* loaded from: classes.dex */
public final class C1067l {

    /* renamed from: b */
    private boolean f4677b;

    /* renamed from: c */
    private boolean f4678c;

    /* renamed from: e */
    private String f4680e;

    /* renamed from: f */
    private boolean f4681f;

    /* renamed from: g */
    private boolean f4682g;

    /* renamed from: a */
    private final C1066k.a f4676a = new C1066k.a();

    /* renamed from: d */
    private int f4679d = -1;

    /* renamed from: f */
    private final void m5677f(String str) {
        boolean m14437r;
        if (str != null) {
            m14437r = C2749s.m14437r(str);
            if (!(!m14437r)) {
                throw new IllegalArgumentException("Cannot pop up to an empty route".toString());
            }
            this.f4680e = str;
            this.f4681f = false;
        }
    }

    /* renamed from: a */
    public final void m5678a(InterfaceC3031l<? super C1055a, C2449h> animBuilder) {
        C2706h.m14205f(animBuilder, "animBuilder");
        C1055a c1055a = new C1055a();
        animBuilder.invoke(c1055a);
        this.f4676a.m5669b(c1055a.m5617a()).m5670c(c1055a.m5618b()).m5672e(c1055a.m5619c()).m5673f(c1055a.m5620d());
    }

    /* renamed from: b */
    public final C1066k m5679b() {
        C1066k.a aVar = this.f4676a;
        aVar.m5671d(this.f4677b);
        aVar.m5676j(this.f4678c);
        String str = this.f4680e;
        if (str != null) {
            aVar.m5675h(str, this.f4681f, this.f4682g);
        } else {
            aVar.m5674g(this.f4679d, this.f4681f, this.f4682g);
        }
        return aVar.m5668a();
    }

    /* renamed from: c */
    public final void m5680c(int i6, InterfaceC3031l<? super C1073r, C2449h> popUpToBuilder) {
        C2706h.m14205f(popUpToBuilder, "popUpToBuilder");
        m5682e(i6);
        m5677f(null);
        C1073r c1073r = new C1073r();
        popUpToBuilder.invoke(c1073r);
        this.f4681f = c1073r.m5748a();
        this.f4682g = c1073r.m5749b();
    }

    /* renamed from: d */
    public final void m5681d(boolean z5) {
        this.f4677b = z5;
    }

    /* renamed from: e */
    public final void m5682e(int i6) {
        this.f4679d = i6;
        this.f4681f = false;
    }
}
