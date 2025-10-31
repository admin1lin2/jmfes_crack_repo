package com.bumptech.glide.load.resource.bitmap;

import android.annotation.TargetApi;
import android.content.res.AssetFileDescriptor;
import android.graphics.Bitmap;
import android.media.MediaDataSource;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import com.bumptech.glide.load.engine.InterfaceC1436s;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import p045g1.C2469c;
import p045g1.C2470d;
import p045g1.InterfaceC2471e;
import p059i1.InterfaceC2524d;

/* loaded from: classes.dex */
public class VideoDecoder<T> implements InterfaceC2471e<T, Bitmap> {

    /* renamed from: d */
    public static final C2469c<Long> f6542d = C2469c.m13310a("com.bumptech.glide.load.resource.bitmap.VideoBitmapDecode.TargetFrame", -1L, new C1450a());

    /* renamed from: e */
    public static final C2469c<Integer> f6543e = C2469c.m13310a("com.bumptech.glide.load.resource.bitmap.VideoBitmapDecode.FrameOption", 2, new C1451b());

    /* renamed from: f */
    private static final C1454e f6544f = new C1454e();

    /* renamed from: a */
    private final InterfaceC1455f<T> f6545a;

    /* renamed from: b */
    private final InterfaceC2524d f6546b;

    /* renamed from: c */
    private final C1454e f6547c;

    private static final class VideoDecoderException extends RuntimeException {
        private static final long serialVersionUID = -2556382523004027815L;

        VideoDecoderException() {
            super("MediaMetadataRetriever failed to retrieve a frame without throwing, check the adb logs for .*MetadataRetriever.* prior to this exception for details");
        }
    }

    /* renamed from: com.bumptech.glide.load.resource.bitmap.VideoDecoder$a */
    class C1450a implements C2469c.b<Long> {

        /* renamed from: a */
        private final ByteBuffer f6548a = ByteBuffer.allocate(8);

        C1450a() {
        }

        @Override // p045g1.C2469c.b
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo7958a(byte[] bArr, Long l6, MessageDigest messageDigest) {
            messageDigest.update(bArr);
            synchronized (this.f6548a) {
                this.f6548a.position(0);
                messageDigest.update(this.f6548a.putLong(l6.longValue()).array());
            }
        }
    }

    /* renamed from: com.bumptech.glide.load.resource.bitmap.VideoDecoder$b */
    class C1451b implements C2469c.b<Integer> {

        /* renamed from: a */
        private final ByteBuffer f6549a = ByteBuffer.allocate(4);

        C1451b() {
        }

        @Override // p045g1.C2469c.b
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo7958a(byte[] bArr, Integer num, MessageDigest messageDigest) {
            if (num == null) {
                return;
            }
            messageDigest.update(bArr);
            synchronized (this.f6549a) {
                this.f6549a.position(0);
                messageDigest.update(this.f6549a.putInt(num.intValue()).array());
            }
        }
    }

    /* renamed from: com.bumptech.glide.load.resource.bitmap.VideoDecoder$c */
    private static final class C1452c implements InterfaceC1455f<AssetFileDescriptor> {
        private C1452c() {
        }

        /* synthetic */ C1452c(C1450a c1450a) {
            this();
        }

        @Override // com.bumptech.glide.load.resource.bitmap.VideoDecoder.InterfaceC1455f
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo7961a(MediaMetadataRetriever mediaMetadataRetriever, AssetFileDescriptor assetFileDescriptor) {
            mediaMetadataRetriever.setDataSource(assetFileDescriptor.getFileDescriptor(), assetFileDescriptor.getStartOffset(), assetFileDescriptor.getLength());
        }
    }

    /* renamed from: com.bumptech.glide.load.resource.bitmap.VideoDecoder$d */
    static final class C1453d implements InterfaceC1455f<ByteBuffer> {

        /* renamed from: com.bumptech.glide.load.resource.bitmap.VideoDecoder$d$a */
        class a extends MediaDataSource {

            /* renamed from: c */
            final /* synthetic */ ByteBuffer f6550c;

            a(ByteBuffer byteBuffer) {
                this.f6550c = byteBuffer;
            }

            @Override // java.io.Closeable, java.lang.AutoCloseable
            public void close() {
            }

            @Override // android.media.MediaDataSource
            public long getSize() {
                return this.f6550c.limit();
            }

            @Override // android.media.MediaDataSource
            public int readAt(long j6, byte[] bArr, int i6, int i7) {
                if (j6 >= this.f6550c.limit()) {
                    return -1;
                }
                this.f6550c.position((int) j6);
                int min = Math.min(i7, this.f6550c.remaining());
                this.f6550c.get(bArr, i6, min);
                return min;
            }
        }

        C1453d() {
        }

        @Override // com.bumptech.glide.load.resource.bitmap.VideoDecoder.InterfaceC1455f
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo7961a(MediaMetadataRetriever mediaMetadataRetriever, ByteBuffer byteBuffer) {
            mediaMetadataRetriever.setDataSource(new a(byteBuffer));
        }
    }

    /* renamed from: com.bumptech.glide.load.resource.bitmap.VideoDecoder$e */
    static class C1454e {
        C1454e() {
        }

        /* renamed from: a */
        public MediaMetadataRetriever m7964a() {
            return new MediaMetadataRetriever();
        }
    }

    /* renamed from: com.bumptech.glide.load.resource.bitmap.VideoDecoder$f */
    interface InterfaceC1455f<T> {
        /* renamed from: a */
        void mo7961a(MediaMetadataRetriever mediaMetadataRetriever, T t5);
    }

