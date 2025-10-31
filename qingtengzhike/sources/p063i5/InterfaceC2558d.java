package p063i5;

import java.nio.channels.WritableByteChannel;
import okio.ByteString;

/* renamed from: i5.d */
/* loaded from: classes.dex */
public interface InterfaceC2558d extends InterfaceC2575u, WritableByteChannel {
    /* renamed from: a */
    C2557c mo13681a();

    /* renamed from: d */
    InterfaceC2558d mo13683d(long j6);

    @Override // p063i5.InterfaceC2575u, java.io.Flushable
    void flush();

    /* renamed from: o */
    InterfaceC2558d mo13692o(ByteString byteString);

    InterfaceC2558d write(byte[] bArr);

    InterfaceC2558d write(byte[] bArr, int i6, int i7);

    InterfaceC2558d writeByte(int i6);

    InterfaceC2558d writeInt(int i6);

    InterfaceC2558d writeShort(int i6);

    /* renamed from: x */
    InterfaceC2558d mo13700x(String str);
}
