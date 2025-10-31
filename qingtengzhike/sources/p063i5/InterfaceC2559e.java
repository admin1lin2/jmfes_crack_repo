package p063i5;

import java.io.InputStream;
import java.nio.channels.ReadableByteChannel;
import java.nio.charset.Charset;
import okio.ByteString;

/* renamed from: i5.e */
/* loaded from: classes.dex */
public interface InterfaceC2559e extends InterfaceC2577w, ReadableByteChannel {
    /* renamed from: A */
    String mo13656A(Charset charset);

    /* renamed from: B */
    InputStream mo13657B();

    /* renamed from: a */
    C2557c mo13681a();

    /* renamed from: e */
    ByteString mo13684e(long j6);

    /* renamed from: i */
    String mo13687i();

    /* renamed from: m */
    boolean mo13690m();

    /* renamed from: n */
    byte[] mo13691n(long j6);

    /* renamed from: r */
    String mo13695r(long j6);

    byte readByte();

    int readInt();

    short readShort();

    void skip(long j6);

    /* renamed from: t */
    int mo13697t(C2569o c2569o);

    /* renamed from: w */
    void mo13699w(long j6);

    /* renamed from: z */
    long mo13702z();
}
