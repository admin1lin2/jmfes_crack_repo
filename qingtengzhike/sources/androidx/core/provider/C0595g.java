package androidx.core.provider;

import android.content.Context;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.CancellationSignal;
import android.os.Handler;
import androidx.core.graphics.C0562g;
import androidx.core.util.C0622h;

/* renamed from: androidx.core.provider.g */
/* loaded from: classes.dex */
public class C0595g {

    /* renamed from: androidx.core.provider.g$a */
    public static class a {

        /* renamed from: a */
        private final int f3274a;

        /* renamed from: b */
        private final b[] f3275b;

        @Deprecated
        public a(int i6, b[] bVarArr) {
            this.f3274a = i6;
            this.f3275b = bVarArr;
        }

        /* renamed from: a */
        static a m3282a(int i6, b[] bVarArr) {
            return new a(i6, bVarArr);
        }

        /* renamed from: b */
        public b[] m3283b() {
            return this.f3275b;
        }

        /* renamed from: c */
        public int m3284c() {
            return this.f3274a;
        }
    }

    /* renamed from: androidx.core.provider.g$b */
    public static class b {

        /* renamed from: a */
        private final Uri f3276a;

        /* renamed from: b */
        private final int f3277b;

        /* renamed from: c */
        private final int f3278c;

        /* renamed from: d */
        private final boolean f3279d;

        /* renamed from: e */
        private final int f3280e;

        @Deprecated
        public b(Uri uri, int i6, int i7, boolean z5, int i8) {
            this.f3276a = (Uri) C0622h.m3361f(uri);
            this.f3277b = i6;
            this.f3278c = i7;
            this.f3279d = z5;
            this.f3280e = i8;
        }

        /* renamed from: a */
        static b m3285a(Uri uri, int i6, int i7, boolean z5, int i8) {
            return new b(uri, i6, i7, z5, i8);
        }

        /* renamed from: b */
        public int m3286b() {
            return this.f3280e;
        }

        /* renamed from: c */
        public int m3287c() {
            return this.f3277b;
        }

        /* renamed from: d */
        public Uri m3288d() {
            return this.f3276a;
        }

        /* renamed from: e */
        public int m3289e() {
            return this.f3278c;
        }

        /* renamed from: f */
        public boolean m3290f() {
            return this.f3279d;
        }
    }

    /* renamed from: androidx.core.provider.g$c */
    public static class c {
        /* renamed from: a */
        public void mo3194a(int i6) {
            throw null;
        }

        /* renamed from: b */
        public void mo3195b(Typeface typeface) {
            throw null;
        }
    }

    /* renamed from: a */
    public static Typeface m3279a(Context context, CancellationSignal cancellationSignal, b[] bVarArr) {
        return C0562g.m3188b(context, cancellationSignal, bVarArr, 0);
    }

    /* renamed from: b */
    public static a m3280b(Context context, CancellationSignal cancellationSignal, C0593e c0593e) {
        return C0592d.m3257e(context, c0593e, cancellationSignal);
    }

    /* renamed from: c */
    public static Typeface m3281c(Context context, C0593e c0593e, int i6, boolean z5, int i7, Handler handler, c cVar) {
        C0589a c0589a = new C0589a(cVar, handler);
        return z5 ? C0594f.m3273e(context, c0593e, c0589a, i6, i7) : C0594f.m3272d(context, c0593e, i6, null, c0589a);
    }
}
