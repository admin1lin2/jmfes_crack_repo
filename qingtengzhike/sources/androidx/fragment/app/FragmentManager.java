package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.AbstractC0088g;
import androidx.activity.OnBackPressedDispatcher;
import androidx.activity.result.AbstractC0095b;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.IntentSenderRequest;
import androidx.activity.result.InterfaceC0094a;
import androidx.core.app.C0491r;
import androidx.core.app.C0495v;
import androidx.core.app.InterfaceC0493t;
import androidx.core.app.InterfaceC0494u;
import androidx.core.content.InterfaceC0506e;
import androidx.core.content.InterfaceC0507f;
import androidx.core.util.InterfaceC0615a;
import androidx.core.view.InterfaceC0723l0;
import androidx.core.view.InterfaceC0772v;
import androidx.fragment.app.AbstractC0937y;
import androidx.fragment.app.strictmode.FragmentStrictMode;
import androidx.lifecycle.C0982g0;
import androidx.lifecycle.InterfaceC0984h0;
import androidx.lifecycle.InterfaceC0990l;
import androidx.lifecycle.InterfaceC0992n;
import androidx.lifecycle.Lifecycle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import p007b.AbstractC1328a;
import p030e0.C2403b;

/* loaded from: classes.dex */
public abstract class FragmentManager {

    /* renamed from: S */
    private static boolean f3857S = false;

    /* renamed from: D */
    private AbstractC0095b<Intent> f3861D;

    /* renamed from: E */
    private AbstractC0095b<IntentSenderRequest> f3862E;

    /* renamed from: F */
    private AbstractC0095b<String[]> f3863F;

    /* renamed from: H */
    private boolean f3865H;

    /* renamed from: I */
    private boolean f3866I;

    /* renamed from: J */
    private boolean f3867J;

    /* renamed from: K */
    private boolean f3868K;

    /* renamed from: L */
    private boolean f3869L;

    /* renamed from: M */
    private ArrayList<C0906a> f3870M;

    /* renamed from: N */
    private ArrayList<Boolean> f3871N;

    /* renamed from: O */
    private ArrayList<Fragment> f3872O;

    /* renamed from: P */
    private C0933u f3873P;

    /* renamed from: Q */
    private FragmentStrictMode.C0931b f3874Q;

    /* renamed from: b */
    private boolean f3877b;

    /* renamed from: d */
    ArrayList<C0906a> f3879d;

    /* renamed from: e */
    private ArrayList<Fragment> f3880e;

    /* renamed from: g */
    private OnBackPressedDispatcher f3882g;

    /* renamed from: m */
    private ArrayList<InterfaceC0892k> f3888m;

    /* renamed from: v */
    private AbstractC0922l<?> f3897v;

    /* renamed from: w */
    private AbstractC0919i f3898w;

    /* renamed from: x */
    private Fragment f3899x;

    /* renamed from: y */
    Fragment f3900y;

    /* renamed from: a */
    private final ArrayList<InterfaceC0893l> f3876a = new ArrayList<>();

    /* renamed from: c */
    private final C0936x f3878c = new C0936x();

    /* renamed from: f */
    private final LayoutInflaterFactory2C0923m f3881f = new LayoutInflaterFactory2C0923m(this);

    /* renamed from: h */
    private final AbstractC0088g f3883h = new C0883b(false);

    /* renamed from: i */
    private final AtomicInteger f3884i = new AtomicInteger();

    /* renamed from: j */
    private final Map<String, BackStackState> f3885j = Collections.synchronizedMap(new HashMap());

    /* renamed from: k */
    private final Map<String, Bundle> f3886k = Collections.synchronizedMap(new HashMap());

    /* renamed from: l */
    private final Map<String, Object> f3887l = Collections.synchronizedMap(new HashMap());

    /* renamed from: n */
    private final C0924n f3889n = new C0924n(this);

    /* renamed from: o */
    private final CopyOnWriteArrayList<InterfaceC0934v> f3890o = new CopyOnWriteArrayList<>();

    /* renamed from: p */
    private final InterfaceC0615a<Configuration> f3891p = new InterfaceC0615a() { // from class: androidx.fragment.app.o
        @Override // androidx.core.util.InterfaceC0615a
        public final void accept(Object obj) {
            FragmentManager.this.m4711S0((Configuration) obj);
        }
    };

    /* renamed from: q */
    private final InterfaceC0615a<Integer> f3892q = new InterfaceC0615a() { // from class: androidx.fragment.app.p
        @Override // androidx.core.util.InterfaceC0615a
        public final void accept(Object obj) {
            FragmentManager.this.m4712T0((Integer) obj);
        }
    };

    /* renamed from: r */
    private final InterfaceC0615a<C0491r> f3893r = new InterfaceC0615a() { // from class: androidx.fragment.app.q
        @Override // androidx.core.util.InterfaceC0615a
        public final void accept(Object obj) {
            FragmentManager.this.m4713U0((C0491r) obj);
        }
    };

    /* renamed from: s */
    private final InterfaceC0615a<C0495v> f3894s = new InterfaceC0615a() { // from class: androidx.fragment.app.r
        @Override // androidx.core.util.InterfaceC0615a
        public final void accept(Object obj) {
            FragmentManager.this.m4715V0((C0495v) obj);
        }
    };

    /* renamed from: t */
    private final InterfaceC0723l0 f3895t = new C0884c();

    /* renamed from: u */
    int f3896u = -1;

    /* renamed from: z */
    private C0921k f3901z = null;

    /* renamed from: A */
    private C0921k f3858A = new C0885d();

    /* renamed from: B */
    private InterfaceC0915e0 f3859B = null;

    /* renamed from: C */
    private InterfaceC0915e0 f3860C = new C0886e();

    /* renamed from: G */
    ArrayDeque<LaunchedFragmentInfo> f3864G = new ArrayDeque<>();

    /* renamed from: R */
    private Runnable f3875R = new RunnableC0887f();

    /* renamed from: androidx.fragment.app.FragmentManager$6 */
    class C08806 implements InterfaceC0990l {

        /* renamed from: c */
        final /* synthetic */ String f3902c;

        /* renamed from: f */
        final /* synthetic */ Lifecycle f3903f;

        /* renamed from: g */
        final /* synthetic */ FragmentManager f3904g;

        @Override // androidx.lifecycle.InterfaceC0990l
        /* renamed from: d */
        public void mo217d(InterfaceC0992n interfaceC0992n, Lifecycle.Event event) {
            if (event == Lifecycle.Event.ON_START && ((Bundle) this.f3904g.f3886k.get(this.f3902c)) != null) {
                throw null;
            }
            if (event == Lifecycle.Event.ON_DESTROY) {
                this.f3903f.mo5223c(this);
                this.f3904g.f3887l.remove(this.f3902c);
            }
        }
    }

    @SuppressLint({"BanParcelableUsage"})
    static class LaunchedFragmentInfo implements Parcelable {
        public static final Parcelable.Creator<LaunchedFragmentInfo> CREATOR = new C0881a();

        /* renamed from: c */
        String f3905c;

        /* renamed from: f */
        int f3906f;

        /* renamed from: androidx.fragment.app.FragmentManager$LaunchedFragmentInfo$a */
        class C0881a implements Parcelable.Creator<LaunchedFragmentInfo> {
            C0881a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public LaunchedFragmentInfo createFromParcel(Parcel parcel) {
                return new LaunchedFragmentInfo(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public LaunchedFragmentInfo[] newArray(int i6) {
                return new LaunchedFragmentInfo[i6];
            }
        }

        LaunchedFragmentInfo(Parcel parcel) {
            this.f3905c = parcel.readString();
            this.f3906f = parcel.readInt();
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i6) {
            parcel.writeString(this.f3905c);
            parcel.writeInt(this.f3906f);
        }
    }

    /* renamed from: androidx.fragment.app.FragmentManager$a */
    class C0882a implements InterfaceC0094a<Map<String, Boolean>> {
        C0882a() {
        }

        @Override // androidx.activity.result.InterfaceC0094a
        @SuppressLint({"SyntheticAccessor"})
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo242a(Map<String, Boolean> map) {
            StringBuilder sb;
            String[] strArr = (String[]) map.keySet().toArray(new String[0]);
            ArrayList arrayList = new ArrayList(map.values());
            int[] iArr = new int[arrayList.size()];
            for (int i6 = 0; i6 < arrayList.size(); i6++) {
                iArr[i6] = ((Boolean) arrayList.get(i6)).booleanValue() ? 0 : -1;
            }
            LaunchedFragmentInfo pollFirst = FragmentManager.this.f3864G.pollFirst();
            if (pollFirst == null) {
                sb = new StringBuilder();
                sb.append("No permissions were requested for ");
                sb.append(this);
            } else {
                String str = pollFirst.f3905c;
                int i7 = pollFirst.f3906f;
                Fragment m5073i = FragmentManager.this.f3878c.m5073i(str);
                if (m5073i != null) {
                    m5073i.mo4574J0(i7, strArr, iArr);
                    return;
                } else {
                    sb = new StringBuilder();
                    sb.append("Permission request result delivered for unknown Fragment ");
                    sb.append(str);
                }
            }
            Log.w("FragmentManager", sb.toString());
        }
    }

