package p151w1;

import android.graphics.drawable.Drawable;
import com.bumptech.glide.request.InterfaceC1497c;
import p169z1.C3506k;

/* renamed from: w1.a */
/* loaded from: classes.dex */
public abstract class AbstractC3452a<T> implements InterfaceC3455d<T> {

    /* renamed from: c */
    private final int f14395c;

    /* renamed from: f */
    private final int f14396f;

    /* renamed from: g */
    private InterfaceC1497c f14397g;

    public AbstractC3452a() {
        this(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    public AbstractC3452a(int i6, int i7) {
        if (C3506k.m17357s(i6, i7)) {
            this.f14395c = i6;
            this.f14396f = i7;
            return;
        }
        throw new IllegalArgumentException("Width and height must both be > 0 or Target#SIZE_ORIGINAL, but given width: " + i6 + " and height: " + i7);
    }

    @Override // p151w1.InterfaceC3455d
    /* renamed from: a */
    public final void mo17052a(InterfaceC3454c interfaceC3454c) {
        interfaceC3454c.mo8131h(this.f14395c, this.f14396f);
    }

    @Override // p133t1.InterfaceC3358f
    /* renamed from: b */
    public void mo7697b() {
    }

    @Override // p151w1.InterfaceC3455d
    /* renamed from: c */
    public final void mo17053c(InterfaceC3454c interfaceC3454c) {
    }

    @Override // p151w1.InterfaceC3455d
    /* renamed from: d */
    public void mo17054d(Drawable drawable) {
    }

    @Override // p151w1.InterfaceC3455d
    /* renamed from: e */
    public void mo17055e(Drawable drawable) {
    }

    @Override // p151w1.InterfaceC3455d
    /* renamed from: g */
    public final InterfaceC1497c mo17056g() {
        return this.f14397g;
    }

    @Override // p151w1.InterfaceC3455d
    /* renamed from: i */
    public final void mo17057i(InterfaceC1497c interfaceC1497c) {
        this.f14397g = interfaceC1497c;
    }

    @Override // p133t1.InterfaceC3358f
    /* renamed from: j */
    public void mo7698j() {
    }

    @Override // p133t1.InterfaceC3358f
    public void onStop() {
    }
}
