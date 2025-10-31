package com.google.android.material.textview;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import p004a3.C0012b;
import p004a3.C0014d;
import p040f3.C2441a;
import p088m2.C2969c;
import p088m2.C2979m;

/* loaded from: classes.dex */
public class MaterialTextView extends AppCompatTextView {
    public MaterialTextView(Context context) {
        this(context, null);
    }

    public MaterialTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.textViewStyle);
    }

    public MaterialTextView(Context context, AttributeSet attributeSet, int i6) {
        super(C2441a.m13271c(context, attributeSet, i6, 0), attributeSet, i6);
        m10917i(attributeSet, i6, 0);
    }

    /* renamed from: f */
    private void m10914f(Resources.Theme theme, int i6) {
        TypedArray obtainStyledAttributes = theme.obtainStyledAttributes(i6, C2979m.MaterialTextAppearance);
        int m10918j = m10918j(getContext(), obtainStyledAttributes, C2979m.MaterialTextAppearance_android_lineHeight, C2979m.MaterialTextAppearance_lineHeight);
        obtainStyledAttributes.recycle();
        if (m10918j >= 0) {
            setLineHeight(m10918j);
        }
    }

    /* renamed from: g */
    private static boolean m10915g(Context context) {
        return C0012b.m96b(context, C2969c.textAppearanceLineHeightEnabled, true);
    }

    /* renamed from: h */
    private static int m10916h(Resources.Theme theme, AttributeSet attributeSet, int i6, int i7) {
        TypedArray obtainStyledAttributes = theme.obtainStyledAttributes(attributeSet, C2979m.MaterialTextView, i6, i7);
        int resourceId = obtainStyledAttributes.getResourceId(C2979m.MaterialTextView_android_textAppearance, -1);
        obtainStyledAttributes.recycle();
        return resourceId;
    }

    /* renamed from: i */
    private void m10917i(AttributeSet attributeSet, int i6, int i7) {
        int m10916h;
        Context context = getContext();
        if (m10915g(context)) {
            Resources.Theme theme = context.getTheme();
            if (m10919k(context, theme, attributeSet, i6, i7) || (m10916h = m10916h(theme, attributeSet, i6, i7)) == -1) {
                return;
            }
            m10914f(theme, m10916h);
        }
    }

    /* renamed from: j */
    private static int m10918j(Context context, TypedArray typedArray, int... iArr) {
        int i6 = -1;
        for (int i7 = 0; i7 < iArr.length && i6 < 0; i7++) {
            i6 = C0014d.m105d(context, typedArray, iArr[i7], -1);
        }
        return i6;
    }

    /* renamed from: k */
    private static boolean m10919k(Context context, Resources.Theme theme, AttributeSet attributeSet, int i6, int i7) {
        TypedArray obtainStyledAttributes = theme.obtainStyledAttributes(attributeSet, C2979m.MaterialTextView, i6, i7);
        int m10918j = m10918j(context, obtainStyledAttributes, C2979m.MaterialTextView_android_lineHeight, C2979m.MaterialTextView_lineHeight);
        obtainStyledAttributes.recycle();
        return m10918j != -1;
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView
    public void setTextAppearance(Context context, int i6) {
        super.setTextAppearance(context, i6);
        if (m10915g(context)) {
            m10914f(context.getTheme(), i6);
        }
    }
}
