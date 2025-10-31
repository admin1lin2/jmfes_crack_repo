package p100o0;

import android.annotation.SuppressLint;
import java.util.HashSet;
import java.util.Set;
import kotlin.jvm.internal.C2704f;
import kotlin.jvm.internal.C2706h;
import p161y.InterfaceC3482c;

/* renamed from: o0.c */
/* loaded from: classes.dex */
public final class C3049c {

    /* renamed from: a */
    private final Set<Integer> f13178a;

    /* renamed from: b */
    private final InterfaceC3482c f13179b;

    /* renamed from: o0.c$a */
    public static final class a {

        /* renamed from: a */
        private final Set<Integer> f13180a;

        /* renamed from: b */
        private InterfaceC3482c f13181b;

        public a(int... topLevelDestinationIds) {
            C2706h.m14205f(topLevelDestinationIds, "topLevelDestinationIds");
            this.f13180a = new HashSet();
            for (int i6 : topLevelDestinationIds) {
                this.f13180a.add(Integer.valueOf(i6));
            }
        }

        @SuppressLint({"SyntheticAccessor"})
        /* renamed from: a */
        public final C3049c m15292a() {
            return new C3049c(this.f13180a, this.f13181b, null, 0 == true ? 1 : 0);
        }
    }

    /* renamed from: o0.c$b */
    public interface b {
    }

    private C3049c(Set<Integer> set, InterfaceC3482c interfaceC3482c, b bVar) {
        this.f13178a = set;
        this.f13179b = interfaceC3482c;
    }

    public /* synthetic */ C3049c(Set set, InterfaceC3482c interfaceC3482c, b bVar, C2704f c2704f) {
        this(set, interfaceC3482c, bVar);
    }

    /* renamed from: a */
    public final InterfaceC3482c m15290a() {
        return this.f13179b;
    }

    /* renamed from: b */
    public final Set<Integer> m15291b() {
        return this.f13178a;
    }
}
