package androidx.loader.app;

import android.os.Bundle;
import android.util.Log;
import androidx.core.util.C0616b;
import androidx.lifecycle.AbstractC0974c0;
import androidx.lifecycle.C0976d0;
import androidx.lifecycle.C0978e0;
import androidx.lifecycle.C0982g0;
import androidx.lifecycle.C0997s;
import androidx.lifecycle.InterfaceC0992n;
import androidx.lifecycle.InterfaceC0998t;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import p065j0.AbstractC2585a;
import p071k.C2614h;
import p072k0.C2616a;

/* renamed from: androidx.loader.app.b */
/* loaded from: classes.dex */
class C1006b extends AbstractC1005a {

    /* renamed from: c */
    static boolean f4391c = false;

    /* renamed from: a */
    private final InterfaceC0992n f4392a;

    /* renamed from: b */
    private final b f4393b;

    /* renamed from: androidx.loader.app.b$a */
    public static class a<D> extends C0997s<D> {

        /* renamed from: l */
        private final int f4394l;

        /* renamed from: m */
        private final Bundle f4395m;

        /* renamed from: n */
        private InterfaceC0992n f4396n;

        @Override // androidx.lifecycle.LiveData
        /* renamed from: g */
        protected void mo5232g() {
            if (C1006b.f4391c) {
                Log.v("LoaderManager", "  Starting: " + this);
            }
            throw null;
        }

        @Override // androidx.lifecycle.LiveData
        /* renamed from: h */
        protected void mo5233h() {
            if (C1006b.f4391c) {
                Log.v("LoaderManager", "  Stopping: " + this);
            }
            throw null;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.lifecycle.LiveData
        /* renamed from: i */
        public void mo5234i(InterfaceC0998t<? super D> interfaceC0998t) {
            super.mo5234i(interfaceC0998t);
            this.f4396n = null;
        }

        @Override // androidx.lifecycle.C0997s, androidx.lifecycle.LiveData
        /* renamed from: j */
        public void mo5235j(D d6) {
            super.mo5235j(d6);
        }

        /* renamed from: k */
        C2616a<D> m5352k(boolean z5) {
            if (C1006b.f4391c) {
                Log.v("LoaderManager", "  Destroying: " + this);
            }
            throw null;
        }

        /* renamed from: l */
        public void m5353l(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            printWriter.print(str);
            printWriter.print("mId=");
            printWriter.print(this.f4394l);
            printWriter.print(" mArgs=");
            printWriter.println(this.f4395m);
            printWriter.print(str);
            printWriter.print("mLoader=");
            printWriter.println((Object) null);
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append("  ");
            throw null;
        }

        /* renamed from: m */
        void m5354m() {
        }

        public String toString() {
            StringBuilder sb = new StringBuilder(64);
            sb.append("LoaderInfo{");
            sb.append(Integer.toHexString(System.identityHashCode(this)));
            sb.append(" #");
            sb.append(this.f4394l);
            sb.append(" : ");
            C0616b.m3348a(null, sb);
            sb.append("}}");
            return sb.toString();
        }
    }

    /* renamed from: androidx.loader.app.b$b */
    static class b extends AbstractC0974c0 {

        /* renamed from: f */
        private static final C0976d0.b f4397f = new a();

        /* renamed from: d */
        private C2614h<a> f4398d = new C2614h<>();

        /* renamed from: e */
        private boolean f4399e = false;

        /* renamed from: androidx.loader.app.b$b$a */
        static class a implements C0976d0.b {
            a() {
            }

            @Override // androidx.lifecycle.C0976d0.b
            /* renamed from: a */
            public <T extends AbstractC0974c0> T mo5039a(Class<T> cls) {
                return new b();
            }

            @Override // androidx.lifecycle.C0976d0.b
            /* renamed from: b */
            public /* synthetic */ AbstractC0974c0 mo5040b(Class cls, AbstractC2585a abstractC2585a) {
                return C0978e0.m5299b(this, cls, abstractC2585a);
            }
        }

        b() {
        }

        /* renamed from: h */
        static b m5355h(C0982g0 c0982g0) {
            return (b) new C0976d0(c0982g0, f4397f).m5288a(b.class);
        }

        @Override // androidx.lifecycle.AbstractC0974c0
        /* renamed from: e */
        protected void mo5027e() {
            super.mo5027e();
            int m13901p = this.f4398d.m13901p();
            for (int i6 = 0; i6 < m13901p; i6++) {
                this.f4398d.m13902q(i6).m5352k(true);
            }
            this.f4398d.m13889b();
        }

        /* renamed from: g */
        public void m5356g(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            if (this.f4398d.m13901p() > 0) {
                printWriter.print(str);
                printWriter.println("Loaders:");
                String str2 = str + "    ";
                for (int i6 = 0; i6 < this.f4398d.m13901p(); i6++) {
                    a m13902q = this.f4398d.m13902q(i6);
                    printWriter.print(str);
                    printWriter.print("  #");
                    printWriter.print(this.f4398d.m13897l(i6));
                    printWriter.print(": ");
                    printWriter.println(m13902q.toString());
                    m13902q.m5353l(str2, fileDescriptor, printWriter, strArr);
                }
            }
        }

        /* renamed from: i */
        void m5357i() {
            int m13901p = this.f4398d.m13901p();
            for (int i6 = 0; i6 < m13901p; i6++) {
                this.f4398d.m13902q(i6).m5354m();
            }
        }
    }

    C1006b(InterfaceC0992n interfaceC0992n, C0982g0 c0982g0) {
        this.f4392a = interfaceC0992n;
        this.f4393b = b.m5355h(c0982g0);
    }

    @Override // androidx.loader.app.AbstractC1005a
    @Deprecated
    /* renamed from: a */
    public void mo5350a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        this.f4393b.m5356g(str, fileDescriptor, printWriter, strArr);
    }

    @Override // androidx.loader.app.AbstractC1005a
    /* renamed from: c */
    public void mo5351c() {
        this.f4393b.m5357i();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("LoaderManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        C0616b.m3348a(this.f4392a, sb);
        sb.append("}}");
        return sb.toString();
    }
}
