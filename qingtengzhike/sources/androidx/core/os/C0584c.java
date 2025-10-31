package androidx.core.os;

import android.os.Bundle;
import android.util.Size;
import android.util.SizeF;
import kotlin.jvm.internal.C2706h;

/* renamed from: androidx.core.os.c */
/* loaded from: classes.dex */
final class C0584c {

    /* renamed from: a */
    public static final C0584c f3232a = new C0584c();

    private C0584c() {
    }

    /* renamed from: a */
    public static final void m3236a(Bundle bundle, String key, Size size) {
        C2706h.m14205f(bundle, "bundle");
        C2706h.m14205f(key, "key");
        bundle.putSize(key, size);
    }

    /* renamed from: b */
    public static final void m3237b(Bundle bundle, String key, SizeF sizeF) {
        C2706h.m14205f(bundle, "bundle");
        C2706h.m14205f(key, "key");
        bundle.putSizeF(key, sizeF);
    }
}
