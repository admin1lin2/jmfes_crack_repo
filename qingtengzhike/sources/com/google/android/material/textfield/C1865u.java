package com.google.android.material.textfield;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import android.widget.ImageView;
import androidx.core.graphics.drawable.C0537a;
import androidx.core.view.C0664b1;
import com.google.android.material.internal.C1698e0;
import com.google.android.material.internal.CheckableImageButton;
import java.util.Arrays;
import p011b3.C1343b;

/* renamed from: com.google.android.material.textfield.u */
/* loaded from: classes.dex */
class C1865u {
    /* renamed from: a */
    static void m10827a(TextInputLayout textInputLayout, CheckableImageButton checkableImageButton, ColorStateList colorStateList, PorterDuff.Mode mode) {
        Drawable drawable = checkableImageButton.getDrawable();
        if (drawable != null) {
            drawable = C0537a.m3114r(drawable).mutate();
            if (colorStateList == null || !colorStateList.isStateful()) {
                C0537a.m3111o(drawable, colorStateList);
            } else {
                C0537a.m3111o(drawable, ColorStateList.valueOf(colorStateList.getColorForState(m10829c(textInputLayout, checkableImageButton), colorStateList.getDefaultColor())));
            }
            if (mode != null) {
                C0537a.m3112p(drawable, mode);
            }
        }
        if (checkableImageButton.getDrawable() != drawable) {
            checkableImageButton.setImageDrawable(drawable);
        }
    }

    /* renamed from: b */
    static ImageView.ScaleType m10828b(int i6) {
        return i6 != 0 ? i6 != 1 ? i6 != 2 ? i6 != 3 ? i6 != 5 ? i6 != 6 ? ImageView.ScaleType.CENTER : ImageView.ScaleType.CENTER_INSIDE : ImageView.ScaleType.CENTER_CROP : ImageView.ScaleType.FIT_END : ImageView.ScaleType.FIT_CENTER : ImageView.ScaleType.FIT_START : ImageView.ScaleType.FIT_XY;
    }

    /* renamed from: c */
    private static int[] m10829c(TextInputLayout textInputLayout, CheckableImageButton checkableImageButton) {
        int[] drawableState = textInputLayout.getDrawableState();
        int[] drawableState2 = checkableImageButton.getDrawableState();
        int length = drawableState.length;
        int[] copyOf = Arrays.copyOf(drawableState, drawableState.length + drawableState2.length);
        System.arraycopy(drawableState2, 0, copyOf, length, drawableState2.length);
        return copyOf;
    }

    /* renamed from: d */
    static void m10830d(TextInputLayout textInputLayout, CheckableImageButton checkableImageButton, ColorStateList colorStateList) {
        Drawable drawable = checkableImageButton.getDrawable();
        if (checkableImageButton.getDrawable() == null || colorStateList == null || !colorStateList.isStateful()) {
            return;
        }
        int colorForState = colorStateList.getColorForState(m10829c(textInputLayout, checkableImageButton), colorStateList.getDefaultColor());
        Drawable mutate = C0537a.m3114r(drawable).mutate();
        C0537a.m3111o(mutate, ColorStateList.valueOf(colorForState));
        checkableImageButton.setImageDrawable(mutate);
    }

    /* renamed from: e */
    static void m10831e(CheckableImageButton checkableImageButton) {
        if (Build.VERSION.SDK_INT <= 22) {
            checkableImageButton.setBackground(C1343b.m7457b(checkableImageButton.getContext(), (int) C1698e0.m9797e(checkableImageButton.getContext(), 4)));
        }
    }

    /* renamed from: f */
    private static void m10832f(CheckableImageButton checkableImageButton, View.OnLongClickListener onLongClickListener) {
        boolean m3587T = C0664b1.m3587T(checkableImageButton);
        boolean z5 = onLongClickListener != null;
        boolean z6 = m3587T || z5;
        checkableImageButton.setFocusable(z6);
        checkableImageButton.setClickable(m3587T);
        checkableImageButton.setPressable(m3587T);
        checkableImageButton.setLongClickable(z5);
        C0664b1.m3560F0(checkableImageButton, z6 ? 1 : 2);
    }

    /* renamed from: g */
    static void m10833g(CheckableImageButton checkableImageButton, int i6) {
        checkableImageButton.setMinimumWidth(i6);
        checkableImageButton.setMinimumHeight(i6);
    }

    /* renamed from: h */
    static void m10834h(CheckableImageButton checkableImageButton, View.OnClickListener onClickListener, View.OnLongClickListener onLongClickListener) {
        checkableImageButton.setOnClickListener(onClickListener);
        m10832f(checkableImageButton, onLongClickListener);
    }

    /* renamed from: i */
    static void m10835i(CheckableImageButton checkableImageButton, View.OnLongClickListener onLongClickListener) {
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        m10832f(checkableImageButton, onLongClickListener);
    }

    /* renamed from: j */
    static void m10836j(CheckableImageButton checkableImageButton, ImageView.ScaleType scaleType) {
        checkableImageButton.setScaleType(scaleType);
    }
}
