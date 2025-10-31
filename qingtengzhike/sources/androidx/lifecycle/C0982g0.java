package androidx.lifecycle;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* renamed from: androidx.lifecycle.g0 */
/* loaded from: classes.dex */
public class C0982g0 {

    /* renamed from: a */
    private final HashMap<String, AbstractC0974c0> f4356a = new HashMap<>();

    /* renamed from: a */
    public final void m5301a() {
        Iterator<AbstractC0974c0> it = this.f4356a.values().iterator();
        while (it.hasNext()) {
            it.next().m5280b();
        }
        this.f4356a.clear();
    }

    /* renamed from: b */
    final AbstractC0974c0 m5302b(String str) {
        return this.f4356a.get(str);
    }

    /* renamed from: c */
    Set<String> m5303c() {
        return new HashSet(this.f4356a.keySet());
    }

    /* renamed from: d */
    final void m5304d(String str, AbstractC0974c0 abstractC0974c0) {
        AbstractC0974c0 put = this.f4356a.put(str, abstractC0974c0);
        if (put != null) {
            put.mo5027e();
        }
    }
}
