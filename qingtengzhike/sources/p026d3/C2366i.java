package p026d3;

import android.graphics.drawable.Drawable;
import android.view.View;
import com.google.android.material.internal.C1698e0;

/* renamed from: d3.i */
/* loaded from: classes.dex */
public class C2366i {
    /* renamed from: a */
    static C2361d m12808a(int i6) {
        return i6 != 0 ? i6 != 1 ? m12809b() : new C2362e() : new C2369l();
    }

    /* renamed from: b */
    static C2361d m12809b() {
        return new C2369l();
    }

    /* renamed from: c */
    static C2363f m12810c() {
        return new C2363f();
    }

    /* renamed from: d */
    public static void m12811d(View view, float f6) {
        Drawable background = view.getBackground();
        if (background instanceof C2365h) {
            ((C2365h) background).m12782a0(f6);
        }
    }

    /* renamed from: e */
    public static void m12812e(View view) {
        Drawable background = view.getBackground();
        if (background instanceof C2365h) {
            m12813f(view, (C2365h) background);
        }
    }

    /* renamed from: f */
    public static void m12813f(View view, C2365h c2365h) {
        if (c2365h.m12777S()) {
            c2365h.m12787f0(C1698e0.m9803k(view));
        }
    }
}
