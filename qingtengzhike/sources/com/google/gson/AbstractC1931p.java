package com.google.gson;

import com.google.gson.stream.JsonToken;
import java.io.IOException;
import p061i3.C2543f;
import p082l3.C2939a;
import p082l3.C2940b;

/* renamed from: com.google.gson.p */
/* loaded from: classes.dex */
public abstract class AbstractC1931p<T> {

    /* renamed from: com.google.gson.p$a */
    class a extends AbstractC1931p<T> {
        a() {
        }

        @Override // com.google.gson.AbstractC1931p
        /* renamed from: b */
        public T mo11028b(C2939a c2939a) {
            if (c2939a.mo13510O() != JsonToken.NULL) {
                return (T) AbstractC1931p.this.mo11028b(c2939a);
            }
            c2939a.mo13508K();
            return null;
        }

        @Override // com.google.gson.AbstractC1931p
        /* renamed from: d */
        public void mo11029d(C2940b c2940b, T t5) {
            if (t5 == null) {
                c2940b.mo13521D();
            } else {
                AbstractC1931p.this.mo11029d(c2940b, t5);
            }
        }
    }

    /* renamed from: a */
    public final AbstractC1931p<T> m11132a() {
        return new a();
    }

    /* renamed from: b */
    public abstract T mo11028b(C2939a c2939a);

    /* renamed from: c */
    public final AbstractC1911i m11133c(T t5) {
        try {
            C2543f c2543f = new C2543f();
            mo11029d(c2543f, t5);
            return c2543f.m13527T();
        } catch (IOException e6) {
            throw new JsonIOException(e6);
        }
    }

    /* renamed from: d */
    public abstract void mo11029d(C2940b c2940b, T t5);
}
