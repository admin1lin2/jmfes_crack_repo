package p121r1;

import p108p1.AbstractC3258b;

/* renamed from: r1.e */
/* loaded from: classes.dex */
public class C3295e extends AbstractC3258b<C3293c> {
    public C3295e(C3293c c3293c) {
        super(c3293c);
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC1436s
    /* renamed from: a */
    public void mo7900a() {
        ((C3293c) this.f14065c).stop();
        ((C3293c) this.f14065c).m16591k();
    }

    @Override // p108p1.AbstractC3258b, com.bumptech.glide.load.engine.InterfaceC1432o
    /* renamed from: b */
    public void mo7907b() {
        ((C3293c) this.f14065c).m16587e().prepareToDraw();
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC1436s
    /* renamed from: c */
    public int mo7902c() {
        return ((C3293c) this.f14065c).m16590i();
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC1436s
    /* renamed from: e */
    public Class<C3293c> mo7904e() {
        return C3293c.class;
    }
}
