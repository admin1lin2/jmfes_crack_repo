package com.google.android.material.textfield;

import android.content.Context;
import android.text.Editable;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.widget.EditText;
import androidx.core.view.accessibility.C0633c;
import androidx.core.view.accessibility.C0634c0;
import com.google.android.material.internal.CheckableImageButton;

/* renamed from: com.google.android.material.textfield.t */
/* loaded from: classes.dex */
abstract class AbstractC1864t {

    /* renamed from: a */
    final TextInputLayout f8914a;

    /* renamed from: b */
    final C1863s f8915b;

    /* renamed from: c */
    final Context f8916c;

    /* renamed from: d */
    final CheckableImageButton f8917d;

    AbstractC1864t(C1863s c1863s) {
        this.f8914a = c1863s.f8885c;
        this.f8915b = c1863s;
        this.f8916c = c1863s.getContext();
        this.f8917d = c1863s.m10813r();
    }

    /* renamed from: a */
    void mo10695a(Editable editable) {
    }

    /* renamed from: b */
    void mo10825b(CharSequence charSequence, int i6, int i7, int i8) {
    }

    /* renamed from: c */
    int mo10696c() {
        return 0;
    }

    /* renamed from: d */
    int mo10697d() {
        return 0;
    }

    /* renamed from: e */
    View.OnFocusChangeListener mo10698e() {
        return null;
    }

    /* renamed from: f */
    View.OnClickListener mo10699f() {
        return null;
    }

    /* renamed from: g */
    View.OnFocusChangeListener mo10700g() {
        return null;
    }

    /* renamed from: h */
    C0633c.b mo10736h() {
        return null;
    }

    /* renamed from: i */
    boolean mo10737i(int i6) {
        return true;
    }

    /* renamed from: j */
    boolean mo10738j() {
        return false;
    }

    /* renamed from: k */
    boolean mo10739k() {
        return false;
    }

    /* renamed from: l */
    boolean mo10740l() {
        return false;
    }

    /* renamed from: m */
    boolean mo10741m() {
        return false;
    }

    /* renamed from: n */
    void mo10701n(EditText editText) {
    }

    /* renamed from: o */
    void mo10742o(View view, C0634c0 c0634c0) {
    }

    /* renamed from: p */
    void mo10743p(View view, AccessibilityEvent accessibilityEvent) {
    }

    /* renamed from: q */
    void mo10702q(boolean z5) {
    }

    /* renamed from: r */
    final void m10826r() {
        this.f8915b.m10774K(false);
    }

    /* renamed from: s */
    void mo10703s() {
    }

    /* renamed from: t */
    boolean mo10744t() {
        return false;
    }

    /* renamed from: u */
    void mo10704u() {
    }
}
