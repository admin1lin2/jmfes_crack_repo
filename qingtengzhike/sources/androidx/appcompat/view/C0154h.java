package androidx.appcompat.view;

import android.view.View;
import android.view.animation.Interpolator;
import androidx.core.view.C0672c3;
import androidx.core.view.C0684e3;
import androidx.core.view.InterfaceC0678d3;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: androidx.appcompat.view.h */
/* loaded from: classes.dex */
public class C0154h {

    /* renamed from: c */
    private Interpolator f613c;

    /* renamed from: d */
    InterfaceC0678d3 f614d;

    /* renamed from: e */
    private boolean f615e;

    /* renamed from: b */
    private long f612b = -1;

    /* renamed from: f */
    private final C0684e3 f616f = new a();

    /* renamed from: a */
    final ArrayList<C0672c3> f611a = new ArrayList<>();

    /* renamed from: androidx.appcompat.view.h$a */
    class a extends C0684e3 {

        /* renamed from: a */
        private boolean f617a = false;

        /* renamed from: b */
        private int f618b = 0;

        a() {
        }

        @Override // androidx.core.view.InterfaceC0678d3
        /* renamed from: b */
        public void mo419b(View view) {
            int i6 = this.f618b + 1;
            this.f618b = i6;
            if (i6 == C0154h.this.f611a.size()) {
                InterfaceC0678d3 interfaceC0678d3 = C0154h.this.f614d;
                if (interfaceC0678d3 != null) {
                    interfaceC0678d3.mo419b(null);
                }
                m599d();
            }
        }

        @Override // androidx.core.view.C0684e3, androidx.core.view.InterfaceC0678d3
        /* renamed from: c */
        public void mo420c(View view) {
            if (this.f617a) {
                return;
            }
            this.f617a = true;
            InterfaceC0678d3 interfaceC0678d3 = C0154h.this.f614d;
            if (interfaceC0678d3 != null) {
                interfaceC0678d3.mo420c(null);
            }
        }

        /* renamed from: d */
        void m599d() {
            this.f618b = 0;
            this.f617a = false;
            C0154h.this.m592b();
        }
    }

    /* renamed from: a */
    public void m591a() {
        if (this.f615e) {
            Iterator<C0672c3> it = this.f611a.iterator();
            while (it.hasNext()) {
                it.next().m3819c();
            }
            this.f615e = false;
        }
    }

    /* renamed from: b */
    void m592b() {
        this.f615e = false;
    }

    /* renamed from: c */
    public C0154h m593c(C0672c3 c0672c3) {
        if (!this.f615e) {
            this.f611a.add(c0672c3);
        }
        return this;
    }

    /* renamed from: d */
    public C0154h m594d(C0672c3 c0672c3, C0672c3 c0672c32) {
        this.f611a.add(c0672c3);
        c0672c32.m3824j(c0672c3.m3820d());
        this.f611a.add(c0672c32);
        return this;
    }

    /* renamed from: e */
    public C0154h m595e(long j6) {
        if (!this.f615e) {
            this.f612b = j6;
        }
        return this;
    }

    /* renamed from: f */
    public C0154h m596f(Interpolator interpolator) {
        if (!this.f615e) {
            this.f613c = interpolator;
        }
        return this;
    }

    /* renamed from: g */
    public C0154h m597g(InterfaceC0678d3 interfaceC0678d3) {
        if (!this.f615e) {
            this.f614d = interfaceC0678d3;
        }
        return this;
    }

    /* renamed from: h */
    public void m598h() {
        if (this.f615e) {
            return;
        }
        Iterator<C0672c3> it = this.f611a.iterator();
        while (it.hasNext()) {
            C0672c3 next = it.next();
            long j6 = this.f612b;
            if (j6 >= 0) {
                next.m3821f(j6);
            }
            Interpolator interpolator = this.f613c;
            if (interpolator != null) {
                next.m3822g(interpolator);
            }
            if (this.f614d != null) {
                next.m3823h(this.f616f);
            }
            next.m3826l();
        }
        this.f615e = true;
    }
}
