package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import androidx.core.graphics.C0525a;
import p014c.C1367j;

/* renamed from: androidx.appcompat.widget.h2 */
/* loaded from: classes.dex */
public class C0292h2 {

    /* renamed from: a */
    private static final ThreadLocal<TypedValue> f1432a = new ThreadLocal<>();

    /* renamed from: b */
    static final int[] f1433b = {-16842910};

    /* renamed from: c */
    static final int[] f1434c = {R.attr.state_focused};

    /* renamed from: d */
    static final int[] f1435d = {R.attr.state_activated};

    /* renamed from: e */
    static final int[] f1436e = {R.attr.state_pressed};

    /* renamed from: f */
    static final int[] f1437f = {R.attr.state_checked};

    /* renamed from: g */
    static final int[] f1438g = {R.attr.state_selected};

    /* renamed from: h */
    static final int[] f1439h = {-16842919, -16842908};

    /* renamed from: i */
    static final int[] f1440i = new int[0];

    /* renamed from: j */
    private static final int[] f1441j = new int[1];

    /* renamed from: a */
    public static void m1272a(View view, Context context) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(C1367j.AppCompatTheme);
        try {
            if (!obtainStyledAttributes.hasValue(C1367j.AppCompatTheme_windowActionBar)) {
                Log.e("ThemeUtils", "View " + view.getClass() + " is an AppCompat widget that can only be used with a Theme.AppCompat theme (or descendant).");
            }
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    /* renamed from: b */
    public static int m1273b(Context context, int i6) {
        ColorStateList m1276e = m1276e(context, i6);
        if (m1276e != null && m1276e.isStateful()) {
            return m1276e.getColorForState(f1433b, m1276e.getDefaultColor());
        }
        TypedValue m1277f = m1277f();
        context.getTheme().resolveAttribute(R.attr.disabledAlpha, m1277f, true);
        return m1275d(context, i6, m1277f.getFloat());
    }

    /* renamed from: c */
    public static int m1274c(Context context, int i6) {
        int[] iArr = f1441j;
        iArr[0] = i6;
        C0312m2 m1331u = C0312m2.m1331u(context, null, iArr);
        try {
            return m1331u.m1334b(0, 0);
        } finally {
            m1331u.m1352w();
        }
    }

    /* renamed from: d */
    static int m1275d(Context context, int i6, float f6) {
        return C0525a.m3059k(m1274c(context, i6), Math.round(Color.alpha(r0) * f6));
    }

    /* renamed from: e */
    public static ColorStateList m1276e(Context context, int i6) {
        int[] iArr = f1441j;
        iArr[0] = i6;
        C0312m2 m1331u = C0312m2.m1331u(context, null, iArr);
        try {
            return m1331u.m1335c(0);
        } finally {
            m1331u.m1352w();
        }
    }

    /* renamed from: f */
    private static TypedValue m1277f() {
        ThreadLocal<TypedValue> threadLocal = f1432a;
        TypedValue typedValue = threadLocal.get();
        if (typedValue != null) {
            return typedValue;
        }
        TypedValue typedValue2 = new TypedValue();
        threadLocal.set(typedValue2);
        return typedValue2;
    }
}
