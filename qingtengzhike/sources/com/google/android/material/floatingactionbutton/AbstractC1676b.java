package com.google.android.material.floatingactionbutton;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.util.Property;
import android.view.View;
import androidx.core.util.C0622h;
import java.util.ArrayList;
import java.util.List;
import p095n2.C3008b;
import p095n2.C3009c;
import p095n2.C3015i;

/* renamed from: com.google.android.material.floatingactionbutton.b */
/* loaded from: classes.dex */
abstract class AbstractC1676b implements InterfaceC1680f {

    /* renamed from: a */
    private final Context f7805a;

    /* renamed from: b */
    private final ExtendedFloatingActionButton f7806b;

    /* renamed from: c */
    private final ArrayList<Animator.AnimatorListener> f7807c = new ArrayList<>();

    /* renamed from: d */
    private final C1675a f7808d;

    /* renamed from: e */
    private C3015i f7809e;

    /* renamed from: f */
    private C3015i f7810f;

    /* renamed from: com.google.android.material.floatingactionbutton.b$a */
    class a extends Property<ExtendedFloatingActionButton, Float> {
        a(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(ExtendedFloatingActionButton extendedFloatingActionButton) {
            return Float.valueOf(C3008b.m15244a(0.0f, 1.0f, (Color.alpha(extendedFloatingActionButton.getCurrentTextColor()) / 255.0f) / Color.alpha(extendedFloatingActionButton.f7753K.getColorForState(extendedFloatingActionButton.getDrawableState(), AbstractC1676b.this.f7806b.f7753K.getDefaultColor()))));
        }

        @Override // android.util.Property
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(ExtendedFloatingActionButton extendedFloatingActionButton, Float f6) {
            int colorForState = extendedFloatingActionButton.f7753K.getColorForState(extendedFloatingActionButton.getDrawableState(), AbstractC1676b.this.f7806b.f7753K.getDefaultColor());
            ColorStateList valueOf = ColorStateList.valueOf(Color.argb((int) (C3008b.m15244a(0.0f, Color.alpha(colorForState) / 255.0f, f6.floatValue()) * 255.0f), Color.red(colorForState), Color.green(colorForState), Color.blue(colorForState)));
            if (f6.floatValue() == 1.0f) {
                extendedFloatingActionButton.m9462C(extendedFloatingActionButton.f7753K);
            } else {
                extendedFloatingActionButton.m9462C(valueOf);
            }
        }
    }

    AbstractC1676b(ExtendedFloatingActionButton extendedFloatingActionButton, C1675a c1675a) {
        this.f7806b = extendedFloatingActionButton;
        this.f7805a = extendedFloatingActionButton.getContext();
        this.f7808d = c1675a;
    }

    @Override // com.google.android.material.floatingactionbutton.InterfaceC1680f
    /* renamed from: a */
    public void mo9485a() {
        this.f7808d.m9524b();
    }

    @Override // com.google.android.material.floatingactionbutton.InterfaceC1680f
    /* renamed from: b */
    public void mo9491b() {
        this.f7808d.m9524b();
    }

    @Override // com.google.android.material.floatingactionbutton.InterfaceC1680f
    /* renamed from: d */
    public final void mo9527d(C3015i c3015i) {
        this.f7810f = c3015i;
    }

    @Override // com.google.android.material.floatingactionbutton.InterfaceC1680f
    /* renamed from: f */
    public C3015i mo9528f() {
        return this.f7810f;
    }

    @Override // com.google.android.material.floatingactionbutton.InterfaceC1680f
    /* renamed from: g */
    public AnimatorSet mo9488g() {
        return m9530l(m9531m());
    }

    @Override // com.google.android.material.floatingactionbutton.InterfaceC1680f
    /* renamed from: h */
    public final List<Animator.AnimatorListener> mo9529h() {
        return this.f7807c;
    }

    /* renamed from: l */
    AnimatorSet m9530l(C3015i c3015i) {
        ArrayList arrayList = new ArrayList();
        if (c3015i.m15265j("opacity")) {
            arrayList.add(c3015i.m15261f("opacity", this.f7806b, View.ALPHA));
        }
        if (c3015i.m15265j("scale")) {
            arrayList.add(c3015i.m15261f("scale", this.f7806b, View.SCALE_Y));
            arrayList.add(c3015i.m15261f("scale", this.f7806b, View.SCALE_X));
        }
        if (c3015i.m15265j("width")) {
            arrayList.add(c3015i.m15261f("width", this.f7806b, ExtendedFloatingActionButton.f7739P));
        }
        if (c3015i.m15265j("height")) {
            arrayList.add(c3015i.m15261f("height", this.f7806b, ExtendedFloatingActionButton.f7740Q));
        }
        if (c3015i.m15265j("paddingStart")) {
            arrayList.add(c3015i.m15261f("paddingStart", this.f7806b, ExtendedFloatingActionButton.f7741R));
        }
        if (c3015i.m15265j("paddingEnd")) {
            arrayList.add(c3015i.m15261f("paddingEnd", this.f7806b, ExtendedFloatingActionButton.f7742S));
        }
        if (c3015i.m15265j("labelOpacity")) {
            arrayList.add(c3015i.m15261f("labelOpacity", this.f7806b, new a(Float.class, "LABEL_OPACITY_PROPERTY")));
        }
        AnimatorSet animatorSet = new AnimatorSet();
        C3009c.m15247a(animatorSet, arrayList);
        return animatorSet;
    }

    /* renamed from: m */
    public final C3015i m9531m() {
        C3015i c3015i = this.f7810f;
        if (c3015i != null) {
            return c3015i;
        }
        if (this.f7809e == null) {
            this.f7809e = C3015i.m15259d(this.f7805a, mo9486c());
        }
        return (C3015i) C0622h.m3361f(this.f7809e);
    }

    @Override // com.google.android.material.floatingactionbutton.InterfaceC1680f
    public void onAnimationStart(Animator animator) {
        this.f7808d.m9525c(animator);
    }
}
