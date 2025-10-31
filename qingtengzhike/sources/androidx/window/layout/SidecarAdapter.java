package androidx.window.layout;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import androidx.window.core.C1291b;
import androidx.window.core.SpecificationComputer;
import androidx.window.layout.C1315n;
import androidx.window.layout.InterfaceC1314m;
import androidx.window.sidecar.SidecarDeviceState;
import androidx.window.sidecar.SidecarDisplayFeature;
import androidx.window.sidecar.SidecarWindowLayoutInfo;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.C2662m;
import kotlin.jvm.internal.C2704f;
import kotlin.jvm.internal.C2706h;
import p097n4.InterfaceC3031l;

/* loaded from: classes.dex */
public final class SidecarAdapter {

    /* renamed from: b */
    public static final C1296a f5947b = new C1296a(null);

    /* renamed from: c */
    private static final String f5948c = SidecarAdapter.class.getSimpleName();

    /* renamed from: a */
    private final SpecificationComputer.VerificationMode f5949a;

    /* renamed from: androidx.window.layout.SidecarAdapter$a */
    public static final class C1296a {
        private C1296a() {
        }

        public /* synthetic */ C1296a(C2704f c2704f) {
            this();
        }

        @SuppressLint({"BanUncheckedReflection"})
        /* renamed from: a */
        public final int m7344a(SidecarDeviceState sidecarDeviceState) {
            C2706h.m14205f(sidecarDeviceState, "sidecarDeviceState");
            try {
                return sidecarDeviceState.posture;
            } catch (NoSuchFieldError unused) {
                try {
                    Object invoke = SidecarDeviceState.class.getMethod("getPosture", new Class[0]).invoke(sidecarDeviceState, new Object[0]);
                    if (invoke != null) {
                        return ((Integer) invoke).intValue();
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
                } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused2) {
                    return 0;
                }
            }
        }

        /* renamed from: b */
        public final int m7345b(SidecarDeviceState sidecarDeviceState) {
            C2706h.m14205f(sidecarDeviceState, "sidecarDeviceState");
            int m7344a = m7344a(sidecarDeviceState);
            if (m7344a < 0 || m7344a > 4) {
                return 0;
            }
            return m7344a;
        }

        @SuppressLint({"BanUncheckedReflection"})
        /* renamed from: c */
        public final List<SidecarDisplayFeature> m7346c(SidecarWindowLayoutInfo info) {
            C2706h.m14205f(info, "info");
            try {
                try {
                    List<SidecarDisplayFeature> list = info.displayFeatures;
                    return list == null ? C2662m.m14091f() : list;
                } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
                    return C2662m.m14091f();
                }
            } catch (NoSuchFieldError unused2) {
                Object invoke = SidecarWindowLayoutInfo.class.getMethod("getDisplayFeatures", new Class[0]).invoke(info, new Object[0]);
                if (invoke != null) {
                    return (List) invoke;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.List<androidx.window.sidecar.SidecarDisplayFeature>");
            }
        }

