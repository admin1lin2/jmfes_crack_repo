package com.jmfes.digitalpen.p021ui.home;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.provider.Settings;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.C0976d0;
import androidx.lifecycle.InterfaceC0992n;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.gson.C1906d;
import com.jmfes.digitalpen.AssignmentBean;
import com.jmfes.digitalpen.C2256a;
import com.jmfes.digitalpen.C2261c0;
import com.jmfes.digitalpen.C2294t;
import com.jmfes.digitalpen.TodoActivity;
import com.jmfes.digitalpen.UserBean;
import com.jmfes.digitalpen.p021ui.dashboard.C2307a;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import okhttp3.AbstractC3118z;
import okhttp3.C3075a0;
import okhttp3.C3115w;
import okhttp3.C3116x;
import okhttp3.C3117y;
import okhttp3.InterfaceC3081e;
import okhttp3.InterfaceC3082f;
import org.json.JSONException;
import org.json.JSONObject;
import p075k3.C2621a;
import p103o3.C3062d;
import p110p3.C3263a;

/* loaded from: classes.dex */
public class HomeFragment extends Fragment {

    /* renamed from: o0 */
    public static final C3115w f11111o0 = C3115w.m15887e("application/json; charset=utf-8");

    /* renamed from: g0 */
    private C3062d f11112g0;

    /* renamed from: h0 */
    private Context f11113h0;

    /* renamed from: j0 */
    private RecyclerView f11115j0;

    /* renamed from: k0 */
    private C2256a f11116k0;

    /* renamed from: m0 */
    private String f11118m0;

    /* renamed from: i0 */
    private C2294t f11114i0 = C2294t.m12374d();

    /* renamed from: l0 */
    final C3116x f11117l0 = new C3116x();

    /* renamed from: n0 */
    private Handler f11119n0 = new Handler();

