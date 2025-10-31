package androidx.core.graphics;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Build;
import android.os.CancellationSignal;
import android.os.Handler;
import androidx.core.content.res.C0514e;
import androidx.core.content.res.C0517h;
import androidx.core.provider.C0595g;
import p071k.C2611e;

/* renamed from: androidx.core.graphics.g */
/* loaded from: classes.dex */
public class C0562g {

    /* renamed from: a */
    private static final C0559e0 f3212a;

    /* renamed from: b */
    private static final C2611e<String, Typeface> f3213b;

    /* renamed from: androidx.core.graphics.g$a */
    public static class a extends C0595g.c {

        /* renamed from: a */
        private C0517h.e f3214a;

        public a(C0517h.e eVar) {
            this.f3214a = eVar;
        }

        @Override // androidx.core.provider.C0595g.c
        /* renamed from: a */
        public void mo3194a(int i6) {
            C0517h.e eVar = this.f3214a;
            if (eVar != null) {
                eVar.m3016f(i6);
            }
        }

        @Override // androidx.core.provider.C0595g.c
        /* renamed from: b */
        public void mo3195b(Typeface typeface) {
            C0517h.e eVar = this.f3214a;
            if (eVar != null) {
                eVar.m3017g(typeface);
            }
        }
    }

    static {
        int i6 = Build.VERSION.SDK_INT;
        f3212a = i6 >= 29 ? new C0532d0() : i6 >= 28 ? new C0570o() : i6 >= 26 ? new C0569n() : (i6 < 24 || !C0564i.m3203i()) ? new C0563h() : new C0564i();
        f3213b = new C2611e<>(16);
    }

    /* renamed from: a */
    public static Typeface m3187a(Context context, Typeface typeface, int i6) {
        if (context != null) {
            return Typeface.create(typeface, i6);
        }
        throw new IllegalArgumentException("Context cannot be null");
    }

    /* renamed from: b */
    public static Typeface m3188b(Context context, CancellationSignal cancellationSignal, C0595g.b[] bVarArr, int i6) {
        return f3212a.mo3074b(context, cancellationSignal, bVarArr, i6);
    }

    /* renamed from: c */
    public static Typeface m3189c(Context context, C0514e.b bVar, Resources resources, int i6, String str, int i7, int i8, C0517h.e eVar, Handler handler, boolean z5) {
        Typeface mo3073a;
        if (bVar instanceof C0514e.e) {
            C0514e.e eVar2 = (C0514e.e) bVar;
            Typeface m3193g = m3193g(eVar2.m2986c());
            if (m3193g != null) {
                if (eVar != null) {
                    eVar.m3019d(m3193g, handler);
                }
                return m3193g;
            }
            mo3073a = C0595g.m3281c(context, eVar2.m2985b(), i8, !z5 ? eVar != null : eVar2.m2984a() != 0, z5 ? eVar2.m2987d() : -1, C0517h.e.m3015e(handler), new a(eVar));
        } else {
            mo3073a = f3212a.mo3073a(context, (C0514e.c) bVar, resources, i8);
            if (eVar != null) {
                if (mo3073a != null) {
                    eVar.m3019d(mo3073a, handler);
                } else {
                    eVar.m3018c(-3, handler);
                }
            }
        }
        if (mo3073a != null) {
            f3213b.m13860d(m3191e(resources, i6, str, i7, i8), mo3073a);
        }
        return mo3073a;
    }

    /* renamed from: d */
    public static Typeface m3190d(Context context, Resources resources, int i6, String str, int i7, int i8) {
        Typeface mo3075d = f3212a.mo3075d(context, resources, i6, str, i8);
        if (mo3075d != null) {
            f3213b.m13860d(m3191e(resources, i6, str, i7, i8), mo3075d);
        }
        return mo3075d;
    }

    /* renamed from: e */
    private static String m3191e(Resources resources, int i6, String str, int i7, int i8) {
        return resources.getResourcePackageName(i6) + '-' + str + '-' + i7 + '-' + i6 + '-' + i8;
    }

    /* renamed from: f */
    public static Typeface m3192f(Resources resources, int i6, String str, int i7, int i8) {
        return f3213b.m13859c(m3191e(resources, i6, str, i7, i8));
    }

    /* renamed from: g */
    private static Typeface m3193g(String str) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        Typeface create = Typeface.create(str, 0);
        Typeface create2 = Typeface.create(Typeface.DEFAULT, 0);
        if (create == null || create.equals(create2)) {
            return null;
        }
        return create;
    }
}
