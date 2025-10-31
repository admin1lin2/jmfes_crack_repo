package androidx.fragment.app;

import android.util.Log;
import androidx.fragment.app.AbstractC0937y;
import androidx.fragment.app.FragmentManager;
import java.io.PrintWriter;
import java.util.ArrayList;

/* renamed from: androidx.fragment.app.a */
/* loaded from: classes.dex */
final class C0906a extends AbstractC0937y implements FragmentManager.InterfaceC0893l {

    /* renamed from: t */
    final FragmentManager f3981t;

    /* renamed from: u */
    boolean f3982u;

    /* renamed from: v */
    int f3983v;

    /* renamed from: w */
    boolean f3984w;

    C0906a(FragmentManager fragmentManager) {
        super(fragmentManager.m4819t0(), fragmentManager.m4826w0() != null ? fragmentManager.m4826w0().m4993n().getClassLoader() : null);
        this.f3983v = -1;
        this.f3984w = false;
        this.f3981t = fragmentManager;
    }

    C0906a(C0906a c0906a) {
        super(c0906a.f3981t.m4819t0(), c0906a.f3981t.m4826w0() != null ? c0906a.f3981t.m4826w0().m4993n().getClassLoader() : null, c0906a);
        this.f3983v = -1;
        this.f3984w = false;
        this.f3981t = c0906a.f3981t;
        this.f3982u = c0906a.f3982u;
        this.f3983v = c0906a.f3983v;
        this.f3984w = c0906a.f3984w;
    }

    /* renamed from: A */
    void m4885A() {
        FragmentManager fragmentManager;
        int size = this.f4140c.size();
        for (int i6 = 0; i6 < size; i6++) {
            AbstractC0937y.a aVar = this.f4140c.get(i6);
            Fragment fragment = aVar.f4158b;
            if (fragment != null) {
                fragment.f3809r = this.f3984w;
                fragment.m4672z1(false);
                fragment.m4669y1(this.f4145h);
                fragment.m4556B1(this.f4153p, this.f4154q);
            }
            switch (aVar.f4157a) {
                case 1:
                    fragment.m4660v1(aVar.f4160d, aVar.f4161e, aVar.f4162f, aVar.f4163g);
                    this.f3981t.m4817r1(fragment, false);
                    this.f3981t.m4799j(fragment);
                    continue;
                case 2:
                default:
                    throw new IllegalArgumentException("Unknown cmd: " + aVar.f4157a);
                case 3:
                    fragment.m4660v1(aVar.f4160d, aVar.f4161e, aVar.f4162f, aVar.f4163g);
                    this.f3981t.m4795g1(fragment);
                    continue;
                case 4:
                    fragment.m4660v1(aVar.f4160d, aVar.f4161e, aVar.f4162f, aVar.f4163g);
                    this.f3981t.m4760G0(fragment);
                    continue;
                case 5:
                    fragment.m4660v1(aVar.f4160d, aVar.f4161e, aVar.f4162f, aVar.f4163g);
                    this.f3981t.m4817r1(fragment, false);
                    this.f3981t.m4824v1(fragment);
                    continue;
                case 6:
                    fragment.m4660v1(aVar.f4160d, aVar.f4161e, aVar.f4162f, aVar.f4163g);
                    this.f3981t.m4825w(fragment);
                    continue;
                case 7:
                    fragment.m4660v1(aVar.f4160d, aVar.f4161e, aVar.f4162f, aVar.f4163g);
                    this.f3981t.m4817r1(fragment, false);
                    this.f3981t.m4807n(fragment);
                    continue;
                case 8:
                    fragmentManager = this.f3981t;
                    break;
                case 9:
                    fragmentManager = this.f3981t;
                    fragment = null;
                    break;
                case 10:
                    this.f3981t.m4818s1(fragment, aVar.f4165i);
                    continue;
            }
            fragmentManager.m4820t1(fragment);
        }
    }

