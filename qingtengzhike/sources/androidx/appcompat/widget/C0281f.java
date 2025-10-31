package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.CompoundButton;
import androidx.core.graphics.drawable.C0537a;
import androidx.core.widget.C0807d;

/* renamed from: androidx.appcompat.widget.f */
/* loaded from: classes.dex */
class C0281f {

    /* renamed from: a */
    private final CompoundButton f1390a;

    /* renamed from: b */
    private ColorStateList f1391b = null;

    /* renamed from: c */
    private PorterDuff.Mode f1392c = null;

    /* renamed from: d */
    private boolean f1393d = false;

    /* renamed from: e */
    private boolean f1394e = false;

    /* renamed from: f */
    private boolean f1395f;

    C0281f(CompoundButton compoundButton) {
        this.f1390a = compoundButton;
    }

    /* renamed from: a */
    void m1205a() {
        Drawable m4217a = C0807d.m4217a(this.f1390a);
        if (m4217a != null) {
            if (this.f1393d || this.f1394e) {
                Drawable mutate = C0537a.m3114r(m4217a).mutate();
                if (this.f1393d) {
                    C0537a.m3111o(mutate, this.f1391b);
                }
                if (this.f1394e) {
                    C0537a.m3112p(mutate, this.f1392c);
                }
                if (mutate.isStateful()) {
                    mutate.setState(this.f1390a.getDrawableState());
                }
                this.f1390a.setButtonDrawable(mutate);
            }
        }
    }

    /* renamed from: b */
    int m1206b(int i6) {
        return i6;
    }

    /* renamed from: c */
    ColorStateList m1207c() {
        return this.f1391b;
    }

