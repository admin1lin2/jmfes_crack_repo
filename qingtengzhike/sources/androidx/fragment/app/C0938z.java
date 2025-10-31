package androidx.fragment.app;

import android.view.View;
import androidx.transition.C1206d;
import java.util.ArrayList;
import p071k.C2607a;

/* renamed from: androidx.fragment.app.z */
/* loaded from: classes.dex */
class C0938z {

    /* renamed from: a */
    static final AbstractC0909b0 f4166a = new C0907a0();

    /* renamed from: b */
    static final AbstractC0909b0 f4167b = m5104b();

    /* renamed from: a */
    static void m5103a(Fragment fragment, Fragment fragment2, boolean z5, C2607a<String, View> c2607a, boolean z6) {
        if (z5) {
            fragment2.m4655u();
        } else {
            fragment.m4655u();
        }
    }

    /* renamed from: b */
    private static AbstractC0909b0 m5104b() {
        try {
            return (AbstractC0909b0) C1206d.class.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: c */
    static void m5105c(C2607a<String, String> c2607a, C2607a<String, View> c2607a2) {
        for (int size = c2607a.size() - 1; size >= 0; size--) {
            if (!c2607a2.containsKey(c2607a.m13886m(size))) {
                c2607a.mo13884k(size);
            }
        }
    }

    /* renamed from: d */
    static void m5106d(ArrayList<View> arrayList, int i6) {
        if (arrayList == null) {
            return;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            arrayList.get(size).setVisibility(i6);
        }
    }

    /* renamed from: e */
    static boolean m5107e() {
        return (f4166a == null && f4167b == null) ? false : true;
    }
}
