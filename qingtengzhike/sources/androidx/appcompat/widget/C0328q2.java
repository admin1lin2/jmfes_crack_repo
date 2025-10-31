package androidx.appcompat.widget;

import android.os.Build;
import android.view.View;

/* renamed from: androidx.appcompat.widget.q2 */
/* loaded from: classes.dex */
public class C0328q2 {

    /* renamed from: androidx.appcompat.widget.q2$a */
    static class a {
        /* renamed from: a */
        static void m1424a(View view, CharSequence charSequence) {
            view.setTooltipText(charSequence);
        }
    }

    /* renamed from: a */
    public static void m1423a(View view, CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 26) {
            a.m1424a(view, charSequence);
        } else {
            ViewOnLongClickListenerC0340t2.m1454h(view, charSequence);
        }
    }
}
