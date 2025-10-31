package p066j1;

import android.annotation.SuppressLint;
import com.bumptech.glide.load.engine.InterfaceC1436s;
import p045g1.InterfaceC2468b;
import p066j1.InterfaceC2598h;
import p169z1.C3502g;

/* renamed from: j1.g */
/* loaded from: classes.dex */
public class C2597g extends C3502g<InterfaceC2468b, InterfaceC1436s<?>> implements InterfaceC2598h {

    /* renamed from: e */
    private InterfaceC2598h.a f12217e;

    public C2597g(long j6) {
        super(j6);
    }

    @Override // p066j1.InterfaceC2598h
    @SuppressLint({"InlinedApi"})
    /* renamed from: a */
    public void mo13780a(int i6) {
        if (i6 >= 40) {
            m17325b();
        } else if (i6 >= 20 || i6 == 15) {
            m17330m(m17327h() / 2);
        }
    }

    @Override // p066j1.InterfaceC2598h
    /* renamed from: c */
    public void mo13781c(InterfaceC2598h.a aVar) {
        this.f12217e = aVar;
    }

    @Override // p066j1.InterfaceC2598h
    /* renamed from: d */
    public /* bridge */ /* synthetic */ InterfaceC1436s mo13782d(InterfaceC2468b interfaceC2468b) {
        return (InterfaceC1436s) super.m17329l(interfaceC2468b);
    }

    @Override // p066j1.InterfaceC2598h
    /* renamed from: e */
    public /* bridge */ /* synthetic */ InterfaceC1436s mo13783e(InterfaceC2468b interfaceC2468b, InterfaceC1436s interfaceC1436s) {
        return (InterfaceC1436s) super.m17328k(interfaceC2468b, interfaceC1436s);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p169z1.C3502g
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public int mo13784i(InterfaceC1436s<?> interfaceC1436s) {
        return interfaceC1436s == null ? super.mo13784i(null) : interfaceC1436s.mo7902c();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p169z1.C3502g
    /* renamed from: o, reason: merged with bridge method [inline-methods] */
    public void mo13785j(InterfaceC2468b interfaceC2468b, InterfaceC1436s<?> interfaceC1436s) {
        InterfaceC2598h.a aVar = this.f12217e;
        if (aVar == null || interfaceC1436s == null) {
            return;
        }
        aVar.mo7869c(interfaceC1436s);
    }
}
