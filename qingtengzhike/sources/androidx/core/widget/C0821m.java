package androidx.core.widget;

import android.widget.ListView;

/* renamed from: androidx.core.widget.m */
/* loaded from: classes.dex */
public final class C0821m {

    /* renamed from: androidx.core.widget.m$a */
    static class a {
        /* renamed from: a */
        static boolean m4253a(ListView listView, int i6) {
            return listView.canScrollList(i6);
        }

        /* renamed from: b */
        static void m4254b(ListView listView, int i6) {
            listView.scrollListBy(i6);
        }
    }

    /* renamed from: a */
    public static boolean m4251a(ListView listView, int i6) {
        return a.m4253a(listView, i6);
    }

    /* renamed from: b */
    public static void m4252b(ListView listView, int i6) {
        a.m4254b(listView, i6);
    }
}
