package com.google.gson.internal;

import com.google.gson.AbstractC1931p;
import com.google.gson.C1904b;
import com.google.gson.C1906d;
import com.google.gson.InterfaceC1903a;
import com.google.gson.InterfaceC1932q;
import java.lang.reflect.Field;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p054h3.InterfaceC2507a;
import p054h3.InterfaceC2510d;
import p054h3.InterfaceC2511e;
import p075k3.C2621a;
import p082l3.C2939a;
import p082l3.C2940b;

/* renamed from: com.google.gson.internal.c */
/* loaded from: classes.dex */
public final class C1919c implements InterfaceC1932q, Cloneable {

    /* renamed from: k */
    public static final C1919c f9130k = new C1919c();

    /* renamed from: h */
    private boolean f9134h;

    /* renamed from: c */
    private double f9131c = -1.0d;

    /* renamed from: f */
    private int f9132f = 136;

    /* renamed from: g */
    private boolean f9133g = true;

    /* renamed from: i */
    private List<InterfaceC1903a> f9135i = Collections.emptyList();

    /* renamed from: j */
    private List<InterfaceC1903a> f9136j = Collections.emptyList();

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* renamed from: com.google.gson.internal.c$a */
    class a<T> extends AbstractC1931p<T> {

        /* renamed from: a */
        private AbstractC1931p<T> f9137a;

        /* renamed from: b */
        final /* synthetic */ boolean f9138b;

        /* renamed from: c */
        final /* synthetic */ boolean f9139c;

        /* renamed from: d */
        final /* synthetic */ C1906d f9140d;

        /* renamed from: e */
        final /* synthetic */ C2621a f9141e;

        a(boolean z5, boolean z6, C1906d c1906d, C2621a c2621a) {
            this.f9138b = z5;
            this.f9139c = z6;
            this.f9140d = c1906d;
            this.f9141e = c2621a;
        }

        /* renamed from: e */
        private AbstractC1931p<T> m11105e() {
            AbstractC1931p<T> abstractC1931p = this.f9137a;
            if (abstractC1931p != null) {
                return abstractC1931p;
            }
            AbstractC1931p<T> m11018m = this.f9140d.m11018m(C1919c.this, this.f9141e);
            this.f9137a = m11018m;
            return m11018m;
        }

        @Override // com.google.gson.AbstractC1931p
        /* renamed from: b */
        public T mo11028b(C2939a c2939a) {
            if (!this.f9138b) {
                return m11105e().mo11028b(c2939a);
            }
            c2939a.mo13511Y();
            return null;
        }

        @Override // com.google.gson.AbstractC1931p
        /* renamed from: d */
        public void mo11029d(C2940b c2940b, T t5) {
            if (this.f9139c) {
                c2940b.mo13521D();
            } else {
                m11105e().mo11029d(c2940b, t5);
            }
        }
    }

    /* renamed from: e */
    private boolean m11095e(Class<?> cls) {
        return !Enum.class.isAssignableFrom(cls) && (cls.isAnonymousClass() || cls.isLocalClass());
    }

    /* renamed from: g */
    private boolean m11096g(Class<?> cls) {
        return cls.isMemberClass() && !m11097h(cls);
    }

    /* renamed from: h */
    private boolean m11097h(Class<?> cls) {
        return (cls.getModifiers() & 8) != 0;
    }

    /* renamed from: i */
    private boolean m11098i(InterfaceC2510d interfaceC2510d) {
        return interfaceC2510d == null || interfaceC2510d.value() <= this.f9131c;
    }

    /* renamed from: j */
    private boolean m11099j(InterfaceC2511e interfaceC2511e) {
        return interfaceC2511e == null || interfaceC2511e.value() > this.f9131c;
    }

    /* renamed from: k */
    private boolean m11100k(InterfaceC2510d interfaceC2510d, InterfaceC2511e interfaceC2511e) {
        return m11098i(interfaceC2510d) && m11099j(interfaceC2511e);
    }

    @Override // com.google.gson.InterfaceC1932q
    /* renamed from: a */
    public <T> AbstractC1931p<T> mo11101a(C1906d c1906d, C2621a<T> c2621a) {
        Class<? super T> m13921c = c2621a.m13921c();
        boolean m11103c = m11103c(m13921c, true);
        boolean m11103c2 = m11103c(m13921c, false);
        if (m11103c || m11103c2) {
            return new a(m11103c2, m11103c, c1906d, c2621a);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C1919c clone() {
        try {
            return (C1919c) super.clone();
        } catch (CloneNotSupportedException e6) {
            throw new AssertionError(e6);
        }
    }

    /* renamed from: c */
    public boolean m11103c(Class<?> cls, boolean z5) {
        if (this.f9131c != -1.0d && !m11100k((InterfaceC2510d) cls.getAnnotation(InterfaceC2510d.class), (InterfaceC2511e) cls.getAnnotation(InterfaceC2511e.class))) {
            return true;
        }
        if ((!this.f9133g && m11096g(cls)) || m11095e(cls)) {
            return true;
        }
        Iterator<InterfaceC1903a> it = (z5 ? this.f9135i : this.f9136j).iterator();
        while (it.hasNext()) {
            if (it.next().m11003a(cls)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: d */
    public boolean m11104d(Field field, boolean z5) {
        InterfaceC2507a interfaceC2507a;
        if ((this.f9132f & field.getModifiers()) != 0) {
            return true;
        }
        if ((this.f9131c != -1.0d && !m11100k((InterfaceC2510d) field.getAnnotation(InterfaceC2510d.class), (InterfaceC2511e) field.getAnnotation(InterfaceC2511e.class))) || field.isSynthetic()) {
            return true;
        }
        if (this.f9134h && ((interfaceC2507a = (InterfaceC2507a) field.getAnnotation(InterfaceC2507a.class)) == null || (!z5 ? interfaceC2507a.deserialize() : interfaceC2507a.serialize()))) {
            return true;
        }
        if ((!this.f9133g && m11096g(field.getType())) || m11095e(field.getType())) {
            return true;
        }
        List<InterfaceC1903a> list = z5 ? this.f9135i : this.f9136j;
        if (list.isEmpty()) {
            return false;
        }
        C1904b c1904b = new C1904b(field);
        Iterator<InterfaceC1903a> it = list.iterator();
        while (it.hasNext()) {
            if (it.next().m11004b(c1904b)) {
                return true;
            }
        }
        return false;
    }
}
