package com.google.android.material.textfield;

import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.widget.EditText;
import p088m2.C2972f;
import p088m2.C2977k;

/* renamed from: com.google.android.material.textfield.y */
/* loaded from: classes.dex */
class C1869y extends AbstractC1864t {

    /* renamed from: e */
    private int f8953e;

    /* renamed from: f */
    private EditText f8954f;

    /* renamed from: g */
    private final View.OnClickListener f8955g;

    C1869y(C1863s c1863s, int i6) {
        super(c1863s);
        this.f8953e = C2972f.design_password_eye;
        this.f8955g = new View.OnClickListener() { // from class: com.google.android.material.textfield.x
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C1869y.this.m10885y(view);
            }
        };
        if (i6 != 0) {
            this.f8953e = i6;
        }
    }

    /* renamed from: w */
    private boolean m10883w() {
        EditText editText = this.f8954f;
        return editText != null && (editText.getTransformationMethod() instanceof PasswordTransformationMethod);
    }

    /* renamed from: x */
    private static boolean m10884x(EditText editText) {
        return editText != null && (editText.getInputType() == 16 || editText.getInputType() == 128 || editText.getInputType() == 144 || editText.getInputType() == 224);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: y */
    public /* synthetic */ void m10885y(View view) {
        EditText editText;
        PasswordTransformationMethod passwordTransformationMethod;
        EditText editText2 = this.f8954f;
        if (editText2 == null) {
            return;
        }
        int selectionEnd = editText2.getSelectionEnd();
        if (m10883w()) {
            editText = this.f8954f;
            passwordTransformationMethod = null;
        } else {
            editText = this.f8954f;
            passwordTransformationMethod = PasswordTransformationMethod.getInstance();
        }
        editText.setTransformationMethod(passwordTransformationMethod);
        if (selectionEnd >= 0) {
            this.f8954f.setSelection(selectionEnd);
        }
        m10826r();
    }

    @Override // com.google.android.material.textfield.AbstractC1864t
    /* renamed from: b */
    void mo10825b(CharSequence charSequence, int i6, int i7, int i8) {
        m10826r();
    }

    @Override // com.google.android.material.textfield.AbstractC1864t
    /* renamed from: c */
    int mo10696c() {
        return C2977k.password_toggle_content_description;
    }

    @Override // com.google.android.material.textfield.AbstractC1864t
    /* renamed from: d */
    int mo10697d() {
        return this.f8953e;
    }

    @Override // com.google.android.material.textfield.AbstractC1864t
    /* renamed from: f */
    View.OnClickListener mo10699f() {
        return this.f8955g;
    }

    @Override // com.google.android.material.textfield.AbstractC1864t
    /* renamed from: l */
    boolean mo10740l() {
        return true;
    }

    @Override // com.google.android.material.textfield.AbstractC1864t
    /* renamed from: m */
    boolean mo10741m() {
        return !m10883w();
    }

    @Override // com.google.android.material.textfield.AbstractC1864t
    /* renamed from: n */
    void mo10701n(EditText editText) {
        this.f8954f = editText;
        m10826r();
    }

    @Override // com.google.android.material.textfield.AbstractC1864t
    /* renamed from: s */
    void mo10703s() {
        if (m10884x(this.f8954f)) {
            this.f8954f.setTransformationMethod(PasswordTransformationMethod.getInstance());
        }
    }

    @Override // com.google.android.material.textfield.AbstractC1864t
    /* renamed from: u */
    void mo10704u() {
        EditText editText = this.f8954f;
        if (editText != null) {
            editText.setTransformationMethod(PasswordTransformationMethod.getInstance());
        }
    }
}
