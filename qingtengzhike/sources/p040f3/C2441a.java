package p040f3;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.appcompat.view.C0150d;
import p088m2.C2969c;

/* renamed from: f3.a */
/* loaded from: classes.dex */
public class C2441a {

    /* renamed from: a */
    private static final int[] f11825a = {R.attr.theme, C2969c.theme};

    /* renamed from: b */
    private static final int[] f11826b = {C2969c.materialThemeOverlay};

    /* renamed from: a */
    private static int m13269a(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f11825a);
        int resourceId = obtainStyledAttributes.getResourceId(0, 0);
        int resourceId2 = obtainStyledAttributes.getResourceId(1, 0);
        obtainStyledAttributes.recycle();
        return resourceId != 0 ? resourceId : resourceId2;
    }

    /* renamed from: b */
    private static int m13270b(Context context, AttributeSet attributeSet, int i6, int i7) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f11826b, i6, i7);
        int resourceId = obtainStyledAttributes.getResourceId(0, 0);
        obtainStyledAttributes.recycle();
        return resourceId;
    }

    /* renamed from: c */
    public static Context m13271c(Context context, AttributeSet attributeSet, int i6, int i7) {
        int m13270b = m13270b(context, attributeSet, i6, i7);
        boolean z5 = (context instanceof C0150d) && ((C0150d) context).m574c() == m13270b;
        if (m13270b == 0 || z5) {
            return context;
        }
        C0150d c0150d = new C0150d(context, m13270b);
        int m13269a = m13269a(context, attributeSet);
        if (m13269a != 0) {
            c0150d.getTheme().applyStyle(m13269a, true);
        }
        return c0150d;
    }
}
