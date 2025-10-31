package com.google.android.material.internal;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageButton;

@SuppressLint({"AppCompatCustomView"})
/* loaded from: classes.dex */
public class VisibilityAwareImageButton extends ImageButton {

    /* renamed from: c */
    private int f7975c;

    public VisibilityAwareImageButton(Context context) {
        this(context, null);
    }

    public VisibilityAwareImageButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public VisibilityAwareImageButton(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        this.f7975c = getVisibility();
    }

    /* renamed from: b */
    public final void m9649b(int i6, boolean z5) {
        super.setVisibility(i6);
        if (z5) {
            this.f7975c = i6;
        }
    }

    public final int getUserSetVisibility() {
        return this.f7975c;
    }

    @Override // android.widget.ImageView, android.view.View
    public void setVisibility(int i6) {
        m9649b(i6, true);
    }
}