    /* renamed from: B */
    void m4886B() {
        FragmentManager fragmentManager;
        for (int size = this.f4140c.size() - 1; size >= 0; size--) {
            AbstractC0937y.a aVar = this.f4140c.get(size);
            Fragment fragment = aVar.f4158b;
            if (fragment != null) {
                fragment.f3809r = this.f3984w;
                fragment.m4672z1(true);
                fragment.m4669y1(FragmentManager.m4735m1(this.f4145h));
                fragment.m4556B1(this.f4154q, this.f4153p);
            }
            switch (aVar.f4157a) {
                case 1:
                    fragment.m4660v1(aVar.f4160d, aVar.f4161e, aVar.f4162f, aVar.f4163g);
                    this.f3981t.m4817r1(fragment, true);
                    this.f3981t.m4795g1(fragment);
                    continue;
                case 2:
                default:
                    throw new IllegalArgumentException("Unknown cmd: " + aVar.f4157a);
                case 3:
                    fragment.m4660v1(aVar.f4160d, aVar.f4161e, aVar.f4162f, aVar.f4163g);
                    this.f3981t.m4799j(fragment);
                    continue;
                case 4:
                    fragment.m4660v1(aVar.f4160d, aVar.f4161e, aVar.f4162f, aVar.f4163g);
                    this.f3981t.m4824v1(fragment);
                    continue;
                case 5:
                    fragment.m4660v1(aVar.f4160d, aVar.f4161e, aVar.f4162f, aVar.f4163g);
                    this.f3981t.m4817r1(fragment, true);
                    this.f3981t.m4760G0(fragment);
                    continue;
                case 6:
                    fragment.m4660v1(aVar.f4160d, aVar.f4161e, aVar.f4162f, aVar.f4163g);
                    this.f3981t.m4807n(fragment);
                    continue;
                case 7:
                    fragment.m4660v1(aVar.f4160d, aVar.f4161e, aVar.f4162f, aVar.f4163g);
                    this.f3981t.m4817r1(fragment, true);
                    this.f3981t.m4825w(fragment);
                    continue;
                case 8:
                    fragmentManager = this.f3981t;
                    fragment = null;
                    break;
                case 9:
                    fragmentManager = this.f3981t;
                    break;
                case 10:
                    this.f3981t.m4818s1(fragment, aVar.f4164h);
                    continue;
            }
            fragmentManager.m4820t1(fragment);
        }
    }

