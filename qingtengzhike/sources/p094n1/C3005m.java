package p094n1;

import com.bumptech.glide.load.engine.InterfaceC1436s;
import p169z1.C3505j;

/* renamed from: n1.m */
/* loaded from: classes.dex */
public class C3005m<T> implements InterfaceC1436s<T> {

    /* renamed from: c */
    protected final T f13142c;

    public C3005m(T t5) {
        this.f13142c = (T) C3505j.m17337d(t5);
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC1436s
    /* renamed from: a */
    public void mo7900a() {
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC1436s
    /* renamed from: c */
    public final int mo7902c() {
        return 1;
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC1436s
    /* renamed from: e */
    public Class<T> mo7904e() {
        return (Class<T>) this.f13142c.getClass();
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC1436s
    public final T get() {
        return this.f13142c;
    }
}
