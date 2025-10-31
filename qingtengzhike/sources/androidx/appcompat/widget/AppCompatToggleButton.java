package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.ToggleButton;
import androidx.core.widget.InterfaceC0816h0;

/* loaded from: classes.dex */
public class AppCompatToggleButton extends ToggleButton implements InterfaceC0816h0 {

    /* renamed from: c */
    private final C0273d f1065c;

    /* renamed from: f */
    private final C0318o0 f1066f;

    /* renamed from: g */
    private C0293i f1067g;

    public AppCompatToggleButton(Context context) {
        this(context, null);
    }

    public AppCompatToggleButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.buttonStyleToggle);
    }

    public AppCompatToggleButton(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        C0292h2.m1272a(this, getContext());
        C0273d c0273d = new C0273d(this);
        this.f1065c = c0273d;
        c0273d.m1175e(attributeSet, i6);
        C0318o0 c0318o0 = new C0318o0(this);
        this.f1066f = c0318o0;
        c0318o0.m1376m(attributeSet, i6);
        getEmojiTextViewHelper().m1280c(attributeSet, i6);
    }

    private C0293i getEmojiTextViewHelper() {
        if (this.f1067g == null) {
            this.f1067g = new C0293i(this);
        }
        return this.f1067g;
    }

    @Override // android.widget.ToggleButton, android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        C0273d c0273d = this.f1065c;
        if (c0273d != null) {
            c0273d.m1172b();
        }
        C0318o0 c0318o0 = this.f1066f;
        if (c0318o0 != null) {
            c0318o0.m1366b();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        C0273d c0273d = this.f1065c;
        if (c0273d != null) {
            return c0273d.m1173c();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C0273d c0273d = this.f1065c;
        if (c0273d != null) {
            return c0273d.m1174d();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f1066f.m1373j();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f1066f.m1374k();
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z5) {
        super.setAllCaps(z5);
        getEmojiTextViewHelper().m1281d(z5);
    }

    @Override // android.widget.ToggleButton, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C0273d c0273d = this.f1065c;
        if (c0273d != null) {
            c0273d.m1176f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i6) {
        super.setBackgroundResource(i6);
        C0273d c0273d = this.f1065c;
        if (c0273d != null) {
            c0273d.m1177g(i6);
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C0318o0 c0318o0 = this.f1066f;
        if (c0318o0 != null) {
            c0318o0.m1379p();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C0318o0 c0318o0 = this.f1066f;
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
        C0273d c0273d = this.f1065c;
        if (c0273d != null) {
            c0273d.m1179i(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C0273d c0273d = this.f1065c;
        if (c0273d != null) {
            c0273d.m1180j(mode);
        }
    }

    @Override // androidx.core.widget.InterfaceC0816h0
    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        this.f1066f.m1386w(colorStateList);
        this.f1066f.m1366b();
    }

    @Override // androidx.core.widget.InterfaceC0816h0
    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        this.f1066f.m1387x(mode);
        this.f1066f.m1366b();
    }
}
