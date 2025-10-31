package p121r1;

import android.graphics.Bitmap;
import p038f1.InterfaceC2434a;
import p059i1.InterfaceC2522b;
import p059i1.InterfaceC2524d;

/* renamed from: r1.b */
/* loaded from: classes.dex */
public final class C3292b implements InterfaceC2434a.a {

    /* renamed from: a */
    private final InterfaceC2524d f14113a;

    /* renamed from: b */
    private final InterfaceC2522b f14114b;

    public C3292b(InterfaceC2524d interfaceC2524d, InterfaceC2522b interfaceC2522b) {
        this.f14113a = interfaceC2524d;
        this.f14114b = interfaceC2522b;
    }

    @Override // p038f1.InterfaceC2434a.a
    /* renamed from: a */
    public Bitmap mo13231a(int i6, int i7, Bitmap.Config config) {
        return this.f14113a.mo13426e(i6, i7, config);
    }

    @Override // p038f1.InterfaceC2434a.a
    /* renamed from: b */
    public void mo13232b(byte[] bArr) {
        InterfaceC2522b interfaceC2522b = this.f14114b;
        if (interfaceC2522b == null) {
            return;
        }
        interfaceC2522b.put(bArr);
    }

    @Override // p038f1.InterfaceC2434a.a
    /* renamed from: c */
    public byte[] mo13233c(int i6) {
        InterfaceC2522b interfaceC2522b = this.f14114b;
        return interfaceC2522b == null ? new byte[i6] : (byte[]) interfaceC2522b.mo13419d(i6, byte[].class);
    }

    @Override // p038f1.InterfaceC2434a.a
    /* renamed from: d */
    public void mo13234d(int[] iArr) {
        InterfaceC2522b interfaceC2522b = this.f14114b;
        if (interfaceC2522b == null) {
            return;
        }
        interfaceC2522b.put(iArr);
    }

    @Override // p038f1.InterfaceC2434a.a
    /* renamed from: e */
    public int[] mo13235e(int i6) {
        InterfaceC2522b interfaceC2522b = this.f14114b;
        return interfaceC2522b == null ? new int[i6] : (int[]) interfaceC2522b.mo13419d(i6, int[].class);
    }

    @Override // p038f1.InterfaceC2434a.a
    /* renamed from: f */
    public void mo13236f(Bitmap bitmap) {
        this.f14113a.mo8019d(bitmap);
    }
}
