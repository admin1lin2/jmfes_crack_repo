package p004a3;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.TypedValue;
import androidx.appcompat.widget.C0312m2;
import p022d.C2348a;
import p088m2.C2979m;

/* renamed from: a3.d */
/* loaded from: classes.dex */
public class C0014d {
    /* renamed from: a */
    public static ColorStateList m102a(Context context, TypedArray typedArray, int i6) {
        int resourceId;
        ColorStateList m12577a;
        return (!typedArray.hasValue(i6) || (resourceId = typedArray.getResourceId(i6, 0)) == 0 || (m12577a = C2348a.m12577a(context, resourceId)) == null) ? typedArray.getColorStateList(i6) : m12577a;
    }

    /* renamed from: b */
    public static ColorStateList m103b(Context context, C0312m2 c0312m2, int i6) {
        int m1346n;
        ColorStateList m12577a;
        return (!c0312m2.m1351s(i6) || (m1346n = c0312m2.m1346n(i6, 0)) == 0 || (m12577a = C2348a.m12577a(context, m1346n)) == null) ? c0312m2.m1335c(i6) : m12577a;
    }

    /* renamed from: c */
    private static int m104c(TypedValue typedValue) {
        int complexUnit;
        if (Build.VERSION.SDK_INT < 22) {
            return (typedValue.data >> 0) & 15;
        }
        complexUnit = typedValue.getComplexUnit();
        return complexUnit;
    }

    /* renamed from: d */
    public static int m105d(Context context, TypedArray typedArray, int i6, int i7) {
        TypedValue typedValue = new TypedValue();
        if (!typedArray.getValue(i6, typedValue) || typedValue.type != 2) {
            return typedArray.getDimensionPixelSize(i6, i7);
        }
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{typedValue.data});
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(0, i7);
        obtainStyledAttributes.recycle();
        return dimensionPixelSize;
    }

    /* renamed from: e */
    public static Drawable m106e(Context context, TypedArray typedArray, int i6) {
        int resourceId;
        Drawable m12578b;
        return (!typedArray.hasValue(i6) || (resourceId = typedArray.getResourceId(i6, 0)) == 0 || (m12578b = C2348a.m12578b(context, resourceId)) == null) ? typedArray.getDrawable(i6) : m12578b;
    }

    /* renamed from: f */
    static int m107f(TypedArray typedArray, int i6, int i7) {
        return typedArray.hasValue(i6) ? i6 : i7;
    }

    /* renamed from: g */
    public static C0015e m108g(Context context, TypedArray typedArray, int i6) {
        int resourceId;
        if (!typedArray.hasValue(i6) || (resourceId = typedArray.getResourceId(i6, 0)) == 0) {
            return null;
        }
        return new C0015e(context, resourceId);
    }

    /* renamed from: h */
    public static int m109h(Context context, int i6, int i7) {
        if (i6 == 0) {
            return i7;
        }
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(i6, C2979m.TextAppearance);
        TypedValue typedValue = new TypedValue();
        boolean value = obtainStyledAttributes.getValue(C2979m.TextAppearance_android_textSize, typedValue);
        obtainStyledAttributes.recycle();
        return !value ? i7 : m104c(typedValue) == 2 ? Math.round(TypedValue.complexToFloat(typedValue.data) * context.getResources().getDisplayMetrics().density) : TypedValue.complexToDimensionPixelSize(typedValue.data, context.getResources().getDisplayMetrics());
    }

    /* renamed from: i */
    public static boolean m110i(Context context) {
        return context.getResources().getConfiguration().fontScale >= 1.3f;
    }

    /* renamed from: j */
    public static boolean m111j(Context context) {
        return context.getResources().getConfiguration().fontScale >= 2.0f;
    }
}
