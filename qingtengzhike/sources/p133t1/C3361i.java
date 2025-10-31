package p133t1;

import android.util.Log;
import com.bumptech.glide.request.InterfaceC1497c;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;
import p169z1.C3506k;

/* renamed from: t1.i */
/* loaded from: classes.dex */
public class C3361i {

    /* renamed from: a */
    private final Set<InterfaceC1497c> f14287a = Collections.newSetFromMap(new WeakHashMap());

    /* renamed from: b */
    private final List<InterfaceC1497c> f14288b = new ArrayList();

    /* renamed from: c */
    private boolean f14289c;

    /* renamed from: a */
    public boolean m16857a(InterfaceC1497c interfaceC1497c) {
        boolean z5 = true;
        if (interfaceC1497c == null) {
            return true;
        }
        boolean remove = this.f14287a.remove(interfaceC1497c);
        if (!this.f14288b.remove(interfaceC1497c) && !remove) {
            z5 = false;
        }
        if (z5) {
            interfaceC1497c.clear();
        }
        return z5;
    }

    /* renamed from: b */
    public void m16858b() {
        Iterator it = C3506k.m17347i(this.f14287a).iterator();
        while (it.hasNext()) {
            m16857a((InterfaceC1497c) it.next());
        }
        this.f14288b.clear();
    }

    /* renamed from: c */
    public void m16859c() {
        this.f14289c = true;
        for (InterfaceC1497c interfaceC1497c : C3506k.m17347i(this.f14287a)) {
            if (interfaceC1497c.isRunning() || interfaceC1497c.mo8132i()) {
                interfaceC1497c.clear();
                this.f14288b.add(interfaceC1497c);
            }
        }
    }

    /* renamed from: d */
    public void m16860d() {
        this.f14289c = true;
        for (InterfaceC1497c interfaceC1497c : C3506k.m17347i(this.f14287a)) {
            if (interfaceC1497c.isRunning()) {
                interfaceC1497c.pause();
                this.f14288b.add(interfaceC1497c);
            }
        }
    }

    /* renamed from: e */
    public void m16861e() {
        for (InterfaceC1497c interfaceC1497c : C3506k.m17347i(this.f14287a)) {
            if (!interfaceC1497c.mo8132i() && !interfaceC1497c.mo8128e()) {
                interfaceC1497c.clear();
                if (this.f14289c) {
                    this.f14288b.add(interfaceC1497c);
                } else {
                    interfaceC1497c.mo8130g();
                }
            }
        }
    }

    /* renamed from: f */
    public void m16862f() {
        this.f14289c = false;
        for (InterfaceC1497c interfaceC1497c : C3506k.m17347i(this.f14287a)) {
            if (!interfaceC1497c.mo8132i() && !interfaceC1497c.isRunning()) {
                interfaceC1497c.mo8130g();
            }
        }
        this.f14288b.clear();
    }

    /* renamed from: g */
    public void m16863g(InterfaceC1497c interfaceC1497c) {
        this.f14287a.add(interfaceC1497c);
        if (!this.f14289c) {
            interfaceC1497c.mo8130g();
            return;
        }
        interfaceC1497c.clear();
        if (Log.isLoggable("RequestTracker", 2)) {
            Log.v("RequestTracker", "Paused, delaying request");
        }
        this.f14288b.add(interfaceC1497c);
    }

    public String toString() {
        return super.toString() + "{numRequests=" + this.f14287a.size() + ", isPaused=" + this.f14289c + "}";
    }
}