    /* renamed from: com.bumptech.glide.load.resource.bitmap.VideoDecoder$g */
    static final class C1456g implements InterfaceC1455f<ParcelFileDescriptor> {
        C1456g() {
        }

        @Override // com.bumptech.glide.load.resource.bitmap.VideoDecoder.InterfaceC1455f
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo7961a(MediaMetadataRetriever mediaMetadataRetriever, ParcelFileDescriptor parcelFileDescriptor) {
            mediaMetadataRetriever.setDataSource(parcelFileDescriptor.getFileDescriptor());
        }
    }

    VideoDecoder(InterfaceC2524d interfaceC2524d, InterfaceC1455f<T> interfaceC1455f) {
        this(interfaceC2524d, interfaceC1455f, f6544f);
    }

    VideoDecoder(InterfaceC2524d interfaceC2524d, InterfaceC1455f<T> interfaceC1455f, C1454e c1454e) {
        this.f6546b = interfaceC2524d;
        this.f6545a = interfaceC1455f;
        this.f6547c = c1454e;
    }

    /* renamed from: c */
    public static InterfaceC2471e<AssetFileDescriptor, Bitmap> m7950c(InterfaceC2524d interfaceC2524d) {
        return new VideoDecoder(interfaceC2524d, new C1452c(null));
    }

    /* renamed from: d */
    public static InterfaceC2471e<ByteBuffer, Bitmap> m7951d(InterfaceC2524d interfaceC2524d) {
        return new VideoDecoder(interfaceC2524d, new C1453d());
    }

    /* renamed from: e */
    private static Bitmap m7952e(MediaMetadataRetriever mediaMetadataRetriever, long j6, int i6, int i7, int i8, DownsampleStrategy downsampleStrategy) {
        Bitmap m7954g = (Build.VERSION.SDK_INT < 27 || i7 == Integer.MIN_VALUE || i8 == Integer.MIN_VALUE || downsampleStrategy == DownsampleStrategy.f6531f) ? null : m7954g(mediaMetadataRetriever, j6, i6, i7, i8, downsampleStrategy);
        if (m7954g == null) {
            m7954g = m7953f(mediaMetadataRetriever, j6, i6);
        }
        if (m7954g != null) {
            return m7954g;
        }
        throw new VideoDecoderException();
    }

    /* renamed from: f */
    private static Bitmap m7953f(MediaMetadataRetriever mediaMetadataRetriever, long j6, int i6) {
        return mediaMetadataRetriever.getFrameAtTime(j6, i6);
    }

    @TargetApi(27)
    /* renamed from: g */
    private static Bitmap m7954g(MediaMetadataRetriever mediaMetadataRetriever, long j6, int i6, int i7, int i8, DownsampleStrategy downsampleStrategy) {
        Bitmap scaledFrameAtTime;
        try {
            int parseInt = Integer.parseInt(mediaMetadataRetriever.extractMetadata(18));
            int parseInt2 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(19));
            int parseInt3 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(24));
            if (parseInt3 == 90 || parseInt3 == 270) {
                parseInt2 = parseInt;
                parseInt = parseInt2;
            }
            float mo7945b = downsampleStrategy.mo7945b(parseInt, parseInt2, i7, i8);
            scaledFrameAtTime = mediaMetadataRetriever.getScaledFrameAtTime(j6, i6, Math.round(parseInt * mo7945b), Math.round(mo7945b * parseInt2));
            return scaledFrameAtTime;
        } catch (Throwable th) {
            if (!Log.isLoggable("VideoDecoder", 3)) {
                return null;
            }
            Log.d("VideoDecoder", "Exception trying to decode a scaled frame on oreo+, falling back to a fullsize frame", th);
            return null;
        }
    }

    /* renamed from: h */
    public static InterfaceC2471e<ParcelFileDescriptor, Bitmap> m7955h(InterfaceC2524d interfaceC2524d) {
        return new VideoDecoder(interfaceC2524d, new C1456g());
    }

    @Override // p045g1.InterfaceC2471e
    /* renamed from: a */
    public boolean mo7956a(T t5, C2470d c2470d) {
        return true;
    }

    @Override // p045g1.InterfaceC2471e
    /* renamed from: b */
    public InterfaceC1436s<Bitmap> mo7957b(T t5, int i6, int i7, C2470d c2470d) {
        long longValue = ((Long) c2470d.m13318c(f6542d)).longValue();
        if (longValue < 0 && longValue != -1) {
            throw new IllegalArgumentException("Requested frame must be non-negative, or DEFAULT_FRAME, given: " + longValue);
        }
        Integer num = (Integer) c2470d.m13318c(f6543e);
        if (num == null) {
            num = 2;
        }
        DownsampleStrategy downsampleStrategy = (DownsampleStrategy) c2470d.m13318c(DownsampleStrategy.f6533h);
        if (downsampleStrategy == null) {
            downsampleStrategy = DownsampleStrategy.f6532g;
        }
        DownsampleStrategy downsampleStrategy2 = downsampleStrategy;
        MediaMetadataRetriever m7964a = this.f6547c.m7964a();
        try {
            this.f6545a.mo7961a(m7964a, t5);
            Bitmap m7952e = m7952e(m7964a, longValue, num.intValue(), i6, i7, downsampleStrategy2);
            m7964a.release();
            return C1464f.m7977f(m7952e, this.f6546b);
        } catch (Throwable th) {
            m7964a.release();
            throw th;
        }
    }
}
