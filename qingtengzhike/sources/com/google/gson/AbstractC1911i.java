package com.google.gson;

import com.google.gson.internal.C1923g;
import java.io.IOException;
import java.io.StringWriter;
import p082l3.C2940b;

/* renamed from: com.google.gson.i */
/* loaded from: classes.dex */
public abstract class AbstractC1911i {
    /* renamed from: a */
    public boolean mo11042a() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    /* renamed from: b */
    public float mo11043b() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    /* renamed from: c */
    public int mo11044c() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    /* renamed from: d */
    public C1908f m11050d() {
        if (m11053i()) {
            return (C1908f) this;
        }
        throw new IllegalStateException("Not a JSON Array: " + this);
    }

    /* renamed from: e */
    public C1926k m11051e() {
        if (m11055k()) {
            return (C1926k) this;
        }
        throw new IllegalStateException("Not a JSON Object: " + this);
    }

    /* renamed from: f */
    public C1928m m11052f() {
        if (m11056l()) {
            return (C1928m) this;
        }
        throw new IllegalStateException("Not a JSON Primitive: " + this);
    }

    /* renamed from: g */
    public long mo11045g() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    /* renamed from: h */
    public String mo11046h() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    /* renamed from: i */
    public boolean m11053i() {
        return this instanceof C1908f;
    }

    /* renamed from: j */
    public boolean m11054j() {
        return this instanceof C1925j;
    }

    /* renamed from: k */
    public boolean m11055k() {
        return this instanceof C1926k;
    }

    /* renamed from: l */
    public boolean m11056l() {
        return this instanceof C1928m;
    }

    public String toString() {
        try {
            StringWriter stringWriter = new StringWriter();
            C2940b c2940b = new C2940b(stringWriter);
            c2940b.m15096K(true);
            C1923g.m11111b(this, c2940b);
            return stringWriter.toString();
        } catch (IOException e6) {
            throw new AssertionError(e6);
        }
    }
}
