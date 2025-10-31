package androidx.navigation;

import android.app.Activity;
import android.view.View;
import androidx.core.app.C0475b;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.C2706h;
import kotlin.sequences.InterfaceC2720g;
import kotlin.sequences.SequencesKt__SequencesKt;
import kotlin.sequences.SequencesKt___SequencesKt;
import p097n4.InterfaceC3031l;

/* loaded from: classes.dex */
public final class Navigation {

    /* renamed from: a */
    public static final Navigation f4620a = new Navigation();

    private Navigation() {
    }

    /* renamed from: b */
    public static final NavController m5604b(Activity activity, int i6) {
        C2706h.m14205f(activity, "activity");
        View m2820q = C0475b.m2820q(activity, i6);
        C2706h.m14204e(m2820q, "requireViewById<View>(activity, viewId)");
        NavController m5606d = f4620a.m5606d(m2820q);
        if (m5606d != null) {
            return m5606d;
        }
        throw new IllegalStateException("Activity " + activity + " does not have a NavController set on " + i6);
    }

    /* renamed from: c */
    public static final NavController m5605c(View view) {
        C2706h.m14205f(view, "view");
        NavController m5606d = f4620a.m5606d(view);
        if (m5606d != null) {
            return m5606d;
        }
        throw new IllegalStateException("View " + view + " does not have a NavController set");
    }

    /* renamed from: d */
    private final NavController m5606d(View view) {
        InterfaceC2720g m14246e;
        InterfaceC2720g m14258q;
        Object m14252k;
        m14246e = SequencesKt__SequencesKt.m14246e(view, new InterfaceC3031l<View, View>() { // from class: androidx.navigation.Navigation$findViewNavController$1
            @Override // p097n4.InterfaceC3031l
            public final View invoke(View it) {
                C2706h.m14205f(it, "it");
                Object parent = it.getParent();
                if (parent instanceof View) {
                    return (View) parent;
                }
                return null;
            }
        });
        m14258q = SequencesKt___SequencesKt.m14258q(m14246e, new InterfaceC3031l<View, NavController>() { // from class: androidx.navigation.Navigation$findViewNavController$2
            @Override // p097n4.InterfaceC3031l
            public final NavController invoke(View it) {
                NavController m5607e;
                C2706h.m14205f(it, "it");
                m5607e = Navigation.f4620a.m5607e(it);
                return m5607e;
            }
        });
        m14252k = SequencesKt___SequencesKt.m14252k(m14258q);
        return (NavController) m14252k;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public final NavController m5607e(View view) {
        Object tag = view.getTag(C1074s.nav_controller_view_tag);
        if (tag instanceof WeakReference) {
            tag = ((WeakReference) tag).get();
        } else if (!(tag instanceof NavController)) {
            return null;
        }
        return (NavController) tag;
    }

    /* renamed from: f */
    public static final void m5608f(View view, NavController navController) {
        C2706h.m14205f(view, "view");
        view.setTag(C1074s.nav_controller_view_tag, navController);
    }
}
