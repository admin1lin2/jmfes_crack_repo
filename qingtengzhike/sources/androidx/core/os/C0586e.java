package androidx.core.os;

import android.os.CancellationSignal;

/* renamed from: androidx.core.os.e */
/* loaded from: classes.dex */
public final class C0586e {

    /* renamed from: a */
    private boolean f3233a;

    /* renamed from: b */
    private b f3234b;

    /* renamed from: c */
    private Object f3235c;

    /* renamed from: d */
    private boolean f3236d;

    /* renamed from: androidx.core.os.e$a */
    static class a {
        /* renamed from: a */
        static void m3242a(Object obj) {
            ((CancellationSignal) obj).cancel();
        }

        /* renamed from: b */
        static CancellationSignal m3243b() {
            return new CancellationSignal();
        }
    }

    /* renamed from: androidx.core.os.e$b */
    public interface b {
        void onCancel();
    }

    /* renamed from: c */
    private void m3239c() {
        while (this.f3236d) {
            try {
                wait();
            } catch (InterruptedException unused) {
            }
        }
    }

    /* renamed from: a */
    public void m3240a() {
        synchronized (this) {
            if (this.f3233a) {
                return;
            }
            this.f3233a = true;
            this.f3236d = true;
            b bVar = this.f3234b;
            Object obj = this.f3235c;
            if (bVar != null) {
                try {
                    bVar.onCancel();
                } catch (Throwable th) {
                    synchronized (this) {
                        this.f3236d = false;
                        notifyAll();
                        throw th;
                    }
                }
            }
            if (obj != null) {
                a.m3242a(obj);
            }
            synchronized (this) {
                this.f3236d = false;
                notifyAll();
            }
        }
    }

    /* renamed from: b */
    public void m3241b(b bVar) {
        synchronized (this) {
            m3239c();
            if (this.f3234b == bVar) {
                return;
            }
            this.f3234b = bVar;
            if (this.f3233a && bVar != null) {
                bVar.onCancel();
            }
        }
    }
}
