package p127s1;

import android.graphics.Bitmap;
import com.bumptech.glide.load.engine.InterfaceC1436s;
import java.io.ByteArrayOutputStream;
import p045g1.C2470d;
import p101o1.C3056b;

/* renamed from: s1.a */
/* loaded from: classes.dex */
public class C3315a implements InterfaceC3319e<Bitmap, byte[]> {

    /* renamed from: a */
    private final Bitmap.CompressFormat f14172a;

    /* renamed from: b */
    private final int f14173b;

    public C3315a() {
        this(Bitmap.CompressFormat.JPEG, 100);
    }

    public C3315a(Bitmap.CompressFormat compressFormat, int i6) {
        this.f14172a = compressFormat;
        this.f14173b = i6;
    }

    @Override // p127s1.InterfaceC3319e
    /* renamed from: a */
    public InterfaceC1436s<byte[]> mo16659a(InterfaceC1436s<Bitmap> interfaceC1436s, C2470d c2470d) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        interfaceC1436s.get().compress(this.f14172a, this.f14173b, byteArrayOutputStream);
        interfaceC1436s.mo7900a();
        return new C3056b(byteArrayOutputStream.toByteArray());
    }
}
