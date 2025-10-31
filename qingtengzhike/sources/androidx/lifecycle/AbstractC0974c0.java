package androidx.lifecycle;

import java.io.Closeable;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/* renamed from: androidx.lifecycle.c0 */
/* loaded from: classes.dex */
public abstract class AbstractC0974c0 {

    /* renamed from: a */
    private final Map<String, Object> f4341a = new HashMap();

    /* renamed from: b */
    private final Set<Closeable> f4342b = new LinkedHashSet();

    /* renamed from: c */
    private volatile boolean f4343c = false;

    /* renamed from: c */
    private static void m5279c(Object obj) {
        if (obj instanceof Closeable) {
            try {
                ((Closeable) obj).close();
            } catch (IOException e6) {
                throw new RuntimeException(e6);
            }
        }
    }

    /* renamed from: b */
    final void m5280b() {
        this.f4343c = true;
        Map<String, Object> map = this.f4341a;
        if (map != null) {
            synchronized (map) {
                Iterator<Object> it = this.f4341a.values().iterator();
                while (it.hasNext()) {
                    m5279c(it.next());
                }
            }
        }
        Set<Closeable> set = this.f4342b;
        if (set != null) {
            synchronized (set) {
                Iterator<Closeable> it2 = this.f4342b.iterator();
                while (it2.hasNext()) {
                    m5279c(it2.next());
                }
            }
        }
        mo5027e();
    }

    /* renamed from: d */
    <T> T m5281d(String str) {
        T t5;
        Map<String, Object> map = this.f4341a;
        if (map == null) {
            return null;
        }
        synchronized (map) {
            t5 = (T) this.f4341a.get(str);
        }
        return t5;
    }

    /* renamed from: e */
    protected void mo5027e() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: f */
    <T> T m5282f(String str, T t5) {
        Object obj;
        synchronized (this.f4341a) {
            obj = this.f4341a.get(str);
            if (obj == 0) {
                this.f4341a.put(str, t5);
            }
        }
        if (obj != 0) {
            t5 = obj;
        }
        if (this.f4343c) {
            m5279c(t5);
        }
        return t5;
    }
}
