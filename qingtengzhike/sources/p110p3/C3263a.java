package p110p3;

import androidx.lifecycle.AbstractC0974c0;
import androidx.lifecycle.C0997s;
import androidx.lifecycle.LiveData;

/* renamed from: p3.a */
/* loaded from: classes.dex */
public class C3263a extends AbstractC0974c0 {

    /* renamed from: d */
    private final C0997s<String> f14068d;

    public C3263a() {
        C0997s<String> c0997s = new C0997s<>();
        this.f14068d = c0997s;
        c0997s.mo5235j("This is home fragment");
    }

    /* renamed from: g */
    public LiveData<String> m16520g() {
        return this.f14068d;
    }
}
