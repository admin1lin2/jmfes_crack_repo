package com.bumptech.glide.load.resource.bitmap;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.ColorSpace;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.util.DisplayMetrics;
import android.util.Log;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.PreferredColorSpace;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import com.bumptech.glide.load.engine.InterfaceC1436s;
import com.bumptech.glide.load.resource.bitmap.DownsampleStrategy;
import com.bumptech.glide.load.resource.bitmap.InterfaceC1478t;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.List;
import java.util.Queue;
import java.util.Set;
import p045g1.C2469c;
import p045g1.C2470d;
import p059i1.InterfaceC2522b;
import p059i1.InterfaceC2524d;
import p169z1.C3501f;
import p169z1.C3505j;
import p169z1.C3506k;

/* renamed from: com.bumptech.glide.load.resource.bitmap.o */
/* loaded from: classes.dex */
public final class C1473o {

    /* renamed from: f */
    public static final C2469c<DecodeFormat> f6565f = C2469c.m13314f("com.bumptech.glide.load.resource.bitmap.Downsampler.DecodeFormat", DecodeFormat.DEFAULT);

    /* renamed from: g */
    public static final C2469c<PreferredColorSpace> f6566g = C2469c.m13314f("com.bumptech.glide.load.resource.bitmap.Downsampler.PreferredColorSpace", PreferredColorSpace.SRGB);

    /* renamed from: h */
    @Deprecated
    public static final C2469c<DownsampleStrategy> f6567h = DownsampleStrategy.f6533h;

    /* renamed from: i */
    public static final C2469c<Boolean> f6568i;

    /* renamed from: j */
    public static final C2469c<Boolean> f6569j;

    /* renamed from: k */
    private static final Set<String> f6570k;

    /* renamed from: l */
    private static final b f6571l;

    /* renamed from: m */
    private static final Set<ImageHeaderParser.ImageType> f6572m;

    /* renamed from: n */
    private static final Queue<BitmapFactory.Options> f6573n;

    /* renamed from: a */
    private final InterfaceC2524d f6574a;

    /* renamed from: b */
    private final DisplayMetrics f6575b;

    /* renamed from: c */
    private final InterfaceC2522b f6576c;

    /* renamed from: d */
    private final List<ImageHeaderParser> f6577d;

    /* renamed from: e */
    private final C1477s f6578e = C1477s.m8024b();

    /* renamed from: com.bumptech.glide.load.resource.bitmap.o$a */
    class a implements b {
        a() {
        }

        @Override // com.bumptech.glide.load.resource.bitmap.C1473o.b
        /* renamed from: a */
        public void mo8015a(InterfaceC2524d interfaceC2524d, Bitmap bitmap) {
        }

        @Override // com.bumptech.glide.load.resource.bitmap.C1473o.b
        /* renamed from: b */
        public void mo8016b() {
        }
    }

    /* renamed from: com.bumptech.glide.load.resource.bitmap.o$b */
    public interface b {
        /* renamed from: a */
        void mo8015a(InterfaceC2524d interfaceC2524d, Bitmap bitmap);

        /* renamed from: b */
        void mo8016b();
    }

    static {
        Boolean bool = Boolean.FALSE;
        f6568i = C2469c.m13314f("com.bumptech.glide.load.resource.bitmap.Downsampler.FixBitmapSize", bool);
        f6569j = C2469c.m13314f("com.bumptech.glide.load.resource.bitmap.Downsampler.AllowHardwareDecode", bool);
        f6570k = Collections.unmodifiableSet(new HashSet(Arrays.asList("image/vnd.wap.wbmp", "image/x-ico")));
        f6571l = new a();
        f6572m = Collections.unmodifiableSet(EnumSet.of(ImageHeaderParser.ImageType.JPEG, ImageHeaderParser.ImageType.PNG_A, ImageHeaderParser.ImageType.PNG));
        f6573n = C3506k.m17343e(0);
    }

    public C1473o(List<ImageHeaderParser> list, DisplayMetrics displayMetrics, InterfaceC2524d interfaceC2524d, InterfaceC2522b interfaceC2522b) {
        this.f6577d = list;
        this.f6575b = (DisplayMetrics) C3505j.m17337d(displayMetrics);
        this.f6574a = (InterfaceC2524d) C3505j.m17337d(interfaceC2524d);
        this.f6576c = (InterfaceC2522b) C3505j.m17337d(interfaceC2522b);
    }

