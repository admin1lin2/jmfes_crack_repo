package androidx.core.view.accessibility;

import android.view.accessibility.AccessibilityManager;

/* renamed from: androidx.core.view.accessibility.c */
/* loaded from: classes.dex */
public final class C0633c {

    /* renamed from: androidx.core.view.accessibility.c$a */
    static class a {
        /* renamed from: a */
        static boolean m3404a(AccessibilityManager accessibilityManager, b bVar) {
            return accessibilityManager.addTouchExplorationStateChangeListener(new c(bVar));
        }

        /* renamed from: b */
        static boolean m3405b(AccessibilityManager accessibilityManager, b bVar) {
            return accessibilityManager.removeTouchExplorationStateChangeListener(new c(bVar));
        }
    }

    /* renamed from: androidx.core.view.accessibility.c$b */
    public interface b {
        void onTouchExplorationStateChanged(boolean z5);
    }

    /* renamed from: androidx.core.view.accessibility.c$c */
    private static final class c implements AccessibilityManager.TouchExplorationStateChangeListener {

        /* renamed from: a */
        final b f3345a;

        c(b bVar) {
            this.f3345a = bVar;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof c) {
                return this.f3345a.equals(((c) obj).f3345a);
            }
            return false;
        }

        public int hashCode() {
            return this.f3345a.hashCode();
        }

        @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
        public void onTouchExplorationStateChanged(boolean z5) {
            this.f3345a.onTouchExplorationStateChanged(z5);
        }
    }

    /* renamed from: a */
    public static boolean m3402a(AccessibilityManager accessibilityManager, b bVar) {
        return a.m3404a(accessibilityManager, bVar);
    }

    /* renamed from: b */
    public static boolean m3403b(AccessibilityManager accessibilityManager, b bVar) {
        return a.m3405b(accessibilityManager, bVar);
    }
}
