package p121r1;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.Log;
import com.bumptech.glide.load.C1395a;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.ImageHeaderParser;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Queue;
import p038f1.C2436c;
import p038f1.C2437d;
import p038f1.C2438e;
import p038f1.InterfaceC2434a;
import p045g1.C2470d;
import p045g1.InterfaceC2471e;
import p059i1.InterfaceC2522b;
import p059i1.InterfaceC2524d;
import p094n1.C3006n;
import p169z1.C3501f;
import p169z1.C3506k;

/* renamed from: r1.a */
/* loaded from: classes.dex */
public class C3291a implements InterfaceC2471e<ByteBuffer, C3293c> {

    /* renamed from: f */
    private static final a f14105f = new a();

    /* renamed from: g */
    private static final b f14106g = new b();

    /* renamed from: a */
    private final Context f14107a;

    /* renamed from: b */
    private final List<ImageHeaderParser> f14108b;

    /* renamed from: c */
    private final b f14109c;

    /* renamed from: d */
    private final a f14110d;

    /* renamed from: e */
    private final C3292b f14111e;

    /* renamed from: r1.a$a */
    static class a {
        a() {
        }

        /* renamed from: a */
        InterfaceC2434a m16575a(InterfaceC2434a.a aVar, C2436c c2436c, ByteBuffer byteBuffer, int i6) {
            return new C2438e(aVar, c2436c, byteBuffer, i6);
        }
    }

    /* renamed from: r1.a$b */
    static class b {

        /* renamed from: a */
        private final Queue<C2437d> f14112a = C3506k.m17343e(0);

        b() {
        }

        /* renamed from: a */
        synchronized C2437d m16576a(ByteBuffer byteBuffer) {
            C2437d poll;
            poll = this.f14112a.poll();
            if (poll == null) {
                poll = new C2437d();
            }
            return poll.m13258p(byteBuffer);
        }

        /* renamed from: b */
        synchronized void m16577b(C2437d c2437d) {
            c2437d.m13256a();
            this.f14112a.offer(c2437d);
        }
    }

    public C3291a(Context context, List<ImageHeaderParser> list, InterfaceC2524d interfaceC2524d, InterfaceC2522b interfaceC2522b) {
        this(context, list, interfaceC2524d, interfaceC2522b, f14106g, f14105f);
    }

    C3291a(Context context, List<ImageHeaderParser> list, InterfaceC2524d interfaceC2524d, InterfaceC2522b interfaceC2522b, b bVar, a aVar) {
        this.f14107a = context.getApplicationContext();
        this.f14108b = list;
        this.f14110d = aVar;
        this.f14111e = new C3292b(interfaceC2524d, interfaceC2522b);
        this.f14109c = bVar;
    }

    /* renamed from: c */
    private C3295e m16571c(ByteBuffer byteBuffer, int i6, int i7, C2437d c2437d, C2470d c2470d) {
        long m17323b = C3501f.m17323b();
        try {
            C2436c m13257c = c2437d.m13257c();
            if (m13257c.m13238b() > 0 && m13257c.m13239c() == 0) {
                Bitmap.Config config = c2470d.m13318c(C3299i.f14152a) == DecodeFormat.PREFER_RGB_565 ? Bitmap.Config.RGB_565 : Bitmap.Config.ARGB_8888;
                InterfaceC2434a m16575a = this.f14110d.m16575a(this.f14111e, m13257c, byteBuffer, m16572e(m13257c, i6, i7));
                m16575a.mo13229g(config);
                m16575a.mo13225c();
                Bitmap mo13224b = m16575a.mo13224b();
                if (mo13224b == null) {
                    return null;
                }
                C3295e c3295e = new C3295e(new C3293c(this.f14107a, m16575a, C3006n.m15242c(), i6, i7, mo13224b));
                if (Log.isLoggable("BufferGifDecoder", 2)) {
                    Log.v("BufferGifDecoder", "Decoded GIF from stream in " + C3501f.m17322a(m17323b));
                }
                return c3295e;
            }
            if (Log.isLoggable("BufferGifDecoder", 2)) {
                Log.v("BufferGifDecoder", "Decoded GIF from stream in " + C3501f.m17322a(m17323b));
            }
            return null;
        } finally {
            if (Log.isLoggable("BufferGifDecoder", 2)) {
                Log.v("BufferGifDecoder", "Decoded GIF from stream in " + C3501f.m17322a(m17323b));
            }
        }
    }

    /* renamed from: e */
    private static int m16572e(C2436c c2436c, int i6, int i7) {
        int min = Math.min(c2436c.m13237a() / i7, c2436c.m13240d() / i6);
        int max = Math.max(1, min == 0 ? 0 : Integer.highestOneBit(min));
        if (Log.isLoggable("BufferGifDecoder", 2) && max > 1) {
            Log.v("BufferGifDecoder", "Downsampling GIF, sampleSize: " + max + ", target dimens: [" + i6 + "x" + i7 + "], actual dimens: [" + c2436c.m13240d() + "x" + c2436c.m13237a() + "]");
        }
        return max;
    }

    @Override // p045g1.InterfaceC2471e
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public C3295e mo7957b(ByteBuffer byteBuffer, int i6, int i7, C2470d c2470d) {
        C2437d m16576a = this.f14109c.m16576a(byteBuffer);
        try {
            return m16571c(byteBuffer, i6, i7, m16576a, c2470d);
        } finally {
            this.f14109c.m16577b(m16576a);
        }
    }

    @Override // p045g1.InterfaceC2471e
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public boolean mo7956a(ByteBuffer byteBuffer, C2470d c2470d) {
        return !((Boolean) c2470d.m13318c(C3299i.f14153b)).booleanValue() && C1395a.m7723f(this.f14108b, byteBuffer) == ImageHeaderParser.ImageType.GIF;
    }
}
