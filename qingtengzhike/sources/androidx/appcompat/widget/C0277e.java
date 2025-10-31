package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.CheckedTextView;
import androidx.core.graphics.drawable.C0537a;
import androidx.core.widget.C0805c;

/* renamed from: androidx.appcompat.widget.e */
/* loaded from: classes.dex */
class C0277e {

    /* renamed from: a */
    private final CheckedTextView f1373a;

    /* renamed from: b */
    private ColorStateList f1374b = null;

    /* renamed from: c */
    private PorterDuff.Mode f1375c = null;

    /* renamed from: d */
    private boolean f1376d = false;

    /* renamed from: e */
    private boolean f1377e = false;

    /* renamed from: f */
    private boolean f1378f;

    C0277e(CheckedTextView checkedTextView) {
        this.f1373a = checkedTextView;
    }

    /* renamed from: a */
    void m1184a() {
        Drawable m4210a = C0805c.m4210a(this.f1373a);
        if (m4210a != null) {
            if (this.f1376d || this.f1377e) {
                Drawable mutate = C0537a.m3114r(m4210a).mutate();
                if (this.f1376d) {
                    C0537a.m3111o(mutate, this.f1374b);
                }
                if (this.f1377e) {
                    C0537a.m3112p(mutate, this.f1375c);
                }
                if (mutate.isStateful()) {
                    mutate.setState(this.f1373a.getDrawableState());
                }
                this.f1373a.setCheckMarkDrawable(mutate);
            }
        }
    }

    /* renamed from: b */
    ColorStateList m1185b() {
        return this.f1374b;
    }

