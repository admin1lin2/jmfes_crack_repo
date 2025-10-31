package p169z1;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: z1.g */
/* loaded from: classes.dex */
public class C3502g<T, Y> {

    /* renamed from: a */
    private final Map<T, a<Y>> f14557a = new LinkedHashMap(100, 0.75f, true);

    /* renamed from: b */
    private final long f14558b;

    /* renamed from: c */
    private long f14559c;

    /* renamed from: d */
    private long f14560d;

    /* renamed from: z1.g$a */
    static final class a<Y> {

        /* renamed from: a */
        final Y f14561a;

        /* renamed from: b */
        final int f14562b;

        a(Y y5, int i6) {
            this.f14561a = y5;
            this.f14562b = i6;
        }
    }

    public C3502g(long j6) {
        this.f14558b = j6;
        this.f14559c = j6;
    }

    /* renamed from: f */
    private void m17324f() {
        m17330m(this.f14559c);
    }

    /* renamed from: b */
    public void m17325b() {
        m17330m(0L);
    }

    /* renamed from: g */
    public synchronized Y m17326g(T t5) {
        a<Y> aVar;
        aVar = this.f14557a.get(t5);
        return aVar != null ? aVar.f14561a : null;
    }

    /* renamed from: h */
    public synchronized long m17327h() {
        return this.f14559c;
    }

    /* renamed from: i */
    protected int mo13784i(Y y5) {
        return 1;
    }

    /* renamed from: j */
    protected void mo13785j(T t5, Y y5) {
    }

    /* renamed from: k */
    public synchronized Y m17328k(T t5, Y y5) {
        int mo13784i = mo13784i(y5);
        long j6 = mo13784i;
        if (j6 >= this.f14559c) {
            mo13785j(t5, y5);
            return null;
        }
        if (y5 != null) {
            this.f14560d += j6;
        }
        a<Y> put = this.f14557a.put(t5, y5 == null ? null : new a<>(y5, mo13784i));
        if (put != null) {
            this.f14560d -= put.f14562b;
            if (!put.f14561a.equals(y5)) {
                mo13785j(t5, put.f14561a);
            }
        }
        m17324f();
        return put != null ? put.f14561a : null;
    }

    /* renamed from: l */
    public synchronized Y m17329l(T t5) {
        a<Y> remove = this.f14557a.remove(t5);
        if (remove == null) {
            return null;
        }
        this.f14560d -= remove.f14562b;
        return remove.f14561a;
    }

    /* renamed from: m */
    protected synchronized void m17330m(long j6) {
        while (this.f14560d > j6) {
            Iterator<Map.Entry<T, a<Y>>> it = this.f14557a.entrySet().iterator();
            Map.Entry<T, a<Y>> next = it.next();
            a<Y> value = next.getValue();
            this.f14560d -= value.f14562b;
            T key = next.getKey();
            it.remove();
            mo13785j(key, value.f14561a);
        }
    }
}
