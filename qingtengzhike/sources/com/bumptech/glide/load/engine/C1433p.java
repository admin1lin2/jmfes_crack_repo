package com.bumptech.glide.load.engine;

import java.util.HashMap;
import java.util.Map;
import p045g1.InterfaceC2468b;

/* renamed from: com.bumptech.glide.load.engine.p */
/* loaded from: classes.dex */
final class C1433p {

    /* renamed from: a */
    private final Map<InterfaceC2468b, C1427j<?>> f6480a = new HashMap();

    /* renamed from: b */
    private final Map<InterfaceC2468b, C1427j<?>> f6481b = new HashMap();

    C1433p() {
    }

    /* renamed from: b */
    private Map<InterfaceC2468b, C1427j<?>> m7908b(boolean z5) {
        return z5 ? this.f6481b : this.f6480a;
    }

    /* renamed from: a */
    C1427j<?> m7909a(InterfaceC2468b interfaceC2468b, boolean z5) {
        return m7908b(z5).get(interfaceC2468b);
    }

    /* renamed from: c */
    void m7910c(InterfaceC2468b interfaceC2468b, C1427j<?> c1427j) {
        m7908b(c1427j.m7890p()).put(interfaceC2468b, c1427j);
    }

    /* renamed from: d */
    void m7911d(InterfaceC2468b interfaceC2468b, C1427j<?> c1427j) {
        Map<InterfaceC2468b, C1427j<?>> m7908b = m7908b(c1427j.m7890p());
        if (c1427j.equals(m7908b.get(interfaceC2468b))) {
            m7908b.remove(interfaceC2468b);
        }
    }
}
