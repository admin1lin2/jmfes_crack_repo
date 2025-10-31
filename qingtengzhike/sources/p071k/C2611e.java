package p071k;

import java.util.LinkedHashMap;
import java.util.Locale;

/* renamed from: k.e */
/* loaded from: classes.dex */
public class C2611e<K, V> {

    /* renamed from: a */
    private final LinkedHashMap<K, V> f12263a;

    /* renamed from: b */
    private int f12264b;

    /* renamed from: c */
    private int f12265c;

    /* renamed from: d */
    private int f12266d;

    /* renamed from: e */
    private int f12267e;

    /* renamed from: f */
    private int f12268f;

    /* renamed from: g */
    private int f12269g;

    /* renamed from: h */
    private int f12270h;

    public C2611e(int i6) {
        if (i6 <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        this.f12265c = i6;
        this.f12263a = new LinkedHashMap<>(0, 0.75f, true);
    }

    /* renamed from: e */
    private int m13856e(K k6, V v5) {
        int m13861f = m13861f(k6, v5);
        if (m13861f >= 0) {
            return m13861f;
        }
        throw new IllegalStateException("Negative size: " + k6 + "=" + v5);
    }

    /* renamed from: a */
    protected V m13857a(K k6) {
        return null;
    }

    /* renamed from: b */
    protected void m13858b(boolean z5, K k6, V v5, V v6) {
    }

    /* renamed from: c */
    public final V m13859c(K k6) {
        V v5;
        if (k6 == null) {
            throw new NullPointerException("key == null");
        }
        synchronized (this) {
            V v6 = this.f12263a.get(k6);
            if (v6 != null) {
                this.f12269g++;
                return v6;
            }
            this.f12270h++;
            V m13857a = m13857a(k6);
            if (m13857a == null) {
                return null;
            }
            synchronized (this) {
                this.f12267e++;
                v5 = (V) this.f12263a.put(k6, m13857a);
                if (v5 != null) {
                    this.f12263a.put(k6, v5);
                } else {
                    this.f12264b += m13856e(k6, m13857a);
                }
            }
            if (v5 != null) {
                m13858b(false, k6, m13857a, v5);
                return v5;
            }
            m13862g(this.f12265c);
            return m13857a;
        }
    }

    /* renamed from: d */
    public final V m13860d(K k6, V v5) {
        V put;
        if (k6 == null || v5 == null) {
            throw new NullPointerException("key == null || value == null");
        }
        synchronized (this) {
            this.f12266d++;
            this.f12264b += m13856e(k6, v5);
            put = this.f12263a.put(k6, v5);
            if (put != null) {
                this.f12264b -= m13856e(k6, put);
            }
        }
        if (put != null) {
            m13858b(false, k6, put, v5);
        }
        m13862g(this.f12265c);
        return put;
    }

    /* renamed from: f */
    protected int m13861f(K k6, V v5) {
        return 1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0070, code lost:
    
        throw new java.lang.IllegalStateException(getClass().getName() + ".sizeOf() is reporting inconsistent results!");
     */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m13862g(int r5) {
        /*
            r4 = this;
        L0:
            monitor-enter(r4)
            int r0 = r4.f12264b     // Catch: java.lang.Throwable -> L71
            if (r0 < 0) goto L52
            java.util.LinkedHashMap<K, V> r0 = r4.f12263a     // Catch: java.lang.Throwable -> L71
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L71
            if (r0 == 0) goto L11
            int r0 = r4.f12264b     // Catch: java.lang.Throwable -> L71
            if (r0 != 0) goto L52
        L11:
            int r0 = r4.f12264b     // Catch: java.lang.Throwable -> L71
            if (r0 <= r5) goto L50
            java.util.LinkedHashMap<K, V> r0 = r4.f12263a     // Catch: java.lang.Throwable -> L71
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L71
            if (r0 == 0) goto L1e
            goto L50
        L1e:
            java.util.LinkedHashMap<K, V> r0 = r4.f12263a     // Catch: java.lang.Throwable -> L71
            java.util.Set r0 = r0.entrySet()     // Catch: java.lang.Throwable -> L71
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> L71
            java.lang.Object r0 = r0.next()     // Catch: java.lang.Throwable -> L71
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0     // Catch: java.lang.Throwable -> L71
            java.lang.Object r1 = r0.getKey()     // Catch: java.lang.Throwable -> L71
            java.lang.Object r0 = r0.getValue()     // Catch: java.lang.Throwable -> L71
            java.util.LinkedHashMap<K, V> r2 = r4.f12263a     // Catch: java.lang.Throwable -> L71
            r2.remove(r1)     // Catch: java.lang.Throwable -> L71
            int r2 = r4.f12264b     // Catch: java.lang.Throwable -> L71
            int r3 = r4.m13856e(r1, r0)     // Catch: java.lang.Throwable -> L71
            int r2 = r2 - r3
            r4.f12264b = r2     // Catch: java.lang.Throwable -> L71
            int r2 = r4.f12268f     // Catch: java.lang.Throwable -> L71
            r3 = 1
            int r2 = r2 + r3
            r4.f12268f = r2     // Catch: java.lang.Throwable -> L71
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L71
            r2 = 0
            r4.m13858b(r3, r1, r0, r2)
            goto L0
        L50:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L71
            return
        L52:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L71
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L71
            r0.<init>()     // Catch: java.lang.Throwable -> L71
            java.lang.Class r1 = r4.getClass()     // Catch: java.lang.Throwable -> L71
            java.lang.String r1 = r1.getName()     // Catch: java.lang.Throwable -> L71
            r0.append(r1)     // Catch: java.lang.Throwable -> L71
            java.lang.String r1 = ".sizeOf() is reporting inconsistent results!"
            r0.append(r1)     // Catch: java.lang.Throwable -> L71
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L71
            r5.<init>(r0)     // Catch: java.lang.Throwable -> L71
            throw r5     // Catch: java.lang.Throwable -> L71
        L71:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L71
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: p071k.C2611e.m13862g(int):void");
    }

    public final synchronized String toString() {
        int i6;
        int i7;
        i6 = this.f12269g;
        i7 = this.f12270h + i6;
        return String.format(Locale.US, "LruCache[maxSize=%d,hits=%d,misses=%d,hitRate=%d%%]", Integer.valueOf(this.f12265c), Integer.valueOf(this.f12269g), Integer.valueOf(this.f12270h), Integer.valueOf(i7 != 0 ? (i6 * 100) / i7 : 0));
    }
}
