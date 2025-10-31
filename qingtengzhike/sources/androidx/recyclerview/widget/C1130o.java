package androidx.recyclerview.widget;

import android.view.View;

/* renamed from: androidx.recyclerview.widget.o */
/* loaded from: classes.dex */
class C1130o {

    /* renamed from: a */
    final b f5187a;

    /* renamed from: b */
    a f5188b = new a();

    /* renamed from: androidx.recyclerview.widget.o$a */
    static class a {

        /* renamed from: a */
        int f5189a = 0;

        /* renamed from: b */
        int f5190b;

        /* renamed from: c */
        int f5191c;

        /* renamed from: d */
        int f5192d;

        /* renamed from: e */
        int f5193e;

        a() {
        }

        /* renamed from: a */
        void m6655a(int i6) {
            this.f5189a = i6 | this.f5189a;
        }

        /* renamed from: b */
        boolean m6656b() {
            int i6 = this.f5189a;
            if ((i6 & 7) != 0 && (i6 & (m6657c(this.f5192d, this.f5190b) << 0)) == 0) {
                return false;
            }
            int i7 = this.f5189a;
            if ((i7 & 112) != 0 && (i7 & (m6657c(this.f5192d, this.f5191c) << 4)) == 0) {
                return false;
            }
            int i8 = this.f5189a;
            if ((i8 & 1792) != 0 && (i8 & (m6657c(this.f5193e, this.f5190b) << 8)) == 0) {
                return false;
            }
            int i9 = this.f5189a;
            return (i9 & 28672) == 0 || (i9 & (m6657c(this.f5193e, this.f5191c) << 12)) != 0;
        }

        /* renamed from: c */
        int m6657c(int i6, int i7) {
            if (i6 > i7) {
                return 1;
            }
            return i6 == i7 ? 2 : 4;
        }

        /* renamed from: d */
        void m6658d() {
            this.f5189a = 0;
        }

        /* renamed from: e */
        void m6659e(int i6, int i7, int i8, int i9) {
            this.f5190b = i6;
            this.f5191c = i7;
            this.f5192d = i8;
            this.f5193e = i9;
        }
    }

    /* renamed from: androidx.recyclerview.widget.o$b */
    interface b {
        /* renamed from: a */
        View mo6267a(int i6);

        /* renamed from: b */
        int mo6268b();

        /* renamed from: c */
        int mo6269c(View view);

        /* renamed from: d */
        int mo6270d();

        /* renamed from: e */
        int mo6271e(View view);
    }

    C1130o(b bVar) {
        this.f5187a = bVar;
    }

    /* renamed from: a */
    View m6653a(int i6, int i7, int i8, int i9) {
        int mo6270d = this.f5187a.mo6270d();
        int mo6268b = this.f5187a.mo6268b();
        int i10 = i7 > i6 ? 1 : -1;
        View view = null;
        while (i6 != i7) {
            View mo6267a = this.f5187a.mo6267a(i6);
            this.f5188b.m6659e(mo6270d, mo6268b, this.f5187a.mo6269c(mo6267a), this.f5187a.mo6271e(mo6267a));
            if (i8 != 0) {
                this.f5188b.m6658d();
                this.f5188b.m6655a(i8);
                if (this.f5188b.m6656b()) {
                    return mo6267a;
                }
            }
            if (i9 != 0) {
                this.f5188b.m6658d();
                this.f5188b.m6655a(i9);
                if (this.f5188b.m6656b()) {
                    view = mo6267a;
                }
            }
            i6 += i10;
        }
        return view;
    }

    /* renamed from: b */
    boolean m6654b(View view, int i6) {
        this.f5188b.m6659e(this.f5187a.mo6270d(), this.f5187a.mo6268b(), this.f5187a.mo6269c(view), this.f5187a.mo6271e(view));
        if (i6 == 0) {
            return false;
        }
        this.f5188b.m6658d();
        this.f5188b.m6655a(i6);
        return this.f5188b.m6656b();
    }
}
