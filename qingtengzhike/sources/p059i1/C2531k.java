package p059i1;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.os.Build;
import android.util.Log;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* renamed from: i1.k */
/* loaded from: classes.dex */
public class C2531k implements InterfaceC2524d {

    /* renamed from: k */
    private static final Bitmap.Config f11959k = Bitmap.Config.ARGB_8888;

    /* renamed from: a */
    private final InterfaceC2532l f11960a;

    /* renamed from: b */
    private final Set<Bitmap.Config> f11961b;

    /* renamed from: c */
    private final long f11962c;

    /* renamed from: d */
    private final a f11963d;

    /* renamed from: e */
    private long f11964e;

    /* renamed from: f */
    private long f11965f;

    /* renamed from: g */
    private int f11966g;

    /* renamed from: h */
    private int f11967h;

    /* renamed from: i */
    private int f11968i;

    /* renamed from: j */
    private int f11969j;

    /* renamed from: i1.k$a */
    private interface a {
        /* renamed from: a */
        void mo13469a(Bitmap bitmap);

        /* renamed from: b */
        void mo13470b(Bitmap bitmap);
    }

    /* renamed from: i1.k$b */
    private static final class b implements a {
        b() {
        }

        @Override // p059i1.C2531k.a
        /* renamed from: a */
        public void mo13469a(Bitmap bitmap) {
        }

        @Override // p059i1.C2531k.a
        /* renamed from: b */
        public void mo13470b(Bitmap bitmap) {
        }
    }

    public C2531k(long j6) {
        this(j6, m13463l(), m13462k());
    }

    C2531k(long j6, InterfaceC2532l interfaceC2532l, Set<Bitmap.Config> set) {
        this.f11962c = j6;
        this.f11964e = j6;
        this.f11960a = interfaceC2532l;
        this.f11961b = set;
        this.f11963d = new b();
    }

    @TargetApi(26)
    /* renamed from: f */
    private static void m13457f(Bitmap.Config config) {
        Bitmap.Config config2;
        if (Build.VERSION.SDK_INT < 26) {
            return;
        }
        config2 = Bitmap.Config.HARDWARE;
        if (config != config2) {
            return;
        }
        throw new IllegalArgumentException("Cannot create a mutable Bitmap with config: " + config + ". Consider setting Downsampler#ALLOW_HARDWARE_CONFIG to false in your RequestOptions and/or in GlideBuilder.setDefaultRequestOptions");
    }

    /* renamed from: g */
    private static Bitmap m13458g(int i6, int i7, Bitmap.Config config) {
        if (config == null) {
            config = f11959k;
        }
        return Bitmap.createBitmap(i6, i7, config);
    }

    /* renamed from: h */
    private void m13459h() {
        if (Log.isLoggable("LruBitmapPool", 2)) {
            m13460i();
        }
    }

    /* renamed from: i */
    private void m13460i() {
        Log.v("LruBitmapPool", "Hits=" + this.f11966g + ", misses=" + this.f11967h + ", puts=" + this.f11968i + ", evictions=" + this.f11969j + ", currentSize=" + this.f11965f + ", maxSize=" + this.f11964e + "\nStrategy=" + this.f11960a);
    }

    /* renamed from: j */
    private void m13461j() {
        m13467q(this.f11964e);
    }

    @TargetApi(26)
    /* renamed from: k */
    private static Set<Bitmap.Config> m13462k() {
        Bitmap.Config config;
        HashSet hashSet = new HashSet(Arrays.asList(Bitmap.Config.values()));
        int i6 = Build.VERSION.SDK_INT;
        hashSet.add(null);
        if (i6 >= 26) {
            config = Bitmap.Config.HARDWARE;
            hashSet.remove(config);
        }
        return Collections.unmodifiableSet(hashSet);
    }

    /* renamed from: l */
    private static InterfaceC2532l m13463l() {
        return new C2535o();
    }

    /* renamed from: m */
    private synchronized Bitmap m13464m(int i6, int i7, Bitmap.Config config) {
        Bitmap mo13473c;
        m13457f(config);
        mo13473c = this.f11960a.mo13473c(i6, i7, config != null ? config : f11959k);
        if (mo13473c == null) {
            if (Log.isLoggable("LruBitmapPool", 3)) {
                Log.d("LruBitmapPool", "Missing bitmap=" + this.f11960a.mo13471a(i6, i7, config));
            }
            this.f11967h++;
        } else {
            this.f11966g++;
            this.f11965f -= this.f11960a.mo13472b(mo13473c);
            this.f11963d.mo13469a(mo13473c);
            m13466p(mo13473c);
        }
        if (Log.isLoggable("LruBitmapPool", 2)) {
            Log.v("LruBitmapPool", "Get bitmap=" + this.f11960a.mo13471a(i6, i7, config));
        }
        m13459h();
        return mo13473c;
    }

