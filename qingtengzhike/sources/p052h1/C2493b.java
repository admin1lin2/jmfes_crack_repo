package p052h1;

import android.net.Uri;

/* renamed from: h1.b */
/* loaded from: classes.dex */
public final class C2493b {
    /* renamed from: a */
    public static boolean m13354a(Uri uri) {
        return m13355b(uri) && !m13358e(uri);
    }

    /* renamed from: b */
    public static boolean m13355b(Uri uri) {
        return uri != null && "content".equals(uri.getScheme()) && "media".equals(uri.getAuthority());
    }

    /* renamed from: c */
    public static boolean m13356c(Uri uri) {
        return m13355b(uri) && m13358e(uri);
    }

    /* renamed from: d */
    public static boolean m13357d(int i6, int i7) {
        return i6 != Integer.MIN_VALUE && i7 != Integer.MIN_VALUE && i6 <= 512 && i7 <= 384;
    }

    /* renamed from: e */
    private static boolean m13358e(Uri uri) {
        return uri.getPathSegments().contains("video");
    }
}
