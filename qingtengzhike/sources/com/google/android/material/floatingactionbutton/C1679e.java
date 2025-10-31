package com.google.android.material.floatingactionbutton;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.StateListAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.util.Property;
import android.view.View;
import androidx.core.content.C0502a;
import androidx.core.util.C0622h;
import java.util.ArrayList;
import p011b3.C1343b;
import p018c3.InterfaceC1381b;
import p026d3.C2365h;
import p026d3.C2370m;
import p088m2.C2970d;

/* renamed from: com.google.android.material.floatingactionbutton.e */
/* loaded from: classes.dex */
class C1679e extends C1678d {

    /* renamed from: O */
    private StateListAnimator f7897O;

    /* renamed from: com.google.android.material.floatingactionbutton.e$a */
    static class a extends C2365h {
        a(C2370m c2370m) {
            super(c2370m);
        }

        @Override // p026d3.C2365h, android.graphics.drawable.Drawable
        public boolean isStateful() {
            return true;
        }
    }

    C1679e(FloatingActionButton floatingActionButton, InterfaceC1381b interfaceC1381b) {
        super(floatingActionButton, interfaceC1381b);
    }

    /* renamed from: i0 */
    private StateListAnimator m9602i0(float f6, float f7, float f8) {
        StateListAnimator stateListAnimator = new StateListAnimator();
        stateListAnimator.addState(C1678d.f7834I, m9603j0(f6, f8));
        stateListAnimator.addState(C1678d.f7835J, m9603j0(f6, f7));
        stateListAnimator.addState(C1678d.f7836K, m9603j0(f6, f7));
        stateListAnimator.addState(C1678d.f7837L, m9603j0(f6, f7));
        AnimatorSet animatorSet = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        arrayList.add(ObjectAnimator.ofFloat(this.f7865w, "elevation", f6).setDuration(0L));
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 22 && i6 <= 24) {
            FloatingActionButton floatingActionButton = this.f7865w;
            arrayList.add(ObjectAnimator.ofFloat(floatingActionButton, (Property<FloatingActionButton, Float>) View.TRANSLATION_Z, floatingActionButton.getTranslationZ()).setDuration(100L));
        }
        arrayList.add(ObjectAnimator.ofFloat(this.f7865w, (Property<FloatingActionButton, Float>) View.TRANSLATION_Z, 0.0f).setDuration(100L));
        animatorSet.playSequentially((Animator[]) arrayList.toArray(new Animator[0]));
        animatorSet.setInterpolator(C1678d.f7829D);
        stateListAnimator.addState(C1678d.f7838M, animatorSet);
        stateListAnimator.addState(C1678d.f7839N, m9603j0(0.0f, 0.0f));
        return stateListAnimator;
    }

    /* renamed from: j0 */
    private Animator m9603j0(float f6, float f7) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(ObjectAnimator.ofFloat(this.f7865w, "elevation", f6).setDuration(0L)).with(ObjectAnimator.ofFloat(this.f7865w, (Property<FloatingActionButton, Float>) View.TRANSLATION_Z, f7).setDuration(100L));
        animatorSet.setInterpolator(C1678d.f7829D);
        return animatorSet;
    }

    @Override // com.google.android.material.floatingactionbutton.C1678d
    /* renamed from: B */
    void mo9552B() {
        m9581e0();
    }

    @Override // com.google.android.material.floatingactionbutton.C1678d
    /* renamed from: D */
    void mo9554D(int[] iArr) {
        FloatingActionButton floatingActionButton;
        if (Build.VERSION.SDK_INT == 21) {
            float f6 = 0.0f;
            if (this.f7865w.isEnabled()) {
                this.f7865w.setElevation(this.f7850h);
                if (this.f7865w.isPressed()) {
                    floatingActionButton = this.f7865w;
                    f6 = this.f7852j;
                } else if (this.f7865w.isFocused() || this.f7865w.isHovered()) {
                    floatingActionButton = this.f7865w;
                    f6 = this.f7851i;
                }
                floatingActionButton.setTranslationZ(f6);
            }
            this.f7865w.setElevation(0.0f);
            floatingActionButton = this.f7865w;
            floatingActionButton.setTranslationZ(f6);
        }
    }

    @Override // com.google.android.material.floatingactionbutton.C1678d
    /* renamed from: E */
    void mo9555E(float f6, float f7, float f8) {
        if (Build.VERSION.SDK_INT == 21) {
            this.f7865w.refreshDrawableState();
        } else if (this.f7865w.getStateListAnimator() == this.f7897O) {
            StateListAnimator m9602i0 = m9602i0(f6, f7, f8);
            this.f7897O = m9602i0;
            this.f7865w.setStateListAnimator(m9602i0);
        }
        if (mo9575Y()) {
            m9581e0();
        }
    }

    @Override // com.google.android.material.floatingactionbutton.C1678d
    /* renamed from: J */
    boolean mo9560J() {
        return false;
    }

    @Override // com.google.android.material.floatingactionbutton.C1678d
    /* renamed from: U */
    void mo9571U(ColorStateList colorStateList) {
        Drawable drawable = this.f7845c;
        if (drawable instanceof RippleDrawable) {
            ((RippleDrawable) drawable).setColor(C1343b.m7460e(colorStateList));
        } else {
            super.mo9571U(colorStateList);
        }
    }

    @Override // com.google.android.material.floatingactionbutton.C1678d
    /* renamed from: Y */
    boolean mo9575Y() {
        return this.f7866x.mo7580c() || !m9576a0();
    }

    @Override // com.google.android.material.floatingactionbutton.C1678d
    /* renamed from: c0 */
    void mo9578c0() {
    }

    /* renamed from: h0 */
    C1677c m9604h0(int i6, ColorStateList colorStateList) {
        Context context = this.f7865w.getContext();
        C1677c c1677c = new C1677c((C2370m) C0622h.m3361f(this.f7843a));
        c1677c.m9538e(C0502a.m2897b(context, C2970d.design_fab_stroke_top_outer_color), C0502a.m2897b(context, C2970d.design_fab_stroke_top_inner_color), C0502a.m2897b(context, C2970d.design_fab_stroke_end_inner_color), C0502a.m2897b(context, C2970d.design_fab_stroke_end_outer_color));
        c1677c.m9537d(i6);
        c1677c.m9536c(colorStateList);
        return c1677c;
    }

    /* renamed from: k0 */
    C2365h m9605k0() {
        return new a((C2370m) C0622h.m3361f(this.f7843a));
    }

    @Override // com.google.android.material.floatingactionbutton.C1678d
    /* renamed from: m */
    public float mo9586m() {
        return this.f7865w.getElevation();
    }

    @Override // com.google.android.material.floatingactionbutton.C1678d
    /* renamed from: r */
    void mo9590r(Rect rect) {
        if (this.f7866x.mo7580c()) {
            super.mo9590r(rect);
        } else {
            int sizeDimension = !m9576a0() ? (this.f7853k - this.f7865w.getSizeDimension()) / 2 : 0;
            rect.set(sizeDimension, sizeDimension, sizeDimension, sizeDimension);
        }
    }

    @Override // com.google.android.material.floatingactionbutton.C1678d
    /* renamed from: w */
    void mo9595w(ColorStateList colorStateList, PorterDuff.Mode mode, ColorStateList colorStateList2, int i6) {
        Drawable drawable;
        C2365h m9605k0 = m9605k0();
        this.f7844b = m9605k0;
        m9605k0.setTintList(colorStateList);
        if (mode != null) {
            this.f7844b.setTintMode(mode);
        }
        this.f7844b.m12776Q(this.f7865w.getContext());
        if (i6 > 0) {
            this.f7846d = m9604h0(i6, colorStateList);
            drawable = new LayerDrawable(new Drawable[]{(Drawable) C0622h.m3361f(this.f7846d), (Drawable) C0622h.m3361f(this.f7844b)});
        } else {
            this.f7846d = null;
            drawable = this.f7844b;
        }
        RippleDrawable rippleDrawable = new RippleDrawable(C1343b.m7460e(colorStateList2), drawable, null);
        this.f7845c = rippleDrawable;
        this.f7847e = rippleDrawable;
    }

    @Override // com.google.android.material.floatingactionbutton.C1678d
    /* renamed from: z */
    void mo9598z() {
    }
}
