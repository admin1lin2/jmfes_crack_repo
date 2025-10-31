package p111p4;

import java.util.Random;
import kotlin.jvm.internal.C2706h;

/* renamed from: p4.b */
/* loaded from: classes.dex */
public final class C3265b extends AbstractC3264a {

    /* renamed from: f */
    private final a f14069f = new a();

    /* renamed from: p4.b$a */
    public static final class a extends ThreadLocal<Random> {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Random initialValue() {
            return new Random();
        }
    }

    @Override // p111p4.AbstractC3264a
    /* renamed from: a */
    public Random mo16521a() {
        Random random = this.f14069f.get();
        C2706h.m14204e(random, "implStorage.get()");
        return random;
    }
}
