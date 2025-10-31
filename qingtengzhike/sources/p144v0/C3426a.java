package p144v0;

import android.view.View;
import android.view.ViewGroup;

/* renamed from: v0.a */
/* loaded from: classes.dex */
public class C3426a {
    /* renamed from: a */
    public static <T extends View> T m16978a(View view, int i6) {
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            T t5 = (T) viewGroup.getChildAt(i7).findViewById(i6);
            if (t5 != null) {
                return t5;
            }
        }
        return null;
    }
}
