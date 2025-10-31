package p169z1;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Queue;
import p080l1.InterfaceC2922l;

/* renamed from: z1.k */
/* loaded from: classes.dex */
public final class C3506k {

    /* renamed from: a */
    private static final char[] f14567a = "0123456789abcdef".toCharArray();

    /* renamed from: b */
    private static final char[] f14568b = new char[64];

    /* renamed from: c */
    private static volatile Handler f14569c;

    /* renamed from: z1.k$a */
    static /* synthetic */ class a {

        /* renamed from: a */
        static final /* synthetic */ int[] f14570a;

        static {
            Bitmap.Config config;
            int[] iArr = new int[Bitmap.Config.values().length];
            f14570a = iArr;
            try {
                iArr[Bitmap.Config.ALPHA_8.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14570a[Bitmap.Config.RGB_565.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f14570a[Bitmap.Config.ARGB_4444.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                int[] iArr2 = f14570a;
                config = Bitmap.Config.RGBA_F16;
                iArr2[config.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f14570a[Bitmap.Config.ARGB_8888.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    private C3506k() {
    }

    /* renamed from: a */
    public static void m17339a() {
        if (!m17355q()) {
            throw new IllegalArgumentException("You must call this method on the main thread");
        }
    }

    /* renamed from: b */
    public static boolean m17340b(Object obj, Object obj2) {
        return obj == null ? obj2 == null : obj instanceof InterfaceC2922l ? ((InterfaceC2922l) obj).m15010a(obj2) : obj.equals(obj2);
    }

    /* renamed from: c */
    public static boolean m17341c(Object obj, Object obj2) {
        return obj == null ? obj2 == null : obj.equals(obj2);
    }

    /* renamed from: d */
    private static String m17342d(byte[] bArr, char[] cArr) {
        for (int i6 = 0; i6 < bArr.length; i6++) {
            int i7 = bArr[i6] & 255;
            int i8 = i6 * 2;
            char[] cArr2 = f14567a;
            cArr[i8] = cArr2[i7 >>> 4];
            cArr[i8 + 1] = cArr2[i7 & 15];
        }
        return new String(cArr);
    }

    /* renamed from: e */
    public static <T> Queue<T> m17343e(int i6) {
        return new ArrayDeque(i6);
    }

    /* renamed from: f */
    public static int m17344f(int i6, int i7, Bitmap.Config config) {
        return i6 * i7 * m17346h(config);
    }

    @TargetApi(19)
    /* renamed from: g */
    public static int m17345g(Bitmap bitmap) {
        if (!bitmap.isRecycled()) {
            try {
                return bitmap.getAllocationByteCount();
            } catch (NullPointerException unused) {
                return bitmap.getHeight() * bitmap.getRowBytes();
            }
        }
        throw new IllegalStateException("Cannot obtain size for recycled Bitmap: " + bitmap + "[" + bitmap.getWidth() + "x" + bitmap.getHeight() + "] " + bitmap.getConfig());
    }

    /* renamed from: h */
    private static int m17346h(Bitmap.Config config) {
        if (config == null) {
            config = Bitmap.Config.ARGB_8888;
        }
        int i6 = a.f14570a[config.ordinal()];
        if (i6 == 1) {
            return 1;
        }
        if (i6 == 2 || i6 == 3) {
            return 2;
        }
        return i6 != 4 ? 4 : 8;
    }

    /* renamed from: i */
    public static <T> List<T> m17347i(Collection<T> collection) {
        ArrayList arrayList = new ArrayList(collection.size());
        for (T t5 : collection) {
            if (t5 != null) {
                arrayList.add(t5);
            }
        }
        return arrayList;
    }

    /* renamed from: j */
    private static Handler m17348j() {
        if (f14569c == null) {
            synchronized (C3506k.class) {
                if (f14569c == null) {
                    f14569c = new Handler(Looper.getMainLooper());
                }
            }
        }
        return f14569c;
    }

    /* renamed from: k */
    public static int m17349k(float f6) {
        return m17350l(f6, 17);
    }

    /* renamed from: l */
    public static int m17350l(float f6, int i6) {
        return m17351m(Float.floatToIntBits(f6), i6);
    }

    /* renamed from: m */
    public static int m17351m(int i6, int i7) {
        return (i7 * 31) + i6;
    }

    /* renamed from: n */
    public static int m17352n(Object obj, int i6) {
        return m17351m(obj == null ? 0 : obj.hashCode(), i6);
    }

    /* renamed from: o */
    public static int m17353o(boolean z5, int i6) {
        return m17351m(z5 ? 1 : 0, i6);
    }

    /* renamed from: p */
    public static boolean m17354p() {
        return !m17355q();
    }

    /* renamed from: q */
    public static boolean m17355q() {
        return Looper.myLooper() == Looper.getMainLooper();
    }

    /* renamed from: r */
    private static boolean m17356r(int i6) {
        return i6 > 0 || i6 == Integer.MIN_VALUE;
    }

    /* renamed from: s */
    public static boolean m17357s(int i6, int i7) {
        return m17356r(i6) && m17356r(i7);
    }

    /* renamed from: t */
    public static void m17358t(Runnable runnable) {
        m17348j().post(runnable);
    }

    /* renamed from: u */
    public static void m17359u(Runnable runnable) {
        m17348j().removeCallbacks(runnable);
    }

    /* renamed from: v */
    public static String m17360v(byte[] bArr) {
        String m17342d;
        char[] cArr = f14568b;
        synchronized (cArr) {
            m17342d = m17342d(bArr, cArr);
        }
        return m17342d;
    }
}
