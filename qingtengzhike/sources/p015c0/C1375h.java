package p015c0;

import android.graphics.Rect;
import android.text.method.TransformationMethod;
import android.view.View;
import androidx.emoji2.text.C0852e;

/* renamed from: c0.h */
/* loaded from: classes.dex */
class C1375h implements TransformationMethod {

    /* renamed from: c */
    private final TransformationMethod f6109c;

    C1375h(TransformationMethod transformationMethod) {
        this.f6109c = transformationMethod;
    }

    /* renamed from: a */
    public TransformationMethod m7559a() {
        return this.f6109c;
    }

    @Override // android.text.method.TransformationMethod
    public CharSequence getTransformation(CharSequence charSequence, View view) {
        if (view.isInEditMode()) {
            return charSequence;
        }
        TransformationMethod transformationMethod = this.f6109c;
        if (transformationMethod != null) {
            charSequence = transformationMethod.getTransformation(charSequence, view);
        }
        return (charSequence == null || C0852e.m4429b().m4437d() != 1) ? charSequence : C0852e.m4429b().m4442o(charSequence);
    }

    @Override // android.text.method.TransformationMethod
    public void onFocusChanged(View view, CharSequence charSequence, boolean z5, int i6, Rect rect) {
        TransformationMethod transformationMethod = this.f6109c;
        if (transformationMethod != null) {
            transformationMethod.onFocusChanged(view, charSequence, z5, i6, rect);
        }
    }
}
