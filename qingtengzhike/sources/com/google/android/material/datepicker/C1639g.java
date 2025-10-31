package com.google.android.material.datepicker;

import android.view.View;
import android.widget.EditText;
import com.google.android.material.internal.C1698e0;

/* renamed from: com.google.android.material.datepicker.g */
/* loaded from: classes.dex */
public final /* synthetic */ class C1639g<S> {
    /* renamed from: a */
    public static /* synthetic */ void m9334a(EditText[] editTextArr, View view, boolean z5) {
        for (EditText editText : editTextArr) {
            if (editText.hasFocus()) {
                return;
            }
        }
        C1698e0.m9804l(view);
    }

    /* renamed from: b */
    public static void m9335b(final EditText... editTextArr) {
        if (editTextArr.length == 0) {
            return;
        }
        View.OnFocusChangeListener onFocusChangeListener = new View.OnFocusChangeListener() { // from class: com.google.android.material.datepicker.f
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z5) {
                C1639g.m9334a(editTextArr, view, z5);
            }
        };
        for (EditText editText : editTextArr) {
            editText.setOnFocusChangeListener(onFocusChangeListener);
        }
        C1698e0.m9809q(editTextArr[0]);
    }
}
