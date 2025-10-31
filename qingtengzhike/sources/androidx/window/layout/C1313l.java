package androidx.window.layout;

import android.app.Activity;
import android.graphics.Rect;
import androidx.window.core.C1291b;
import androidx.window.extensions.layout.FoldingFeature;
import androidx.window.extensions.layout.WindowLayoutInfo;
import androidx.window.layout.C1315n;
import androidx.window.layout.InterfaceC1314m;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.C2706h;

/* renamed from: androidx.window.layout.l */
/* loaded from: classes.dex */
public final class C1313l {

    /* renamed from: a */
    public static final C1313l f5985a = new C1313l();

    private C1313l() {
    }

    /* renamed from: c */
    private final boolean m7385c(Activity activity, C1291b c1291b) {
        Rect m7416a = C1327z.f6022a.m7420a(activity).m7416a();
        if (c1291b.m7312e()) {
            return false;
        }
        if (c1291b.m7311d() != m7416a.width() && c1291b.m7308a() != m7416a.height()) {
            return false;
        }
        if (c1291b.m7311d() >= m7416a.width() || c1291b.m7308a() >= m7416a.height()) {
            return (c1291b.m7311d() == m7416a.width() && c1291b.m7308a() == m7416a.height()) ? false : true;
        }
        return false;
    }

    /* renamed from: a */
    public final InterfaceC1314m m7386a(Activity activity, FoldingFeature oemFeature) {
        C1315n.b m7394a;
        InterfaceC1314m.b bVar;
        C2706h.m14205f(activity, "activity");
        C2706h.m14205f(oemFeature, "oemFeature");
        int type = oemFeature.getType();
        if (type == 1) {
            m7394a = C1315n.b.f5998b.m7394a();
        } else {
            if (type != 2) {
                return null;
            }
            m7394a = C1315n.b.f5998b.m7395b();
        }
        int state = oemFeature.getState();
        if (state == 1) {
            bVar = InterfaceC1314m.b.f5991c;
        } else {
            if (state != 2) {
                return null;
            }
            bVar = InterfaceC1314m.b.f5992d;
        }
        Rect bounds = oemFeature.getBounds();
        C2706h.m14204e(bounds, "oemFeature.bounds");
        if (!m7385c(activity, new C1291b(bounds))) {
            return null;
        }
        Rect bounds2 = oemFeature.getBounds();
        C2706h.m14204e(bounds2, "oemFeature.bounds");
        return new C1315n(new C1291b(bounds2), m7394a, bVar);
    }

    /* renamed from: b */
    public final C1324w m7387b(Activity activity, WindowLayoutInfo info) {
        InterfaceC1314m interfaceC1314m;
        C2706h.m14205f(activity, "activity");
        C2706h.m14205f(info, "info");
        List<FoldingFeature> displayFeatures = info.getDisplayFeatures();
        C2706h.m14204e(displayFeatures, "info.displayFeatures");
        ArrayList arrayList = new ArrayList();
        for (FoldingFeature feature : displayFeatures) {
            if (feature instanceof FoldingFeature) {
                C1313l c1313l = f5985a;
                C2706h.m14204e(feature, "feature");
                interfaceC1314m = c1313l.m7386a(activity, feature);
            } else {
                interfaceC1314m = null;
            }
            if (interfaceC1314m != null) {
                arrayList.add(interfaceC1314m);
            }
        }
        return new C1324w(arrayList);
    }
}
