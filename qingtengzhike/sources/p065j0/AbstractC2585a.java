package p065j0;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.C2706h;

/* renamed from: j0.a */
/* loaded from: classes.dex */
public abstract class AbstractC2585a {

    /* renamed from: a */
    private final Map<b<?>, Object> f12197a = new LinkedHashMap();

    /* renamed from: j0.a$a */
    public static final class a extends AbstractC2585a {

        /* renamed from: b */
        public static final a f12198b = new a();

        private a() {
        }

        @Override // p065j0.AbstractC2585a
        /* renamed from: a */
        public <T> T mo13764a(b<T> key) {
            C2706h.m14205f(key, "key");
            return null;
        }
    }

    /* renamed from: j0.a$b */
    public interface b<T> {
    }

    /* renamed from: a */
    public abstract <T> T mo13764a(b<T> bVar);

    /* renamed from: b */
    public final Map<b<?>, Object> m13765b() {
        return this.f12197a;
    }
}
