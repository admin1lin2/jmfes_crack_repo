package androidx.fragment.app.strictmode;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.strictmode.FragmentStrictMode;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.collections.C2644a0;
import kotlin.collections.C2654f0;
import kotlin.collections.C2670u;
import kotlin.jvm.internal.C2704f;
import kotlin.jvm.internal.C2706h;

/* loaded from: classes.dex */
public final class FragmentStrictMode {

    /* renamed from: a */
    public static final FragmentStrictMode f4111a = new FragmentStrictMode();

    /* renamed from: b */
    private static C0931b f4112b = C0931b.f4115d;

    public enum Flag {
        PENALTY_LOG,
        PENALTY_DEATH,
        DETECT_FRAGMENT_REUSE,
        DETECT_FRAGMENT_TAG_USAGE,
        DETECT_RETAIN_INSTANCE_USAGE,
        DETECT_SET_USER_VISIBLE_HINT,
        DETECT_TARGET_FRAGMENT_USAGE,
        DETECT_WRONG_FRAGMENT_CONTAINER
    }

    /* renamed from: androidx.fragment.app.strictmode.FragmentStrictMode$a */
    public interface InterfaceC0930a {
    }

    /* renamed from: androidx.fragment.app.strictmode.FragmentStrictMode$b */
    public static final class C0931b {

        /* renamed from: c */
        public static final a f4114c = new a(null);

        /* renamed from: d */
        public static final C0931b f4115d;

        /* renamed from: a */
        private final Set<Flag> f4116a;

        /* renamed from: b */
        private final Map<String, Set<Class<? extends Violation>>> f4117b;

        /* renamed from: androidx.fragment.app.strictmode.FragmentStrictMode$b$a */
        public static final class a {
            private a() {
            }

            public /* synthetic */ a(C2704f c2704f) {
                this();
            }
        }

        static {
            Set m14023b;
            Map m13981d;
            m14023b = C2654f0.m14023b();
            m13981d = C2644a0.m13981d();
            f4115d = new C0931b(m14023b, null, m13981d);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public C0931b(Set<? extends Flag> flags, InterfaceC0930a interfaceC0930a, Map<String, ? extends Set<Class<? extends Violation>>> allowedViolations) {
            C2706h.m14205f(flags, "flags");
            C2706h.m14205f(allowedViolations, "allowedViolations");
            this.f4116a = flags;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, ? extends Set<Class<? extends Violation>>> entry : allowedViolations.entrySet()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
            this.f4117b = linkedHashMap;
        }

        /* renamed from: a */
        public final Set<Flag> m5022a() {
            return this.f4116a;
        }

        /* renamed from: b */
        public final InterfaceC0930a m5023b() {
            return null;
        }

        /* renamed from: c */
        public final Map<String, Set<Class<? extends Violation>>> m5024c() {
            return this.f4117b;
        }
    }

    private FragmentStrictMode() {
    }

    /* renamed from: b */
    private final C0931b m5011b(Fragment fragment) {
        while (fragment != null) {
            if (fragment.m4607b0()) {
                FragmentManager m4567G = fragment.m4567G();
                C2706h.m14204e(m4567G, "declaringFragment.parentFragmentManager");
                if (m4567G.m4753C0() != null) {
                    C0931b m4753C0 = m4567G.m4753C0();
                    C2706h.m14202c(m4753C0);
                    return m4753C0;
                }
            }
            fragment = fragment.m4565F();
        }
        return f4112b;
    }