    /* renamed from: androidx.fragment.app.FragmentManager$b */
    class C0883b extends AbstractC0088g {
        C0883b(boolean z5) {
            super(z5);
        }

        @Override // androidx.activity.AbstractC0088g
        /* renamed from: b */
        public void mo229b() {
            FragmentManager.this.m4758F0();
        }
    }

    /* renamed from: androidx.fragment.app.FragmentManager$c */
    class C0884c implements InterfaceC0723l0 {
        C0884c() {
        }

        @Override // androidx.core.view.InterfaceC0723l0
        /* renamed from: a */
        public boolean mo3978a(MenuItem menuItem) {
            return FragmentManager.this.m4765J(menuItem);
        }

        @Override // androidx.core.view.InterfaceC0723l0
        /* renamed from: b */
        public void mo3979b(Menu menu) {
            FragmentManager.this.m4766K(menu);
        }

        @Override // androidx.core.view.InterfaceC0723l0
        /* renamed from: c */
        public void mo3980c(Menu menu, MenuInflater menuInflater) {
            FragmentManager.this.m4752C(menu, menuInflater);
        }

        @Override // androidx.core.view.InterfaceC0723l0
        /* renamed from: d */
        public void mo3981d(Menu menu) {
            FragmentManager.this.m4771O(menu);
        }
    }

    /* renamed from: androidx.fragment.app.FragmentManager$d */
    class C0885d extends C0921k {
        C0885d() {
        }

        @Override // androidx.fragment.app.C0921k
        /* renamed from: a */
        public Fragment mo4836a(ClassLoader classLoader, String str) {
            return FragmentManager.this.m4826w0().m4974f(FragmentManager.this.m4826w0().m4993n(), str, null);
        }
    }

    /* renamed from: androidx.fragment.app.FragmentManager$e */
    class C0886e implements InterfaceC0915e0 {
        C0886e() {
        }

        @Override // androidx.fragment.app.InterfaceC0915e0
        /* renamed from: a */
        public SpecialEffectsController mo4837a(ViewGroup viewGroup) {
            return new C0908b(viewGroup);
        }
    }

    /* renamed from: androidx.fragment.app.FragmentManager$f */
    class RunnableC0887f implements Runnable {
        RunnableC0887f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            FragmentManager.this.m4786a0(true);
        }
    }

    /* renamed from: androidx.fragment.app.FragmentManager$g */
    class C0888g implements InterfaceC0934v {

        /* renamed from: c */
        final /* synthetic */ Fragment f3913c;

        C0888g(Fragment fragment) {
            this.f3913c = fragment;
        }

        @Override // androidx.fragment.app.InterfaceC0934v
        /* renamed from: b */
        public void mo4698b(FragmentManager fragmentManager, Fragment fragment) {
            this.f3913c.m4638n0(fragment);
        }
    }

    /* renamed from: androidx.fragment.app.FragmentManager$h */
    class C0889h implements InterfaceC0094a<ActivityResult> {
        C0889h() {
        }

        @Override // androidx.activity.result.InterfaceC0094a
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo242a(ActivityResult activityResult) {
            LaunchedFragmentInfo pollFirst = FragmentManager.this.f3864G.pollFirst();
            if (pollFirst == null) {
                Log.w("FragmentManager", "No Activities were started for result for " + this);
                return;
            }
            String str = pollFirst.f3905c;
            int i6 = pollFirst.f3906f;
            Fragment m5073i = FragmentManager.this.f3878c.m5073i(str);
            if (m5073i != null) {
                m5073i.m4631k0(i6, activityResult.m237m(), activityResult.m236f());
                return;
            }
            Log.w("FragmentManager", "Activity result delivered for unknown Fragment " + str);
        }
    }

    /* renamed from: androidx.fragment.app.FragmentManager$i */
    class C0890i implements InterfaceC0094a<ActivityResult> {
        C0890i() {
        }

        @Override // androidx.activity.result.InterfaceC0094a
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo242a(ActivityResult activityResult) {
            LaunchedFragmentInfo pollFirst = FragmentManager.this.f3864G.pollFirst();
            if (pollFirst == null) {
                Log.w("FragmentManager", "No IntentSenders were started for " + this);
                return;
            }
            String str = pollFirst.f3905c;
            int i6 = pollFirst.f3906f;
            Fragment m5073i = FragmentManager.this.f3878c.m5073i(str);
            if (m5073i != null) {
                m5073i.m4631k0(i6, activityResult.m237m(), activityResult.m236f());
                return;
            }
            Log.w("FragmentManager", "Intent Sender result delivered for unknown Fragment " + str);
        }
    }

    /* renamed from: androidx.fragment.app.FragmentManager$j */
    static class C0891j extends AbstractC1328a<IntentSenderRequest, ActivityResult> {
        C0891j() {
        }

        @Override // p007b.AbstractC1328a
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ActivityResult mo4840a(int i6, Intent intent) {
            return new ActivityResult(i6, intent);
        }
    }

    /* renamed from: androidx.fragment.app.FragmentManager$k */
    public interface InterfaceC0892k {
        void onBackStackChanged();
    }

    /* renamed from: androidx.fragment.app.FragmentManager$l */
    interface InterfaceC0893l {
        /* renamed from: a */
        boolean mo4842a(ArrayList<C0906a> arrayList, ArrayList<Boolean> arrayList2);
    }

    /* renamed from: androidx.fragment.app.FragmentManager$m */
    private class C0894m implements InterfaceC0893l {

        /* renamed from: a */
        final String f3917a;

        /* renamed from: b */
        final int f3918b;

        /* renamed from: c */
        final int f3919c;

        C0894m(String str, int i6, int i7) {
            this.f3917a = str;
            this.f3918b = i6;
            this.f3919c = i7;
        }

        @Override // androidx.fragment.app.FragmentManager.InterfaceC0893l
        /* renamed from: a */
        public boolean mo4842a(ArrayList<C0906a> arrayList, ArrayList<Boolean> arrayList2) {
            Fragment fragment = FragmentManager.this.f3900y;
            if (fragment == null || this.f3918b >= 0 || this.f3917a != null || !fragment.m4642p().m4790c1()) {
                return FragmentManager.this.m4794f1(arrayList, arrayList2, this.f3917a, this.f3918b, this.f3919c);
            }
            return false;
        }
    }

    /* renamed from: androidx.fragment.app.FragmentManager$n */
    private class C0895n implements InterfaceC0893l {

        /* renamed from: a */
        private final String f3921a;

        C0895n(String str) {
            this.f3921a = str;
        }

        @Override // androidx.fragment.app.FragmentManager.InterfaceC0893l
        /* renamed from: a */
        public boolean mo4842a(ArrayList<C0906a> arrayList, ArrayList<Boolean> arrayList2) {
            return FragmentManager.this.m4803k1(arrayList, arrayList2, this.f3921a);
        }
    }

    /* renamed from: androidx.fragment.app.FragmentManager$o */
    private class C0896o implements InterfaceC0893l {

        /* renamed from: a */
        private final String f3923a;

        C0896o(String str) {
            this.f3923a = str;
        }

        @Override // androidx.fragment.app.FragmentManager.InterfaceC0893l
        /* renamed from: a */
        public boolean mo4842a(ArrayList<C0906a> arrayList, ArrayList<Boolean> arrayList2) {
            return FragmentManager.this.m4814p1(arrayList, arrayList2, this.f3923a);
        }
    }

    /* renamed from: D0 */
    static Fragment m4704D0(View view) {
        Object tag = view.getTag(C2403b.fragment_container_view_tag);
        if (tag instanceof Fragment) {
            return (Fragment) tag;
        }
        return null;
    }

    /* renamed from: J0 */
    public static boolean m4705J0(int i6) {
        return f3857S || Log.isLoggable("FragmentManager", i6);
    }

    /* renamed from: K0 */
    private boolean m4706K0(Fragment fragment) {
        return (fragment.f3773I && fragment.f3774J) || fragment.f3817z.m4812p();
    }

    /* renamed from: L */
    private void m4707L(Fragment fragment) {
        if (fragment == null || !fragment.equals(m4793f0(fragment.f3801j))) {
            return;
        }
        fragment.m4626i1();
    }

    /* renamed from: L0 */
    private boolean m4708L0() {
        Fragment fragment = this.f3899x;
        if (fragment == null) {
            return true;
        }
        return fragment.m4607b0() && this.f3899x.m4567G().m4708L0();
    }

