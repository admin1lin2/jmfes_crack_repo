package androidx.navigation;

import android.os.Bundle;
import androidx.navigation.NavDestination;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.collections.C2670u;
import kotlin.jvm.internal.C2706h;
import kotlin.sequences.InterfaceC2720g;
import kotlin.sequences.SequencesKt___SequencesKt;
import p041f4.C2449h;
import p097n4.InterfaceC3031l;

/* loaded from: classes.dex */
public abstract class Navigator<D extends NavDestination> {

    /* renamed from: a */
    private AbstractC1072q f4621a;

    /* renamed from: b */
    private boolean f4622b;

    /* renamed from: androidx.navigation.Navigator$a */
    public interface InterfaceC1053a {
    }

    @Target({ElementType.TYPE, ElementType.ANNOTATION_TYPE})
    @Retention(RetentionPolicy.RUNTIME)
    /* renamed from: androidx.navigation.Navigator$b */
    public @interface InterfaceC1054b {
        String value();
    }

    /* renamed from: a */
    public abstract D mo5429a();

    /* renamed from: b */
    protected final AbstractC1072q m5609b() {
        AbstractC1072q abstractC1072q = this.f4621a;
        if (abstractC1072q != null) {
            return abstractC1072q;
        }
        throw new IllegalStateException("You cannot access the Navigator's state until the Navigator is attached".toString());
    }

    /* renamed from: c */
    public final boolean m5610c() {
        return this.f4622b;
    }

    /* renamed from: d */
    public NavDestination mo5430d(D destination, Bundle bundle, C1066k c1066k, InterfaceC1053a interfaceC1053a) {
        C2706h.m14205f(destination, "destination");
        return destination;
    }

    /* renamed from: e */
    public void mo5611e(List<NavBackStackEntry> entries, final C1066k c1066k, final InterfaceC1053a interfaceC1053a) {
        InterfaceC2720g m14140z;
        InterfaceC2720g m14257p;
        C2706h.m14205f(entries, "entries");
        m14140z = C2670u.m14140z(entries);
        m14257p = SequencesKt___SequencesKt.m14257p(m14140z, new InterfaceC3031l<NavBackStackEntry, NavBackStackEntry>(this) { // from class: androidx.navigation.Navigator$navigate$1
            final /* synthetic */ Navigator<D> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
                this.this$0 = this;
            }

            @Override // p097n4.InterfaceC3031l
            public final NavBackStackEntry invoke(NavBackStackEntry backStackEntry) {
                NavDestination mo5430d;
                C2706h.m14205f(backStackEntry, "backStackEntry");
                NavDestination m5452i = backStackEntry.m5452i();
                if (!(m5452i instanceof NavDestination)) {
                    m5452i = null;
                }
                if (m5452i != null && (mo5430d = this.this$0.mo5430d(m5452i, backStackEntry.m5451g(), c1066k, interfaceC1053a)) != null) {
                    return C2706h.m14200a(mo5430d, m5452i) ? backStackEntry : this.this$0.m5609b().mo5533a(mo5430d, mo5430d.m5569d(backStackEntry.m5451g()));
                }
                return null;
            }
        });
        Iterator it = SequencesKt___SequencesKt.m14251j(m14257p).iterator();
        while (it.hasNext()) {
            m5609b().mo5536h((NavBackStackEntry) it.next());
        }
    }

    /* renamed from: f */
    public void mo5612f(AbstractC1072q state) {
        C2706h.m14205f(state, "state");
        this.f4621a = state;
        this.f4622b = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: g */
    public void mo5613g(NavBackStackEntry backStackEntry) {
        C2706h.m14205f(backStackEntry, "backStackEntry");
        NavDestination m5452i = backStackEntry.m5452i();
        if (!(m5452i instanceof NavDestination)) {
            m5452i = null;
        }
        if (m5452i == null) {
            return;
        }
        mo5430d(m5452i, null, C1068m.m5683a(new InterfaceC3031l<C1067l, C2449h>() { // from class: androidx.navigation.Navigator$onLaunchSingleTop$1
            @Override // p097n4.InterfaceC3031l
            public /* bridge */ /* synthetic */ C2449h invoke(C1067l c1067l) {
                invoke2(c1067l);
                return C2449h.f11828a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(C1067l navOptions) {
                C2706h.m14205f(navOptions, "$this$navOptions");
                navOptions.m5681d(true);
            }
        }), null);
        m5609b().m5746f(backStackEntry);
    }

    /* renamed from: h */
    public void mo5614h(Bundle savedState) {
        C2706h.m14205f(savedState, "savedState");
    }

    /* renamed from: i */
    public Bundle mo5615i() {
        return null;
    }

    /* renamed from: j */
    public void mo5616j(NavBackStackEntry popUpTo, boolean z5) {
        C2706h.m14205f(popUpTo, "popUpTo");
        List<NavBackStackEntry> value = m5609b().m5743b().getValue();
        if (!value.contains(popUpTo)) {
            throw new IllegalStateException(("popBackStack was called with " + popUpTo + " which does not exist in back stack " + value).toString());
        }
        ListIterator<NavBackStackEntry> listIterator = value.listIterator(value.size());
        NavBackStackEntry navBackStackEntry = null;
        while (mo5431k()) {
            navBackStackEntry = listIterator.previous();
            if (C2706h.m14200a(navBackStackEntry, popUpTo)) {
                break;
            }
        }
        if (navBackStackEntry != null) {
            m5609b().mo5535g(navBackStackEntry, z5);
        }
    }

    /* renamed from: k */
    public boolean mo5431k() {
        return true;
    }
}