    /* renamed from: C */
    Fragment m4887C(ArrayList<Fragment> arrayList, Fragment fragment) {
        Fragment fragment2 = fragment;
        int i6 = 0;
        while (i6 < this.f4140c.size()) {
            AbstractC0937y.a aVar = this.f4140c.get(i6);
            int i7 = aVar.f4157a;
            if (i7 != 1) {
                if (i7 == 2) {
                    Fragment fragment3 = aVar.f4158b;
                    int i8 = fragment3.f3767C;
                    boolean z5 = false;
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        Fragment fragment4 = arrayList.get(size);
                        if (fragment4.f3767C == i8) {
                            if (fragment4 == fragment3) {
                                z5 = true;
                            } else {
                                if (fragment4 == fragment2) {
                                    this.f4140c.add(i6, new AbstractC0937y.a(9, fragment4, true));
                                    i6++;
                                    fragment2 = null;
                                }
                                AbstractC0937y.a aVar2 = new AbstractC0937y.a(3, fragment4, true);
                                aVar2.f4160d = aVar.f4160d;
                                aVar2.f4162f = aVar.f4162f;
                                aVar2.f4161e = aVar.f4161e;
                                aVar2.f4163g = aVar.f4163g;
                                this.f4140c.add(i6, aVar2);
                                arrayList.remove(fragment4);
                                i6++;
                            }
                        }
                    }
                    if (z5) {
                        this.f4140c.remove(i6);
                        i6--;
                    } else {
                        aVar.f4157a = 1;
                        aVar.f4159c = true;
                        arrayList.add(fragment3);
                    }
                } else if (i7 == 3 || i7 == 6) {
                    arrayList.remove(aVar.f4158b);
                    Fragment fragment5 = aVar.f4158b;
                    if (fragment5 == fragment2) {
                        this.f4140c.add(i6, new AbstractC0937y.a(9, fragment5));
                        i6++;
                        fragment2 = null;
                    }
                } else if (i7 != 7) {
                    if (i7 == 8) {
                        this.f4140c.add(i6, new AbstractC0937y.a(9, fragment2, true));
                        aVar.f4159c = true;
                        i6++;
                        fragment2 = aVar.f4158b;
                    }
                }
                i6++;
            }
            arrayList.add(aVar.f4158b);
            i6++;
        }
        return fragment2;
    }

    /* renamed from: D */
    public String m4888D() {
        return this.f4148k;
    }

    /* renamed from: E */
    public void m4889E() {
        if (this.f4156s != null) {
            for (int i6 = 0; i6 < this.f4156s.size(); i6++) {
                this.f4156s.get(i6).run();
            }
            this.f4156s = null;
        }
    }

    /* renamed from: F */
    Fragment m4890F(ArrayList<Fragment> arrayList, Fragment fragment) {
        for (int size = this.f4140c.size() - 1; size >= 0; size--) {
            AbstractC0937y.a aVar = this.f4140c.get(size);
            int i6 = aVar.f4157a;
            if (i6 != 1) {
                if (i6 != 3) {
                    switch (i6) {
                        case 8:
                            fragment = null;
                            break;
                        case 9:
                            fragment = aVar.f4158b;
                            break;
                        case 10:
                            aVar.f4165i = aVar.f4164h;
                            break;
                    }
                }
                arrayList.add(aVar.f4158b);
            }
            arrayList.remove(aVar.f4158b);
        }
        return fragment;
    }

    @Override // androidx.fragment.app.FragmentManager.InterfaceC0893l
    /* renamed from: a */
    public boolean mo4842a(ArrayList<C0906a> arrayList, ArrayList<Boolean> arrayList2) {
        if (FragmentManager.m4705J0(2)) {
            Log.v("FragmentManager", "Run: " + this);
        }
        arrayList.add(this);
        arrayList2.add(Boolean.FALSE);
        if (!this.f4146i) {
            return true;
        }
        this.f3981t.m4797i(this);
        return true;
    }

    @Override // androidx.fragment.app.AbstractC0937y
    /* renamed from: i */
    public int mo4891i() {
        return m4901x(false);
    }

    @Override // androidx.fragment.app.AbstractC0937y
    /* renamed from: j */
    public int mo4892j() {
        return m4901x(true);
    }

    @Override // androidx.fragment.app.AbstractC0937y
    /* renamed from: k */
    public void mo4893k() {
        m5098n();
        this.f3981t.m4788b0(this, false);
    }

    @Override // androidx.fragment.app.AbstractC0937y
    /* renamed from: l */
    public void mo4894l() {
        m5098n();
        this.f3981t.m4788b0(this, true);
    }

    @Override // androidx.fragment.app.AbstractC0937y
    /* renamed from: m */
    public AbstractC0937y mo4895m(Fragment fragment) {
        FragmentManager fragmentManager = fragment.f3815x;
        if (fragmentManager == null || fragmentManager == this.f3981t) {
            return super.mo4895m(fragment);
        }
        throw new IllegalStateException("Cannot detach Fragment attached to a different FragmentManager. Fragment " + fragment.toString() + " is already attached to a FragmentManager.");
    }

    @Override // androidx.fragment.app.AbstractC0937y
    /* renamed from: o */
    void mo4896o(int i6, Fragment fragment, String str, int i7) {
        super.mo4896o(i6, fragment, str, i7);
        fragment.f3815x = this.f3981t;
    }

    @Override // androidx.fragment.app.AbstractC0937y
    /* renamed from: p */
    public AbstractC0937y mo4897p(Fragment fragment) {
        FragmentManager fragmentManager = fragment.f3815x;
        if (fragmentManager == null || fragmentManager == this.f3981t) {
            return super.mo4897p(fragment);
        }
        throw new IllegalStateException("Cannot remove Fragment attached to a different FragmentManager. Fragment " + fragment.toString() + " is already attached to a FragmentManager.");
    }

    @Override // androidx.fragment.app.AbstractC0937y
    /* renamed from: t */
    public AbstractC0937y mo4898t(Fragment fragment) {
        FragmentManager fragmentManager;
        if (fragment == null || (fragmentManager = fragment.f3815x) == null || fragmentManager == this.f3981t) {
            return super.mo4898t(fragment);
        }
        throw new IllegalStateException("Cannot setPrimaryNavigation for Fragment attached to a different FragmentManager. Fragment " + fragment.toString() + " is already attached to a FragmentManager.");
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("BackStackEntry{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        if (this.f3983v >= 0) {
            sb.append(" #");
            sb.append(this.f3983v);
        }
        if (this.f4148k != null) {
            sb.append(" ");
            sb.append(this.f4148k);
        }
        sb.append("}");
        return sb.toString();
    }

    /* renamed from: v */
    void m4899v(int i6) {
        if (this.f4146i) {
            if (FragmentManager.m4705J0(2)) {
                Log.v("FragmentManager", "Bump nesting in " + this + " by " + i6);
            }
            int size = this.f4140c.size();
            for (int i7 = 0; i7 < size; i7++) {
                AbstractC0937y.a aVar = this.f4140c.get(i7);
                Fragment fragment = aVar.f4158b;
                if (fragment != null) {
                    fragment.f3814w += i6;
                    if (FragmentManager.m4705J0(2)) {
                        Log.v("FragmentManager", "Bump nesting of " + aVar.f4158b + " to " + aVar.f4158b.f3814w);
                    }
                }
            }
        }
    }

    /* renamed from: w */
    void m4900w() {
        int size = this.f4140c.size() - 1;
        while (size >= 0) {
            AbstractC0937y.a aVar = this.f4140c.get(size);
            if (aVar.f4159c) {
                if (aVar.f4157a == 8) {
                    aVar.f4159c = false;
                    this.f4140c.remove(size - 1);
                    size--;
                } else {
                    int i6 = aVar.f4158b.f3767C;
                    aVar.f4157a = 2;
                    aVar.f4159c = false;
                    for (int i7 = size - 1; i7 >= 0; i7--) {
                        AbstractC0937y.a aVar2 = this.f4140c.get(i7);
                        if (aVar2.f4159c && aVar2.f4158b.f3767C == i6) {
                            this.f4140c.remove(i7);
                            size--;
                        }
                    }
                }
            }
            size--;
        }
    }

    /* renamed from: x */
    int m4901x(boolean z5) {
        if (this.f3982u) {
            throw new IllegalStateException("commit already called");
        }
        if (FragmentManager.m4705J0(2)) {
            Log.v("FragmentManager", "Commit: " + this);
            PrintWriter printWriter = new PrintWriter(new C0913d0("FragmentManager"));
            m4902y("  ", printWriter);
            printWriter.close();
        }
        this.f3982u = true;
        this.f3983v = this.f4146i ? this.f3981t.m4804l() : -1;
        this.f3981t.m4783Y(this, z5);
        return this.f3983v;
    }

    /* renamed from: y */
    public void m4902y(String str, PrintWriter printWriter) {
        m4903z(str, printWriter, true);
    }

    /* renamed from: z */
    public void m4903z(String str, PrintWriter printWriter, boolean z5) {
        String str2;
        if (z5) {
            printWriter.print(str);
            printWriter.print("mName=");
            printWriter.print(this.f4148k);
            printWriter.print(" mIndex=");
            printWriter.print(this.f3983v);
            printWriter.print(" mCommitted=");
            printWriter.println(this.f3982u);
            if (this.f4145h != 0) {
                printWriter.print(str);
                printWriter.print("mTransition=#");
                printWriter.print(Integer.toHexString(this.f4145h));
            }
            if (this.f4141d != 0 || this.f4142e != 0) {
                printWriter.print(str);
                printWriter.print("mEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f4141d));
                printWriter.print(" mExitAnim=#");
                printWriter.println(Integer.toHexString(this.f4142e));
            }
            if (this.f4143f != 0 || this.f4144g != 0) {
                printWriter.print(str);
                printWriter.print("mPopEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f4143f));
                printWriter.print(" mPopExitAnim=#");
                printWriter.println(Integer.toHexString(this.f4144g));
            }
            if (this.f4149l != 0 || this.f4150m != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbTitleRes=#");
                printWriter.print(Integer.toHexString(this.f4149l));
                printWriter.print(" mBreadCrumbTitleText=");
                printWriter.println(this.f4150m);
            }
            if (this.f4151n != 0 || this.f4152o != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbShortTitleRes=#");
                printWriter.print(Integer.toHexString(this.f4151n));
                printWriter.print(" mBreadCrumbShortTitleText=");
                printWriter.println(this.f4152o);
            }
        }
        if (this.f4140c.isEmpty()) {
            return;
        }
        printWriter.print(str);
        printWriter.println("Operations:");
        int size = this.f4140c.size();
        for (int i6 = 0; i6 < size; i6++) {
            AbstractC0937y.a aVar = this.f4140c.get(i6);
            switch (aVar.f4157a) {
                case 0:
                    str2 = "NULL";
                    break;
                case 1:
                    str2 = "ADD";
                    break;
                case 2:
                    str2 = "REPLACE";
                    break;
                case 3:
                    str2 = "REMOVE";
                    break;
                case 4:
                    str2 = "HIDE";
                    break;
                case 5:
                    str2 = "SHOW";
                    break;
                case 6:
                    str2 = "DETACH";
                    break;
                case 7:
                    str2 = "ATTACH";
                    break;
                case 8:
                    str2 = "SET_PRIMARY_NAV";
                    break;
                case 9:
                    str2 = "UNSET_PRIMARY_NAV";
                    break;
                case 10:
                    str2 = "OP_SET_MAX_LIFECYCLE";
                    break;
                default:
                    str2 = "cmd=" + aVar.f4157a;
                    break;
            }
            printWriter.print(str);
            printWriter.print("  Op #");
            printWriter.print(i6);
            printWriter.print(": ");
            printWriter.print(str2);
            printWriter.print(" ");
            printWriter.println(aVar.f4158b);
            if (z5) {
                if (aVar.f4160d != 0 || aVar.f4161e != 0) {
                    printWriter.print(str);
                    printWriter.print("enterAnim=#");
                    printWriter.print(Integer.toHexString(aVar.f4160d));
                    printWriter.print(" exitAnim=#");
                    printWriter.println(Integer.toHexString(aVar.f4161e));
                }
                if (aVar.f4162f != 0 || aVar.f4163g != 0) {
                    printWriter.print(str);
                    printWriter.print("popEnterAnim=#");
                    printWriter.print(Integer.toHexString(aVar.f4162f));
                    printWriter.print(" popExitAnim=#");
                    printWriter.println(Integer.toHexString(aVar.f4163g));
                }
            }
        }
    }
}
