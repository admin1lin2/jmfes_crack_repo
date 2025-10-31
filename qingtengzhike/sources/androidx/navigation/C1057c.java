package androidx.navigation;

import android.os.Bundle;
import kotlin.jvm.internal.C2704f;

/* renamed from: androidx.navigation.c */
/* loaded from: classes.dex */
public final class C1057c {

    /* renamed from: a */
    private final int f4627a;

    /* renamed from: b */
    private C1066k f4628b;

    /* renamed from: c */
    private Bundle f4629c;

    public C1057c(int i6, C1066k c1066k, Bundle bundle) {
        this.f4627a = i6;
        this.f4628b = c1066k;
        this.f4629c = bundle;
    }

    public /* synthetic */ C1057c(int i6, C1066k c1066k, Bundle bundle, int i7, C2704f c2704f) {
        this(i6, (i7 & 2) != 0 ? null : c1066k, (i7 & 4) != 0 ? null : bundle);
    }

    /* renamed from: a */
    public final Bundle m5623a() {
        return this.f4629c;
    }

    /* renamed from: b */
    public final int m5624b() {
        return this.f4627a;
    }

    /* renamed from: c */
    public final C1066k m5625c() {
        return this.f4628b;
    }

    /* renamed from: d */
    public final void m5626d(Bundle bundle) {
        this.f4629c = bundle;
    }

    /* renamed from: e */
    public final void m5627e(C1066k c1066k) {
        this.f4628b = c1066k;
    }
}
