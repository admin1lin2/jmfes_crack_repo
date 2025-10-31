package com.jmfes.digitalpen.p021ui.dashboard;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.provider.Settings;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.GridView;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.C0976d0;
import androidx.lifecycle.InterfaceC0992n;
import androidx.lifecycle.LiveData;
import com.google.gson.C1906d;
import com.jmfes.digitalpen.AssignmentDayListActivity;
import com.jmfes.digitalpen.AssignmentListActivity;
import com.jmfes.digitalpen.AssignmentWeekListActivity;
import com.jmfes.digitalpen.C2261c0;
import com.jmfes.digitalpen.C2265e0;
import com.jmfes.digitalpen.C2294t;
import com.jmfes.digitalpen.CounselActivity;
import com.jmfes.digitalpen.DocumentCatalogActivity;
import com.jmfes.digitalpen.ExamListActivity;
import com.jmfes.digitalpen.LibDocumentListActivity;
import com.jmfes.digitalpen.LibFavorDocumentListActivity;
import com.jmfes.digitalpen.MessageActivity;
import com.jmfes.digitalpen.MessageBean;
import com.jmfes.digitalpen.NoteBookCatalogActivity;
import com.jmfes.digitalpen.OnlineClass;
import com.jmfes.digitalpen.R;
import com.jmfes.digitalpen.UserBean;
import com.jmfes.digitalpen.WordActivity;
import java.io.IOException;
import java.util.ArrayList;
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
import p103o3.C3061c;

/* loaded from: classes.dex */
public class DashboardFragment extends Fragment {

    /* renamed from: v0 */
    public static final C3115w f11080v0 = C3115w.m15887e("application/json; charset=utf-8");

    /* renamed from: g0 */
    private C3061c f11081g0;

    /* renamed from: h0 */
    private Context f11082h0;

    /* renamed from: j0 */
    GridView f11084j0;

    /* renamed from: k0 */
    C2265e0 f11085k0;

    /* renamed from: l0 */
    ArrayList<HashMap<String, Object>> f11086l0;

    /* renamed from: m0 */
    private Button f11087m0;

    /* renamed from: n0 */
    private Button f11088n0;

    /* renamed from: o0 */
    private Button f11089o0;

    /* renamed from: p0 */
    private Button f11090p0;

    /* renamed from: q0 */
    private Button f11091q0;

    /* renamed from: r0 */
    private Button f11092r0;

    /* renamed from: s0 */
    private Integer f11093s0;

    /* renamed from: u0 */
    private String f11095u0;

    /* renamed from: i0 */
    private C2294t f11083i0 = C2294t.m12374d();

    /* renamed from: t0 */
    final C3116x f11094t0 = new C3116x();