    /* renamed from: a */
    private static int m7989a(double d6) {
        return m8006x((d6 / (r1 / r0)) * m8006x(m7997l(d6) * d6));
    }

    /* renamed from: b */
    private void m7990b(InterfaceC1478t interfaceC1478t, DecodeFormat decodeFormat, boolean z5, boolean z6, BitmapFactory.Options options, int i6, int i7) {
        boolean z7;
        if (this.f6578e.m8031i(i6, i7, options, z5, z6)) {
            return;
        }
        if (decodeFormat == DecodeFormat.PREFER_ARGB_8888) {
            options.inPreferredConfig = Bitmap.Config.ARGB_8888;
            return;
        }
        try {
            z7 = interfaceC1478t.mo8035d().hasAlpha();
        } catch (IOException e6) {
            if (Log.isLoggable("Downsampler", 3)) {
                Log.d("Downsampler", "Cannot determine whether the image has alpha or not from header, format " + decodeFormat, e6);
            }
            z7 = false;
        }
        Bitmap.Config config = z7 ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565;
        options.inPreferredConfig = config;
        if (config == Bitmap.Config.RGB_565) {
            options.inDither = true;
        }
    }

    /* renamed from: c */
    private static void m7991c(ImageHeaderParser.ImageType imageType, InterfaceC1478t interfaceC1478t, b bVar, InterfaceC2524d interfaceC2524d, DownsampleStrategy downsampleStrategy, int i6, int i7, int i8, int i9, int i10, BitmapFactory.Options options) {
        int i11;
        int i12;
        int i13;
        int floor;
        int floor2;
        if (i7 <= 0 || i8 <= 0) {
            if (Log.isLoggable("Downsampler", 3)) {
                Log.d("Downsampler", "Unable to determine dimensions for: " + imageType + " with target [" + i9 + "x" + i10 + "]");
                return;
            }
            return;
        }
        if (m8000r(i6)) {
            i12 = i7;
            i11 = i8;
        } else {
            i11 = i7;
            i12 = i8;
        }
        float mo7945b = downsampleStrategy.mo7945b(i11, i12, i9, i10);
        if (mo7945b <= 0.0f) {
            throw new IllegalArgumentException("Cannot scale with factor: " + mo7945b + " from: " + downsampleStrategy + ", source: [" + i7 + "x" + i8 + "], target: [" + i9 + "x" + i10 + "]");
        }
        DownsampleStrategy.SampleSizeRounding mo7944a = downsampleStrategy.mo7944a(i11, i12, i9, i10);
        if (mo7944a == null) {
            throw new IllegalArgumentException("Cannot round with null rounding");
        }
        float f6 = i11;
        float f7 = i12;
        int m8006x = i11 / m8006x(mo7945b * f6);
        int m8006x2 = i12 / m8006x(mo7945b * f7);
        DownsampleStrategy.SampleSizeRounding sampleSizeRounding = DownsampleStrategy.SampleSizeRounding.MEMORY;
        int max = mo7944a == sampleSizeRounding ? Math.max(m8006x, m8006x2) : Math.min(m8006x, m8006x2);
        int i14 = Build.VERSION.SDK_INT;
        if (i14 > 23 || !f6570k.contains(options.outMimeType)) {
            int max2 = Math.max(1, Integer.highestOneBit(max));
            if (mo7944a == sampleSizeRounding && max2 < 1.0f / mo7945b) {
                max2 <<= 1;
            }
            i13 = max2;
        } else {
            i13 = 1;
        }
        options.inSampleSize = i13;
        if (imageType == ImageHeaderParser.ImageType.JPEG) {
            float min = Math.min(i13, 8);
            floor = (int) Math.ceil(f6 / min);
            floor2 = (int) Math.ceil(f7 / min);
            int i15 = i13 / 8;
            if (i15 > 0) {
                floor /= i15;
                floor2 /= i15;
            }
        } else {
            if (imageType != ImageHeaderParser.ImageType.PNG && imageType != ImageHeaderParser.ImageType.PNG_A) {
                if (imageType == ImageHeaderParser.ImageType.WEBP || imageType == ImageHeaderParser.ImageType.WEBP_A) {
                    if (i14 >= 24) {
                        float f8 = i13;
                        floor = Math.round(f6 / f8);
                        floor2 = Math.round(f7 / f8);
                    }
                } else if (i11 % i13 == 0 && i12 % i13 == 0) {
                    floor = i11 / i13;
                    floor2 = i12 / i13;
                } else {
                    int[] m7998m = m7998m(interfaceC1478t, options, bVar, interfaceC2524d);
                    floor = m7998m[0];
                    floor2 = m7998m[1];
                }
            }
            float f9 = i13;
            floor = (int) Math.floor(f6 / f9);
            floor2 = (int) Math.floor(f7 / f9);
        }
        double mo7945b2 = downsampleStrategy.mo7945b(floor, floor2, i9, i10);
        options.inTargetDensity = m7989a(mo7945b2);
        options.inDensity = m7997l(mo7945b2);
        if (m8001s(options)) {
            options.inScaled = true;
        } else {
            options.inTargetDensity = 0;
            options.inDensity = 0;
        }
        if (Log.isLoggable("Downsampler", 2)) {
            Log.v("Downsampler", "Calculate scaling, source: [" + i7 + "x" + i8 + "], degreesToRotate: " + i6 + ", target: [" + i9 + "x" + i10 + "], power of two scaled: [" + floor + "x" + floor2 + "], exact scale factor: " + mo7945b + ", power of 2 sample size: " + i13 + ", adjusted scale factor: " + mo7945b2 + ", target density: " + options.inTargetDensity + ", density: " + options.inDensity);
        }
    }

