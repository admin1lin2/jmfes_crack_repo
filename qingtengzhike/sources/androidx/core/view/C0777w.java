package androidx.core.view;

import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import androidx.lifecycle.InterfaceC0990l;
import androidx.lifecycle.Lifecycle;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: androidx.core.view.w */
/* loaded from: classes.dex */
public class C0777w {

    /* renamed from: a */
    private final Runnable f3503a;

    /* renamed from: b */
    private final CopyOnWriteArrayList<InterfaceC0723l0> f3504b = new CopyOnWriteArrayList<>();

    /* renamed from: c */
    private final Map<InterfaceC0723l0, a> f3505c = new HashMap();

    /* renamed from: androidx.core.view.w$a */
    private static class a {

        /* renamed from: a */
        final Lifecycle f3506a;

        /* renamed from: b */
        private InterfaceC0990l f3507b;

        /* renamed from: a */
        void m4087a() {
            this.f3506a.mo5223c(this.f3507b);
            this.f3507b = null;
        }
    }

    public C0777w(Runnable runnable) {
        this.f3503a = runnable;
    }

    /* renamed from: a */
    public void m4081a(InterfaceC0723l0 interfaceC0723l0) {
        this.f3504b.add(interfaceC0723l0);
        this.f3503a.run();
    }

    /* renamed from: b */
    public void m4082b(Menu menu, MenuInflater menuInflater) {
        Iterator<InterfaceC0723l0> it = this.f3504b.iterator();
        while (it.hasNext()) {
            it.next().mo3980c(menu, menuInflater);
        }
    }

    /* renamed from: c */
    public void m4083c(Menu menu) {
        Iterator<InterfaceC0723l0> it = this.f3504b.iterator();
        while (it.hasNext()) {
            it.next().mo3979b(menu);
        }
    }

    /* renamed from: d */
    public boolean m4084d(MenuItem menuItem) {
        Iterator<InterfaceC0723l0> it = this.f3504b.iterator();
        while (it.hasNext()) {
            if (it.next().mo3978a(menuItem)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: e */
    public void m4085e(Menu menu) {
        Iterator<InterfaceC0723l0> it = this.f3504b.iterator();
        while (it.hasNext()) {
            it.next().mo3981d(menu);
        }
    }

    /* renamed from: f */
    public void m4086f(InterfaceC0723l0 interfaceC0723l0) {
        this.f3504b.remove(interfaceC0723l0);
        a remove = this.f3505c.remove(interfaceC0723l0);
        if (remove != null) {
            remove.m4087a();
        }
        this.f3503a.run();
    }
}
