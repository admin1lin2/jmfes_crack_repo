package androidx.core.provider;

import android.graphics.Typeface;
import android.os.Handler;
import androidx.core.provider.C0594f;
import androidx.core.provider.C0595g;

/* renamed from: androidx.core.provider.a */
/* loaded from: classes.dex */
class C0589a {

    /* renamed from: a */
    private final C0595g.c f3243a;

    /* renamed from: b */
    private final Handler f3244b;

    /* renamed from: androidx.core.provider.a$a */
    class a implements Runnable {

        /* renamed from: c */
        final /* synthetic */ C0595g.c f3245c;

        /* renamed from: f */
        final /* synthetic */ Typeface f3246f;

        a(C0595g.c cVar, Typeface typeface) {
            this.f3245c = cVar;
            this.f3246f = typeface;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f3245c.mo3195b(this.f3246f);
        }
    }

    /* renamed from: androidx.core.provider.a$b */
    class b implements Runnable {

        /* renamed from: c */
        final /* synthetic */ C0595g.c f3248c;

        /* renamed from: f */
        final /* synthetic */ int f3249f;

        b(C0595g.c cVar, int i6) {
            this.f3248c = cVar;
            this.f3249f = i6;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f3248c.mo3194a(this.f3249f);
        }
    }

    C0589a(C0595g.c cVar, Handler handler) {
        this.f3243a = cVar;
        this.f3244b = handler;
    }

    /* renamed from: a */
    private void m3249a(int i6) {
        this.f3244b.post(new b(this.f3243a, i6));
    }

    /* renamed from: c */
    private void m3250c(Typeface typeface) {
        this.f3244b.post(new a(this.f3243a, typeface));
    }

    /* renamed from: b */
    void m3251b(C0594f.e eVar) {
        if (eVar.m3278a()) {
            m3250c(eVar.f3272a);
        } else {
            m3249a(eVar.f3273b);
        }
    }
}