    /* renamed from: com.jmfes.digitalpen.ui.dashboard.DashboardFragment$a */
    class ViewOnClickListenerC2299a implements View.OnClickListener {
        ViewOnClickListenerC2299a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            try {
                C2261c0.m12264a(DashboardFragment.this.f11083i0.m12385k().getAccount(), DashboardFragment.this.f11083i0.m12383i() + "|" + Settings.Secure.getString(DashboardFragment.this.f11082h0.getContentResolver(), "android_id"), "学习频道", "打开当堂反馈");
            } catch (Exception e6) {
                e6.printStackTrace();
            }
            Intent intent = new Intent(DashboardFragment.this.f11082h0, (Class<?>) AssignmentDayListActivity.class);
            Bundle bundle = new Bundle();
            bundle.putString("assigntypename", "当堂反馈");
            intent.putExtras(bundle);
            DashboardFragment.this.m4559C1(intent);
        }
    }

    /* renamed from: com.jmfes.digitalpen.ui.dashboard.DashboardFragment$b */
    class ViewOnClickListenerC2300b implements View.OnClickListener {
        ViewOnClickListenerC2300b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            try {
                C2261c0.m12264a(DashboardFragment.this.f11083i0.m12385k().getAccount(), DashboardFragment.this.f11083i0.m12383i() + "|" + Settings.Secure.getString(DashboardFragment.this.f11082h0.getContentResolver(), "android_id"), "学习频道", "打开课后评价");
            } catch (Exception e6) {
                e6.printStackTrace();
            }
            Intent intent = new Intent(DashboardFragment.this.f11082h0, (Class<?>) AssignmentDayListActivity.class);
            Bundle bundle = new Bundle();
            bundle.putString("assigntypename", "课后评价");
            intent.putExtras(bundle);
            DashboardFragment.this.m4559C1(intent);
        }
    }

    /* renamed from: com.jmfes.digitalpen.ui.dashboard.DashboardFragment$c */
    class ViewOnClickListenerC2301c implements View.OnClickListener {
        ViewOnClickListenerC2301c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            try {
                C2261c0.m12264a(DashboardFragment.this.f11083i0.m12385k().getAccount(), DashboardFragment.this.f11083i0.m12383i() + "|" + Settings.Secure.getString(DashboardFragment.this.f11082h0.getContentResolver(), "android_id"), "学习频道", "打开限时训练");
            } catch (Exception e6) {
                e6.printStackTrace();
            }
            Intent intent = new Intent(DashboardFragment.this.f11082h0, (Class<?>) AssignmentWeekListActivity.class);
            Bundle bundle = new Bundle();
            bundle.putString("assigntypename", "限时训练");
            intent.putExtras(bundle);
            DashboardFragment.this.m4559C1(intent);
        }
    }

    /* renamed from: com.jmfes.digitalpen.ui.dashboard.DashboardFragment$d */
    class ViewOnClickListenerC2302d implements View.OnClickListener {
        ViewOnClickListenerC2302d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            try {
                C2261c0.m12264a(DashboardFragment.this.f11083i0.m12385k().getAccount(), DashboardFragment.this.f11083i0.m12383i() + "|" + Settings.Secure.getString(DashboardFragment.this.f11082h0.getContentResolver(), "android_id"), "学习频道", "打开培优辅弱");
            } catch (Exception e6) {
                e6.printStackTrace();
            }
            Intent intent = new Intent(DashboardFragment.this.f11082h0, (Class<?>) AssignmentWeekListActivity.class);
            Bundle bundle = new Bundle();
            bundle.putString("assigntypename", "培优辅弱");
            intent.putExtras(bundle);
            DashboardFragment.this.m4559C1(intent);
        }
    }

    /* renamed from: com.jmfes.digitalpen.ui.dashboard.DashboardFragment$e */
    class ViewOnClickListenerC2303e implements View.OnClickListener {
        ViewOnClickListenerC2303e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            try {
                C2261c0.m12264a(DashboardFragment.this.f11083i0.m12385k().getAccount(), DashboardFragment.this.f11083i0.m12383i() + "|" + Settings.Secure.getString(DashboardFragment.this.f11082h0.getContentResolver(), "android_id"), "学习频道", "打开阶段复习");
            } catch (Exception e6) {
                e6.printStackTrace();
            }
            Intent intent = new Intent(DashboardFragment.this.f11082h0, (Class<?>) DocumentCatalogActivity.class);
            Bundle bundle = new Bundle();
            bundle.putString("assigntypename", "阶段复习");
            intent.putExtras(bundle);
            DashboardFragment.this.m4559C1(intent);
        }
    }

    /* renamed from: com.jmfes.digitalpen.ui.dashboard.DashboardFragment$f */
    class ViewOnClickListenerC2304f implements View.OnClickListener {
        ViewOnClickListenerC2304f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            try {
                C2261c0.m12264a(DashboardFragment.this.f11083i0.m12385k().getAccount(), DashboardFragment.this.f11083i0.m12383i() + "|" + Settings.Secure.getString(DashboardFragment.this.f11082h0.getContentResolver(), "android_id"), "学习频道", "打开周测月考");
            } catch (Exception e6) {
                e6.printStackTrace();
            }
            Intent intent = new Intent(DashboardFragment.this.f11082h0, (Class<?>) ExamListActivity.class);
            Bundle bundle = new Bundle();
            bundle.putString("assigntypename", "周测月考");
            intent.putExtras(bundle);
            DashboardFragment.this.m4559C1(intent);
        }
    }

    /* renamed from: com.jmfes.digitalpen.ui.dashboard.DashboardFragment$g */
    class C2305g implements InterfaceC3082f {

        /* renamed from: com.jmfes.digitalpen.ui.dashboard.DashboardFragment$g$a */
        class a extends C2621a<List<MessageBean>> {
            a() {
            }
        }

        /* renamed from: com.jmfes.digitalpen.ui.dashboard.DashboardFragment$g$b */
        class b implements Runnable {

            /* renamed from: c */
            final /* synthetic */ C3075a0 f11104c;

            /* renamed from: f */
            final /* synthetic */ Integer f11105f;

            /* renamed from: g */
            final /* synthetic */ List f11106g;

            b(C3075a0 c3075a0, Integer num, List list) {
                this.f11104c = c3075a0;
                this.f11105f = num;
                this.f11106g = list;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (200 == this.f11104c.m15387j() && 200 == this.f11105f.intValue()) {
                    DashboardFragment.this.f11093s0 = Integer.valueOf(this.f11106g.size());
                    String str = "(" + DashboardFragment.this.f11093s0 + ")";
                    if (DashboardFragment.this.f11093s0.intValue() > 10) {
                        str = "(10+)";
                    }
                    DashboardFragment.this.f11086l0.get(0).put("text", "家长留言" + str);
                    DashboardFragment dashboardFragment = DashboardFragment.this;
                    DashboardFragment dashboardFragment2 = DashboardFragment.this;
                    dashboardFragment.f11085k0 = new C2265e0(dashboardFragment2.f11086l0, dashboardFragment2.f11082h0);
                    DashboardFragment dashboardFragment3 = DashboardFragment.this;
                    dashboardFragment3.f11084j0.setAdapter((ListAdapter) dashboardFragment3.f11085k0);
                }
            }
        }

        C2305g() {
        }

        @Override // okhttp3.InterfaceC3082f
        /* renamed from: a */
        public void mo11529a(InterfaceC3081e interfaceC3081e, C3075a0 c3075a0) {
            try {
                String m15415l = c3075a0.m15383c().m15415l();
                Log.d("FragmentDashboard_tag", "getMessage: " + m15415l);
                Integer num = (Integer) new JSONObject(m15415l).get("code");
                List list = (List) new C1906d().m11014i(new JSONObject(m15415l).getJSONObject("data").getJSONArray("list").toString(), new a().m13922e());
                FragmentActivity m4624i = DashboardFragment.this.m4624i();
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

    /* renamed from: com.jmfes.digitalpen.ui.dashboard.DashboardFragment$h */
    class C2306h implements AdapterView.OnItemClickListener {
        C2306h() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i6, long j6) {
            DashboardFragment.this.f11085k0.m12307a(i6);
            DashboardFragment.this.f11085k0.notifyDataSetChanged();
            Intent intent = new Intent(DashboardFragment.this.f11082h0, (Class<?>) DashboardFragment.this.f11086l0.get(i6).get("dest"));
            try {
                C2261c0.m12264a(DashboardFragment.this.f11083i0.m12385k().getAccount(), DashboardFragment.this.f11083i0.m12383i() + "|" + Settings.Secure.getString(DashboardFragment.this.f11082h0.getContentResolver(), "android_id"), "学习频道", "进入页面" + DashboardFragment.this.f11086l0.get(i6).get("dest"));
            } catch (Exception e6) {
                e6.printStackTrace();
            }
            DashboardFragment.this.m4559C1(intent);
        }
    }

    /* renamed from: J1 */
    private void m12407J1() {
        Log.i("FragmentDashboard_tag", "current thread is " + Thread.currentThread().getName());
        C1906d c1906d = new C1906d();
        UserBean m12385k = this.f11083i0.m12385k();
        HashMap hashMap = new HashMap();
        hashMap.put("account", m12385k.getAccount());
        hashMap.put("state", "unread");
        Log.d("FragmentDashboard_tag", "json: " + hashMap.toString());
        String m11022r = c1906d.m11022r(hashMap);
        Log.d("FragmentDashboard_tag", "formdata: " + m11022r);
        this.f11095u0 = this.f11083i0.m12384j();
        this.f11094t0.m15917u(new C3117y.a().m15971h("https://www.jmfes.com//api/getMessage").m15964a("Authorization", "bearer " + this.f11095u0).m15969f(AbstractC3118z.m15973c(m11022r, f11080v0)).m15965b()).mo15439f(new C2305g());
    }

    /* renamed from: K1 */
    private void m12408K1() {
        this.f11084j0 = this.f11081g0.f13209h;
        this.f11086l0 = new ArrayList<HashMap<String, Object>>() { // from class: com.jmfes.digitalpen.ui.dashboard.DashboardFragment.8
            {
                add(new HashMap<String, Object>() { // from class: com.jmfes.digitalpen.ui.dashboard.DashboardFragment.8.1
                    {
                        put("image", Integer.valueOf(R.drawable.tongzhi));
                        put("text", "家长留言");
                        put("dest", MessageActivity.class);
                    }
                });
                add(new HashMap<String, Object>() { // from class: com.jmfes.digitalpen.ui.dashboard.DashboardFragment.8.2
                    {
                        put("image", Integer.valueOf(R.drawable.zuoye));
                        put("text", "题目回顾");
                        put("dest", AssignmentListActivity.class);
                    }
                });
                add(new HashMap<String, Object>() { // from class: com.jmfes.digitalpen.ui.dashboard.DashboardFragment.8.3
                    {
                        put("image", Integer.valueOf(R.drawable.cuo));
                        put("text", "错题回顾");
                        put("dest", NoteBookCatalogActivity.class);
                    }
                });
                add(new HashMap<String, Object>() { // from class: com.jmfes.digitalpen.ui.dashboard.DashboardFragment.8.4
                    {
                        put("image", Integer.valueOf(R.drawable.fudao));
                        put("text", "辅导跟踪");
                        put("dest", CounselActivity.class);
                    }
                });
                add(new HashMap<String, Object>() { // from class: com.jmfes.digitalpen.ui.dashboard.DashboardFragment.8.5
                    {
                        put("image", Integer.valueOf(R.drawable.ding));
                        put("text", "单词查询");
                        put("dest", WordActivity.class);
                    }
                });
                add(new HashMap<String, Object>() { // from class: com.jmfes.digitalpen.ui.dashboard.DashboardFragment.8.6
                    {
                        put("image", Integer.valueOf(R.drawable.bibei));
                        put("text", "必备知识");
                        put("dest", LibDocumentListActivity.class);
                    }
                });
                add(new HashMap<String, Object>() { // from class: com.jmfes.digitalpen.ui.dashboard.DashboardFragment.8.7
                    {
                        put("image", Integer.valueOf(R.drawable.mingshi));
                        put("text", "名师工作坊");
                        put("dest", LibFavorDocumentListActivity.class);
                    }
                });
                add(new HashMap<String, Object>() { // from class: com.jmfes.digitalpen.ui.dashboard.DashboardFragment.8.8
                    {
                        put("image", Integer.valueOf(R.drawable.gongxiangketang));
                        put("text", "共享课堂");
                        put("dest", OnlineClass.class);
                    }
                });
            }
        };
        C2265e0 c2265e0 = new C2265e0(this.f11086l0, this.f11082h0);
        this.f11085k0 = c2265e0;
        this.f11084j0.setAdapter((ListAdapter) c2265e0);
        this.f11084j0.setOnItemClickListener(new C2306h());
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: K0 */
    public void mo4576K0() {
        super.mo4576K0();
        try {
            C2261c0.m12264a(this.f11083i0.m12385k().getAccount(), this.f11083i0.m12383i() + "|" + Settings.Secure.getString(this.f11082h0.getContentResolver(), "android_id"), "学习频道", "进入作业页面");
        } catch (Exception e6) {
            e6.printStackTrace();
        }
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: t0 */
    public View mo4654t0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.f11082h0 = m4645q();
        C2308b c2308b = (C2308b) new C0976d0(this).m5288a(C2308b.class);
        C3061c m15314c = C3061c.m15314c(layoutInflater, viewGroup, false);
        this.f11081g0 = m15314c;
        ConstraintLayout m15315b = m15314c.m15315b();
        TextView textView = this.f11081g0.f13211j;
        LiveData<String> m12409g = c2308b.m12409g();
        InterfaceC0992n m4598W = m4598W();
        Objects.requireNonNull(textView);
        m12409g.m5230e(m4598W, new C2307a(textView));
        Button button = this.f11081g0.f13203b;
        this.f11087m0 = button;
        button.setOnClickListener(new ViewOnClickListenerC2299a());
        Button button2 = this.f11081g0.f13204c;
        this.f11088n0 = button2;
        button2.setOnClickListener(new ViewOnClickListenerC2300b());
        Button button3 = this.f11081g0.f13207f;
        this.f11089o0 = button3;
        button3.setOnClickListener(new ViewOnClickListenerC2301c());
        Button button4 = this.f11081g0.f13208g;
        this.f11090p0 = button4;
        button4.setOnClickListener(new ViewOnClickListenerC2302d());
        Button button5 = this.f11081g0.f13205d;
        this.f11091q0 = button5;
        button5.setOnClickListener(new ViewOnClickListenerC2303e());
        Button button6 = this.f11081g0.f13206e;
        this.f11092r0 = button6;
        button6.setOnClickListener(new ViewOnClickListenerC2304f());
        m12408K1();
        try {
            m12407J1();
        } catch (IOException unused) {
        }
        return m15315b;
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: w0 */
    public void mo4662w0() {
        super.mo4662w0();
        this.f11081g0 = null;
    }
}