    /* renamed from: S */
    private void m4710S(int i6) {
        try {
            this.f3877b = true;
            this.f3878c.m5068d(i6);
            m4781W0(i6, false);
            Iterator<SpecialEffectsController> it = m4742t().iterator();
            while (it.hasNext()) {
                it.next().m4867j();
            }
            this.f3877b = false;
            m4786a0(true);
        } catch (Throwable th) {
            this.f3877b = false;
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: S0 */
    public /* synthetic */ void m4711S0(Configuration configuration) {
        if (m4708L0()) {
            m4831z(configuration, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: T0 */
    public /* synthetic */ void m4712T0(Integer num) {
        if (m4708L0() && num.intValue() == 80) {
            m4757F(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: U0 */
    public /* synthetic */ void m4713U0(C0491r c0491r) {
        if (m4708L0()) {
            m4759G(c0491r.m2864a(), false);
        }
    }

    /* renamed from: V */
    private void m4714V() {
        if (this.f3869L) {
            this.f3869L = false;
            m4745w1();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: V0 */
    public /* synthetic */ void m4715V0(C0495v c0495v) {
        if (m4708L0()) {
            m4769N(c0495v.m2874a(), false);
        }
    }

    /* renamed from: X */
    private void m4716X() {
        Iterator<SpecialEffectsController> it = m4742t().iterator();
        while (it.hasNext()) {
            it.next().m4867j();
        }
    }

    /* renamed from: Z */
    private void m4717Z(boolean z5) {
        if (this.f3877b) {
            throw new IllegalStateException("FragmentManager is already executing transactions");
        }
        if (this.f3897v == null) {
            if (!this.f3868K) {
                throw new IllegalStateException("FragmentManager has not been attached to a host.");
            }
            throw new IllegalStateException("FragmentManager has been destroyed");
        }
        if (Looper.myLooper() != this.f3897v.m4994s().getLooper()) {
            throw new IllegalStateException("Must be called from main thread of fragment host");
        }
        if (!z5) {
            m4737q();
        }
        if (this.f3870M == null) {
            this.f3870M = new ArrayList<>();
            this.f3871N = new ArrayList<>();
        }
    }

    /* renamed from: c0 */
    private static void m4721c0(ArrayList<C0906a> arrayList, ArrayList<Boolean> arrayList2, int i6, int i7) {
        while (i6 < i7) {
            C0906a c0906a = arrayList.get(i6);
            if (arrayList2.get(i6).booleanValue()) {
                c0906a.m4899v(-1);
                c0906a.m4886B();
            } else {
                c0906a.m4899v(1);
                c0906a.m4885A();
            }
            i6++;
        }
    }

    /* renamed from: d0 */
    private void m4723d0(ArrayList<C0906a> arrayList, ArrayList<Boolean> arrayList2, int i6, int i7) {
        boolean z5 = arrayList.get(i6).f4155r;
        ArrayList<Fragment> arrayList3 = this.f3872O;
        if (arrayList3 == null) {
            this.f3872O = new ArrayList<>();
        } else {
            arrayList3.clear();
        }
        this.f3872O.addAll(this.f3878c.m5079o());
        Fragment m4749A0 = m4749A0();
        boolean z6 = false;
        for (int i8 = i6; i8 < i7; i8++) {
            C0906a c0906a = arrayList.get(i8);
            m4749A0 = !arrayList2.get(i8).booleanValue() ? c0906a.m4887C(this.f3872O, m4749A0) : c0906a.m4890F(this.f3872O, m4749A0);
            z6 = z6 || c0906a.f4146i;
        }
        this.f3872O.clear();
        if (!z5 && this.f3896u >= 1) {
            for (int i9 = i6; i9 < i7; i9++) {
                Iterator<AbstractC0937y.a> it = arrayList.get(i9).f4140c.iterator();
                while (it.hasNext()) {
                    Fragment fragment = it.next().f4158b;
                    if (fragment != null && fragment.f3815x != null) {
                        this.f3878c.m5082r(m4822v(fragment));
                    }
                }
            }
        }
        m4721c0(arrayList, arrayList2, i6, i7);
        boolean booleanValue = arrayList2.get(i7 - 1).booleanValue();
        for (int i10 = i6; i10 < i7; i10++) {
            C0906a c0906a2 = arrayList.get(i10);
            if (booleanValue) {
                for (int size = c0906a2.f4140c.size() - 1; size >= 0; size--) {
                    Fragment fragment2 = c0906a2.f4140c.get(size).f4158b;
                    if (fragment2 != null) {
                        m4822v(fragment2).m5054m();
                    }
                }
            } else {
                Iterator<AbstractC0937y.a> it2 = c0906a2.f4140c.iterator();
                while (it2.hasNext()) {
                    Fragment fragment3 = it2.next().f4158b;
                    if (fragment3 != null) {
                        m4822v(fragment3).m5054m();
                    }
                }
            }
        }
        m4781W0(this.f3896u, true);
        for (SpecialEffectsController specialEffectsController : m4743u(arrayList, i6, i7)) {
            specialEffectsController.m4872r(booleanValue);
            specialEffectsController.m4871p();
            specialEffectsController.m4866g();
        }
        while (i6 < i7) {
            C0906a c0906a3 = arrayList.get(i6);
            if (arrayList2.get(i6).booleanValue() && c0906a3.f3983v >= 0) {
                c0906a3.f3983v = -1;
            }
            c0906a3.m4889E();
            i6++;
        }
        if (z6) {
            m4731i1();
        }
    }

    /* renamed from: e1 */
    private boolean m4725e1(String str, int i6, int i7) {
        m4786a0(false);
        m4717Z(true);
        Fragment fragment = this.f3900y;
        if (fragment != null && i6 < 0 && str == null && fragment.m4642p().m4790c1()) {
            return true;
        }
        boolean m4794f1 = m4794f1(this.f3870M, this.f3871N, str, i6, i7);
        if (m4794f1) {
            this.f3877b = true;
            try {
                m4730h1(this.f3870M, this.f3871N);
            } finally {
                m4739r();
            }
        }
        m4747y1();
        m4714V();
        this.f3878c.m5066b();
        return m4794f1;
    }

    /* renamed from: g0 */
    private int m4728g0(String str, int i6, boolean z5) {
        ArrayList<C0906a> arrayList = this.f3879d;
        if (arrayList == null || arrayList.isEmpty()) {
            return -1;
        }
        if (str == null && i6 < 0) {
            if (z5) {
                return 0;
            }
            return this.f3879d.size() - 1;
        }
        int size = this.f3879d.size() - 1;
        while (size >= 0) {
            C0906a c0906a = this.f3879d.get(size);
            if ((str != null && str.equals(c0906a.m4888D())) || (i6 >= 0 && i6 == c0906a.f3983v)) {
                break;
            }
            size--;
        }
        if (size < 0) {
            return size;
        }
        if (!z5) {
            if (size == this.f3879d.size() - 1) {
                return -1;
            }
            return size + 1;
        }
        while (size > 0) {
            C0906a c0906a2 = this.f3879d.get(size - 1);
            if ((str == null || !str.equals(c0906a2.m4888D())) && (i6 < 0 || i6 != c0906a2.f3983v)) {
                return size;
            }
            size--;
        }
        return size;
    }

    /* renamed from: h1 */
    private void m4730h1(ArrayList<C0906a> arrayList, ArrayList<Boolean> arrayList2) {
        if (arrayList.isEmpty()) {
            return;
        }
        if (arrayList.size() != arrayList2.size()) {
            throw new IllegalStateException("Internal error with the back stack records");
        }
        int size = arrayList.size();
        int i6 = 0;
        int i7 = 0;
        while (i6 < size) {
            if (!arrayList.get(i6).f4155r) {
                if (i7 != i6) {
                    m4723d0(arrayList, arrayList2, i7, i6);
                }
                i7 = i6 + 1;
                if (arrayList2.get(i6).booleanValue()) {
                    while (i7 < size && arrayList2.get(i7).booleanValue() && !arrayList.get(i7).f4155r) {
                        i7++;
                    }
                }
                m4723d0(arrayList, arrayList2, i6, i7);
                i6 = i7 - 1;
            }
            i6++;
        }
        if (i7 != size) {
            m4723d0(arrayList, arrayList2, i7, size);
        }
    }

    /* renamed from: i1 */
    private void m4731i1() {
        if (this.f3888m != null) {
            for (int i6 = 0; i6 < this.f3888m.size(); i6++) {
                this.f3888m.get(i6).onBackStackChanged();
            }
        }
    }

    /* renamed from: k0 */
    static FragmentManager m4732k0(View view) {
        FragmentActivity fragmentActivity;
        Fragment m4733l0 = m4733l0(view);
        if (m4733l0 != null) {
            if (m4733l0.m4607b0()) {
                return m4733l0.m4642p();
            }
            throw new IllegalStateException("The Fragment " + m4733l0 + " that owns View " + view + " has already been destroyed. Nested fragments should always use the child FragmentManager.");
        }
        Context context = view.getContext();
        while (true) {
            if (!(context instanceof ContextWrapper)) {
                fragmentActivity = null;
                break;
            }
            if (context instanceof FragmentActivity) {
                fragmentActivity = (FragmentActivity) context;
                break;
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
        if (fragmentActivity != null) {
            return fragmentActivity.m4691R();
        }
        throw new IllegalStateException("View " + view + " is not within a subclass of FragmentActivity.");
    }

    /* renamed from: l0 */
    private static Fragment m4733l0(View view) {
        while (view != null) {
            Fragment m4704D0 = m4704D0(view);
            if (m4704D0 != null) {
                return m4704D0;
            }
            Object parent = view.getParent();
            view = parent instanceof View ? (View) parent : null;
        }
        return null;
    }

    /* renamed from: m0 */
    private void m4734m0() {
        Iterator<SpecialEffectsController> it = m4742t().iterator();
        while (it.hasNext()) {
            it.next().m4868k();
        }
    }

    /* renamed from: m1 */
    static int m4735m1(int i6) {
        if (i6 == 4097) {
            return 8194;
        }
        if (i6 == 8194) {
            return 4097;
        }
        if (i6 == 8197) {
            return 4100;
        }
        if (i6 != 4099) {
            return i6 != 4100 ? 0 : 8197;
        }
        return 4099;
    }

    /* renamed from: n0 */
    private boolean m4736n0(ArrayList<C0906a> arrayList, ArrayList<Boolean> arrayList2) {
        synchronized (this.f3876a) {
            if (this.f3876a.isEmpty()) {
                return false;
            }
            try {
                int size = this.f3876a.size();
                boolean z5 = false;
                for (int i6 = 0; i6 < size; i6++) {
                    z5 |= this.f3876a.get(i6).mo4842a(arrayList, arrayList2);
                }
                return z5;
            } finally {
                this.f3876a.clear();
                this.f3897v.m4994s().removeCallbacks(this.f3875R);
            }
        }
    }

    /* renamed from: q */
    private void m4737q() {
        if (m4776Q0()) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
    }

    /* renamed from: q0 */
    private C0933u m4738q0(Fragment fragment) {
        return this.f3873P.m5032l(fragment);
    }

    /* renamed from: r */
    private void m4739r() {
        this.f3877b = false;
        this.f3871N.clear();
        this.f3870M.clear();
    }

    /* renamed from: s */
    private void m4740s() {
        AbstractC0922l<?> abstractC0922l = this.f3897v;
        if (abstractC0922l instanceof InterfaceC0984h0 ? this.f3878c.m5080p().m5035p() : abstractC0922l.m4993n() instanceof Activity ? !((Activity) this.f3897v.m4993n()).isChangingConfigurations() : true) {
            Iterator<BackStackState> it = this.f3885j.values().iterator();
            while (it.hasNext()) {
                Iterator<String> it2 = it.next().f3762c.iterator();
                while (it2.hasNext()) {
                    this.f3878c.m5080p().m5030i(it2.next());
                }
            }
        }
    }

    /* renamed from: s0 */
    private ViewGroup m4741s0(Fragment fragment) {
        ViewGroup viewGroup = fragment.f3776L;
        if (viewGroup != null) {
            return viewGroup;
        }
        if (fragment.f3767C > 0 && this.f3898w.mo4678i()) {
            View mo4677h = this.f3898w.mo4677h(fragment.f3767C);
            if (mo4677h instanceof ViewGroup) {
                return (ViewGroup) mo4677h;
            }
        }
        return null;
    }

    /* renamed from: t */
    private Set<SpecialEffectsController> m4742t() {
        HashSet hashSet = new HashSet();
        Iterator<C0935w> it = this.f3878c.m5075k().iterator();
        while (it.hasNext()) {
            ViewGroup viewGroup = it.next().m5053k().f3776L;
            if (viewGroup != null) {
                hashSet.add(SpecialEffectsController.m4859o(viewGroup, m4751B0()));
            }
        }
        return hashSet;
    }

    /* renamed from: u */
    private Set<SpecialEffectsController> m4743u(ArrayList<C0906a> arrayList, int i6, int i7) {
        ViewGroup viewGroup;
        HashSet hashSet = new HashSet();
        while (i6 < i7) {
            Iterator<AbstractC0937y.a> it = arrayList.get(i6).f4140c.iterator();
            while (it.hasNext()) {
                Fragment fragment = it.next().f4158b;
                if (fragment != null && (viewGroup = fragment.f3776L) != null) {
                    hashSet.add(SpecialEffectsController.m4858n(viewGroup, this));
                }
            }
            i6++;
        }
        return hashSet;
    }

    /* renamed from: u1 */
    private void m4744u1(Fragment fragment) {
        ViewGroup m4741s0 = m4741s0(fragment);
        if (m4741s0 == null || fragment.m4648r() + fragment.m4658v() + fragment.m4571I() + fragment.m4573J() <= 0) {
            return;
        }
        int i6 = C2403b.visible_removing_fragment_view_tag;
        if (m4741s0.getTag(i6) == null) {
            m4741s0.setTag(i6, fragment);
        }
        ((Fragment) m4741s0.getTag(i6)).m4672z1(fragment.m4569H());
    }

    /* renamed from: w1 */
    private void m4745w1() {
        Iterator<C0935w> it = this.f3878c.m5075k().iterator();
        while (it.hasNext()) {
            m4785Z0(it.next());
        }
    }

    /* renamed from: x1 */
    private void m4746x1(RuntimeException runtimeException) {
        Log.e("FragmentManager", runtimeException.getMessage());
        Log.e("FragmentManager", "Activity state:");
        PrintWriter printWriter = new PrintWriter(new C0913d0("FragmentManager"));
        AbstractC0922l<?> abstractC0922l = this.f3897v;
        try {
            if (abstractC0922l != null) {
                abstractC0922l.mo4699v("  ", null, printWriter, new String[0]);
            } else {
                m4780W("  ", null, printWriter, new String[0]);
            }
            throw runtimeException;
        } catch (Exception e6) {
            Log.e("FragmentManager", "Failed dumping state", e6);
            throw runtimeException;
        }
    }

    /* renamed from: y1 */
    private void m4747y1() {
        synchronized (this.f3876a) {
            if (this.f3876a.isEmpty()) {
                this.f3883h.m233f(m4813p0() > 0 && m4772O0(this.f3899x));
            } else {
                this.f3883h.m233f(true);
            }
        }
    }

    /* renamed from: A */
    boolean m4748A(MenuItem menuItem) {
        if (this.f3896u < 1) {
            return false;
        }
        for (Fragment fragment : this.f3878c.m5079o()) {
            if (fragment != null && fragment.m4594T0(menuItem)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: A0 */
    public Fragment m4749A0() {
        return this.f3900y;
    }

    /* renamed from: B */
    void m4750B() {
        this.f3866I = false;
        this.f3867J = false;
        this.f3873P.m5037r(false);
        m4710S(1);
    }

    /* renamed from: B0 */
    InterfaceC0915e0 m4751B0() {
        InterfaceC0915e0 interfaceC0915e0 = this.f3859B;
        if (interfaceC0915e0 != null) {
            return interfaceC0915e0;
        }
        Fragment fragment = this.f3899x;
        return fragment != null ? fragment.f3815x.m4751B0() : this.f3860C;
    }

    /* renamed from: C */
    boolean m4752C(Menu menu, MenuInflater menuInflater) {
        if (this.f3896u < 1) {
            return false;
        }
        ArrayList<Fragment> arrayList = null;
        boolean z5 = false;
        for (Fragment fragment : this.f3878c.m5079o()) {
            if (fragment != null && m4770N0(fragment) && fragment.m4597V0(menu, menuInflater)) {
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                }
                arrayList.add(fragment);
                z5 = true;
            }
        }
        if (this.f3880e != null) {
            for (int i6 = 0; i6 < this.f3880e.size(); i6++) {
                Fragment fragment2 = this.f3880e.get(i6);
                if (arrayList == null || !arrayList.contains(fragment2)) {
                    fragment2.m4659v0();
                }
            }
        }
        this.f3880e = arrayList;
        return z5;
    }

    /* renamed from: C0 */
    public FragmentStrictMode.C0931b m4753C0() {
        return this.f3874Q;
    }

    /* renamed from: D */
    void m4754D() {
        this.f3868K = true;
        m4786a0(true);
        m4716X();
        m4740s();
        m4710S(-1);
        Object obj = this.f3897v;
        if (obj instanceof InterfaceC0507f) {
            ((InterfaceC0507f) obj).mo206k(this.f3892q);
        }
        Object obj2 = this.f3897v;
        if (obj2 instanceof InterfaceC0506e) {
            ((InterfaceC0506e) obj2).mo216w(this.f3891p);
        }
        Object obj3 = this.f3897v;
        if (obj3 instanceof InterfaceC0493t) {
            ((InterfaceC0493t) obj3).mo215u(this.f3893r);
        }
        Object obj4 = this.f3897v;
        if (obj4 instanceof InterfaceC0494u) {
            ((InterfaceC0494u) obj4).mo205j(this.f3894s);
        }
        Object obj5 = this.f3897v;
        if (obj5 instanceof InterfaceC0772v) {
            ((InterfaceC0772v) obj5).mo203e(this.f3895t);
        }
        this.f3897v = null;
        this.f3898w = null;
        this.f3899x = null;
        if (this.f3882g != null) {
            this.f3883h.m231d();
            this.f3882g = null;
        }
        AbstractC0095b<Intent> abstractC0095b = this.f3861D;
        if (abstractC0095b != null) {
            abstractC0095b.mo243a();
            this.f3862E.mo243a();
            this.f3863F.mo243a();
        }
    }

    /* renamed from: E */
    void m4755E() {
        m4710S(1);
    }

    /* renamed from: E0 */
    C0982g0 m4756E0(Fragment fragment) {
        return this.f3873P.m5034o(fragment);
    }

    /* renamed from: F */
    void m4757F(boolean z5) {
        if (z5 && (this.f3897v instanceof InterfaceC0507f)) {
            m4746x1(new IllegalStateException("Do not call dispatchLowMemory() on host. Host implements OnTrimMemoryProvider and automatically dispatches low memory callbacks to fragments."));
        }
        for (Fragment fragment : this.f3878c.m5079o()) {
            if (fragment != null) {
                fragment.m4608b1();
                if (z5) {
                    fragment.f3817z.m4757F(true);
                }
            }
        }
    }

    /* renamed from: F0 */
    void m4758F0() {
        m4786a0(true);
        if (this.f3883h.m230c()) {
            m4790c1();
        } else {
            this.f3882g.m222c();
        }
    }

    /* renamed from: G */
    void m4759G(boolean z5, boolean z6) {
        if (z6 && (this.f3897v instanceof InterfaceC0493t)) {
            m4746x1(new IllegalStateException("Do not call dispatchMultiWindowModeChanged() on host. Host implements OnMultiWindowModeChangedProvider and automatically dispatches multi-window mode changes to fragments."));
        }
        for (Fragment fragment : this.f3878c.m5079o()) {
            if (fragment != null) {
                fragment.m4610c1(z5);
                if (z6) {
                    fragment.f3817z.m4759G(z5, true);
                }
            }
        }
    }

    /* renamed from: G0 */
    void m4760G0(Fragment fragment) {
        if (m4705J0(2)) {
            Log.v("FragmentManager", "hide: " + fragment);
        }
        if (fragment.f3769E) {
            return;
        }
        fragment.f3769E = true;
        fragment.f3782R = true ^ fragment.f3782R;
        m4744u1(fragment);
    }

    /* renamed from: H */
    void m4761H(Fragment fragment) {
        Iterator<InterfaceC0934v> it = this.f3890o.iterator();
        while (it.hasNext()) {
            it.next().mo4698b(this, fragment);
        }
    }

    /* renamed from: H0 */
    void m4762H0(Fragment fragment) {
        if (fragment.f3807p && m4706K0(fragment)) {
            this.f3865H = true;
        }
    }

    /* renamed from: I */
    void m4763I() {
        for (Fragment fragment : this.f3878c.m5076l()) {
            if (fragment != null) {
                fragment.m4671z0(fragment.m4611d0());
                fragment.f3817z.m4763I();
            }
        }
    }

    /* renamed from: I0 */
    public boolean m4764I0() {
        return this.f3868K;
    }

    /* renamed from: J */
    boolean m4765J(MenuItem menuItem) {
        if (this.f3896u < 1) {
            return false;
        }
        for (Fragment fragment : this.f3878c.m5079o()) {
            if (fragment != null && fragment.m4612d1(menuItem)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: K */
    void m4766K(Menu menu) {
        if (this.f3896u < 1) {
            return;
        }
        for (Fragment fragment : this.f3878c.m5079o()) {
            if (fragment != null) {
                fragment.m4615e1(menu);
            }
        }
    }

    /* renamed from: M */
    void m4767M() {
        m4710S(5);
    }

    /* renamed from: M0 */
    boolean m4768M0(Fragment fragment) {
        if (fragment == null) {
            return false;
        }
        return fragment.m4611d0();
    }

    /* renamed from: N */
    void m4769N(boolean z5, boolean z6) {
        if (z6 && (this.f3897v instanceof InterfaceC0494u)) {
            m4746x1(new IllegalStateException("Do not call dispatchPictureInPictureModeChanged() on host. Host implements OnPictureInPictureModeChangedProvider and automatically dispatches picture-in-picture mode changes to fragments."));
        }
        for (Fragment fragment : this.f3878c.m5079o()) {
            if (fragment != null) {
                fragment.m4620g1(z5);
                if (z6) {
                    fragment.f3817z.m4769N(z5, true);
                }
            }
        }
    }

    /* renamed from: N0 */
    boolean m4770N0(Fragment fragment) {
        if (fragment == null) {
            return true;
        }
        return fragment.m4617f0();
    }

    /* renamed from: O */
    boolean m4771O(Menu menu) {
        boolean z5 = false;
        if (this.f3896u < 1) {
            return false;
        }
        for (Fragment fragment : this.f3878c.m5079o()) {
            if (fragment != null && m4770N0(fragment) && fragment.m4623h1(menu)) {
                z5 = true;
            }
        }
        return z5;
    }

    /* renamed from: O0 */
    boolean m4772O0(Fragment fragment) {
        if (fragment == null) {
            return true;
        }
        FragmentManager fragmentManager = fragment.f3815x;
        return fragment.equals(fragmentManager.m4749A0()) && m4772O0(fragmentManager.f3899x);
    }

    /* renamed from: P */
    void m4773P() {
        m4747y1();
        m4707L(this.f3900y);
    }

    /* renamed from: P0 */
    boolean m4774P0(int i6) {
        return this.f3896u >= i6;
    }

    /* renamed from: Q */
    void m4775Q() {
        this.f3866I = false;
        this.f3867J = false;
        this.f3873P.m5037r(false);
        m4710S(7);
    }

    /* renamed from: Q0 */
    public boolean m4776Q0() {
        return this.f3866I || this.f3867J;
    }

    /* renamed from: R */
    void m4777R() {
        this.f3866I = false;
        this.f3867J = false;
        this.f3873P.m5037r(false);
        m4710S(5);
    }

    /* renamed from: T */
    void m4778T() {
        this.f3867J = true;
        this.f3873P.m5037r(true);
        m4710S(4);
    }

    /* renamed from: U */
    void m4779U() {
        m4710S(2);
    }

    /* renamed from: W */
    public void m4780W(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int size;
        int size2;
        String str2 = str + "    ";
        this.f3878c.m5069e(str, fileDescriptor, printWriter, strArr);
        ArrayList<Fragment> arrayList = this.f3880e;
        if (arrayList != null && (size2 = arrayList.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Fragments Created Menus:");
            for (int i6 = 0; i6 < size2; i6++) {
                Fragment fragment = this.f3880e.get(i6);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i6);
                printWriter.print(": ");
                printWriter.println(fragment.toString());
            }
        }
        ArrayList<C0906a> arrayList2 = this.f3879d;
        if (arrayList2 != null && (size = arrayList2.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i7 = 0; i7 < size; i7++) {
                C0906a c0906a = this.f3879d.get(i7);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i7);
                printWriter.print(": ");
                printWriter.println(c0906a.toString());
                c0906a.m4902y(str2, printWriter);
            }
        }
        printWriter.print(str);
        printWriter.println("Back Stack Index: " + this.f3884i.get());
        synchronized (this.f3876a) {
            int size3 = this.f3876a.size();
            if (size3 > 0) {
                printWriter.print(str);
                printWriter.println("Pending Actions:");
                for (int i8 = 0; i8 < size3; i8++) {
                    InterfaceC0893l interfaceC0893l = this.f3876a.get(i8);
                    printWriter.print(str);
                    printWriter.print("  #");
                    printWriter.print(i8);
                    printWriter.print(": ");
                    printWriter.println(interfaceC0893l);
                }
            }
        }
        printWriter.print(str);
        printWriter.println("FragmentManager misc state:");
        printWriter.print(str);
        printWriter.print("  mHost=");
        printWriter.println(this.f3897v);
        printWriter.print(str);
        printWriter.print("  mContainer=");
        printWriter.println(this.f3898w);
        if (this.f3899x != null) {
            printWriter.print(str);
            printWriter.print("  mParent=");
            printWriter.println(this.f3899x);
        }
        printWriter.print(str);
        printWriter.print("  mCurState=");
        printWriter.print(this.f3896u);
        printWriter.print(" mStateSaved=");
        printWriter.print(this.f3866I);
        printWriter.print(" mStopped=");
        printWriter.print(this.f3867J);
        printWriter.print(" mDestroyed=");
        printWriter.println(this.f3868K);
        if (this.f3865H) {
            printWriter.print(str);
            printWriter.print("  mNeedMenuInvalidate=");
            printWriter.println(this.f3865H);
        }
    }

    /* renamed from: W0 */
    void m4781W0(int i6, boolean z5) {
        AbstractC0922l<?> abstractC0922l;
        if (this.f3897v == null && i6 != -1) {
            throw new IllegalStateException("No activity");
        }
        if (z5 || i6 != this.f3896u) {
            this.f3896u = i6;
            this.f3878c.m5084t();
            m4745w1();
            if (this.f3865H && (abstractC0922l = this.f3897v) != null && this.f3896u == 7) {
                abstractC0922l.mo4695A();
                this.f3865H = false;
            }
        }
    }

    /* renamed from: X0 */
    void m4782X0() {
        if (this.f3897v == null) {
            return;
        }
        this.f3866I = false;
        this.f3867J = false;
        this.f3873P.m5037r(false);
        for (Fragment fragment : this.f3878c.m5079o()) {
            if (fragment != null) {
                fragment.m4625i0();
            }
        }
    }

    /* renamed from: Y */
    void m4783Y(InterfaceC0893l interfaceC0893l, boolean z5) {
        if (!z5) {
            if (this.f3897v == null) {
                if (!this.f3868K) {
                    throw new IllegalStateException("FragmentManager has not been attached to a host.");
                }
                throw new IllegalStateException("FragmentManager has been destroyed");
            }
            m4737q();
        }
        synchronized (this.f3876a) {
            if (this.f3897v == null) {
                if (!z5) {
                    throw new IllegalStateException("Activity has been destroyed");
                }
            } else {
                this.f3876a.add(interfaceC0893l);
                m4815q1();
            }
        }
    }

    /* renamed from: Y0 */
    void m4784Y0(FragmentContainerView fragmentContainerView) {
        View view;
        for (C0935w c0935w : this.f3878c.m5075k()) {
            Fragment m5053k = c0935w.m5053k();
            if (m5053k.f3767C == fragmentContainerView.getId() && (view = m5053k.f3777M) != null && view.getParent() == null) {
                m5053k.f3776L = fragmentContainerView;
                c0935w.m5044b();
            }
        }
    }

    /* renamed from: Z0 */
    void m4785Z0(C0935w c0935w) {
        Fragment m5053k = c0935w.m5053k();
        if (m5053k.f3778N) {
            if (this.f3877b) {
                this.f3869L = true;
            } else {
                m5053k.f3778N = false;
                c0935w.m5054m();
            }
        }
    }

    /* renamed from: a0 */
    boolean m4786a0(boolean z5) {
        m4717Z(z5);
        boolean z6 = false;
        while (m4736n0(this.f3870M, this.f3871N)) {
            z6 = true;
            this.f3877b = true;
            try {
                m4730h1(this.f3870M, this.f3871N);
            } finally {
                m4739r();
            }
        }
        m4747y1();
        m4714V();
        this.f3878c.m5066b();
        return z6;
    }

    /* renamed from: a1 */
    void m4787a1(int i6, int i7, boolean z5) {
        if (i6 >= 0) {
            m4783Y(new C0894m(null, i6, i7), z5);
            return;
        }
        throw new IllegalArgumentException("Bad id: " + i6);
    }

    /* renamed from: b0 */
    void m4788b0(InterfaceC0893l interfaceC0893l, boolean z5) {
        if (z5 && (this.f3897v == null || this.f3868K)) {
            return;
        }
        m4717Z(z5);
        if (interfaceC0893l.mo4842a(this.f3870M, this.f3871N)) {
            this.f3877b = true;
            try {
                m4730h1(this.f3870M, this.f3871N);
            } finally {
                m4739r();
            }
        }
        m4747y1();
        m4714V();
        this.f3878c.m5066b();
    }

    /* renamed from: b1 */
    public void m4789b1(String str, int i6) {
        m4783Y(new C0894m(str, -1, i6), false);
    }

    /* renamed from: c1 */
    public boolean m4790c1() {
        return m4725e1(null, -1, 0);
    }

    /* renamed from: d1 */
    public boolean m4791d1(int i6, int i7) {
        if (i6 >= 0) {
            return m4725e1(null, i6, i7);
        }
        throw new IllegalArgumentException("Bad id: " + i6);
    }

    /* renamed from: e0 */
    public boolean m4792e0() {
        boolean m4786a0 = m4786a0(true);
        m4734m0();
        return m4786a0;
    }

    /* renamed from: f0 */
    Fragment m4793f0(String str) {
        return this.f3878c.m5070f(str);
    }

    /* renamed from: f1 */
    boolean m4794f1(ArrayList<C0906a> arrayList, ArrayList<Boolean> arrayList2, String str, int i6, int i7) {
        int m4728g0 = m4728g0(str, i6, (i7 & 1) != 0);
        if (m4728g0 < 0) {
            return false;
        }
        for (int size = this.f3879d.size() - 1; size >= m4728g0; size--) {
            arrayList.add(this.f3879d.remove(size));
            arrayList2.add(Boolean.TRUE);
        }
        return true;
    }

    /* renamed from: g1 */
    void m4795g1(Fragment fragment) {
        if (m4705J0(2)) {
            Log.v("FragmentManager", "remove: " + fragment + " nesting=" + fragment.f3814w);
        }
        boolean z5 = !fragment.m4614e0();
        if (!fragment.f3770F || z5) {
            this.f3878c.m5085u(fragment);
            if (m4706K0(fragment)) {
                this.f3865H = true;
            }
            fragment.f3808q = true;
            m4744u1(fragment);
        }
    }

    /* renamed from: h0 */
    public Fragment m4796h0(int i6) {
        return this.f3878c.m5071g(i6);
    }

    /* renamed from: i */
    void m4797i(C0906a c0906a) {
        if (this.f3879d == null) {
            this.f3879d = new ArrayList<>();
        }
        this.f3879d.add(c0906a);
    }

    /* renamed from: i0 */
    public Fragment m4798i0(String str) {
        return this.f3878c.m5072h(str);
    }

    /* renamed from: j */
    C0935w m4799j(Fragment fragment) {
        String str = fragment.f3785U;
        if (str != null) {
            FragmentStrictMode.m5015f(fragment, str);
        }
        if (m4705J0(2)) {
            Log.v("FragmentManager", "add: " + fragment);
        }
        C0935w m4822v = m4822v(fragment);
        fragment.f3815x = this;
        this.f3878c.m5082r(m4822v);
        if (!fragment.f3770F) {
            this.f3878c.m5065a(fragment);
            fragment.f3808q = false;
            if (fragment.f3777M == null) {
                fragment.f3782R = false;
            }
            if (m4706K0(fragment)) {
                this.f3865H = true;
            }
        }
        return m4822v;
    }

    /* renamed from: j0 */
    Fragment m4800j0(String str) {
        return this.f3878c.m5073i(str);
    }

    /* renamed from: j1 */
    public void m4801j1(String str) {
        m4783Y(new C0895n(str), false);
    }

    /* renamed from: k */
    public void m4802k(InterfaceC0934v interfaceC0934v) {
        this.f3890o.add(interfaceC0934v);
    }

    /* renamed from: k1 */
    boolean m4803k1(ArrayList<C0906a> arrayList, ArrayList<Boolean> arrayList2, String str) {
        boolean z5;
        BackStackState remove = this.f3885j.remove(str);
        if (remove == null) {
            return false;
        }
        HashMap hashMap = new HashMap();
        Iterator<C0906a> it = arrayList.iterator();
        while (it.hasNext()) {
            C0906a next = it.next();
            if (next.f3984w) {
                Iterator<AbstractC0937y.a> it2 = next.f4140c.iterator();
                while (it2.hasNext()) {
                    Fragment fragment = it2.next().f4158b;
                    if (fragment != null) {
                        hashMap.put(fragment.f3801j, fragment);
                    }
                }
            }
        }
        Iterator<C0906a> it3 = remove.m4541f(this, hashMap).iterator();
        while (true) {
            while (it3.hasNext()) {
                z5 = it3.next().mo4842a(arrayList, arrayList2) || z5;
            }
            return z5;
        }
    }

    /* renamed from: l */
    int m4804l() {
        return this.f3884i.getAndIncrement();
    }

    /* renamed from: l1 */
    void m4805l1(Parcelable parcelable) {
        C0935w c0935w;
        Bundle bundle;
        Bundle bundle2;
        if (parcelable == null) {
            return;
        }
        Bundle bundle3 = (Bundle) parcelable;
        for (String str : bundle3.keySet()) {
            if (str.startsWith("result_") && (bundle2 = bundle3.getBundle(str)) != null) {
                bundle2.setClassLoader(this.f3897v.m4993n().getClassLoader());
                this.f3886k.put(str.substring(7), bundle2);
            }
        }
        ArrayList<FragmentState> arrayList = new ArrayList<>();
        for (String str2 : bundle3.keySet()) {
            if (str2.startsWith("fragment_") && (bundle = bundle3.getBundle(str2)) != null) {
                bundle.setClassLoader(this.f3897v.m4993n().getClassLoader());
                arrayList.add((FragmentState) bundle.getParcelable("state"));
            }
        }
        this.f3878c.m5088x(arrayList);
        FragmentManagerState fragmentManagerState = (FragmentManagerState) bundle3.getParcelable("state");
        if (fragmentManagerState == null) {
            return;
        }
        this.f3878c.m5086v();
        Iterator<String> it = fragmentManagerState.f3925c.iterator();
        while (it.hasNext()) {
            FragmentState m5064B = this.f3878c.m5064B(it.next(), null);
            if (m5064B != null) {
                Fragment m5031k = this.f3873P.m5031k(m5064B.f3934f);
                if (m5031k != null) {
                    if (m4705J0(2)) {
                        Log.v("FragmentManager", "restoreSaveState: re-attaching retained " + m5031k);
                    }
                    c0935w = new C0935w(this.f3889n, this.f3878c, m5031k, m5064B);
                } else {
                    c0935w = new C0935w(this.f3889n, this.f3878c, this.f3897v.m4993n().getClassLoader(), m4819t0(), m5064B);
                }
                Fragment m5053k = c0935w.m5053k();
                m5053k.f3815x = this;
                if (m4705J0(2)) {
                    Log.v("FragmentManager", "restoreSaveState: active (" + m5053k.f3801j + "): " + m5053k);
                }
                c0935w.m5056o(this.f3897v.m4993n().getClassLoader());
                this.f3878c.m5082r(c0935w);
                c0935w.m5060t(this.f3896u);
            }
        }
        for (Fragment fragment : this.f3873P.m5033n()) {
            if (!this.f3878c.m5067c(fragment.f3801j)) {
                if (m4705J0(2)) {
                    Log.v("FragmentManager", "Discarding retained Fragment " + fragment + " that was not found in the set of active Fragments " + fragmentManagerState.f3925c);
                }
                this.f3873P.m5036q(fragment);
                fragment.f3815x = this;
                C0935w c0935w2 = new C0935w(this.f3889n, this.f3878c, fragment);
                c0935w2.m5060t(1);
                c0935w2.m5054m();
                fragment.f3808q = true;
                c0935w2.m5054m();
            }
        }
        this.f3878c.m5087w(fragmentManagerState.f3926f);
        if (fragmentManagerState.f3927g != null) {
            this.f3879d = new ArrayList<>(fragmentManagerState.f3927g.length);
            int i6 = 0;
            while (true) {
                BackStackRecordState[] backStackRecordStateArr = fragmentManagerState.f3927g;
                if (i6 >= backStackRecordStateArr.length) {
                    break;
                }
                C0906a m4537m = backStackRecordStateArr[i6].m4537m(this);
                if (m4705J0(2)) {
                    Log.v("FragmentManager", "restoreAllState: back stack #" + i6 + " (index " + m4537m.f3983v + "): " + m4537m);
                    PrintWriter printWriter = new PrintWriter(new C0913d0("FragmentManager"));
                    m4537m.m4903z("  ", printWriter, false);
                    printWriter.close();
                }
                this.f3879d.add(m4537m);
                i6++;
            }
        } else {
            this.f3879d = null;
        }
        this.f3884i.set(fragmentManagerState.f3928h);
        String str3 = fragmentManagerState.f3929i;
        if (str3 != null) {
            Fragment m4793f0 = m4793f0(str3);
            this.f3900y = m4793f0;
            m4707L(m4793f0);
        }
        ArrayList<String> arrayList2 = fragmentManagerState.f3930j;
        if (arrayList2 != null) {
            for (int i7 = 0; i7 < arrayList2.size(); i7++) {
                this.f3885j.put(arrayList2.get(i7), fragmentManagerState.f3931k.get(i7));
            }
        }
        this.f3864G = new ArrayDeque<>(fragmentManagerState.f3932l);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    @android.annotation.SuppressLint({"SyntheticAccessor"})
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    void m4806m(androidx.fragment.app.AbstractC0922l<?> r4, androidx.fragment.app.AbstractC0919i r5, androidx.fragment.app.Fragment r6) {
        /*
            Method dump skipped, instructions count: 367
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.FragmentManager.m4806m(androidx.fragment.app.l, androidx.fragment.app.i, androidx.fragment.app.Fragment):void");
    }

    /* renamed from: n */
    void m4807n(Fragment fragment) {
        if (m4705J0(2)) {
            Log.v("FragmentManager", "attach: " + fragment);
        }
        if (fragment.f3770F) {
            fragment.f3770F = false;
            if (fragment.f3807p) {
                return;
            }
            this.f3878c.m5065a(fragment);
            if (m4705J0(2)) {
                Log.v("FragmentManager", "add from attach: " + fragment);
            }
            if (m4706K0(fragment)) {
                this.f3865H = true;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: n1, reason: merged with bridge method [inline-methods] */
    public Bundle m4709R0() {
        BackStackRecordState[] backStackRecordStateArr;
        int size;
        Bundle bundle = new Bundle();
        m4734m0();
        m4716X();
        m4786a0(true);
        this.f3866I = true;
        this.f3873P.m5037r(true);
        ArrayList<String> m5089y = this.f3878c.m5089y();
        ArrayList<FragmentState> m5077m = this.f3878c.m5077m();
        if (!m5077m.isEmpty()) {
            ArrayList<String> m5090z = this.f3878c.m5090z();
            ArrayList<C0906a> arrayList = this.f3879d;
            if (arrayList == null || (size = arrayList.size()) <= 0) {
                backStackRecordStateArr = null;
            } else {
                backStackRecordStateArr = new BackStackRecordState[size];
                for (int i6 = 0; i6 < size; i6++) {
                    backStackRecordStateArr[i6] = new BackStackRecordState(this.f3879d.get(i6));
                    if (m4705J0(2)) {
                        Log.v("FragmentManager", "saveAllState: adding back stack #" + i6 + ": " + this.f3879d.get(i6));
                    }
                }
            }
            FragmentManagerState fragmentManagerState = new FragmentManagerState();
            fragmentManagerState.f3925c = m5089y;
            fragmentManagerState.f3926f = m5090z;
            fragmentManagerState.f3927g = backStackRecordStateArr;
            fragmentManagerState.f3928h = this.f3884i.get();
            Fragment fragment = this.f3900y;
            if (fragment != null) {
                fragmentManagerState.f3929i = fragment.f3801j;
            }
            fragmentManagerState.f3930j.addAll(this.f3885j.keySet());
            fragmentManagerState.f3931k.addAll(this.f3885j.values());
            fragmentManagerState.f3932l = new ArrayList<>(this.f3864G);
            bundle.putParcelable("state", fragmentManagerState);
            for (String str : this.f3886k.keySet()) {
                bundle.putBundle("result_" + str, this.f3886k.get(str));
            }
            Iterator<FragmentState> it = m5077m.iterator();
            while (it.hasNext()) {
                FragmentState next = it.next();
                Bundle bundle2 = new Bundle();
                bundle2.putParcelable("state", next);
                bundle.putBundle("fragment_" + next.f3934f, bundle2);
            }
        } else if (m4705J0(2)) {
            Log.v("FragmentManager", "saveAllState: no fragments!");
        }
        return bundle;
    }

    /* renamed from: o */
    public AbstractC0937y m4809o() {
        return new C0906a(this);
    }

    /* renamed from: o0 */
    List<Fragment> m4810o0() {
        return this.f3878c.m5076l();
    }

    /* renamed from: o1 */
    public void m4811o1(String str) {
        m4783Y(new C0896o(str), false);
    }

    /* renamed from: p */
    boolean m4812p() {
        boolean z5 = false;
        for (Fragment fragment : this.f3878c.m5076l()) {
            if (fragment != null) {
                z5 = m4706K0(fragment);
            }
            if (z5) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: p0 */
    public int m4813p0() {
        ArrayList<C0906a> arrayList = this.f3879d;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    /* renamed from: p1 */
    boolean m4814p1(ArrayList<C0906a> arrayList, ArrayList<Boolean> arrayList2, String str) {
        StringBuilder sb;
        Object obj;
        int i6;
        int m4728g0 = m4728g0(str, -1, true);
        if (m4728g0 < 0) {
            return false;
        }
        for (int i7 = m4728g0; i7 < this.f3879d.size(); i7++) {
            C0906a c0906a = this.f3879d.get(i7);
            if (!c0906a.f4155r) {
                m4746x1(new IllegalArgumentException("saveBackStack(\"" + str + "\") included FragmentTransactions must use setReorderingAllowed(true) to ensure that the back stack can be restored as an atomic operation. Found " + c0906a + " that did not use setReorderingAllowed(true)."));
            }
        }
        HashSet hashSet = new HashSet();
        for (int i8 = m4728g0; i8 < this.f3879d.size(); i8++) {
            C0906a c0906a2 = this.f3879d.get(i8);
            HashSet hashSet2 = new HashSet();
            HashSet hashSet3 = new HashSet();
            Iterator<AbstractC0937y.a> it = c0906a2.f4140c.iterator();
            while (it.hasNext()) {
                AbstractC0937y.a next = it.next();
                Fragment fragment = next.f4158b;
                if (fragment != null) {
                    if (!next.f4159c || (i6 = next.f4157a) == 1 || i6 == 2 || i6 == 8) {
                        hashSet.add(fragment);
                        hashSet2.add(fragment);
                    }
                    int i9 = next.f4157a;
                    if (i9 == 1 || i9 == 2) {
                        hashSet3.add(fragment);
                    }
                }
            }
            hashSet2.removeAll(hashSet3);
            if (!hashSet2.isEmpty()) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("saveBackStack(\"");
                sb2.append(str);
                sb2.append("\") must be self contained and not reference fragments from non-saved FragmentTransactions. Found reference to fragment");
                if (hashSet2.size() == 1) {
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(" ");
                    obj = hashSet2.iterator().next();
                    sb = sb3;
                } else {
                    StringBuilder sb4 = new StringBuilder();
                    sb4.append("s ");
                    obj = hashSet2;
                    sb = sb4;
                }
                sb.append(obj);
                sb2.append(sb.toString());
                sb2.append(" in ");
                sb2.append(c0906a2);
                sb2.append(" that were previously added to the FragmentManager through a separate FragmentTransaction.");
                m4746x1(new IllegalArgumentException(sb2.toString()));
            }
        }
        ArrayDeque arrayDeque = new ArrayDeque(hashSet);
        while (!arrayDeque.isEmpty()) {
            Fragment fragment2 = (Fragment) arrayDeque.removeFirst();
            if (fragment2.f3771G) {
                StringBuilder sb5 = new StringBuilder();
                sb5.append("saveBackStack(\"");
                sb5.append(str);
                sb5.append("\") must not contain retained fragments. Found ");
                sb5.append(hashSet.contains(fragment2) ? "direct reference to retained " : "retained child ");
                sb5.append("fragment ");
                sb5.append(fragment2);
                m4746x1(new IllegalArgumentException(sb5.toString()));
            }
            for (Fragment fragment3 : fragment2.f3817z.m4810o0()) {
                if (fragment3 != null) {
                    arrayDeque.addLast(fragment3);
                }
            }
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it2 = hashSet.iterator();
        while (it2.hasNext()) {
            arrayList3.add(((Fragment) it2.next()).f3801j);
        }
        ArrayList arrayList4 = new ArrayList(this.f3879d.size() - m4728g0);
        for (int i10 = m4728g0; i10 < this.f3879d.size(); i10++) {
            arrayList4.add(null);
        }
        BackStackState backStackState = new BackStackState(arrayList3, arrayList4);
        for (int size = this.f3879d.size() - 1; size >= m4728g0; size--) {
            C0906a remove = this.f3879d.remove(size);
            C0906a c0906a3 = new C0906a(remove);
            c0906a3.m4900w();
            arrayList4.set(size - m4728g0, new BackStackRecordState(c0906a3));
            remove.f3984w = true;
            arrayList.add(remove);
            arrayList2.add(Boolean.TRUE);
        }
        this.f3885j.put(str, backStackState);
        return true;
    }

    /* renamed from: q1 */
    void m4815q1() {
        synchronized (this.f3876a) {
            boolean z5 = true;
            if (this.f3876a.size() != 1) {
                z5 = false;
            }
            if (z5) {
                this.f3897v.m4994s().removeCallbacks(this.f3875R);
                this.f3897v.m4994s().post(this.f3875R);
                m4747y1();
            }
        }
    }

    /* renamed from: r0 */
    AbstractC0919i m4816r0() {
        return this.f3898w;
    }

    /* renamed from: r1 */
    void m4817r1(Fragment fragment, boolean z5) {
        ViewGroup m4741s0 = m4741s0(fragment);
        if (m4741s0 == null || !(m4741s0 instanceof FragmentContainerView)) {
            return;
        }
        ((FragmentContainerView) m4741s0).setDrawDisappearingViewsLast(!z5);
    }

    /* renamed from: s1 */
    void m4818s1(Fragment fragment, Lifecycle.State state) {
        if (fragment.equals(m4793f0(fragment.f3801j)) && (fragment.f3816y == null || fragment.f3815x == this)) {
            fragment.f3786V = state;
            return;
        }
        throw new IllegalArgumentException("Fragment " + fragment + " is not an active fragment of FragmentManager " + this);
    }

    /* renamed from: t0 */
    public C0921k m4819t0() {
        C0921k c0921k = this.f3901z;
        if (c0921k != null) {
            return c0921k;
        }
        Fragment fragment = this.f3899x;
        return fragment != null ? fragment.f3815x.m4819t0() : this.f3858A;
    }

    /* renamed from: t1 */
    void m4820t1(Fragment fragment) {
        if (fragment == null || (fragment.equals(m4793f0(fragment.f3801j)) && (fragment.f3816y == null || fragment.f3815x == this))) {
            Fragment fragment2 = this.f3900y;
            this.f3900y = fragment;
            m4707L(fragment2);
            m4707L(this.f3900y);
            return;
        }
        throw new IllegalArgumentException("Fragment " + fragment + " is not an active fragment of FragmentManager " + this);
    }

    public String toString() {
        Object obj;
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        Fragment fragment = this.f3899x;
        if (fragment != null) {
            sb.append(fragment.getClass().getSimpleName());
            sb.append("{");
            obj = this.f3899x;
        } else {
            AbstractC0922l<?> abstractC0922l = this.f3897v;
            if (abstractC0922l == null) {
                sb.append("null");
                sb.append("}}");
                return sb.toString();
            }
            sb.append(abstractC0922l.getClass().getSimpleName());
            sb.append("{");
            obj = this.f3897v;
        }
        sb.append(Integer.toHexString(System.identityHashCode(obj)));
        sb.append("}");
        sb.append("}}");
        return sb.toString();
    }

    /* renamed from: u0 */
    C0936x m4821u0() {
        return this.f3878c;
    }

    /* renamed from: v */
    C0935w m4822v(Fragment fragment) {
        C0935w m5078n = this.f3878c.m5078n(fragment.f3801j);
        if (m5078n != null) {
            return m5078n;
        }
        C0935w c0935w = new C0935w(this.f3889n, this.f3878c, fragment);
        c0935w.m5056o(this.f3897v.m4993n().getClassLoader());
        c0935w.m5060t(this.f3896u);
        return c0935w;
    }

    /* renamed from: v0 */
    public List<Fragment> m4823v0() {
        return this.f3878c.m5079o();
    }

    /* renamed from: v1 */
    void m4824v1(Fragment fragment) {
        if (m4705J0(2)) {
            Log.v("FragmentManager", "show: " + fragment);
        }
        if (fragment.f3769E) {
            fragment.f3769E = false;
            fragment.f3782R = !fragment.f3782R;
        }
    }

    /* renamed from: w */
    void m4825w(Fragment fragment) {
        if (m4705J0(2)) {
            Log.v("FragmentManager", "detach: " + fragment);
        }
        if (fragment.f3770F) {
            return;
        }
        fragment.f3770F = true;
        if (fragment.f3807p) {
            if (m4705J0(2)) {
                Log.v("FragmentManager", "remove from detach: " + fragment);
            }
            this.f3878c.m5085u(fragment);
            if (m4706K0(fragment)) {
                this.f3865H = true;
            }
            m4744u1(fragment);
        }
    }

    /* renamed from: w0 */
    public AbstractC0922l<?> m4826w0() {
        return this.f3897v;
    }

    /* renamed from: x */
    void m4827x() {
        this.f3866I = false;
        this.f3867J = false;
        this.f3873P.m5037r(false);
        m4710S(4);
    }

    /* renamed from: x0 */
    LayoutInflater.Factory2 m4828x0() {
        return this.f3881f;
    }

    /* renamed from: y */
    void m4829y() {
        this.f3866I = false;
        this.f3867J = false;
        this.f3873P.m5037r(false);
        m4710S(0);
    }

    /* renamed from: y0 */
    C0924n m4830y0() {
        return this.f3889n;
    }

    /* renamed from: z */
    void m4831z(Configuration configuration, boolean z5) {
        if (z5 && (this.f3897v instanceof InterfaceC0506e)) {
            m4746x1(new IllegalStateException("Do not call dispatchConfigurationChanged() on host. Host implements OnConfigurationChangedProvider and automatically dispatches configuration changes to fragments."));
        }
        for (Fragment fragment : this.f3878c.m5079o()) {
            if (fragment != null) {
                fragment.m4592S0(configuration);
                if (z5) {
                    fragment.f3817z.m4831z(configuration, true);
                }
            }
        }
    }

    /* renamed from: z0 */
    Fragment m4832z0() {
        return this.f3899x;
    }
}