        @SuppressLint({"BanUncheckedReflection"})
        /* renamed from: d */
        public final void m7347d(SidecarDeviceState sidecarDeviceState, int i6) {
            C2706h.m14205f(sidecarDeviceState, "sidecarDeviceState");
            try {
                try {
                    sidecarDeviceState.posture = i6;
                } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
                }
            } catch (NoSuchFieldError unused2) {
                SidecarDeviceState.class.getMethod("setPosture", Integer.TYPE).invoke(sidecarDeviceState, Integer.valueOf(i6));
            }
        }
    }

    public SidecarAdapter() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public SidecarAdapter(SpecificationComputer.VerificationMode verificationMode) {
        C2706h.m14205f(verificationMode, "verificationMode");
        this.f5949a = verificationMode;
    }

    public /* synthetic */ SidecarAdapter(SpecificationComputer.VerificationMode verificationMode, int i6, C2704f c2704f) {
        this((i6 & 1) != 0 ? SpecificationComputer.VerificationMode.QUIET : verificationMode);
    }

    /* renamed from: b */
    private final boolean m7337b(SidecarDisplayFeature sidecarDisplayFeature, SidecarDisplayFeature sidecarDisplayFeature2) {
        if (C2706h.m14200a(sidecarDisplayFeature, sidecarDisplayFeature2)) {
            return true;
        }
        if (sidecarDisplayFeature == null || sidecarDisplayFeature2 == null || sidecarDisplayFeature.getType() != sidecarDisplayFeature2.getType()) {
            return false;
        }
        return C2706h.m14200a(sidecarDisplayFeature.getRect(), sidecarDisplayFeature2.getRect());
    }

    /* renamed from: c */
    private final boolean m7338c(List<SidecarDisplayFeature> list, List<SidecarDisplayFeature> list2) {
        if (list == list2) {
            return true;
        }
        if (list == null || list2 == null || list.size() != list2.size()) {
            return false;
        }
        int size = list.size();
        int i6 = 0;
        while (i6 < size) {
            int i7 = i6 + 1;
            if (!m7337b(list.get(i6), list2.get(i6))) {
                return false;
            }
            i6 = i7;
        }
        return true;
    }

    /* renamed from: a */
    public final boolean m7339a(SidecarDeviceState sidecarDeviceState, SidecarDeviceState sidecarDeviceState2) {
        if (C2706h.m14200a(sidecarDeviceState, sidecarDeviceState2)) {
            return true;
        }
        if (sidecarDeviceState == null || sidecarDeviceState2 == null) {
            return false;
        }
        C1296a c1296a = f5947b;
        return c1296a.m7345b(sidecarDeviceState) == c1296a.m7345b(sidecarDeviceState2);
    }

    /* renamed from: d */
    public final boolean m7340d(SidecarWindowLayoutInfo sidecarWindowLayoutInfo, SidecarWindowLayoutInfo sidecarWindowLayoutInfo2) {
        if (C2706h.m14200a(sidecarWindowLayoutInfo, sidecarWindowLayoutInfo2)) {
            return true;
        }
        if (sidecarWindowLayoutInfo == null || sidecarWindowLayoutInfo2 == null) {
            return false;
        }
        C1296a c1296a = f5947b;
        return m7338c(c1296a.m7346c(sidecarWindowLayoutInfo), c1296a.m7346c(sidecarWindowLayoutInfo2));
    }

    /* renamed from: e */
    public final C1324w m7341e(SidecarWindowLayoutInfo sidecarWindowLayoutInfo, SidecarDeviceState state) {
        C2706h.m14205f(state, "state");
        if (sidecarWindowLayoutInfo == null) {
            return new C1324w(C2662m.m14091f());
        }
        SidecarDeviceState sidecarDeviceState = new SidecarDeviceState();
        C1296a c1296a = f5947b;
        c1296a.m7347d(sidecarDeviceState, c1296a.m7345b(state));
        return new C1324w(m7342f(c1296a.m7346c(sidecarWindowLayoutInfo), sidecarDeviceState));
    }

    /* renamed from: f */
    public final List<InterfaceC1309h> m7342f(List<SidecarDisplayFeature> sidecarDisplayFeatures, SidecarDeviceState deviceState) {
        C2706h.m14205f(sidecarDisplayFeatures, "sidecarDisplayFeatures");
        C2706h.m14205f(deviceState, "deviceState");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = sidecarDisplayFeatures.iterator();
        while (it.hasNext()) {
            InterfaceC1309h m7343g = m7343g((SidecarDisplayFeature) it.next(), deviceState);
            if (m7343g != null) {
                arrayList.add(m7343g);
            }
        }
        return arrayList;
    }

    /* renamed from: g */
    public final InterfaceC1309h m7343g(SidecarDisplayFeature feature, SidecarDeviceState deviceState) {
        C1315n.b m7394a;
        InterfaceC1314m.b bVar;
        C2706h.m14205f(feature, "feature");
        C2706h.m14205f(deviceState, "deviceState");
        SpecificationComputer.C1288a c1288a = SpecificationComputer.f5915a;
        String TAG = f5948c;
        C2706h.m14204e(TAG, "TAG");
        SidecarDisplayFeature sidecarDisplayFeature = (SidecarDisplayFeature) SpecificationComputer.C1288a.m7297b(c1288a, feature, TAG, this.f5949a, null, 4, null).mo7295c("Type must be either TYPE_FOLD or TYPE_HINGE", new InterfaceC3031l<SidecarDisplayFeature, Boolean>() { // from class: androidx.window.layout.SidecarAdapter$translate$checkedFeature$1
            @Override // p097n4.InterfaceC3031l
            public final Boolean invoke(SidecarDisplayFeature require) {
                C2706h.m14205f(require, "$this$require");
                boolean z5 = true;
                if (require.getType() != 1 && require.getType() != 2) {
                    z5 = false;
                }
                return Boolean.valueOf(z5);
            }
        }).mo7295c("Feature bounds must not be 0", new InterfaceC3031l<SidecarDisplayFeature, Boolean>() { // from class: androidx.window.layout.SidecarAdapter$translate$checkedFeature$2
            @Override // p097n4.InterfaceC3031l
            public final Boolean invoke(SidecarDisplayFeature require) {
                C2706h.m14205f(require, "$this$require");
                return Boolean.valueOf((require.getRect().width() == 0 && require.getRect().height() == 0) ? false : true);
            }
        }).mo7295c("TYPE_FOLD must have 0 area", new InterfaceC3031l<SidecarDisplayFeature, Boolean>() { // from class: androidx.window.layout.SidecarAdapter$translate$checkedFeature$3
            @Override // p097n4.InterfaceC3031l
            public final Boolean invoke(SidecarDisplayFeature require) {
                C2706h.m14205f(require, "$this$require");
                boolean z5 = true;
                if (require.getType() == 1 && require.getRect().width() != 0 && require.getRect().height() != 0) {
                    z5 = false;
                }
                return Boolean.valueOf(z5);
            }
        }).mo7295c("Feature be pinned to either left or top", new InterfaceC3031l<SidecarDisplayFeature, Boolean>() { // from class: androidx.window.layout.SidecarAdapter$translate$checkedFeature$4
            @Override // p097n4.InterfaceC3031l
            public final Boolean invoke(SidecarDisplayFeature require) {
                C2706h.m14205f(require, "$this$require");
                return Boolean.valueOf(require.getRect().left == 0 || require.getRect().top == 0);
            }
        }).mo7293a();
        if (sidecarDisplayFeature == null) {
            return null;
        }
        int type = sidecarDisplayFeature.getType();
        if (type == 1) {
            m7394a = C1315n.b.f5998b.m7394a();
        } else {
            if (type != 2) {
                return null;
            }
            m7394a = C1315n.b.f5998b.m7395b();
        }
        int m7345b = f5947b.m7345b(deviceState);
        if (m7345b == 0 || m7345b == 1) {
            return null;
        }
        if (m7345b == 2) {
            bVar = InterfaceC1314m.b.f5992d;
        } else {
            if (m7345b != 3 && m7345b == 4) {
                return null;
            }
            bVar = InterfaceC1314m.b.f5991c;
        }
        Rect rect = feature.getRect();
        C2706h.m14204e(rect, "feature.rect");
        return new C1315n(new C1291b(rect), m7394a, bVar);
    }
}
