package androidx.core.view.accessibility;

import android.os.Build;
import android.os.Bundle;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import java.util.ArrayList;
import java.util.List;

/* renamed from: androidx.core.view.accessibility.d0 */
/* loaded from: classes.dex */
public class C0636d0 {

    /* renamed from: a */
    private final Object f3396a;

    /* renamed from: androidx.core.view.accessibility.d0$a */
    static class a extends AccessibilityNodeProvider {

        /* renamed from: a */
        final C0636d0 f3397a;

        a(C0636d0 c0636d0) {
            this.f3397a = c0636d0;
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public AccessibilityNodeInfo createAccessibilityNodeInfo(int i6) {
            C0634c0 mo3503b = this.f3397a.mo3503b(i6);
            if (mo3503b == null) {
                return null;
            }
            return mo3503b.m3436H0();
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public List<AccessibilityNodeInfo> findAccessibilityNodeInfosByText(String str, int i6) {
            List<C0634c0> m3504c = this.f3397a.m3504c(str, i6);
            if (m3504c == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            int size = m3504c.size();
            for (int i7 = 0; i7 < size; i7++) {
                arrayList.add(m3504c.get(i7).m3436H0());
            }
            return arrayList;
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public boolean performAction(int i6, int i7, Bundle bundle) {
            return this.f3397a.mo3507f(i6, i7, bundle);
        }
    }

    /* renamed from: androidx.core.view.accessibility.d0$b */
    static class b extends a {
        b(C0636d0 c0636d0) {
            super(c0636d0);
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public AccessibilityNodeInfo findFocus(int i6) {
            C0634c0 mo3505d = this.f3397a.mo3505d(i6);
            if (mo3505d == null) {
                return null;
            }
            return mo3505d.m3436H0();
        }
    }

    /* renamed from: androidx.core.view.accessibility.d0$c */
    static class c extends b {
        c(C0636d0 c0636d0) {
            super(c0636d0);
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public void addExtraDataToAccessibilityNodeInfo(int i6, AccessibilityNodeInfo accessibilityNodeInfo, String str, Bundle bundle) {
            this.f3397a.m3502a(i6, C0634c0.m3407I0(accessibilityNodeInfo), str, bundle);
        }
    }

    public C0636d0() {
        this.f3396a = Build.VERSION.SDK_INT >= 26 ? new c(this) : new b(this);
    }

    public C0636d0(Object obj) {
        this.f3396a = obj;
    }

    /* renamed from: a */
    public void m3502a(int i6, C0634c0 c0634c0, String str, Bundle bundle) {
    }

    /* renamed from: b */
    public C0634c0 mo3503b(int i6) {
        return null;
    }

    /* renamed from: c */
    public List<C0634c0> m3504c(String str, int i6) {
        return null;
    }

    /* renamed from: d */
    public C0634c0 mo3505d(int i6) {
        return null;
    }

    /* renamed from: e */
    public Object m3506e() {
        return this.f3396a;
    }

    /* renamed from: f */
    public boolean mo3507f(int i6, int i7, Bundle bundle) {
        return false;
    }
}