    /* renamed from: e */
    private InterfaceC1436s<Bitmap> m7992e(InterfaceC1478t interfaceC1478t, int i6, int i7, C2470d c2470d, b bVar) {
        byte[] bArr = (byte[]) this.f6576c.mo13419d(65536, byte[].class);
        BitmapFactory.Options m7996k = m7996k();
        m7996k.inTempStorage = bArr;
        DecodeFormat decodeFormat = (DecodeFormat) c2470d.m13318c(f6565f);
        PreferredColorSpace preferredColorSpace = (PreferredColorSpace) c2470d.m13318c(f6566g);
        DownsampleStrategy downsampleStrategy = (DownsampleStrategy) c2470d.m13318c(DownsampleStrategy.f6533h);
        boolean booleanValue = ((Boolean) c2470d.m13318c(f6568i)).booleanValue();
        C2469c<Boolean> c2469c = f6569j;
        try {
            return C1464f.m7977f(m7993h(interfaceC1478t, m7996k, downsampleStrategy, decodeFormat, preferredColorSpace, c2470d.m13318c(c2469c) != null && ((Boolean) c2470d.m13318c(c2469c)).booleanValue(), i6, i7, booleanValue, bVar), this.f6574a);
        } finally {
            m8004v(m7996k);
            this.f6576c.put(bArr);
        }
    }

