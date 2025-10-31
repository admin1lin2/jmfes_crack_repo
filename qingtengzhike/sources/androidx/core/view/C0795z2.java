package androidx.core.view;

import android.view.ViewGroup;

/* renamed from: androidx.core.view.z2 */
/* loaded from: classes.dex */
public final class C0795z2 {

    /* renamed from: androidx.core.view.z2$a */
    static class a {
        /* renamed from: a */
        static int m4119a(ViewGroup viewGroup) {
            return viewGroup.getLayoutMode();
        }

        /* renamed from: b */
        static void m4120b(ViewGroup viewGroup, int i6) {
            viewGroup.setLayoutMode(i6);
        }
    }

    /* renamed from: androidx.core.view.z2$b */
    static class b {
        /* renamed from: a */
        static int m4121a(ViewGroup viewGroup) {
            return viewGroup.getNestedScrollAxes();
        }

        /* renamed from: b */
        static boolean m4122b(ViewGroup viewGroup) {
            return viewGroup.isTransitionGroup();
        }

        /* renamed from: c */
        static void m4123c(ViewGroup viewGroup, boolean z5) {
            viewGroup.setTransitionGroup(z5);
        }
    }

    /* renamed from: a */
    public static int m4117a(ViewGroup viewGroup) {
        return a.m4119a(viewGroup);
    }

    /* renamed from: b */
    public static boolean m4118b(ViewGroup viewGroup) {
        return b.m4122b(viewGroup);
    }
}
