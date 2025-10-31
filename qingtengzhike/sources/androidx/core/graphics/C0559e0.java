package androidx.core.graphics;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.CancellationSignal;
import androidx.core.content.res.C0514e;
import androidx.core.provider.C0595g;
import java.io.File;
import java.io.InputStream;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: androidx.core.graphics.e0 */
/* loaded from: classes.dex */
class C0559e0 {

    /* renamed from: a */
    @SuppressLint({"BanConcurrentHashMap"})
    private ConcurrentHashMap<Long, C0514e.c> f3206a = new ConcurrentHashMap<>();

    /* renamed from: androidx.core.graphics.e0$a */
    class a implements b<C0595g.b> {
        a() {
        }

        @Override // androidx.core.graphics.C0559e0.b
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public int mo3159a(C0595g.b bVar) {
            return bVar.m3289e();
        }

        @Override // androidx.core.graphics.C0559e0.b
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean mo3160b(C0595g.b bVar) {
            return bVar.m3290f();
        }
    }

    /* renamed from: androidx.core.graphics.e0$b */
    private interface b<T> {
        /* renamed from: a */
        int mo3159a(T t5);

        /* renamed from: b */
        boolean mo3160b(T t5);
    }

    C0559e0() {
    }

    /* renamed from: e */
    private static <T> T m3157e(T[] tArr, int i6, b<T> bVar) {
        int i7 = (i6 & 1) == 0 ? 400 : 700;
        boolean z5 = (i6 & 2) != 0;
        T t5 = null;
        int i8 = Integer.MAX_VALUE;
        for (T t6 : tArr) {
            int abs = (Math.abs(bVar.mo3159a(t6) - i7) * 2) + (bVar.mo3160b(t6) == z5 ? 0 : 1);
            if (t5 == null || i8 > abs) {
                t5 = t6;
                i8 = abs;
            }
        }
        return t5;
    }

    /* renamed from: a */
    public Typeface mo3073a(Context context, C0514e.c cVar, Resources resources, int i6) {
        throw null;
    }

    /* renamed from: b */
    public Typeface mo3074b(Context context, CancellationSignal cancellationSignal, C0595g.b[] bVarArr, int i6) {
        throw null;
    }

    /* renamed from: c */
    protected Typeface m3158c(Context context, InputStream inputStream) {
        File m3182e = C0561f0.m3182e(context);
        if (m3182e == null) {
            return null;
        }
        try {
            if (C0561f0.m3181d(m3182e, inputStream)) {
                return Typeface.createFromFile(m3182e.getPath());
            }
            return null;
        } catch (RuntimeException unused) {
            return null;
        } finally {
            m3182e.delete();
        }
    }

    /* renamed from: d */
    public Typeface mo3075d(Context context, Resources resources, int i6, String str, int i7) {
        File m3182e = C0561f0.m3182e(context);
        if (m3182e == null) {
            return null;
        }
        try {
            if (C0561f0.m3180c(m3182e, resources, i6)) {
                return Typeface.createFromFile(m3182e.getPath());
            }
            return null;
        } catch (RuntimeException unused) {
            return null;
        } finally {
            m3182e.delete();
        }
    }

    /* renamed from: f */
    protected C0595g.b mo3076f(C0595g.b[] bVarArr, int i6) {
        return (C0595g.b) m3157e(bVarArr, i6, new a());
    }
}
