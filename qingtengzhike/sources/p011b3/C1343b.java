package p011b3;

import android.R;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.util.Log;
import android.util.StateSet;
import androidx.core.graphics.C0525a;
import p088m2.C2969c;
import p128s2.C3322a;

/* renamed from: b3.b */
/* loaded from: classes.dex */
public class C1343b {

    /* renamed from: a */
    public static final boolean f6035a = true;

    /* renamed from: b */
    private static final int[] f6036b = {R.attr.state_pressed};

    /* renamed from: c */
    private static final int[] f6037c = {R.attr.state_hovered, R.attr.state_focused};

    /* renamed from: d */
    private static final int[] f6038d = {R.attr.state_focused};

    /* renamed from: e */
    private static final int[] f6039e = {R.attr.state_hovered};

    /* renamed from: f */
    private static final int[] f6040f = {R.attr.state_selected, R.attr.state_pressed};

    /* renamed from: g */
    private static final int[] f6041g = {R.attr.state_selected, R.attr.state_hovered, R.attr.state_focused};

    /* renamed from: h */
    private static final int[] f6042h = {R.attr.state_selected, R.attr.state_focused};

    /* renamed from: i */
    private static final int[] f6043i = {R.attr.state_selected, R.attr.state_hovered};

    /* renamed from: j */
    private static final int[] f6044j = {R.attr.state_selected};

    /* renamed from: k */
    private static final int[] f6045k = {R.attr.state_enabled, R.attr.state_pressed};

    /* renamed from: l */
    static final String f6046l = C1343b.class.getSimpleName();

    /* renamed from: b3.b$a */
    private static class a {
        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public static Drawable m7463b(Context context, int i6) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(-1);
            gradientDrawable.setShape(1);
            return new RippleDrawable(C3322a.m16671f(context, C2969c.colorControlHighlight, ColorStateList.valueOf(0)), null, new InsetDrawable((Drawable) gradientDrawable, i6, i6, i6, i6));
        }
    }

    private C1343b() {
    }

    /* renamed from: a */
    public static ColorStateList m7456a(ColorStateList colorStateList) {
        if (f6035a) {
            int[] iArr = f6038d;
            return new ColorStateList(new int[][]{f6044j, iArr, StateSet.NOTHING}, new int[]{m7459d(colorStateList, f6040f), m7459d(colorStateList, iArr), m7459d(colorStateList, f6036b)});
        }
        int[] iArr2 = f6040f;
        int[] iArr3 = f6041g;
        int[] iArr4 = f6042h;
        int[] iArr5 = f6043i;
        int[] iArr6 = f6036b;
        int[] iArr7 = f6037c;
        int[] iArr8 = f6038d;
        int[] iArr9 = f6039e;
        return new ColorStateList(new int[][]{iArr2, iArr3, iArr4, iArr5, f6044j, iArr6, iArr7, iArr8, iArr9, StateSet.NOTHING}, new int[]{m7459d(colorStateList, iArr2), m7459d(colorStateList, iArr3), m7459d(colorStateList, iArr4), m7459d(colorStateList, iArr5), 0, m7459d(colorStateList, iArr6), m7459d(colorStateList, iArr7), m7459d(colorStateList, iArr8), m7459d(colorStateList, iArr9), 0});
    }

    /* renamed from: b */
    public static Drawable m7457b(Context context, int i6) {
        return a.m7463b(context, i6);
    }

    @TargetApi(21)
    /* renamed from: c */
    private static int m7458c(int i6) {
        return C0525a.m3059k(i6, Math.min(Color.alpha(i6) * 2, 255));
    }

    /* renamed from: d */
    private static int m7459d(ColorStateList colorStateList, int[] iArr) {
        int colorForState = colorStateList != null ? colorStateList.getColorForState(iArr, colorStateList.getDefaultColor()) : 0;
        return f6035a ? m7458c(colorForState) : colorForState;
    }

    /* renamed from: e */
    public static ColorStateList m7460e(ColorStateList colorStateList) {
        if (colorStateList == null) {
            return ColorStateList.valueOf(0);
        }
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 22 && i6 <= 27 && Color.alpha(colorStateList.getDefaultColor()) == 0 && Color.alpha(colorStateList.getColorForState(f6045k, 0)) != 0) {
            Log.w(f6046l, "Use a non-transparent color for the default color as it will be used to finish ripple animations.");
        }
        return colorStateList;
    }

    /* renamed from: f */
    public static boolean m7461f(int[] iArr) {
        boolean z5 = false;
        boolean z6 = false;
        for (int i6 : iArr) {
            if (i6 == 16842910) {
                z5 = true;
            } else if (i6 == 16842908 || i6 == 16842919 || i6 == 16843623) {
                z6 = true;
            }
        }
        return z5 && z6;
    }
}
