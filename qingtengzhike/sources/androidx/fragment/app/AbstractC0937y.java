package androidx.fragment.app;

import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.C0664b1;
import androidx.fragment.app.strictmode.FragmentStrictMode;
import androidx.lifecycle.Lifecycle;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: androidx.fragment.app.y */
/* loaded from: classes.dex */
public abstract class AbstractC0937y {

    /* renamed from: a */
    private final C0921k f4138a;

    /* renamed from: b */
    private final ClassLoader f4139b;

    /* renamed from: c */
    ArrayList<a> f4140c;

    /* renamed from: d */
    int f4141d;

    /* renamed from: e */
    int f4142e;

    /* renamed from: f */
    int f4143f;

    /* renamed from: g */
    int f4144g;

    /* renamed from: h */
    int f4145h;

    /* renamed from: i */
    boolean f4146i;

    /* renamed from: j */
    boolean f4147j;

    /* renamed from: k */
    String f4148k;

    /* renamed from: l */
    int f4149l;

    /* renamed from: m */
    CharSequence f4150m;

    /* renamed from: n */
    int f4151n;

    /* renamed from: o */
    CharSequence f4152o;

    /* renamed from: p */
    ArrayList<String> f4153p;

    /* renamed from: q */
    ArrayList<String> f4154q;

    /* renamed from: r */
    boolean f4155r;

    /* renamed from: s */
    ArrayList<Runnable> f4156s;

    /* renamed from: androidx.fragment.app.y$a */
    static final class a {

        /* renamed from: a */
        int f4157a;

        /* renamed from: b */
        Fragment f4158b;

        /* renamed from: c */
        boolean f4159c;

        /* renamed from: d */
        int f4160d;

        /* renamed from: e */
        int f4161e;

        /* renamed from: f */
        int f4162f;

        /* renamed from: g */
        int f4163g;

        /* renamed from: h */
        Lifecycle.State f4164h;

        /* renamed from: i */
        Lifecycle.State f4165i;

        a() {
        }

        a(int i6, Fragment fragment) {
            this.f4157a = i6;
            this.f4158b = fragment;
            this.f4159c = false;
            Lifecycle.State state = Lifecycle.State.RESUMED;
            this.f4164h = state;
            this.f4165i = state;
        }

        a(int i6, Fragment fragment, boolean z5) {
            this.f4157a = i6;
            this.f4158b = fragment;
            this.f4159c = z5;
            Lifecycle.State state = Lifecycle.State.RESUMED;
            this.f4164h = state;
            this.f4165i = state;
        }

        a(a aVar) {
            this.f4157a = aVar.f4157a;
            this.f4158b = aVar.f4158b;
            this.f4159c = aVar.f4159c;
            this.f4160d = aVar.f4160d;
            this.f4161e = aVar.f4161e;
            this.f4162f = aVar.f4162f;
            this.f4163g = aVar.f4163g;
            this.f4164h = aVar.f4164h;
            this.f4165i = aVar.f4165i;
        }
    }

    AbstractC0937y(C0921k c0921k, ClassLoader classLoader) {
        this.f4140c = new ArrayList<>();
        this.f4147j = true;
        this.f4155r = false;
        this.f4138a = c0921k;
        this.f4139b = classLoader;
    }

    AbstractC0937y(C0921k c0921k, ClassLoader classLoader, AbstractC0937y abstractC0937y) {
        this(c0921k, classLoader);
        Iterator<a> it = abstractC0937y.f4140c.iterator();
        while (it.hasNext()) {
            this.f4140c.add(new a(it.next()));
        }
        this.f4141d = abstractC0937y.f4141d;
        this.f4142e = abstractC0937y.f4142e;
        this.f4143f = abstractC0937y.f4143f;
        this.f4144g = abstractC0937y.f4144g;
        this.f4145h = abstractC0937y.f4145h;
        this.f4146i = abstractC0937y.f4146i;
        this.f4147j = abstractC0937y.f4147j;
        this.f4148k = abstractC0937y.f4148k;
        this.f4151n = abstractC0937y.f4151n;
        this.f4152o = abstractC0937y.f4152o;
        this.f4149l = abstractC0937y.f4149l;
        this.f4150m = abstractC0937y.f4150m;
        if (abstractC0937y.f4153p != null) {
            ArrayList<String> arrayList = new ArrayList<>();
            this.f4153p = arrayList;
            arrayList.addAll(abstractC0937y.f4153p);
        }
        if (abstractC0937y.f4154q != null) {
            ArrayList<String> arrayList2 = new ArrayList<>();
            this.f4154q = arrayList2;
            arrayList2.addAll(abstractC0937y.f4154q);
        }
        this.f4155r = abstractC0937y.f4155r;
    }

    /* renamed from: b */
    public AbstractC0937y m5091b(int i6, Fragment fragment, String str) {
        mo4896o(i6, fragment, str, 1);
        return this;
    }

    /* renamed from: c */
    AbstractC0937y m5092c(ViewGroup viewGroup, Fragment fragment, String str) {
        fragment.f3776L = viewGroup;
        return m5091b(viewGroup.getId(), fragment, str);
    }

