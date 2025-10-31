package p077k5;

import java.lang.reflect.Method;
import org.greenrobot.eventbus.ThreadMode;

/* renamed from: k5.n */
/* loaded from: classes.dex */
public class C2636n {

    /* renamed from: a */
    final Method f12388a;

    /* renamed from: b */
    final ThreadMode f12389b;

    /* renamed from: c */
    final Class<?> f12390c;

    /* renamed from: d */
    final int f12391d;

    /* renamed from: e */
    final boolean f12392e;

    /* renamed from: f */
    String f12393f;

    public C2636n(Method method, Class<?> cls, ThreadMode threadMode, int i6, boolean z5) {
        this.f12388a = method;
        this.f12389b = threadMode;
        this.f12390c = cls;
        this.f12391d = i6;
        this.f12392e = z5;
    }

    /* renamed from: a */
    private synchronized void m13958a() {
        if (this.f12393f == null) {
            StringBuilder sb = new StringBuilder(64);
            sb.append(this.f12388a.getDeclaringClass().getName());
            sb.append('#');
            sb.append(this.f12388a.getName());
            sb.append('(');
            sb.append(this.f12390c.getName());
            this.f12393f = sb.toString();
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C2636n)) {
            return false;
        }
        m13958a();
        C2636n c2636n = (C2636n) obj;
        c2636n.m13958a();
        return this.f12393f.equals(c2636n.f12393f);
    }

    public int hashCode() {
        return this.f12388a.hashCode();
    }
}