    /* renamed from: com.jmfes.digitalpen.ui.home.HomeFragment$a */
    class RunnableC2309a implements Runnable {
        RunnableC2309a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                HomeFragment.this.m12415J1();
            } catch (IOException unused) {
            }
        }
    }

    /* renamed from: com.jmfes.digitalpen.ui.home.HomeFragment$b */
    class ViewOnClickListenerC2310b implements View.OnClickListener {
        ViewOnClickListenerC2310b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            try {
                try {
                    C2261c0.m12264a(HomeFragment.this.f11114i0.m12385k().getAccount(), HomeFragment.this.f11114i0.m12383i() + "|" + Settings.Secure.getString(HomeFragment.this.f11113h0.getContentResolver(), "android_id"), "作业页面", "刷新作业任务");
                } catch (Exception e6) {
                    e6.printStackTrace();
                }
                HomeFragment.this.m12415J1();
            } catch (IOException unused) {
            }
        }
    }

    /* renamed from: com.jmfes.digitalpen.ui.home.HomeFragment$c */
    class C2311c implements C2256a.c {
        C2311c() {
        }

        @Override // com.jmfes.digitalpen.C2256a.c
        /* renamed from: a */
        public void mo11547a(AssignmentBean assignmentBean) {
            HomeFragment.this.f11114i0.m12377b();
            Log.d("FragmentHome_tag", assignmentBean.toString());
            Intent intent = new Intent(HomeFragment.this.f11113h0, (Class<?>) TodoActivity.class);
            UserBean m12385k = HomeFragment.this.f11114i0.m12385k();
            HomeFragment.this.f11114i0.m12386l(assignmentBean.getId());
            String account = m12385k.getAccount();
            Bundle bundle = new Bundle();
            bundle.putString("Mydata", "小伟");
            bundle.putInt("ID", 101);
            bundle.putString("title", assignmentBean.getTitle());
            bundle.putString("account", account);
            intent.putExtras(bundle);
            try {
                C2261c0.m12264a(HomeFragment.this.f11114i0.m12385k().getAccount(), HomeFragment.this.f11114i0.m12383i() + "|" + Settings.Secure.getString(HomeFragment.this.f11113h0.getContentResolver(), "android_id"), "作业页面", "打开作业任务" + assignmentBean.getTitle());
            } catch (Exception e6) {
                e6.printStackTrace();
            }
            HomeFragment.this.m4559C1(intent);
        }
    }

    /* renamed from: com.jmfes.digitalpen.ui.home.HomeFragment$d */
    class C2312d implements InterfaceC3082f {

        /* renamed from: com.jmfes.digitalpen.ui.home.HomeFragment$d$a */
        class a extends C2621a<List<AssignmentBean>> {
            a() {
            }
        }

        /* renamed from: com.jmfes.digitalpen.ui.home.HomeFragment$d$b */
        class b implements Runnable {

            /* renamed from: c */
            final /* synthetic */ C3075a0 f11125c;

            /* renamed from: f */
            final /* synthetic */ Integer f11126f;

            /* renamed from: g */
            final /* synthetic */ List f11127g;

            b(C3075a0 c3075a0, Integer num, List list) {
                this.f11125c = c3075a0;
                this.f11126f = num;
                this.f11127g = list;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (200 == this.f11125c.m15387j() && 200 == this.f11126f.intValue()) {
                    HomeFragment.this.f11116k0.m12239D();
                    HomeFragment.this.f11116k0.m12238C(this.f11127g);
                    HomeFragment.this.f11115j0.m5976i1(0);
                }
            }
        }

        C2312d() {
        }

        @Override // okhttp3.InterfaceC3082f
        /* renamed from: a */
        public void mo11529a(InterfaceC3081e interfaceC3081e, C3075a0 c3075a0) {
            try {
                String m15415l = c3075a0.m15383c().m15415l();
                Log.d("FragmentHome_tag", "getAssignmentByMaincode: " + m15415l);
                Integer num = (Integer) new JSONObject(m15415l).get("code");
                List list = (List) new C1906d().m11014i(new JSONObject(m15415l).getJSONObject("data").getJSONArray("list").toString(), new a().m13922e());
                FragmentActivity m4624i = HomeFragment.this.m4624i();
                if (m4624i != null) {
                    m4624i.runOnUiThread(new b(c3075a0, num, list));
                }
            } catch (JSONException unused) {
            }
        }

        @Override // okhttp3.InterfaceC3082f
        /* renamed from: b */
        public void mo11530b(InterfaceC3081e interfaceC3081e, IOException iOException) {
        }
    }

    /* renamed from: K1 */
    private void m12414K1() {
        this.f11112g0.f13213b.setOnClickListener(new ViewOnClickListenerC2310b());
        this.f11115j0 = this.f11112g0.f13217f;
        this.f11115j0.setLayoutManager(new LinearLayoutManager(this.f11113h0, 1, false));
        C2256a c2256a = new C2256a();
        this.f11116k0 = c2256a;
        c2256a.m12242G(new C2311c());
        this.f11115j0.setAdapter(this.f11116k0);
    }

    /* renamed from: J1 */
    public void m12415J1() {
        String account = this.f11114i0.m12385k().getAccount();
        if (account == "" || account == null) {
            return;
        }
        Log.i("FragmentHome_tag", "current thread is " + Thread.currentThread().getName());
        C1906d c1906d = new C1906d();
        HashMap hashMap = new HashMap();
        hashMap.put("maincode", account);
        String m11022r = c1906d.m11022r(hashMap);
        Log.d("FragmentHome_tag", "formdata: " + m11022r);
        this.f11118m0 = this.f11114i0.m12384j();
        this.f11117l0.m15917u(new C3117y.a().m15971h("https://www.jmfes.com//api/getAssignmentByMaincode").m15964a("Authorization", "bearer " + this.f11118m0).m15969f(AbstractC3118z.m15973c(m11022r, f11111o0)).m15965b()).mo15439f(new C2312d());
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: K0 */
    public void mo4576K0() {
        super.mo4576K0();
        try {
            C2261c0.m12264a(this.f11114i0.m12385k().getAccount(), this.f11114i0.m12383i() + "|" + Settings.Secure.getString(this.f11113h0.getContentResolver(), "android_id"), "作业页面", "进入作业页面");
        } catch (Exception e6) {
            e6.printStackTrace();
        }
        m12416L1();
    }

    /* renamed from: L1 */
    public void m12416L1() {
        this.f11119n0.post(new RunnableC2309a());
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: O0 */
    public void mo4584O0(View view, Bundle bundle) {
        super.mo4584O0(view, bundle);
        try {
            if (this.f11114i0.m12378c().booleanValue()) {
                m12415J1();
            }
        } catch (IOException unused) {
        }
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: t0 */
    public View mo4654t0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.f11113h0 = m4645q();
        C3263a c3263a = (C3263a) new C0976d0(this).m5288a(C3263a.class);
        C3062d m15317c = C3062d.m15317c(layoutInflater, viewGroup, false);
        this.f11112g0 = m15317c;
        ConstraintLayout m15318b = m15317c.m15318b();
        TextView textView = this.f11112g0.f13216e;
        LiveData<String> m16520g = c3263a.m16520g();
        InterfaceC0992n m4598W = m4598W();
        Objects.requireNonNull(textView);
        m16520g.m5230e(m4598W, new C2307a(textView));
        m12414K1();
        return m15318b;
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: w0 */
    public void mo4662w0() {
        super.mo4662w0();
        this.f11112g0 = null;
    }
}
