package p117q3;

import androidx.lifecycle.AbstractC0974c0;
import androidx.lifecycle.C0997s;
import androidx.lifecycle.LiveData;

/* renamed from: q3.a */
/* loaded from: classes.dex */
public class C3284a extends AbstractC0974c0 {

    /* renamed from: d */
    private final C0997s<String> f14104d;

    public C3284a() {
        C0997s<String> c0997s = new C0997s<>();
        this.f14104d = c0997s;
        c0997s.mo5235j("This is notifications fragment");
    }

    /* renamed from: g */
    public LiveData<String> m16570g() {
        return this.f14104d;
    }
}
