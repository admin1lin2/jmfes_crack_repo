package okhttp3;

import java.util.List;
import kotlin.collections.C2662m;
import kotlin.jvm.internal.C2706h;

/* renamed from: okhttp3.o */
/* loaded from: classes.dex */
public interface InterfaceC3107o {

    /* renamed from: a */
    public static final a f13697a = a.f13699a;

    /* renamed from: b */
    public static final InterfaceC3107o f13698b = new a.C3540a();

    /* renamed from: okhttp3.o$a */
    public static final class a {

        /* renamed from: a */
        static final /* synthetic */ a f13699a = new a();

        /* renamed from: okhttp3.o$a$a, reason: collision with other inner class name */
        private static final class C3540a implements InterfaceC3107o {
            @Override // okhttp3.InterfaceC3107o
            /* renamed from: a */
            public List<C3106n> mo15765a(C3113u url) {
                C2706h.m14205f(url, "url");
                return C2662m.m14091f();
            }

            @Override // okhttp3.InterfaceC3107o
            /* renamed from: b */
            public void mo15766b(C3113u url, List<C3106n> cookies) {
                C2706h.m14205f(url, "url");
                C2706h.m14205f(cookies, "cookies");
            }
        }

        private a() {
        }
    }

    /* renamed from: a */
    List<C3106n> mo15765a(C3113u c3113u);

    /* renamed from: b */
    void mo15766b(C3113u c3113u, List<C3106n> list);
}
