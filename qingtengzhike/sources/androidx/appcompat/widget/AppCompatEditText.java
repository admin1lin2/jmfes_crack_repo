package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.Editable;
import android.text.method.KeyListener;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.DragEvent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.textclassifier.TextClassifier;
import android.widget.EditText;
import androidx.core.view.C0664b1;
import androidx.core.view.C0668c;
import androidx.core.view.InterfaceC0768u0;
import androidx.core.widget.C0812f0;
import androidx.core.widget.C0828t;
import androidx.core.widget.InterfaceC0816h0;
import p014c.C1358a;
import p149w.C3443d;
import p149w.C3445f;

/* loaded from: classes.dex */
public class AppCompatEditText extends EditText implements InterfaceC0768u0, InterfaceC0816h0 {

    /* renamed from: c */
    private final C0273d f1009c;

    /* renamed from: f */
    private final C0318o0 f1010f;

    /* renamed from: g */
    private final C0314n0 f1011g;

    /* renamed from: h */
    private final C0812f0 f1012h;

    /* renamed from: i */
    private final C0289h f1013i;

    public AppCompatEditText(Context context) {
        this(context, null);
    }

    public AppCompatEditText(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C1358a.editTextStyle);
    }

    public AppCompatEditText(Context context, AttributeSet attributeSet, int i6) {
        super(C0300j2.m1290b(context), attributeSet, i6);
        C0292h2.m1272a(this, getContext());
        C0273d c0273d = new C0273d(this);
        this.f1009c = c0273d;
        c0273d.m1175e(attributeSet, i6);
        C0318o0 c0318o0 = new C0318o0(this);
        this.f1010f = c0318o0;
        c0318o0.m1376m(attributeSet, i6);
        c0318o0.m1366b();
        this.f1011g = new C0314n0(this);
        this.f1012h = new C0812f0();
        C0289h c0289h = new C0289h(this);
        this.f1013i = c0289h;
        c0289h.m1263c(attributeSet, i6);
        m903b(c0289h);
    }

    @Override // androidx.core.view.InterfaceC0768u0
    /* renamed from: a */
    public C0668c mo902a(C0668c c0668c) {
        return this.f1012h.mo4057a(this, c0668c);
    }

    /* renamed from: b */
    void m903b(C0289h c0289h) {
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
        C0273d c0273d = this.f1009c;
        if (c0273d != null) {
            c0273d.m1172b();
        }
        C0318o0 c0318o0 = this.f1010f;
        if (c0318o0 != null) {
            c0318o0.m1366b();
        }
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return C0828t.m4284q(super.getCustomSelectionActionModeCallback());
    }

    public ColorStateList getSupportBackgroundTintList() {
        C0273d c0273d = this.f1009c;
        if (c0273d != null) {
            return c0273d.m1173c();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C0273d c0273d = this.f1009c;
        if (c0273d != null) {
            return c0273d.m1174d();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f1010f.m1373j();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f1010f.m1374k();
    }

    @Override // android.widget.EditText, android.widget.TextView
    public Editable getText() {
        return Build.VERSION.SDK_INT >= 28 ? super.getText() : super.getEditableText();
    }

    @Override // android.widget.TextView
    public TextClassifier getTextClassifier() {
        C0314n0 c0314n0;
        return (Build.VERSION.SDK_INT >= 28 || (c0314n0 = this.f1011g) == null) ? super.getTextClassifier() : c0314n0.m1354a();
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        String[] m3563H;
        InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
        this.f1010f.m1381r(this, onCreateInputConnection, editorInfo);
        InputConnection m1286a = C0297j.m1286a(onCreateInputConnection, editorInfo, this);
        if (m1286a != null && Build.VERSION.SDK_INT <= 30 && (m3563H = C0664b1.m3563H(this)) != null) {
            C3443d.m17024d(editorInfo, m3563H);
            m1286a = C3445f.m17033c(this, m1286a, editorInfo);
        }
        return this.f1013i.m1264d(m1286a, editorInfo);
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onDragEvent(DragEvent dragEvent) {
        if (C0286g0.m1233a(this, dragEvent)) {
            return true;
        }
        return super.onDragEvent(dragEvent);
    }

    @Override // android.widget.EditText, android.widget.TextView
    public boolean onTextContextMenuItem(int i6) {
        if (C0286g0.m1234b(this, i6)) {
            return true;
        }
        return super.onTextContextMenuItem(i6);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C0273d c0273d = this.f1009c;
        if (c0273d != null) {
            c0273d.m1176f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i6) {
        super.setBackgroundResource(i6);
        C0273d c0273d = this.f1009c;
        if (c0273d != null) {
            c0273d.m1177g(i6);
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C0318o0 c0318o0 = this.f1010f;
        if (c0318o0 != null) {
            c0318o0.m1379p();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C0318o0 c0318o0 = this.f1010f;
        if (c0318o0 != null) {
            c0318o0.m1379p();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(C0828t.m4285r(this, callback));
    }

    public void setEmojiCompatEnabled(boolean z5) {
        this.f1013i.m1265e(z5);
    }

    @Override // android.widget.TextView
    public void setKeyListener(KeyListener keyListener) {
        super.setKeyListener(this.f1013i.m1261a(keyListener));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C0273d c0273d = this.f1009c;
        if (c0273d != null) {
            c0273d.m1179i(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C0273d c0273d = this.f1009c;
        if (c0273d != null) {
            c0273d.m1180j(mode);
        }
    }

    @Override // androidx.core.widget.InterfaceC0816h0
    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        this.f1010f.m1386w(colorStateList);
        this.f1010f.m1366b();
    }

    @Override // androidx.core.widget.InterfaceC0816h0
    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        this.f1010f.m1387x(mode);
        this.f1010f.m1366b();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i6) {
        super.setTextAppearance(context, i6);
        C0318o0 c0318o0 = this.f1010f;
        if (c0318o0 != null) {
            c0318o0.m1380q(context, i6);
        }
    }

    @Override // android.widget.TextView
    public void setTextClassifier(TextClassifier textClassifier) {
        C0314n0 c0314n0;
        if (Build.VERSION.SDK_INT >= 28 || (c0314n0 = this.f1011g) == null) {
            super.setTextClassifier(textClassifier);
        } else {
            c0314n0.m1355b(textClassifier);
        }
    }
}
