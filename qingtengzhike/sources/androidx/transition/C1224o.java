package androidx.transition;

import android.view.ViewGroup;
import p132t0.C3339e;

/* renamed from: androidx.transition.o */
/* loaded from: classes.dex */
public class C1224o {

    /* renamed from: a */
    private ViewGroup f5570a;

    /* renamed from: b */
    private Runnable f5571b;

    /* renamed from: b */
    public static C1224o m7009b(ViewGroup viewGroup) {
        return (C1224o) viewGroup.getTag(C3339e.transition_current_scene);
    }

    /* renamed from: c */
    static void m7010c(ViewGroup viewGroup, C1224o c1224o) {
        viewGroup.setTag(C3339e.transition_current_scene, c1224o);
    }

    /* renamed from: a */
    public void m7011a() {
        Runnable runnable;
        if (m7009b(this.f5570a) != this || (runnable = this.f5571b) == null) {
            return;
        }
        runnable.run();
    }
}
