package p164y2;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.util.TypedValue;
import android.view.animation.AnimationUtils;
import androidx.core.graphics.C0560f;
import androidx.core.view.animation.C0661a;
import p004a3.C0012b;

/* renamed from: y2.a */
/* loaded from: classes.dex */
public class C3488a {
    /* renamed from: a */
    private static float m17275a(String[] strArr, int i6) {
        float parseFloat = Float.parseFloat(strArr[i6]);
        if (parseFloat >= 0.0f && parseFloat <= 1.0f) {
            return parseFloat;
        }
        throw new IllegalArgumentException("Motion easing control point value must be between 0 and 1; instead got: " + parseFloat);
    }

    /* renamed from: b */
    private static String m17276b(String str, String str2) {
        return str.substring(str2.length() + 1, str.length() - 1);
    }

    /* renamed from: c */
    private static TimeInterpolator m17277c(String str) {
        if (!m17279e(str, "cubic-bezier")) {
            if (m17279e(str, "path")) {
                return C0661a.m3541b(C0560f.m3167e(m17276b(str, "path")));
            }
            throw new IllegalArgumentException("Invalid motion easing type: " + str);
        }
        String[] split = m17276b(str, "cubic-bezier").split(",");
        if (split.length == 4) {
            return C0661a.m3540a(m17275a(split, 0), m17275a(split, 1), m17275a(split, 2), m17275a(split, 3));
        }
        throw new IllegalArgumentException("Motion easing theme attribute must have 4 control points if using bezier curve format; instead got: " + split.length);
    }

    /* renamed from: d */
    private static boolean m17278d(String str) {
        return m17279e(str, "cubic-bezier") || m17279e(str, "path");
    }

    /* renamed from: e */
    private static boolean m17279e(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        sb.append(str2);
        sb.append("(");
        return str.startsWith(sb.toString()) && str.endsWith(")");
    }

    /* renamed from: f */
    public static int m17280f(Context context, int i6, int i7) {
        return C0012b.m97c(context, i6, i7);
    }

    /* renamed from: g */
    public static TimeInterpolator m17281g(Context context, int i6, TimeInterpolator timeInterpolator) {
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(i6, typedValue, true)) {
            return timeInterpolator;
        }
        if (typedValue.type != 3) {
            throw new IllegalArgumentException("Motion easing theme attribute must be an @interpolator resource for ?attr/motionEasing*Interpolator attributes or a string for ?attr/motionEasing* attributes.");
        }
        String valueOf = String.valueOf(typedValue.string);
        return m17278d(valueOf) ? m17277c(valueOf) : AnimationUtils.loadInterpolator(context, typedValue.resourceId);
    }
}