    /* renamed from: h */
    private Bitmap m7993h(InterfaceC1478t interfaceC1478t, BitmapFactory.Options options, DownsampleStrategy downsampleStrategy, DecodeFormat decodeFormat, PreferredColorSpace preferredColorSpace, boolean z5, int i6, int i7, boolean z6, b bVar) {
        int i8;
        int i9;
        String str;
        ColorSpace.Named named;
        ColorSpace colorSpace;
        int i10;
        ColorSpace colorSpace2;
        ColorSpace colorSpace3;
        ColorSpace colorSpace4;
        boolean isWideGamut;
        int round;
        int round2;
        long m17323b = C3501f.m17323b();
        int[] m7998m = m7998m(interfaceC1478t, options, bVar, this.f6574a);
        boolean z7 = false;
        int i11 = m7998m[0];
        int i12 = m7998m[1];
        String str2 = options.outMimeType;
        boolean z8 = (i11 == -1 || i12 == -1) ? false : z5;
        int mo8034c = interfaceC1478t.mo8034c();
        int m8049d = C1484z.m8049d(mo8034c);
        boolean m8052g = C1484z.m8052g(mo8034c);
        if (i6 == Integer.MIN_VALUE) {
            i8 = i7;
            i9 = m8000r(m8049d) ? i12 : i11;
        } else {
            i8 = i7;
            i9 = i6;
        }
        int i13 = i8 == Integer.MIN_VALUE ? m8000r(m8049d) ? i11 : i12 : i8;
        ImageHeaderParser.ImageType mo8035d = interfaceC1478t.mo8035d();
        m7991c(mo8035d, interfaceC1478t, bVar, this.f6574a, downsampleStrategy, m8049d, i11, i12, i9, i13, options);
        m7990b(interfaceC1478t, decodeFormat, z8, m8052g, options, i9, i13);
        int i14 = Build.VERSION.SDK_INT;
        int i15 = options.inSampleSize;
        if (m8008z(mo8035d)) {
            if (i11 < 0 || i12 < 0 || !z6) {
                float f6 = m8001s(options) ? options.inTargetDensity / options.inDensity : 1.0f;
                int i16 = options.inSampleSize;
                float f7 = i16;
                int ceil = (int) Math.ceil(i11 / f7);
                int ceil2 = (int) Math.ceil(i12 / f7);
                round = Math.round(ceil * f6);
                round2 = Math.round(ceil2 * f6);
                str = "Downsampler";
                if (Log.isLoggable(str, 2)) {
                    Log.v(str, "Calculated target [" + round + "x" + round2 + "] for source [" + i11 + "x" + i12 + "], sampleSize: " + i16 + ", targetDensity: " + options.inTargetDensity + ", density: " + options.inDensity + ", density multiplier: " + f6);
                }
            } else {
                str = "Downsampler";
                round = i9;
                round2 = i13;
            }
            if (round > 0 && round2 > 0) {
                m8007y(options, this.f6574a, round, round2);
            }
        } else {
            str = "Downsampler";
        }
        if (i14 >= 28) {
            if (preferredColorSpace == PreferredColorSpace.DISPLAY_P3) {
                colorSpace3 = options.outColorSpace;
                if (colorSpace3 != null) {
                    colorSpace4 = options.outColorSpace;
                    isWideGamut = colorSpace4.isWideGamut();
                    if (isWideGamut) {
                        z7 = true;
                    }
                }
            }
            colorSpace2 = ColorSpace.get(z7 ? ColorSpace.Named.DISPLAY_P3 : ColorSpace.Named.SRGB);
            options.inPreferredColorSpace = colorSpace2;
        } else if (i14 >= 26) {
            named = ColorSpace.Named.SRGB;
            colorSpace = ColorSpace.get(named);
            options.inPreferredColorSpace = colorSpace;
        }
        Bitmap m7994i = m7994i(interfaceC1478t, options, bVar, this.f6574a);
        bVar.mo8015a(this.f6574a, m7994i);
        if (Log.isLoggable(str, 2)) {
            i10 = mo8034c;
            m8002t(i11, i12, str2, options, m7994i, i6, i7, m17323b);
        } else {
            i10 = mo8034c;
        }
        if (m7994i == null) {
            return null;
        }
        m7994i.setDensity(this.f6575b.densityDpi);
        Bitmap m8053h = C1484z.m8053h(this.f6574a, m7994i, i10);
        if (m7994i.equals(m8053h)) {
            return m8053h;
        }
        this.f6574a.mo8019d(m7994i);
        return m8053h;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:?, code lost:
    
        throw r1;
     */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static android.graphics.Bitmap m7994i(com.bumptech.glide.load.resource.bitmap.InterfaceC1478t r5, android.graphics.BitmapFactory.Options r6, com.bumptech.glide.load.resource.bitmap.C1473o.b r7, p059i1.InterfaceC2524d r8) {
        /*
            java.lang.String r0 = "Downsampler"
            boolean r1 = r6.inJustDecodeBounds
            if (r1 != 0) goto Lc
            r7.mo8016b()
            r5.mo8033b()
        Lc:
            int r1 = r6.outWidth
            int r2 = r6.outHeight
            java.lang.String r3 = r6.outMimeType
            java.util.concurrent.locks.Lock r4 = com.bumptech.glide.load.resource.bitmap.C1484z.m8048c()
            r4.lock()
            android.graphics.Bitmap r5 = r5.mo8032a(r6)     // Catch: java.lang.Throwable -> L25 java.lang.IllegalArgumentException -> L27
            java.util.concurrent.locks.Lock r6 = com.bumptech.glide.load.resource.bitmap.C1484z.m8048c()
            r6.unlock()
            return r5
        L25:
            r5 = move-exception
            goto L50
        L27:
            r4 = move-exception
            java.io.IOException r1 = m8003u(r4, r1, r2, r3, r6)     // Catch: java.lang.Throwable -> L25
            r2 = 3
            boolean r2 = android.util.Log.isLoggable(r0, r2)     // Catch: java.lang.Throwable -> L25
            if (r2 == 0) goto L38
            java.lang.String r2 = "Failed to decode with inBitmap, trying again without Bitmap re-use"
            android.util.Log.d(r0, r2, r1)     // Catch: java.lang.Throwable -> L25
        L38:
            android.graphics.Bitmap r0 = r6.inBitmap     // Catch: java.lang.Throwable -> L25
            if (r0 == 0) goto L4f
            r8.mo8019d(r0)     // Catch: java.lang.Throwable -> L25 java.io.IOException -> L4e
            r0 = 0
            r6.inBitmap = r0     // Catch: java.lang.Throwable -> L25 java.io.IOException -> L4e
            android.graphics.Bitmap r5 = m7994i(r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L25 java.io.IOException -> L4e
            java.util.concurrent.locks.Lock r6 = com.bumptech.glide.load.resource.bitmap.C1484z.m8048c()
            r6.unlock()
            return r5
        L4e:
            throw r1     // Catch: java.lang.Throwable -> L25
        L4f:
            throw r1     // Catch: java.lang.Throwable -> L25
        L50:
            java.util.concurrent.locks.Lock r6 = com.bumptech.glide.load.resource.bitmap.C1484z.m8048c()
            r6.unlock()
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.resource.bitmap.C1473o.m7994i(com.bumptech.glide.load.resource.bitmap.t, android.graphics.BitmapFactory$Options, com.bumptech.glide.load.resource.bitmap.o$b, i1.d):android.graphics.Bitmap");
    }

    @TargetApi(19)
    /* renamed from: j */
    private static String m7995j(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        return "[" + bitmap.getWidth() + "x" + bitmap.getHeight() + "] " + bitmap.getConfig() + (" (" + bitmap.getAllocationByteCount() + ")");
    }

    /* renamed from: k */
    private static synchronized BitmapFactory.Options m7996k() {
        BitmapFactory.Options poll;
        synchronized (C1473o.class) {
            Queue<BitmapFactory.Options> queue = f6573n;
            synchronized (queue) {
                poll = queue.poll();
            }
            if (poll == null) {
                poll = new BitmapFactory.Options();
                m8005w(poll);
            }
        }
        return poll;
    }

    /* renamed from: l */
    private static int m7997l(double d6) {
        if (d6 > 1.0d) {
            d6 = 1.0d / d6;
        }
        return (int) Math.round(d6 * 2.147483647E9d);
    }

    /* renamed from: m */
    private static int[] m7998m(InterfaceC1478t interfaceC1478t, BitmapFactory.Options options, b bVar, InterfaceC2524d interfaceC2524d) {
        options.inJustDecodeBounds = true;
        m7994i(interfaceC1478t, options, bVar, interfaceC2524d);
        options.inJustDecodeBounds = false;
        return new int[]{options.outWidth, options.outHeight};
    }

    /* renamed from: n */
    private static String m7999n(BitmapFactory.Options options) {
        return m7995j(options.inBitmap);
    }

    /* renamed from: r */
    private static boolean m8000r(int i6) {
        return i6 == 90 || i6 == 270;
    }

    /* renamed from: s */
    private static boolean m8001s(BitmapFactory.Options options) {
        int i6;
        int i7 = options.inTargetDensity;
        return i7 > 0 && (i6 = options.inDensity) > 0 && i7 != i6;
    }

    /* renamed from: t */
    private static void m8002t(int i6, int i7, String str, BitmapFactory.Options options, Bitmap bitmap, int i8, int i9, long j6) {
        Log.v("Downsampler", "Decoded " + m7995j(bitmap) + " from [" + i6 + "x" + i7 + "] " + str + " with inBitmap " + m7999n(options) + " for [" + i8 + "x" + i9 + "], sample size: " + options.inSampleSize + ", density: " + options.inDensity + ", target density: " + options.inTargetDensity + ", thread: " + Thread.currentThread().getName() + ", duration: " + C3501f.m17322a(j6));
    }

    /* renamed from: u */
    private static IOException m8003u(IllegalArgumentException illegalArgumentException, int i6, int i7, String str, BitmapFactory.Options options) {
        return new IOException("Exception decoding bitmap, outWidth: " + i6 + ", outHeight: " + i7 + ", outMimeType: " + str + ", inBitmap: " + m7999n(options), illegalArgumentException);
    }

    /* renamed from: v */
    private static void m8004v(BitmapFactory.Options options) {
        m8005w(options);
        Queue<BitmapFactory.Options> queue = f6573n;
        synchronized (queue) {
            queue.offer(options);
        }
    }

    /* renamed from: w */
    private static void m8005w(BitmapFactory.Options options) {
        options.inTempStorage = null;
        options.inDither = false;
        options.inScaled = false;
        options.inSampleSize = 1;
        options.inPreferredConfig = null;
        options.inJustDecodeBounds = false;
        options.inDensity = 0;
        options.inTargetDensity = 0;
        if (Build.VERSION.SDK_INT >= 26) {
            options.inPreferredColorSpace = null;
            options.outColorSpace = null;
            options.outConfig = null;
        }
        options.outWidth = 0;
        options.outHeight = 0;
        options.outMimeType = null;
        options.inBitmap = null;
        options.inMutable = true;
    }

    /* renamed from: x */
    private static int m8006x(double d6) {
        return (int) (d6 + 0.5d);
    }

    @TargetApi(26)
    /* renamed from: y */
    private static void m8007y(BitmapFactory.Options options, InterfaceC2524d interfaceC2524d, int i6, int i7) {
        Bitmap.Config config;
        Bitmap.Config config2;
        if (Build.VERSION.SDK_INT >= 26) {
            Bitmap.Config config3 = options.inPreferredConfig;
            config2 = Bitmap.Config.HARDWARE;
            if (config3 == config2) {
                return;
            } else {
                config = options.outConfig;
            }
        } else {
            config = null;
        }
        if (config == null) {
            config = options.inPreferredConfig;
        }
        options.inBitmap = interfaceC2524d.mo13426e(i6, i7, config);
    }

    /* renamed from: z */
    private boolean m8008z(ImageHeaderParser.ImageType imageType) {
        return true;
    }

    /* renamed from: d */
    public InterfaceC1436s<Bitmap> m8009d(ParcelFileDescriptor parcelFileDescriptor, int i6, int i7, C2470d c2470d) {
        return m7992e(new InterfaceC1478t.b(parcelFileDescriptor, this.f6577d, this.f6576c), i6, i7, c2470d, f6571l);
    }

    /* renamed from: f */
    public InterfaceC1436s<Bitmap> m8010f(InputStream inputStream, int i6, int i7, C2470d c2470d) {
        return m8011g(inputStream, i6, i7, c2470d, f6571l);
    }

    /* renamed from: g */
    public InterfaceC1436s<Bitmap> m8011g(InputStream inputStream, int i6, int i7, C2470d c2470d, b bVar) {
        return m7992e(new InterfaceC1478t.a(inputStream, this.f6577d, this.f6576c), i6, i7, c2470d, bVar);
    }

    /* renamed from: o */
    public boolean m8012o(ParcelFileDescriptor parcelFileDescriptor) {
        return ParcelFileDescriptorRewinder.m7727c();
    }

    /* renamed from: p */
    public boolean m8013p(InputStream inputStream) {
        return true;
    }

    /* renamed from: q */
    public boolean m8014q(ByteBuffer byteBuffer) {
        return true;
    }
}
