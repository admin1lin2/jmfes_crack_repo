package androidx.activity;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: androidx.activity.g */
/* loaded from: classes.dex */
public abstract class AbstractC0088g {

    /* renamed from: a */
    private boolean f217a;

    /* renamed from: b */
    private CopyOnWriteArrayList<InterfaceC0082a> f218b = new CopyOnWriteArrayList<>();

    public AbstractC0088g(boolean z5) {
        this.f217a = z5;
    }

    /* renamed from: a */
    void m228a(InterfaceC0082a interfaceC0082a) {
        this.f218b.add(interfaceC0082a);
    }

    /* renamed from: b */
    public abstract void mo229b();

    /* renamed from: c */
    public final boolean m230c() {
        return this.f217a;
    }

    /* renamed from: d */
    public final void m231d() {
        Iterator<InterfaceC0082a> it = this.f218b.iterator();
        while (it.hasNext()) {
            it.next().cancel();
        }
    }

    /* renamed from: e */
    void m232e(InterfaceC0082a interfaceC0082a) {
        this.f218b.remove(interfaceC0082a);
    }

    /* renamed from: f */
    public final void m233f(boolean z5) {
        this.f217a = z5;
    }
}