    @TargetApi(19)
    /* renamed from: o */
    private static void m13465o(Bitmap bitmap) {
        bitmap.setPremultiplied(true);
    }

    /* renamed from: p */
    private static void m13466p(Bitmap bitmap) {
        bitmap.setHasAlpha(true);
        m13465o(bitmap);
    }

    /* renamed from: q */
    private synchronized void m13467q(long j6) {
        while (this.f11965f > j6) {
            Bitmap removeLast = this.f11960a.removeLast();
            if (removeLast == null) {
                if (Log.isLoggable("LruBitmapPool", 5)) {
                    Log.w("LruBitmapPool", "Size mismatch, resetting");
                    m13460i();
                }
                this.f11965f = 0L;
                return;
            }
            this.f11963d.mo13469a(removeLast);
            this.f11965f -= this.f11960a.mo13472b(removeLast);
            this.f11969j++;
            if (Log.isLoggable("LruBitmapPool", 3)) {
                Log.d("LruBitmapPool", "Evicting bitmap=" + this.f11960a.mo13475e(removeLast));
            }
            m13459h();
            removeLast.recycle();
        }
    }

    @Override // p059i1.InterfaceC2524d
    @SuppressLint({"InlinedApi"})
    /* renamed from: a */
    public void mo13423a(int i6) {
        if (Log.isLoggable("LruBitmapPool", 3)) {
            Log.d("LruBitmapPool", "trimMemory, level=" + i6);
        }
        if (i6 >= 40 || (Build.VERSION.SDK_INT >= 23 && i6 >= 20)) {
            mo13424b();
        } else if (i6 >= 20 || i6 == 15) {
            m13467q(m13468n() / 2);
        }
    }

    @Override // p059i1.InterfaceC2524d
    /* renamed from: b */
    public void mo13424b() {
        if (Log.isLoggable("LruBitmapPool", 3)) {
            Log.d("LruBitmapPool", "clearMemory");
        }
        m13467q(0L);
    }

    @Override // p059i1.InterfaceC2524d
    /* renamed from: c */
    public Bitmap mo13425c(int i6, int i7, Bitmap.Config config) {
        Bitmap m13464m = m13464m(i6, i7, config);
        if (m13464m == null) {
            return m13458g(i6, i7, config);
        }
        m13464m.eraseColor(0);
        return m13464m;
    }

    @Override // p059i1.InterfaceC2524d
    /* renamed from: d */
    public synchronized void mo8019d(Bitmap bitmap) {
        try {
            if (bitmap == null) {
                throw new NullPointerException("Bitmap must not be null");
            }
            if (bitmap.isRecycled()) {
                throw new IllegalStateException("Cannot pool recycled bitmap");
            }
            if (bitmap.isMutable() && this.f11960a.mo13472b(bitmap) <= this.f11964e && this.f11961b.contains(bitmap.getConfig())) {
                int mo13472b = this.f11960a.mo13472b(bitmap);
                this.f11960a.mo13474d(bitmap);
                this.f11963d.mo13470b(bitmap);
                this.f11968i++;
                this.f11965f += mo13472b;
                if (Log.isLoggable("LruBitmapPool", 2)) {
                    Log.v("LruBitmapPool", "Put bitmap in pool=" + this.f11960a.mo13475e(bitmap));
                }
                m13459h();
                m13461j();
                return;
            }
            if (Log.isLoggable("LruBitmapPool", 2)) {
                Log.v("LruBitmapPool", "Reject bitmap from pool, bitmap: " + this.f11960a.mo13475e(bitmap) + ", is mutable: " + bitmap.isMutable() + ", is allowed config: " + this.f11961b.contains(bitmap.getConfig()));
            }
            bitmap.recycle();
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // p059i1.InterfaceC2524d
    /* renamed from: e */
    public Bitmap mo13426e(int i6, int i7, Bitmap.Config config) {
        Bitmap m13464m = m13464m(i6, i7, config);
        return m13464m == null ? m13458g(i6, i7, config) : m13464m;
    }

    /* renamed from: n */
    public long m13468n() {
        return this.f11964e;
    }
}
