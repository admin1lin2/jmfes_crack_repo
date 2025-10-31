package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.CheckedTextView;
import androidx.core.widget.C0828t;
import androidx.core.widget.InterfaceC0816h0;
import p014c.C1358a;
import p022d.C2348a;

/* loaded from: classes.dex */
public class AppCompatCheckedTextView extends CheckedTextView implements InterfaceC0816h0 {

    /* renamed from: c */
    private final C0277e f1005c;

    /* renamed from: f */
    private final C0273d f1006f;

    /* renamed from: g */
    private final C0318o0 f1007g;

    /* renamed from: h */
    private C0293i f1008h;

    public AppCompatCheckedTextView(Context context) {
        this(context, null);
    }

    public AppCompatCheckedTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C1358a.checkedTextViewStyle);
    }

    public AppCompatCheckedTextView(Context context, AttributeSet attributeSet, int i6) {
        super(C0300j2.m1290b(context), attributeSet, i6);
        C0292h2.m1272a(this, getContext());
        C0318o0 c0318o0 = new C0318o0(this);
        this.f1007g = c0318o0;
        c0318o0.m1376m(attributeSet, i6);
        c0318o0.m1366b();
        C0273d c0273d = new C0273d(this);
        this.f1006f = c0273d;
        c0273d.m1175e(attributeSet, i6);
        C0277e c0277e = new C0277e(this);
        this.f1005c = c0277e;
        c0277e.m1187d(attributeSet, i6);
        getEmojiTextViewHelper().m1280c(attributeSet, i6);
    }

    private C0293i getEmojiTextViewHelper() {
        if (this.f1008h == null) {
            this.f1008h = new C0293i(this);
        }
        return this.f1008h;
    }

    @Override // android.widget.CheckedTextView, android.widget.TextView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        C0318o0 c0318o0 = this.f1007g;
        if (c0318o0 != null) {
            c0318o0.m1366b();
        }
        C0273d c0273d = this.f1006f;
        if (c0273d != null) {
            c0273d.m1172b();
        }
        C0277e c0277e = this.f1005c;
        if (c0277e != null) {
            c0277e.m1184a();
        }
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return C0828t.m4284q(super.getCustomSelectionActionModeCallback());
    }

    public ColorStateList getSupportBackgroundTintList() {
        C0273d c0273d = this.f1006f;
        if (c0273d != null) {
            return c0273d.m1173c();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C0273d c0273d = this.f1006f;
        if (c0273d != null) {
            return c0273d.m1174d();
        }
        return null;
    }

    public ColorStateList getSupportCheckMarkTintList() {
        C0277e c0277e = this.f1005c;
        if (c0277e != null) {
            return c0277e.m1185b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportCheckMarkTintMode() {
        C0277e c0277e = this.f1005c;
        if (c0277e != null) {
            return c0277e.m1186c();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f1007g.m1373j();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f1007g.m1374k();
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        return C0297j.m1286a(super.onCreateInputConnection(editorInfo), editorInfo, this);
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z5) {
        super.setAllCaps(z5);
        getEmojiTextViewHelper().m1281d(z5);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C0273d c0273d = this.f1006f;
        if (c0273d != null) {
            c0273d.m1176f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i6) {
        super.setBackgroundResource(i6);
        C0273d c0273d = this.f1006f;
        if (c0273d != null) {
            c0273d.m1177g(i6);
        }
    }

    @Override // android.widget.CheckedTextView
    public void setCheckMarkDrawable(int i6) {
        setCheckMarkDrawable(C2348a.m12578b(getContext(), i6));
    }

    @Override // android.widget.CheckedTextView
    public void setCheckMarkDrawable(Drawable drawable) {
        super.setCheckMarkDrawable(drawable);
        C0277e c0277e = this.f1005c;
        if (c0277e != null) {
            c0277e.m1188e();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C0318o0 c0318o0 = this.f1007g;
        if (c0318o0 != null) {
            c0318o0.m1379p();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C0318o0 c0318o0 = this.f1007g;
        if (c0318o0 != null) {
            c0318o0.m1379p();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(C0828t.m4285r(this, callback));
    }

    public void setEmojiCompatEnabled(boolean z5) {
        getEmojiTextViewHelper().m1282e(z5);
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C0273d c0273d = this.f1006f;
        if (c0273d != null) {
            c0273d.m1179i(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C0273d c0273d = this.f1006f;
        if (c0273d != null) {
            c0273d.m1180j(mode);
        }
    }

    public void setSupportCheckMarkTintList(ColorStateList colorStateList) {
        C0277e c0277e = this.f1005c;
        if (c0277e != null) {
            c0277e.m1189f(colorStateList);
        }
    }

    public void setSupportCheckMarkTintMode(PorterDuff.Mode mode) {
        C0277e c0277e = this.f1005c;
        if (c0277e != null) {
            c0277e.m1190g(mode);
        }
    }

    @Override // androidx.core.widget.InterfaceC0816h0
    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        this.f1007g.m1386w(colorStateList);
        this.f1007g.m1366b();
    }

    @Override // androidx.core.widget.InterfaceC0816h0
    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        this.f1007g.m1387x(mode);
        this.f1007g.m1366b();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i6) {
        super.setTextAppearance(context, i6);
        C0318o0 c0318o0 = this.f1007g;
        if (c0318o0 != null) {
            c0318o0.m1380q(context, i6);
        }
    }
}
