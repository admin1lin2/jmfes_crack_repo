package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.method.KeyListener;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.AutoCompleteTextView;
import androidx.core.widget.C0828t;
import androidx.core.widget.InterfaceC0816h0;
import p014c.C1358a;
import p022d.C2348a;

/* loaded from: classes.dex */
public class AppCompatAutoCompleteTextView extends AutoCompleteTextView implements InterfaceC0816h0 {

    /* renamed from: h */
    private static final int[] f994h = {R.attr.popupBackground};

    /* renamed from: c */
    private final C0273d f995c;

    /* renamed from: f */
    private final C0318o0 f996f;

    /* renamed from: g */
    private final C0289h f997g;

    public AppCompatAutoCompleteTextView(Context context) {
        this(context, null);
    }

    public AppCompatAutoCompleteTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C1358a.autoCompleteTextViewStyle);
    }

    public AppCompatAutoCompleteTextView(Context context, AttributeSet attributeSet, int i6) {
        super(C0300j2.m1290b(context), attributeSet, i6);
        C0292h2.m1272a(this, getContext());
        C0312m2 m1332v = C0312m2.m1332v(getContext(), attributeSet, f994h, i6, 0);
        if (m1332v.m1351s(0)) {
            setDropDownBackgroundDrawable(m1332v.m1339g(0));
        }
        m1332v.m1352w();
        C0273d c0273d = new C0273d(this);
        this.f995c = c0273d;
        c0273d.m1175e(attributeSet, i6);
        C0318o0 c0318o0 = new C0318o0(this);
        this.f996f = c0318o0;
        c0318o0.m1376m(attributeSet, i6);
        c0318o0.m1366b();
        C0289h c0289h = new C0289h(this);
        this.f997g = c0289h;
        c0289h.m1263c(attributeSet, i6);
        m901a(c0289h);
    }

    /* renamed from: a */
    void m901a(C0289h c0289h) {
        KeyListener keyListener = getKeyListener();
        if (c0289h.m1262b(keyListener)) {
            boolean isFocusable = super.isFocusable();
            boolean isClickable = super.isClickable();
            boolean isLongClickable = super.isLongClickable();
            int inputType = super.getInputType();
            KeyListener m1261a = c0289h.m1261a(keyListener);
            if (m1261a == keyListener) {
                return;
            }
            super.setKeyListener(m1261a);
            super.setRawInputType(inputType);
            super.setFocusable(isFocusable);
            super.setClickable(isClickable);
            super.setLongClickable(isLongClickable);
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        C0273d c0273d = this.f995c;
        if (c0273d != null) {
            c0273d.m1172b();
        }
        C0318o0 c0318o0 = this.f996f;
        if (c0318o0 != null) {
            c0318o0.m1366b();
        }
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return C0828t.m4284q(super.getCustomSelectionActionModeCallback());
    }

    public ColorStateList getSupportBackgroundTintList() {
        C0273d c0273d = this.f995c;
        if (c0273d != null) {
            return c0273d.m1173c();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C0273d c0273d = this.f995c;
        if (c0273d != null) {
            return c0273d.m1174d();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f996f.m1373j();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f996f.m1374k();
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        return this.f997g.m1264d(C0297j.m1286a(super.onCreateInputConnection(editorInfo), editorInfo, this), editorInfo);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C0273d c0273d = this.f995c;
        if (c0273d != null) {
            c0273d.m1176f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i6) {
        super.setBackgroundResource(i6);
        C0273d c0273d = this.f995c;
        if (c0273d != null) {
            c0273d.m1177g(i6);
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C0318o0 c0318o0 = this.f996f;
        if (c0318o0 != null) {
            c0318o0.m1379p();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C0318o0 c0318o0 = this.f996f;
        if (c0318o0 != null) {
            c0318o0.m1379p();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(C0828t.m4285r(this, callback));
    }

    @Override // android.widget.AutoCompleteTextView
    public void setDropDownBackgroundResource(int i6) {
        setDropDownBackgroundDrawable(C2348a.m12578b(getContext(), i6));
    }

    public void setEmojiCompatEnabled(boolean z5) {
        this.f997g.m1265e(z5);
    }

    @Override // android.widget.TextView
    public void setKeyListener(KeyListener keyListener) {
        super.setKeyListener(this.f997g.m1261a(keyListener));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C0273d c0273d = this.f995c;
        if (c0273d != null) {
            c0273d.m1179i(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C0273d c0273d = this.f995c;
        if (c0273d != null) {
            c0273d.m1180j(mode);
        }
    }

    @Override // androidx.core.widget.InterfaceC0816h0
    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        this.f996f.m1386w(colorStateList);
        this.f996f.m1366b();
    }

    @Override // androidx.core.widget.InterfaceC0816h0
    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        this.f996f.m1387x(mode);
        this.f996f.m1366b();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i6) {
        super.setTextAppearance(context, i6);
        C0318o0 c0318o0 = this.f996f;
        if (c0318o0 != null) {
            c0318o0.m1380q(context, i6);
        }
    }
}