    /* renamed from: c */
    PorterDuff.Mode m1186c() {
        return this.f1375c;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x003e A[Catch: all -> 0x0085, TRY_ENTER, TryCatch #1 {all -> 0x0085, blocks: (B:3:0x001d, B:5:0x0025, B:8:0x002b, B:11:0x003e, B:13:0x0046, B:15:0x004c, B:16:0x0059, B:18:0x0061, B:19:0x006a, B:21:0x0072), top: B:2:0x001d }] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0061 A[Catch: all -> 0x0085, TryCatch #1 {all -> 0x0085, blocks: (B:3:0x001d, B:5:0x0025, B:8:0x002b, B:11:0x003e, B:13:0x0046, B:15:0x004c, B:16:0x0059, B:18:0x0061, B:19:0x006a, B:21:0x0072), top: B:2:0x001d }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0072 A[Catch: all -> 0x0085, TRY_LEAVE, TryCatch #1 {all -> 0x0085, blocks: (B:3:0x001d, B:5:0x0025, B:8:0x002b, B:11:0x003e, B:13:0x0046, B:15:0x004c, B:16:0x0059, B:18:0x0061, B:19:0x006a, B:21:0x0072), top: B:2:0x001d }] */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    void m1187d(android.util.AttributeSet r10, int r11) {
        /*
            r9 = this;
            android.widget.CheckedTextView r0 = r9.f1373a
            android.content.Context r0 = r0.getContext()
            int[] r3 = p014c.C1367j.CheckedTextView
            r8 = 0
            androidx.appcompat.widget.m2 r0 = androidx.appcompat.widget.C0312m2.m1332v(r0, r10, r3, r11, r8)
            android.widget.CheckedTextView r1 = r9.f1373a
            android.content.Context r2 = r1.getContext()
            android.content.res.TypedArray r5 = r0.m1350r()
            r7 = 0
            r4 = r10
            r6 = r11
            androidx.core.view.C0664b1.m3634s0(r1, r2, r3, r4, r5, r6, r7)
            int r10 = p014c.C1367j.CheckedTextView_checkMarkCompat     // Catch: java.lang.Throwable -> L85
            boolean r11 = r0.m1351s(r10)     // Catch: java.lang.Throwable -> L85
            if (r11 == 0) goto L3b
            int r10 = r0.m1346n(r10, r8)     // Catch: java.lang.Throwable -> L85
            if (r10 == 0) goto L3b
            android.widget.CheckedTextView r11 = r9.f1373a     // Catch: android.content.res.Resources.NotFoundException -> L3a java.lang.Throwable -> L85
            android.content.Context r1 = r11.getContext()     // Catch: android.content.res.Resources.NotFoundException -> L3a java.lang.Throwable -> L85
            android.graphics.drawable.Drawable r10 = p022d.C2348a.m12578b(r1, r10)     // Catch: android.content.res.Resources.NotFoundException -> L3a java.lang.Throwable -> L85
            r11.setCheckMarkDrawable(r10)     // Catch: android.content.res.Resources.NotFoundException -> L3a java.lang.Throwable -> L85
            r10 = 1
            goto L3c
        L3a:
        L3b:
            r10 = 0
        L3c:
            if (r10 != 0) goto L59
            int r10 = p014c.C1367j.CheckedTextView_android_checkMark     // Catch: java.lang.Throwable -> L85
            boolean r11 = r0.m1351s(r10)     // Catch: java.lang.Throwable -> L85
            if (r11 == 0) goto L59
            int r10 = r0.m1346n(r10, r8)     // Catch: java.lang.Throwable -> L85
            if (r10 == 0) goto L59
            android.widget.CheckedTextView r11 = r9.f1373a     // Catch: java.lang.Throwable -> L85
            android.content.Context r1 = r11.getContext()     // Catch: java.lang.Throwable -> L85
            android.graphics.drawable.Drawable r10 = p022d.C2348a.m12578b(r1, r10)     // Catch: java.lang.Throwable -> L85
            r11.setCheckMarkDrawable(r10)     // Catch: java.lang.Throwable -> L85
        L59:
            int r10 = p014c.C1367j.CheckedTextView_checkMarkTint     // Catch: java.lang.Throwable -> L85
            boolean r11 = r0.m1351s(r10)     // Catch: java.lang.Throwable -> L85
            if (r11 == 0) goto L6a
            android.widget.CheckedTextView r11 = r9.f1373a     // Catch: java.lang.Throwable -> L85
            android.content.res.ColorStateList r10 = r0.m1335c(r10)     // Catch: java.lang.Throwable -> L85
            androidx.core.widget.C0805c.m4211b(r11, r10)     // Catch: java.lang.Throwable -> L85
        L6a:
            int r10 = p014c.C1367j.CheckedTextView_checkMarkTintMode     // Catch: java.lang.Throwable -> L85
            boolean r11 = r0.m1351s(r10)     // Catch: java.lang.Throwable -> L85
            if (r11 == 0) goto L81
            android.widget.CheckedTextView r11 = r9.f1373a     // Catch: java.lang.Throwable -> L85
            r1 = -1
            int r10 = r0.m1343k(r10, r1)     // Catch: java.lang.Throwable -> L85
            r1 = 0
            android.graphics.PorterDuff$Mode r10 = androidx.appcompat.widget.C0327q1.m1420e(r10, r1)     // Catch: java.lang.Throwable -> L85
            androidx.core.widget.C0805c.m4212c(r11, r10)     // Catch: java.lang.Throwable -> L85
        L81:
            r0.m1352w()
            return
        L85:
            r10 = move-exception
            r0.m1352w()
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.C0277e.m1187d(android.util.AttributeSet, int):void");
    }

    /* renamed from: e */
    void m1188e() {
        if (this.f1378f) {
            this.f1378f = false;
        } else {
            this.f1378f = true;
            m1184a();
        }
    }

    /* renamed from: f */
    void m1189f(ColorStateList colorStateList) {
        this.f1374b = colorStateList;
        this.f1376d = true;
        m1184a();
    }

    /* renamed from: g */
    void m1190g(PorterDuff.Mode mode) {
        this.f1375c = mode;
        this.f1377e = true;
        m1184a();
    }
}
