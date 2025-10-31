package com.google.gson;

import com.google.gson.internal.LinkedTreeMap;
import java.util.Map;
import java.util.Set;

/* renamed from: com.google.gson.k */
/* loaded from: classes.dex */
public final class C1926k extends AbstractC1911i {

    /* renamed from: c */
    private final LinkedTreeMap<String, AbstractC1911i> f9155c = new LinkedTreeMap<>();

    public boolean equals(Object obj) {
        return obj == this || ((obj instanceof C1926k) && ((C1926k) obj).f9155c.equals(this.f9155c));
    }

    public int hashCode() {
        return this.f9155c.hashCode();
    }

    /* renamed from: m */
    public void m11116m(String str, AbstractC1911i abstractC1911i) {
        if (abstractC1911i == null) {
            abstractC1911i = C1925j.f9154c;
        }
        this.f9155c.put(str, abstractC1911i);
    }

    /* renamed from: n */
    public Set<Map.Entry<String, AbstractC1911i>> m11117n() {
        return this.f9155c.entrySet();
    }

    /* renamed from: o */
    public AbstractC1911i m11118o(String str) {
        return this.f9155c.get(str);
    }
}
