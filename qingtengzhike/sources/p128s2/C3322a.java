package p128s2;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.util.TypedValue;
import android.view.View;
import androidx.core.content.C0502a;
import androidx.core.graphics.C0525a;
import p004a3.C0012b;

/* renamed from: s2.a */
/* loaded from: classes.dex */
public class C3322a {
    /* renamed from: a */
    public static int m16666a(int i6, int i7) {
        return C0525a.m3059k(i6, (Color.alpha(i6) * i7) / 255);
    }

    /* renamed from: b */
    public static int m16667b(Context context, int i6, int i7) {
        TypedValue m95a = C0012b.m95a(context, i6);
        return m95a != null ? m16677l(context, m95a) : i7;
    }

    /* renamed from: c */
    public static int m16668c(Context context, int i6, String str) {
        return m16677l(context, C0012b.m99e(context, i6, str));
    }

    /* renamed from: d */
    public static int m16669d(View view, int i6) {
        return m16677l(view.getContext(), C0012b.m100f(view, i6));
    }

    /* renamed from: e */
    public static int m16670e(View view, int i6, int i7) {
        return m16667b(view.getContext(), i6, i7);
    }

    /* renamed from: f */
    public static ColorStateList m16671f(Context context, int i6, ColorStateList colorStateList) {
        TypedValue m95a = C0012b.m95a(context, i6);
        ColorStateList m16678m = m95a != null ? m16678m(context, m95a) : null;
        return m16678m == null ? colorStateList : m16678m;
    }

    /* renamed from: g */
    public static ColorStateList m16672g(Context context, int i6) {
        TypedValue m95a = C0012b.m95a(context, i6);
        if (m95a == null) {
            return null;
        }
        int i7 = m95a.resourceId;
        if (i7 != 0) {
            return C0502a.m2898c(context, i7);
        }
        int i8 = m95a.data;
        if (i8 != 0) {
            return ColorStateList.valueOf(i8);
        }
        return null;
    }

    /* renamed from: h */
    public static boolean m16673h(int i6) {
        return i6 != 0 && C0525a.m3052d(i6) > 0.5d;
    }

    /* renamed from: i */
    public static int m16674i(int i6, int i7) {
        return C0525a.m3055g(i7, i6);
    }

    /* renamed from: j */
    public static int m16675j(int i6, int i7, float f6) {
        return m16674i(i6, C0525a.m3059k(i7, Math.round(Color.alpha(i7) * f6)));
    }

    /* renamed from: k */
    public static int m16676k(View view, int i6, int i7, float f6) {
        return m16675j(m16669d(view, i6), m16669d(view, i7), f6);
    }

    /* renamed from: l */
    private static int m16677l(Context context, TypedValue typedValue) {
        int i6 = typedValue.resourceId;
        return i6 != 0 ? C0502a.m2897b(context, i6) : typedValue.data;
    }

    /* renamed from: m */
    private static ColorStateList m16678m(Context context, TypedValue typedValue) {
        int i6 = typedValue.resourceId;
        return i6 != 0 ? C0502a.m2898c(context, i6) : ColorStateList.valueOf(typedValue.data);
    }
}