    /* renamed from: c */
    private final void m5012c(C0931b c0931b, final Violation violation) {
        Fragment fragment = violation.getFragment();
        final String name = fragment.getClass().getName();
        if (c0931b.m5022a().contains(Flag.PENALTY_LOG)) {
            Log.d("FragmentStrictMode", "Policy violation in " + name, violation);
        }
        c0931b.m5023b();
        if (c0931b.m5022a().contains(Flag.PENALTY_DEATH)) {
            m5019j(fragment, new Runnable() { // from class: f0.a
                @Override // java.lang.Runnable
                public final void run() {
                    FragmentStrictMode.m5013d(name, violation);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public static final void m5013d(String str, Violation violation) {
        C2706h.m14205f(violation, "$violation");
        Log.e("FragmentStrictMode", "Policy violation with PENALTY_DEATH in " + str, violation);
        throw violation;
    }

    /* renamed from: e */
    private final void m5014e(Violation violation) {
        if (FragmentManager.m4705J0(3)) {
            Log.d("FragmentManager", "StrictMode violation in " + violation.getFragment().getClass().getName(), violation);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: f */
    public static final void m5015f(Fragment fragment, String previousFragmentId) {
        C2706h.m14205f(fragment, "fragment");
        C2706h.m14205f(previousFragmentId, "previousFragmentId");
        FragmentReuseViolation fragmentReuseViolation = new FragmentReuseViolation(fragment, previousFragmentId);
        FragmentStrictMode fragmentStrictMode = f4111a;
        fragmentStrictMode.m5014e(fragmentReuseViolation);
        C0931b m5011b = fragmentStrictMode.m5011b(fragment);
        if (m5011b.m5022a().contains(Flag.DETECT_FRAGMENT_REUSE) && fragmentStrictMode.m5020k(m5011b, fragment.getClass(), fragmentReuseViolation.getClass())) {
            fragmentStrictMode.m5012c(m5011b, fragmentReuseViolation);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: g */
    public static final void m5016g(Fragment fragment, ViewGroup viewGroup) {
        C2706h.m14205f(fragment, "fragment");
        FragmentTagUsageViolation fragmentTagUsageViolation = new FragmentTagUsageViolation(fragment, viewGroup);
        FragmentStrictMode fragmentStrictMode = f4111a;
        fragmentStrictMode.m5014e(fragmentTagUsageViolation);
        C0931b m5011b = fragmentStrictMode.m5011b(fragment);
        if (m5011b.m5022a().contains(Flag.DETECT_FRAGMENT_TAG_USAGE) && fragmentStrictMode.m5020k(m5011b, fragment.getClass(), fragmentTagUsageViolation.getClass())) {
            fragmentStrictMode.m5012c(m5011b, fragmentTagUsageViolation);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: h */
    public static final void m5017h(Fragment fragment) {
        C2706h.m14205f(fragment, "fragment");
        GetTargetFragmentUsageViolation getTargetFragmentUsageViolation = new GetTargetFragmentUsageViolation(fragment);
        FragmentStrictMode fragmentStrictMode = f4111a;
        fragmentStrictMode.m5014e(getTargetFragmentUsageViolation);
        C0931b m5011b = fragmentStrictMode.m5011b(fragment);
        if (m5011b.m5022a().contains(Flag.DETECT_TARGET_FRAGMENT_USAGE) && fragmentStrictMode.m5020k(m5011b, fragment.getClass(), getTargetFragmentUsageViolation.getClass())) {
            fragmentStrictMode.m5012c(m5011b, getTargetFragmentUsageViolation);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: i */
    public static final void m5018i(Fragment fragment, ViewGroup container) {
        C2706h.m14205f(fragment, "fragment");
        C2706h.m14205f(container, "container");
        WrongFragmentContainerViolation wrongFragmentContainerViolation = new WrongFragmentContainerViolation(fragment, container);
        FragmentStrictMode fragmentStrictMode = f4111a;
        fragmentStrictMode.m5014e(wrongFragmentContainerViolation);
        C0931b m5011b = fragmentStrictMode.m5011b(fragment);
        if (m5011b.m5022a().contains(Flag.DETECT_WRONG_FRAGMENT_CONTAINER) && fragmentStrictMode.m5020k(m5011b, fragment.getClass(), wrongFragmentContainerViolation.getClass())) {
            fragmentStrictMode.m5012c(m5011b, wrongFragmentContainerViolation);
        }
    }

    /* renamed from: j */
    private final void m5019j(Fragment fragment, Runnable runnable) {
        if (fragment.m4607b0()) {
            Handler m4994s = fragment.m4567G().m4826w0().m4994s();
            C2706h.m14204e(m4994s, "fragment.parentFragmentManager.host.handler");
            if (!C2706h.m14200a(m4994s.getLooper(), Looper.myLooper())) {
                m4994s.post(runnable);
                return;
            }
        }
        runnable.run();
    }

    /* renamed from: k */
    private final boolean m5020k(C0931b c0931b, Class<? extends Fragment> cls, Class<? extends Violation> cls2) {
        boolean m14111A;
        Set<Class<? extends Violation>> set = c0931b.m5024c().get(cls.getName());
        if (set == null) {
            return true;
        }
        if (!C2706h.m14200a(cls2.getSuperclass(), Violation.class)) {
            m14111A = C2670u.m14111A(set, cls2.getSuperclass());
            if (m14111A) {
                return false;
            }
        }
        return !set.contains(cls2);
    }
}
