package com.google.android.material.internal;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextPaint;
import java.lang.ref.WeakReference;
import p004a3.AbstractC0017g;
import p004a3.C0015e;

/* renamed from: com.google.android.material.internal.x */
/* loaded from: classes.dex */
public class C1717x {

    /* renamed from: c */
    private float f8136c;

    /* renamed from: f */
    private C0015e f8139f;

    /* renamed from: a */
    private final TextPaint f8134a = new TextPaint(1);

    /* renamed from: b */
    private final AbstractC0017g f8135b = new a();

    /* renamed from: d */
    private boolean f8137d = true;

    /* renamed from: e */
    private WeakReference<b> f8138e = new WeakReference<>(null);

    /* renamed from: com.google.android.material.internal.x$a */
    class a extends AbstractC0017g {
        a() {
        }

        @Override // p004a3.AbstractC0017g
        /* renamed from: a */
        public void mo91a(int i6) {
            C1717x.this.f8137d = true;
            b bVar = (b) C1717x.this.f8138e.get();
            if (bVar != null) {
                bVar.mo8600a();
            }
        }

        @Override // p004a3.AbstractC0017g
        /* renamed from: b */
        public void mo92b(Typeface typeface, boolean z5) {
            if (z5) {
                return;
            }
            C1717x.this.f8137d = true;
            b bVar = (b) C1717x.this.f8138e.get();
            if (bVar != null) {
                bVar.mo8600a();
            }
        }
    }

    /* renamed from: com.google.android.material.internal.x$b */
    public interface b {
        /* renamed from: a */
        void mo8600a();

        int[] getState();

        boolean onStateChange(int[] iArr);
    }

    public C1717x(b bVar) {
        m9899g(bVar);
    }

    /* renamed from: c */
    private float m9895c(CharSequence charSequence) {
        if (charSequence == null) {
            return 0.0f;
        }
        return this.f8134a.measureText(charSequence, 0, charSequence.length());
    }

    /* renamed from: d */
    public C0015e m9896d() {
        return this.f8139f;
    }

    /* renamed from: e */
    public TextPaint m9897e() {
        return this.f8134a;
    }

    /* renamed from: f */
    public float m9898f(String str) {
        if (!this.f8137d) {
            return this.f8136c;
        }
        float m9895c = m9895c(str);
        this.f8136c = m9895c;
        this.f8137d = false;
        return m9895c;
    }

    /* renamed from: g */
    public void m9899g(b bVar) {
        this.f8138e = new WeakReference<>(bVar);
    }

    /* renamed from: h */
    public void m9900h(C0015e c0015e, Context context) {
        if (this.f8139f != c0015e) {
            this.f8139f = c0015e;
            if (c0015e != null) {
                c0015e.m126o(context, this.f8134a, this.f8135b);
                b bVar = this.f8138e.get();
                if (bVar != null) {
                    this.f8134a.drawableState = bVar.getState();
                }
                c0015e.m125n(context, this.f8134a, this.f8135b);
                this.f8137d = true;
            }
            b bVar2 = this.f8138e.get();
            if (bVar2 != null) {
                bVar2.mo8600a();
                bVar2.onStateChange(bVar2.getState());
            }
        }
    }

    /* renamed from: i */
    public void m9901i(boolean z5) {
        this.f8137d = z5;
    }

    /* renamed from: j */
    public void m9902j(Context context) {
        this.f8139f.m125n(context, this.f8134a, this.f8135b);
    }
}
