package com.google.gson;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: com.google.gson.f */
/* loaded from: classes.dex */
public final class C1908f extends AbstractC1911i implements Iterable<AbstractC1911i> {

    /* renamed from: c */
    private final List<AbstractC1911i> f9087c = new ArrayList();

    @Override // com.google.gson.AbstractC1911i
    /* renamed from: a */
    public boolean mo11042a() {
        if (this.f9087c.size() == 1) {
            return this.f9087c.get(0).mo11042a();
        }
        throw new IllegalStateException();
    }

    @Override // com.google.gson.AbstractC1911i
    /* renamed from: b */
    public float mo11043b() {
        if (this.f9087c.size() == 1) {
            return this.f9087c.get(0).mo11043b();
        }
        throw new IllegalStateException();
    }

    @Override // com.google.gson.AbstractC1911i
    /* renamed from: c */
    public int mo11044c() {
        if (this.f9087c.size() == 1) {
            return this.f9087c.get(0).mo11044c();
        }
        throw new IllegalStateException();
    }

    public boolean equals(Object obj) {
        return obj == this || ((obj instanceof C1908f) && ((C1908f) obj).f9087c.equals(this.f9087c));
    }

    @Override // com.google.gson.AbstractC1911i
    /* renamed from: g */
    public long mo11045g() {
        if (this.f9087c.size() == 1) {
            return this.f9087c.get(0).mo11045g();
        }
        throw new IllegalStateException();
    }

    @Override // com.google.gson.AbstractC1911i
    /* renamed from: h */
    public String mo11046h() {
        if (this.f9087c.size() == 1) {
            return this.f9087c.get(0).mo11046h();
        }
        throw new IllegalStateException();
    }

    public int hashCode() {
        return this.f9087c.hashCode();
    }

    @Override // java.lang.Iterable
    public Iterator<AbstractC1911i> iterator() {
        return this.f9087c.iterator();
    }

    /* renamed from: m */
    public void m11047m(AbstractC1911i abstractC1911i) {
        if (abstractC1911i == null) {
            abstractC1911i = C1925j.f9154c;
        }
        this.f9087c.add(abstractC1911i);
    }

    /* renamed from: n */
    public AbstractC1911i m11048n(int i6) {
        return this.f9087c.get(i6);
    }

    public int size() {
        return this.f9087c.size();
    }
}
