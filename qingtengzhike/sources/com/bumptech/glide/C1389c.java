package com.bumptech.glide;

import android.content.Context;
import com.bumptech.glide.C1391e;
import com.bumptech.glide.ComponentCallbacks2C1388b;
import com.bumptech.glide.load.engine.C1426i;
import com.bumptech.glide.manager.C1493h;
import com.bumptech.glide.request.C1499e;
import com.bumptech.glide.request.InterfaceC1498d;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import p059i1.C2525e;
import p059i1.C2529i;
import p059i1.C2531k;
import p059i1.InterfaceC2522b;
import p059i1.InterfaceC2524d;
import p066j1.C2596f;
import p066j1.C2597g;
import p066j1.C2599i;
import p066j1.InterfaceC2591a;
import p066j1.InterfaceC2598h;
import p071k.C2607a;
import p073k1.ExecutorServiceC2617a;
import p133t1.C3356d;
import p133t1.InterfaceC3354b;

/* renamed from: com.bumptech.glide.c */
/* loaded from: classes.dex */
public final class C1389c {

    /* renamed from: c */
    private C1426i f6197c;

    /* renamed from: d */
    private InterfaceC2524d f6198d;

    /* renamed from: e */
    private InterfaceC2522b f6199e;

    /* renamed from: f */
    private InterfaceC2598h f6200f;

    /* renamed from: g */
    private ExecutorServiceC2617a f6201g;

    /* renamed from: h */
    private ExecutorServiceC2617a f6202h;

    /* renamed from: i */
    private InterfaceC2591a.a f6203i;

    /* renamed from: j */
    private C2599i f6204j;

    /* renamed from: k */
    private InterfaceC3354b f6205k;

    /* renamed from: n */
    private C1493h.b f6208n;

    /* renamed from: o */
    private ExecutorServiceC2617a f6209o;

    /* renamed from: p */
    private boolean f6210p;

    /* renamed from: q */
    private List<InterfaceC1498d<Object>> f6211q;

    /* renamed from: a */
    private final Map<Class<?>, AbstractC1394h<?, ?>> f6195a = new C2607a();

    /* renamed from: b */
    private final C1391e.a f6196b = new C1391e.a();

    /* renamed from: l */
    private int f6206l = 4;

    /* renamed from: m */
    private ComponentCallbacks2C1388b.a f6207m = new a();

    /* renamed from: com.bumptech.glide.c$a */
    class a implements ComponentCallbacks2C1388b.a {
        a() {
        }

        @Override // com.bumptech.glide.ComponentCallbacks2C1388b.a
        public C1499e build() {
            return new C1499e();
        }
    }

    /* renamed from: com.bumptech.glide.c$b */
    static final class b {
        b() {
        }
    }

    /* renamed from: com.bumptech.glide.c$c */
    public static final class c {
    }

    /* renamed from: com.bumptech.glide.c$d */
    public static final class d {
        private d() {
        }
    }

    /* renamed from: a */
    ComponentCallbacks2C1388b m7666a(Context context) {
        if (this.f6201g == null) {
            this.f6201g = ExecutorServiceC2617a.m13910g();
        }
        if (this.f6202h == null) {
            this.f6202h = ExecutorServiceC2617a.m13908e();
        }
        if (this.f6209o == null) {
            this.f6209o = ExecutorServiceC2617a.m13906c();
        }
        if (this.f6204j == null) {
            this.f6204j = new C2599i.a(context).m13795a();
        }
        if (this.f6205k == null) {
            this.f6205k = new C3356d();
        }
        if (this.f6198d == null) {
            int m13793b = this.f6204j.m13793b();
            if (m13793b > 0) {
                this.f6198d = new C2531k(m13793b);
            } else {
                this.f6198d = new C2525e();
            }
        }
        if (this.f6199e == null) {
            this.f6199e = new C2529i(this.f6204j.m13792a());
        }
        if (this.f6200f == null) {
            this.f6200f = new C2597g(this.f6204j.m13794d());
        }
        if (this.f6203i == null) {
            this.f6203i = new C2596f(context);
        }
        if (this.f6197c == null) {
            this.f6197c = new C1426i(this.f6200f, this.f6203i, this.f6202h, this.f6201g, ExecutorServiceC2617a.m13911h(), this.f6209o, this.f6210p);
        }
        List<InterfaceC1498d<Object>> list = this.f6211q;
        this.f6211q = list == null ? Collections.emptyList() : Collections.unmodifiableList(list);
        C1391e m7678b = this.f6196b.m7678b();
        return new ComponentCallbacks2C1388b(context, this.f6197c, this.f6200f, this.f6198d, this.f6199e, new C1493h(this.f6208n, m7678b), this.f6205k, this.f6206l, this.f6207m, this.f6195a, this.f6211q, m7678b);
    }

    /* renamed from: b */
    void m7667b(C1493h.b bVar) {
        this.f6208n = bVar;
    }
}