    /* renamed from: d */
    PorterDuff.Mode m1208d() {
        return this.f1392c;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x003e A[Catch: all -> 0x0085, TRY_ENTER, TryCatch #1 {all -> 0x0085, blocks: (B:3:0x001d, B:5:0x0025, B:8:0x002b, B:11:0x003e, B:13:0x0046, B:15:0x004c, B:16:0x0059, B:18:0x0061, B:19:0x006a, B:21:0x0072), top: B:2:0x001d }] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0061 A[Catch: all -> 0x0085, TryCatch #1 {all -> 0x0085, blocks: (B:3:0x001d, B:5:0x0025, B:8:0x002b, B:11:0x003e, B:13:0x0046, B:15:0x004c, B:16:0x0059, B:18:0x0061, B:19:0x006a, B:21:0x0072), top: B:2:0x001d }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0072 A[Catch: all -> 0x0085, TRY_LEAVE, TryCatch #1 {all -> 0x0085, blocks: (B:3:0x001d, B:5:0x0025, B:8:0x002b, B:11:0x003e, B:13:0x0046, B:15:0x004c, B:16:0x0059, B:18:0x0061, B:19:0x006a, B:21:0x0072), top: B:2:0x001d }] */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    void m1209e(android.util.AttributeSet r10, int r11) {
        /*
            r9 = this;
            android.widget.CompoundButton r0 = r9.f1390a
            android.content.Context r0 = r0.getContext()
            int[] r3 = p014c.C1367j.CompoundButton
            r8 = 0
            androidx.appcompat.widget.m2 r0 = androidx.appcompat.widget.C0312m2.m1332v(r0, r10, r3, r11, r8)
            android.widget.CompoundButton r1 = r9.f1390a
            android.content.Context r2 = r1.getContext()
            android.content.res.TypedArray r5 = r0.m1350r()
            r7 = 0
            r4 = r10
            r6 = r11
            androidx.core.view.C0664b1.m3634s0(r1, r2, r3, r4, r5, r6, r7)
            int r10 = p014c.C1367j.CompoundButton_buttonCompat     // Catch: java.lang.Throwable -> L85
            boolean r11 = r0.m1351s(r10)     // Catch: java.lang.Throwable -> L85
            if (r11 == 0) goto L3b
            int r10 = r0.m1346n(r10, r8)     // Catch: java.lang.Throwable -> L85
            if (r10 == 0) goto L3b
            android.widget.CompoundButton r11 = r9.f1390a     // Catch: android.content.res.Resources.NotFoundException -> L3a java.lang.Throwable -> L85
            android.content.Context r1 = r11.getContext()     // Catch: android.content.res.Resources.NotFoundException -> L3a java.lang.Throwable -> L85
            android.graphics.drawable.Drawable r10 = p022d.C2348a.m12578b(r1, r10)     // Catch: android.content.res.Resources.NotFoundException -> L3a java.lang.Throwable -> L85
            r11.setButtonDrawable(r10)     // Catch: android.content.res.Resources.NotFoundException -> L3a java.lang.Throwable -> L85
            r10 = 1
            goto L3c
        L3a:
        L3b:
            r10 = 0
        L3c:
            if (r10 != 0) goto L59
            int r10 = p014c.C1367j.CompoundButton_android_button     // Catch: java.lang.Throwable -> L85
            boolean r11 = r0.m1351s(r10)     // Catch: java.lang.Throwable -> L85
            if (r11 == 0) goto L59
            int r10 = r0.m1346n(r10, r8)     // Catch: java.lang.Throwable -> L85
            if (r10 == 0) goto L59
            android.widget.CompoundButton r11 = r9.f1390a     // Catch: java.lang.Throwable -> L85
            android.content.Context r1 = r11.getContext()     // Catch: java.lang.Throwable -> L85
            android.graphics.drawable.Drawable r10 = p022d.C2348a.m12578b(r1, r10)     // Catch: java.lang.Throwable -> L85
            r11.setButtonDrawable(r10)     // Catch: java.lang.Throwable -> L85
        L59:
            int r10 = p014c.C1367j.CompoundButton_buttonTint     // Catch: java.lang.Throwable -> L85
            boolean r11 = r0.m1351s(r10)     // Catch: java.lang.Throwable -> L85
            if (r11 == 0) goto L6a
            android.widget.CompoundButton r11 = r9.f1390a     // Catch: java.lang.Throwable -> L85
            android.content.res.ColorStateList r10 = r0.m1335c(r10)     // Catch: java.lang.Throwable -> L85
            androidx.core.widget.C0807d.m4220d(r11, r10)     // Catch: java.lang.Throwable -> L85
        L6a:
            int r10 = p014c.C1367j.CompoundButton_buttonTintMode     // Catch: java.lang.Throwable -> L85
            boolean r11 = r0.m1351s(r10)     // Catch: java.lang.Throwable -> L85
            if (r11 == 0) goto L81
            android.widget.CompoundButton r11 = r9.f1390a     // Catch: java.lang.Throwable -> L85
            r1 = -1
            int r10 = r0.m1343k(r10, r1)     // Catch: java.lang.Throwable -> L85
            r1 = 0
            android.graphics.PorterDuff$Mode r10 = androidx.appcompat.widget.C0327q1.m1420e(r10, r1)     // Catch: java.lang.Throwable -> L85
            androidx.core.widget.C0807d.m4221e(r11, r10)     // Catch: java.lang.Throwable -> L85
        L81:
            r0.m1352w()
            return
        L85:
            r10 = move-exception
            r0.m1352w()
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.C0281f.m1209e(android.util.AttributeSet, int):void");
    }

    /* renamed from: f */
    void m1210f() {
        if (this.f1395f) {
            this.f1395f = false;
        } else {
            this.f1395f = true;
            m1205a();
        }
    }

    /* renamed from: g */
    void m1211g(ColorStateList colorStateList) {
        this.f1391b = colorStateList;
        this.f1393d = true;
        m1205a();
    }

    /* renamed from: h */
    void m1212h(PorterDuff.Mode mode) {
        this.f1392c = mode;
        this.f1394e = true;
        m1205a();
    }
}
