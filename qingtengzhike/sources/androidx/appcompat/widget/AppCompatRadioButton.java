package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.RadioButton;
import androidx.core.widget.InterfaceC0814g0;
import androidx.core.widget.InterfaceC0816h0;
import p014c.C1358a;
import p022d.C2348a;

/* loaded from: classes.dex */
public class AppCompatRadioButton extends RadioButton implements InterfaceC0814g0, InterfaceC0816h0 {

    /* renamed from: c */
    private final C0281f f1024c;

    /* renamed from: f */
    private final C0273d f1025f;

    /* renamed from: g */
    private final C0318o0 f1026g;

    /* renamed from: h */
    private C0293i f1027h;

    public AppCompatRadioButton(Context context) {
        this(context, null);
    }

    public AppCompatRadioButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C1358a.radioButtonStyle);
    }

    public AppCompatRadioButton(Context context, AttributeSet attributeSet, int i6) {
        super(C0300j2.m1290b(context), attributeSet, i6);
        C0292h2.m1272a(this, getContext());
        C0281f c0281f = new C0281f(this);
        this.f1024c = c0281f;
        c0281f.m1209e(attributeSet, i6);
        C0273d c0273d = new C0273d(this);
        this.f1025f = c0273d;
        c0273d.m1175e(attributeSet, i6);
        C0318o0 c0318o0 = new C0318o0(this);
        this.f1026g = c0318o0;
        c0318o0.m1376m(attributeSet, i6);
        getEmojiTextViewHelper().m1280c(attributeSet, i6);
    }

    private C0293i getEmojiTextViewHelper() {
        if (this.f1027h == null) {
            this.f1027h = new C0293i(this);
        }
        return this.f1027h;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        C0273d c0273d = this.f1025f;
        if (c0273d != null) {
            c0273d.m1172b();
        }
        C0318o0 c0318o0 = this.f1026g;
        if (c0318o0 != null) {
            c0318o0.m1366b();
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingLeft() {
        int compoundPaddingLeft = super.getCompoundPaddingLeft();
        C0281f c0281f = this.f1024c;
        return c0281f != null ? c0281f.m1206b(compoundPaddingLeft) : compoundPaddingLeft;
    }

    public ColorStateList getSupportBackgroundTintList() {
        C0273d c0273d = this.f1025f;
        if (c0273d != null) {
            return c0273d.m1173c();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C0273d c0273d = this.f1025f;
        if (c0273d != null) {
            return c0273d.m1174d();
        }
        return null;
    }

    @Override // androidx.core.widget.InterfaceC0814g0
    public ColorStateList getSupportButtonTintList() {
        C0281f c0281f = this.f1024c;
        if (c0281f != null) {
            return c0281f.m1207c();
        }
        return null;
    }

    public PorterDuff.Mode getSupportButtonTintMode() {
        C0281f c0281f = this.f1024c;
        if (c0281f != null) {
            return c0281f.m1208d();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f1026g.m1373j();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f1026g.m1374k();
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z5) {
        super.setAllCaps(z5);
        getEmojiTextViewHelper().m1281d(z5);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C0273d c0273d = this.f1025f;
        if (c0273d != null) {
            c0273d.m1176f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i6) {
        super.setBackgroundResource(i6);
        C0273d c0273d = this.f1025f;
        if (c0273d != null) {
            c0273d.m1177g(i6);
        }
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(int i6) {
        setButtonDrawable(C2348a.m12578b(getContext(), i6));
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(Drawable drawable) {
        super.setButtonDrawable(drawable);
        C0281f c0281f = this.f1024c;
        if (c0281f != null) {
            c0281f.m1210f();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C0318o0 c0318o0 = this.f1026g;
        if (c0318o0 != null) {
            c0318o0.m1379p();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C0318o0 c0318o0 = this.f1026g;
        if (c0318o0 != null) {
            c0318o0.m1379p();
        }
    }

    public void setEmojiCompatEnabled(boolean z5) {
        getEmojiTextViewHelper().m1282e(z5);
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().m1278a(inputFilterArr));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C0273d c0273d = this.f1025f;
        if (c0273d != null) {
            c0273d.m1179i(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C0273d c0273d = this.f1025f;
        if (c0273d != null) {
            c0273d.m1180j(mode);
        }
    }

    @Override // androidx.core.widget.InterfaceC0814g0
    public void setSupportButtonTintList(ColorStateList colorStateList) {
        C0281f c0281f = this.f1024c;
        if (c0281f != null) {
            c0281f.m1211g(colorStateList);
        }
    }

    @Override // androidx.core.widget.InterfaceC0814g0
    public void setSupportButtonTintMode(PorterDuff.Mode mode) {
        C0281f c0281f = this.f1024c;
        if (c0281f != null) {
            c0281f.m1212h(mode);
        }
    }

    @Override // androidx.core.widget.InterfaceC0816h0
    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        this.f1026g.m1386w(colorStateList);
        this.f1026g.m1366b();
    }

    @Override // androidx.core.widget.InterfaceC0816h0
    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        this.f1026g.m1387x(mode);
        this.f1026g.m1366b();
    }
}
