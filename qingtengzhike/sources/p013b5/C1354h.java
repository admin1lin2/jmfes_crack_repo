package p013b5;

import kotlin.jvm.internal.C2706h;
import okhttp3.AbstractC3077b0;
import okhttp3.C3115w;
import p063i5.InterfaceC2559e;

/* renamed from: b5.h */
/* loaded from: classes.dex */
public final class C1354h extends AbstractC3077b0 {

    /* renamed from: f */
    private final String f6069f;

    /* renamed from: g */
    private final long f6070g;

    /* renamed from: h */
    private final InterfaceC2559e f6071h;

    public C1354h(String str, long j6, InterfaceC2559e source) {
        C2706h.m14205f(source, "source");
        this.f6069f = str;
        this.f6070g = j6;
        this.f6071h = source;
    }

    @Override // okhttp3.AbstractC3077b0
    /* renamed from: g */
    public long mo7510g() {
        return this.f6070g;
    }

    @Override // okhttp3.AbstractC3077b0
    /* renamed from: h */
    public C3115w mo7511h() {
        String str = this.f6069f;
        if (str != null) {
            return C3115w.f13737e.m15891b(str);
        }
        return null;
    }

    @Override // okhttp3.AbstractC3077b0
    /* renamed from: j */
    public InterfaceC2559e mo7512j() {
        return this.f6071h;
    }
}
