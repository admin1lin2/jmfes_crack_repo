package androidx.fragment.app;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* renamed from: androidx.fragment.app.x */
/* loaded from: classes.dex */
class C0936x {

    /* renamed from: a */
    private final ArrayList<Fragment> f4134a = new ArrayList<>();

    /* renamed from: b */
    private final HashMap<String, C0935w> f4135b = new HashMap<>();

    /* renamed from: c */
    private final HashMap<String, FragmentState> f4136c = new HashMap<>();

    /* renamed from: d */
    private C0933u f4137d;

    C0936x() {
    }

    /* renamed from: A */
    void m5063A(C0933u c0933u) {
        this.f4137d = c0933u;
    }

    /* renamed from: B */
    FragmentState m5064B(String str, FragmentState fragmentState) {
        return fragmentState != null ? this.f4136c.put(str, fragmentState) : this.f4136c.remove(str);
    }

    /* renamed from: a */
    void m5065a(Fragment fragment) {
        if (this.f4134a.contains(fragment)) {
            throw new IllegalStateException("Fragment already added: " + fragment);
        }
        synchronized (this.f4134a) {
            this.f4134a.add(fragment);
        }
        fragment.f3807p = true;
    }

    /* renamed from: b */
    void m5066b() {
        this.f4135b.values().removeAll(Collections.singleton(null));
    }

    /* renamed from: c */
    boolean m5067c(String str) {
        return this.f4135b.get(str) != null;
    }

    /* renamed from: d */
    void m5068d(int i6) {
        for (C0935w c0935w : this.f4135b.values()) {
            if (c0935w != null) {
                c0935w.m5060t(i6);
            }
        }
    }

