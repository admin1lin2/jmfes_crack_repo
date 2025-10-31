package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.SeekBar;
import androidx.core.graphics.drawable.C0537a;
import androidx.core.view.C0664b1;
import p014c.C1367j;

/* renamed from: androidx.appcompat.widget.h0 */
/* loaded from: classes.dex */
class C0290h0 extends C0278e0 {

    /* renamed from: d */
    private final SeekBar f1426d;

    /* renamed from: e */
    private Drawable f1427e;

    /* renamed from: f */
    private ColorStateList f1428f;

    /* renamed from: g */
    private PorterDuff.Mode f1429g;

    /* renamed from: h */
    private boolean f1430h;

    /* renamed from: i */
    private boolean f1431i;

    C0290h0(SeekBar seekBar) {
        super(seekBar);
        this.f1428f = null;
        this.f1429g = null;
        this.f1430h = false;
        this.f1431i = false;
        this.f1426d = seekBar;
    }

    /* renamed from: f */
    private void m1266f() {
        Drawable drawable = this.f1427e;
        if (drawable != null) {
            if (this.f1430h || this.f1431i) {
                Drawable m3114r = C0537a.m3114r(drawable.mutate());
                this.f1427e = m3114r;
                if (this.f1430h) {
                    C0537a.m3111o(m3114r, this.f1428f);
                }
                if (this.f1431i) {
                    C0537a.m3112p(this.f1427e, this.f1429g);
                }
                if (this.f1427e.isStateful()) {
                    this.f1427e.setState(this.f1426d.getDrawableState());
                }
            }
        }
    }

    @Override // androidx.appcompat.widget.C0278e0
    /* renamed from: c */
    void mo1194c(AttributeSet attributeSet, int i6) {
        super.mo1194c(attributeSet, i6);
        Context context = this.f1426d.getContext();
        int[] iArr = C1367j.AppCompatSeekBar;
        C0312m2 m1332v = C0312m2.m1332v(context, attributeSet, iArr, i6, 0);
        SeekBar seekBar = this.f1426d;
        C0664b1.m3634s0(seekBar, seekBar.getContext(), iArr, attributeSet, m1332v.m1350r(), i6, 0);
        Drawable m1340h = m1332v.m1340h(C1367j.AppCompatSeekBar_android_thumb);
        if (m1340h != null) {
            this.f1426d.setThumb(m1340h);
        }
        m1270j(m1332v.m1339g(C1367j.AppCompatSeekBar_tickMark));
        int i7 = C1367j.AppCompatSeekBar_tickMarkTintMode;
        if (m1332v.m1351s(i7)) {
            this.f1429g = C0327q1.m1420e(m1332v.m1343k(i7, -1), this.f1429g);
            this.f1431i = true;
        }
        int i8 = C1367j.AppCompatSeekBar_tickMarkTint;
        if (m1332v.m1351s(i8)) {
            this.f1428f = m1332v.m1335c(i8);
            this.f1430h = true;
        }
        m1332v.m1352w();
        m1266f();
    }

    /* renamed from: g */
    void m1267g(Canvas canvas) {
        if (this.f1427e != null) {
            int max = this.f1426d.getMax();
            if (max > 1) {
                int intrinsicWidth = this.f1427e.getIntrinsicWidth();
                int intrinsicHeight = this.f1427e.getIntrinsicHeight();
                int i6 = intrinsicWidth >= 0 ? intrinsicWidth / 2 : 1;
                int i7 = intrinsicHeight >= 0 ? intrinsicHeight / 2 : 1;
                this.f1427e.setBounds(-i6, -i7, i6, i7);
                float width = ((this.f1426d.getWidth() - this.f1426d.getPaddingLeft()) - this.f1426d.getPaddingRight()) / max;
                int save = canvas.save();
                canvas.translate(this.f1426d.getPaddingLeft(), this.f1426d.getHeight() / 2);
                for (int i8 = 0; i8 <= max; i8++) {
                    this.f1427e.draw(canvas);
                    canvas.translate(width, 0.0f);
                }
                canvas.restoreToCount(save);
            }
        }
    }

    /* renamed from: h */
    void m1268h() {
        Drawable drawable = this.f1427e;
        if (drawable != null && drawable.isStateful() && drawable.setState(this.f1426d.getDrawableState())) {
            this.f1426d.invalidateDrawable(drawable);
        }
    }

    /* renamed from: i */
    void m1269i() {
        Drawable drawable = this.f1427e;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    /* renamed from: j */
    void m1270j(Drawable drawable) {
        Drawable drawable2 = this.f1427e;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f1427e = drawable;
        if (drawable != null) {
            drawable.setCallback(this.f1426d);
            C0537a.m3109m(drawable, C0664b1.m3557E(this.f1426d));
            if (drawable.isStateful()) {
                drawable.setState(this.f1426d.getDrawableState());
            }
            m1266f();
        }
        this.f1426d.invalidate();
    }
}