    /* renamed from: d */
    public AbstractC0937y m5093d(Fragment fragment, String str) {
        mo4896o(0, fragment, str, 1);
        return this;
    }

    /* renamed from: e */
    void m5094e(a aVar) {
        this.f4140c.add(aVar);
        aVar.f4160d = this.f4141d;
        aVar.f4161e = this.f4142e;
        aVar.f4162f = this.f4143f;
        aVar.f4163g = this.f4144g;
    }

    /* renamed from: f */
    public AbstractC0937y m5095f(View view, String str) {
        if (C0938z.m5107e()) {
            String m3575N = C0664b1.m3575N(view);
            if (m3575N == null) {
                throw new IllegalArgumentException("Unique transitionNames are required for all sharedElements");
            }
            if (this.f4153p == null) {
                this.f4153p = new ArrayList<>();
                this.f4154q = new ArrayList<>();
            } else {
                if (this.f4154q.contains(str)) {
                    throw new IllegalArgumentException("A shared element with the target name '" + str + "' has already been added to the transaction.");
                }
                if (this.f4153p.contains(m3575N)) {
                    throw new IllegalArgumentException("A shared element with the source name '" + m3575N + "' has already been added to the transaction.");
                }
            }
            this.f4153p.add(m3575N);
            this.f4154q.add(str);
        }
        return this;
    }

    /* renamed from: g */
    public AbstractC0937y m5096g(String str) {
        if (!this.f4147j) {
            throw new IllegalStateException("This FragmentTransaction is not allowed to be added to the back stack.");
        }
        this.f4146i = true;
        this.f4148k = str;
        return this;
    }

    /* renamed from: h */
    public AbstractC0937y m5097h(Fragment fragment) {
        m5094e(new a(7, fragment));
        return this;
    }

    /* renamed from: i */
    public abstract int mo4891i();

    /* renamed from: j */
    public abstract int mo4892j();

    /* renamed from: k */
    public abstract void mo4893k();

    /* renamed from: l */
    public abstract void mo4894l();

    /* renamed from: m */
    public AbstractC0937y mo4895m(Fragment fragment) {
        m5094e(new a(6, fragment));
        return this;
    }

    /* renamed from: n */
    public AbstractC0937y m5098n() {
        if (this.f4146i) {
            throw new IllegalStateException("This transaction is already being added to the back stack");
        }
        this.f4147j = false;
        return this;
    }

    /* renamed from: o */
    void mo4896o(int i6, Fragment fragment, String str, int i7) {
        String str2 = fragment.f3785U;
        if (str2 != null) {
            FragmentStrictMode.m5015f(fragment, str2);
        }
        Class<?> cls = fragment.getClass();
        int modifiers = cls.getModifiers();
        if (cls.isAnonymousClass() || !Modifier.isPublic(modifiers) || (cls.isMemberClass() && !Modifier.isStatic(modifiers))) {
            throw new IllegalStateException("Fragment " + cls.getCanonicalName() + " must be a public static class to be  properly recreated from instance state.");
        }
        if (str != null) {
            String str3 = fragment.f3768D;
            if (str3 != null && !str.equals(str3)) {
                throw new IllegalStateException("Can't change tag of fragment " + fragment + ": was " + fragment.f3768D + " now " + str);
            }
            fragment.f3768D = str;
        }
        if (i6 != 0) {
            if (i6 == -1) {
                throw new IllegalArgumentException("Can't add fragment " + fragment + " with tag " + str + " to container view with no id");
            }
            int i8 = fragment.f3766B;
            if (i8 != 0 && i8 != i6) {
                throw new IllegalStateException("Can't change container ID of fragment " + fragment + ": was " + fragment.f3766B + " now " + i6);
            }
            fragment.f3766B = i6;
            fragment.f3767C = i6;
        }
        m5094e(new a(i7, fragment));
    }

    /* renamed from: p */
    public AbstractC0937y mo4897p(Fragment fragment) {
        m5094e(new a(3, fragment));
        return this;
    }

    /* renamed from: q */
    public AbstractC0937y m5099q(int i6, Fragment fragment) {
        return m5100r(i6, fragment, null);
    }

    /* renamed from: r */
    public AbstractC0937y m5100r(int i6, Fragment fragment, String str) {
        if (i6 == 0) {
            throw new IllegalArgumentException("Must use non-zero containerViewId");
        }
        mo4896o(i6, fragment, str, 2);
        return this;
    }

    /* renamed from: s */
    public AbstractC0937y m5101s(int i6, int i7, int i8, int i9) {
        this.f4141d = i6;
        this.f4142e = i7;
        this.f4143f = i8;
        this.f4144g = i9;
        return this;
    }

    /* renamed from: t */
    public AbstractC0937y mo4898t(Fragment fragment) {
        m5094e(new a(8, fragment));
        return this;
    }

    /* renamed from: u */
    public AbstractC0937y m5102u(boolean z5) {
        this.f4155r = z5;
        return this;
    }
}
