package p004a3;

import android.content.Context;
import android.util.TypedValue;
import android.view.View;

/* renamed from: a3.b */
/* loaded from: classes.dex */
public class C0012b {
    /* renamed from: a */
    public static TypedValue m95a(Context context, int i6) {
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(i6, typedValue, true)) {
            return typedValue;
        }
        return null;
    }

    /* renamed from: b */
    public static boolean m96b(Context context, int i6, boolean z5) {
        TypedValue m95a = m95a(context, i6);
        return (m95a == null || m95a.type != 18) ? z5 : m95a.data != 0;
    }

    /* renamed from: c */
    public static int m97c(Context context, int i6, int i7) {
        TypedValue m95a = m95a(context, i6);
        return (m95a == null || m95a.type != 16) ? i7 : m95a.data;
    }

    /* renamed from: d */
    public static int m98d(Context context, int i6, String str) {
        return m99e(context, i6, str).data;
    }

    /* renamed from: e */
    public static TypedValue m99e(Context context, int i6, String str) {
        TypedValue m95a = m95a(context, i6);
        if (m95a != null) {
            return m95a;
        }
        throw new IllegalArgumentException(String.format("%1$s requires a value for the %2$s attribute to be set in your app theme. You can either set the attribute in your theme or update your theme to inherit from Theme.MaterialComponents (or a descendant).", str, context.getResources().getResourceName(i6)));
    }

    /* renamed from: f */
    public static TypedValue m100f(View view, int i6) {
        return m99e(view.getContext(), i6, view.getClass().getCanonicalName());
    }
}
