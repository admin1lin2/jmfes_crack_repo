package p121r1;

import android.util.Log;
import com.bumptech.glide.load.C1395a;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.engine.InterfaceC1436s;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;
import p045g1.C2470d;
import p045g1.InterfaceC2471e;
import p059i1.InterfaceC2522b;

/* renamed from: r1.j */
/* loaded from: classes.dex */
public class C3300j implements InterfaceC2471e<InputStream, C3293c> {

    /* renamed from: a */
    private final List<ImageHeaderParser> f14154a;

    /* renamed from: b */
    private final InterfaceC2471e<ByteBuffer, C3293c> f14155b;

    /* renamed from: c */
    private final InterfaceC2522b f14156c;

    public C3300j(List<ImageHeaderParser> list, InterfaceC2471e<ByteBuffer, C3293c> interfaceC2471e, InterfaceC2522b interfaceC2522b) {
        this.f14154a = list;
        this.f14155b = interfaceC2471e;
        this.f14156c = interfaceC2522b;
    }

    /* renamed from: e */
    private static byte[] m16619e(InputStream inputStream) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(16384);
        try {
            byte[] bArr = new byte[16384];
            while (true) {
                int read = inputStream.read(bArr);
                if (read == -1) {
                    byteArrayOutputStream.flush();
                    return byteArrayOutputStream.toByteArray();
                }
                byteArrayOutputStream.write(bArr, 0, read);
            }
        } catch (IOException e6) {
            if (!Log.isLoggable("StreamGifDecoder", 5)) {
                return null;
            }
            Log.w("StreamGifDecoder", "Error reading data from stream", e6);
            return null;
        }
    }

    @Override // p045g1.InterfaceC2471e
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC1436s<C3293c> mo7957b(InputStream inputStream, int i6, int i7, C2470d c2470d) {
        byte[] m16619e = m16619e(inputStream);
        if (m16619e == null) {
            return null;
        }
        return this.f14155b.mo7957b(ByteBuffer.wrap(m16619e), i6, i7, c2470d);
    }

    @Override // p045g1.InterfaceC2471e
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo7956a(InputStream inputStream, C2470d c2470d) {
        return !((Boolean) c2470d.m13318c(C3299i.f14153b)).booleanValue() && C1395a.m7722e(this.f14154a, inputStream, this.f14156c) == ImageHeaderParser.ImageType.GIF;
    }
}
