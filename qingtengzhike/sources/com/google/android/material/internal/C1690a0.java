package com.google.android.material.internal;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import androidx.appcompat.widget.C0312m2;
import p004a3.C0012b;
import p088m2.C2969c;
import p088m2.C2979m;

/* renamed from: com.google.android.material.internal.a0 */
/* loaded from: classes.dex */
public final class C1690a0 {

    /* renamed from: a */
    private static final int[] f7982a = {C2969c.colorPrimary};

    /* renamed from: b */
    private static final int[] f7983b = {C2969c.colorPrimaryVariant};

    /* renamed from: a */
    public static void m9670a(Context context) {
        m9674e(context, f7982a, "Theme.AppCompat");
    }

    /* renamed from: b */
    private static void m9671b(Context context, AttributeSet attributeSet, int i6, int i7) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C2979m.ThemeEnforcement, i6, i7);
        boolean z5 = obtainStyledAttributes.getBoolean(C2979m.ThemeEnforcement_enforceMaterialTheme, false);
        obtainStyledAttributes.recycle();
        if (z5) {
            TypedValue typedValue = new TypedValue();
            if (!context.getTheme().resolveAttribute(C2969c.isMaterialTheme, typedValue, true) || (typedValue.type == 18 && typedValue.data == 0)) {
                m9672c(context);
            }
        }
        m9670a(context);
    }

    /* renamed from: c */
    public static void m9672c(Context context) {
        m9674e(context, f7983b, "Theme.MaterialComponents");
    }

    /* renamed from: d */
    private static void m9673d(Context context, AttributeSet attributeSet, int[] iArr, int i6, int i7, int... iArr2) {
        boolean z5;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C2979m.ThemeEnforcement, i6, i7);
        if (!obtainStyledAttributes.getBoolean(C2979m.ThemeEnforcement_enforceTextAppearance, false)) {
            obtainStyledAttributes.recycle();
            return;
        }
        if (iArr2 == null || iArr2.length == 0) {
            z5 = obtainStyledAttributes.getResourceId(C2979m.ThemeEnforcement_android_textAppearance, -1) != -1;
        } else {
            z5 = m9675f(context, attributeSet, iArr, i6, i7, iArr2);
        }
        obtainStyledAttributes.recycle();
        if (!z5) {
            throw new IllegalArgumentException("This component requires that you specify a valid TextAppearance attribute. Update your app theme to inherit from Theme.MaterialComponents (or a descendant).");
        }
    }

    /* renamed from: e */
    private static void m9674e(Context context, int[] iArr, String str) {
        if (m9677h(context, iArr)) {
            return;
        }
        throw new IllegalArgumentException("The style on this component requires your app theme to be " + str + " (or a descendant).");
    }

    /* renamed from: f */
    private static boolean m9675f(Context context, AttributeSet attributeSet, int[] iArr, int i6, int i7, int... iArr2) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i6, i7);
        for (int i8 : iArr2) {
            if (obtainStyledAttributes.getResourceId(i8, -1) == -1) {
                obtainStyledAttributes.recycle();
                return false;
            }
        }
        obtainStyledAttributes.recycle();
        return true;
    }

    /* renamed from: g */
    public static boolean m9676g(Context context) {
        return C0012b.m96b(context, C2969c.isMaterial3Theme, false);
    }

    /* renamed from: h */
    private static boolean m9677h(Context context, int[] iArr) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(iArr);
        for (int i6 = 0; i6 < iArr.length; i6++) {
            if (!obtainStyledAttributes.hasValue(i6)) {
                obtainStyledAttributes.recycle();
                return false;
            }
        }
        obtainStyledAttributes.recycle();
        return true;
    }

    /* renamed from: i */
    public static TypedArray m9678i(Context context, AttributeSet attributeSet, int[] iArr, int i6, int i7, int... iArr2) {
        m9671b(context, attributeSet, i6, i7);
        m9673d(context, attributeSet, iArr, i6, i7, iArr2);
        return context.obtainStyledAttributes(attributeSet, iArr, i6, i7);
    }

    /* renamed from: j */
    public static C0312m2 m9679j(Context context, AttributeSet attributeSet, int[] iArr, int i6, int i7, int... iArr2) {
        m9671b(context, attributeSet, i6, i7);
        m9673d(context, attributeSet, iArr, i6, i7, iArr2);
        return C0312m2.m1332v(context, attributeSet, iArr, i6, i7);
    }
}