    /* renamed from: e */
    void m5069e(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        String str2 = str + "    ";
        if (!this.f4135b.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Active Fragments:");
            for (C0935w c0935w : this.f4135b.values()) {
                printWriter.print(str);
                if (c0935w != null) {
                    Fragment m5053k = c0935w.m5053k();
                    printWriter.println(m5053k);
                    m5053k.m4616f(str2, fileDescriptor, printWriter, strArr);
                } else {
                    printWriter.println("null");
                }
            }
        }
        int size = this.f4134a.size();
        if (size > 0) {
            printWriter.print(str);
            printWriter.println("Added Fragments:");
            for (int i6 = 0; i6 < size; i6++) {
                Fragment fragment = this.f4134a.get(i6);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i6);
                printWriter.print(": ");
                printWriter.println(fragment.toString());
            }
        }
    }

    /* renamed from: f */
    Fragment m5070f(String str) {
        C0935w c0935w = this.f4135b.get(str);
        if (c0935w != null) {
            return c0935w.m5053k();
        }
        return null;
    }

    /* renamed from: g */
    Fragment m5071g(int i6) {
        for (int size = this.f4134a.size() - 1; size >= 0; size--) {
            Fragment fragment = this.f4134a.get(size);
            if (fragment != null && fragment.f3766B == i6) {
                return fragment;
            }
        }
        for (C0935w c0935w : this.f4135b.values()) {
            if (c0935w != null) {
                Fragment m5053k = c0935w.m5053k();
                if (m5053k.f3766B == i6) {
                    return m5053k;
                }
            }
        }
        return null;
    }

    /* renamed from: h */
    Fragment m5072h(String str) {
        if (str != null) {
            for (int size = this.f4134a.size() - 1; size >= 0; size--) {
                Fragment fragment = this.f4134a.get(size);
                if (fragment != null && str.equals(fragment.f3768D)) {
                    return fragment;
                }
            }
        }
        if (str == null) {
            return null;
        }
        for (C0935w c0935w : this.f4135b.values()) {
            if (c0935w != null) {
                Fragment m5053k = c0935w.m5053k();
                if (str.equals(m5053k.f3768D)) {
                    return m5053k;
                }
            }
        }
        return null;
    }

    /* renamed from: i */
    Fragment m5073i(String str) {
        Fragment m4621h;
        for (C0935w c0935w : this.f4135b.values()) {
            if (c0935w != null && (m4621h = c0935w.m5053k().m4621h(str)) != null) {
                return m4621h;
            }
        }
        return null;
    }

    /* renamed from: j */
    int m5074j(Fragment fragment) {
        View view;
        View view2;
        ViewGroup viewGroup = fragment.f3776L;
        if (viewGroup == null) {
            return -1;
        }
        int indexOf = this.f4134a.indexOf(fragment);
        for (int i6 = indexOf - 1; i6 >= 0; i6--) {
            Fragment fragment2 = this.f4134a.get(i6);
            if (fragment2.f3776L == viewGroup && (view2 = fragment2.f3777M) != null) {
                return viewGroup.indexOfChild(view2) + 1;
            }
        }
        while (true) {
            indexOf++;
            if (indexOf >= this.f4134a.size()) {
                return -1;
            }
            Fragment fragment3 = this.f4134a.get(indexOf);
            if (fragment3.f3776L == viewGroup && (view = fragment3.f3777M) != null) {
                return viewGroup.indexOfChild(view);
            }
        }
    }

    /* renamed from: k */
    List<C0935w> m5075k() {
        ArrayList arrayList = new ArrayList();
        for (C0935w c0935w : this.f4135b.values()) {
            if (c0935w != null) {
                arrayList.add(c0935w);
            }
        }
        return arrayList;
    }

    /* renamed from: l */
    List<Fragment> m5076l() {
        ArrayList arrayList = new ArrayList();
        Iterator<C0935w> it = this.f4135b.values().iterator();
        while (it.hasNext()) {
            C0935w next = it.next();
            arrayList.add(next != null ? next.m5053k() : null);
        }
        return arrayList;
    }

    /* renamed from: m */
    ArrayList<FragmentState> m5077m() {
        return new ArrayList<>(this.f4136c.values());
    }

    /* renamed from: n */
    C0935w m5078n(String str) {
        return this.f4135b.get(str);
    }

    /* renamed from: o */
    List<Fragment> m5079o() {
        ArrayList arrayList;
        if (this.f4134a.isEmpty()) {
            return Collections.emptyList();
        }
        synchronized (this.f4134a) {
            arrayList = new ArrayList(this.f4134a);
        }
        return arrayList;
    }

    /* renamed from: p */
    C0933u m5080p() {
        return this.f4137d;
    }

    /* renamed from: q */
    FragmentState m5081q(String str) {
        return this.f4136c.get(str);
    }

    /* renamed from: r */
    void m5082r(C0935w c0935w) {
        Fragment m5053k = c0935w.m5053k();
        if (m5067c(m5053k.f3801j)) {
            return;
        }
        this.f4135b.put(m5053k.f3801j, c0935w);
        if (m5053k.f3772H) {
            if (m5053k.f3771G) {
                this.f4137d.m5028g(m5053k);
            } else {
                this.f4137d.m5036q(m5053k);
            }
            m5053k.f3772H = false;
        }
        if (FragmentManager.m4705J0(2)) {
            Log.v("FragmentManager", "Added fragment to active set " + m5053k);
        }
    }

    /* renamed from: s */
    void m5083s(C0935w c0935w) {
        Fragment m5053k = c0935w.m5053k();
        if (m5053k.f3771G) {
            this.f4137d.m5036q(m5053k);
        }
        if (this.f4135b.put(m5053k.f3801j, null) != null && FragmentManager.m4705J0(2)) {
            Log.v("FragmentManager", "Removed fragment from active set " + m5053k);
        }
    }

    /* renamed from: t */
    void m5084t() {
        Iterator<Fragment> it = this.f4134a.iterator();
        while (it.hasNext()) {
            C0935w c0935w = this.f4135b.get(it.next().f3801j);
            if (c0935w != null) {
                c0935w.m5054m();
            }
        }
        for (C0935w c0935w2 : this.f4135b.values()) {
            if (c0935w2 != null) {
                c0935w2.m5054m();
                Fragment m5053k = c0935w2.m5053k();
                if (m5053k.f3808q && !m5053k.m4614e0()) {
                    if (m5053k.f3809r && !this.f4136c.containsKey(m5053k.f3801j)) {
                        c0935w2.m5058r();
                    }
                    m5083s(c0935w2);
                }
            }
        }
    }

    /* renamed from: u */
    void m5085u(Fragment fragment) {
        synchronized (this.f4134a) {
            this.f4134a.remove(fragment);
        }
        fragment.f3807p = false;
    }

    /* renamed from: v */
    void m5086v() {
        this.f4135b.clear();
    }

    /* renamed from: w */
    void m5087w(List<String> list) {
        this.f4134a.clear();
        if (list != null) {
            for (String str : list) {
                Fragment m5070f = m5070f(str);
                if (m5070f == null) {
                    throw new IllegalStateException("No instantiated fragment for (" + str + ")");
                }
                if (FragmentManager.m4705J0(2)) {
                    Log.v("FragmentManager", "restoreSaveState: added (" + str + "): " + m5070f);
                }
                m5065a(m5070f);
            }
        }
    }

    /* renamed from: x */
    void m5088x(ArrayList<FragmentState> arrayList) {
        this.f4136c.clear();
        Iterator<FragmentState> it = arrayList.iterator();
        while (it.hasNext()) {
            FragmentState next = it.next();
            this.f4136c.put(next.f3934f, next);
        }
    }

    /* renamed from: y */
    ArrayList<String> m5089y() {
        ArrayList<String> arrayList = new ArrayList<>(this.f4135b.size());
        for (C0935w c0935w : this.f4135b.values()) {
            if (c0935w != null) {
                Fragment m5053k = c0935w.m5053k();
                c0935w.m5058r();
                arrayList.add(m5053k.f3801j);
                if (FragmentManager.m4705J0(2)) {
                    Log.v("FragmentManager", "Saved state of " + m5053k + ": " + m5053k.f3797f);
                }
            }
        }
        return arrayList;
    }

    /* renamed from: z */
    ArrayList<String> m5090z() {
        synchronized (this.f4134a) {
            if (this.f4134a.isEmpty()) {
                return null;
            }
            ArrayList<String> arrayList = new ArrayList<>(this.f4134a.size());
            Iterator<Fragment> it = this.f4134a.iterator();
            while (it.hasNext()) {
                Fragment next = it.next();
                arrayList.add(next.f3801j);
                if (FragmentManager.m4705J0(2)) {
                    Log.v("FragmentManager", "saveAllState: adding fragment (" + next.f3801j + "): " + next);
                }
            }
            return arrayList;
        }
    }
}
