package com.jmfes.digitalpen;

import android.app.ActivityManager;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.provider.Settings;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.DialogInterfaceC0131b;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.gson.C1906d;
import com.jmfes.digitalpen.C2286p;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.List;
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

/* loaded from: classes.dex */
public class CounselActivity extends AppCompatActivity {

    /* renamed from: I */
    public static final C3115w f9669I = C3115w.m15887e("application/json; charset=utf-8");

    /* renamed from: C */
    private C2294t f9670C = C2294t.m12374d();

    /* renamed from: D */
    final C3116x f9671D = new C3116x();

    /* renamed from: E */
    private Context f9672E;

    /* renamed from: F */
    private String f9673F;

    /* renamed from: G */
    private RecyclerView f9674G;

    /* renamed from: H */
    private C2286p f9675H;

    /* renamed from: com.jmfes.digitalpen.CounselActivity$a */
    class C2006a implements C2286p.d {
        C2006a() {
        }

        @Override // com.jmfes.digitalpen.C2286p.d
        /* renamed from: a */
        public void mo11632a(CounselBean counselBean) {
            new SimpleDateFormat("HH:mm");
            try {
                CounselActivity.this.m11630s0(counselBean);
            } catch (Exception unused) {
            }
        }

        @Override // com.jmfes.digitalpen.C2286p.d
        /* renamed from: b */
        public void mo11633b(CounselBean counselBean) {
            CounselActivity.this.m11631t0(counselBean);
        }
    }

    /* renamed from: com.jmfes.digitalpen.CounselActivity$b */
    class ViewOnClickListenerC2007b implements View.OnClickListener {
        ViewOnClickListenerC2007b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            try {
                CounselActivity.this.m11627u0();
            } catch (IOException unused) {
            }
        }
    }

    /* renamed from: com.jmfes.digitalpen.CounselActivity$c */
    class C2008c implements InterfaceC3082f {

        /* renamed from: com.jmfes.digitalpen.CounselActivity$c$a */
        class a implements Runnable {

            /* renamed from: c */
            final /* synthetic */ C3075a0 f9679c;

            /* renamed from: f */
            final /* synthetic */ Integer f9680f;

            a(C3075a0 c3075a0, Integer num) {
                this.f9679c = c3075a0;
                this.f9680f = num;
            }

            @Override // java.lang.Runnable
            public void run() {
                Context context;
                String str = "提交失败";
                if (200 == this.f9679c.m15387j() && 200 == this.f9680f.intValue()) {
                    context = CounselActivity.this.f9672E;
                    str = "提交成功";
                } else {
                    context = CounselActivity.this.f9672E;
                }
                Toast.makeText(context, str, 1).show();
            }
        }

        C2008c() {
        }

        @Override // okhttp3.InterfaceC3082f
        /* renamed from: a */
        public void mo11529a(InterfaceC3081e interfaceC3081e, C3075a0 c3075a0) {
            try {
                CounselActivity.this.runOnUiThread(new a(c3075a0, (Integer) new JSONObject(c3075a0.m15383c().m15415l()).get("code")));
            } catch (IOException | JSONException unused) {
            }
        }

        @Override // okhttp3.InterfaceC3082f
        /* renamed from: b */
        public void mo11530b(InterfaceC3081e interfaceC3081e, IOException iOException) {
        }
    }

    /* renamed from: com.jmfes.digitalpen.CounselActivity$d */
    class DialogInterfaceOnClickListenerC2009d implements DialogInterface.OnClickListener {

        /* renamed from: c */
        final /* synthetic */ View f9682c;

        /* renamed from: f */
        final /* synthetic */ CounselBean f9683f;

        DialogInterfaceOnClickListenerC2009d(View view, CounselBean counselBean) {
            this.f9682c = view;
            this.f9683f = counselBean;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i6) {
            try {
                CounselActivity.this.m11629w0(this.f9683f, ((EditText) this.f9682c.findViewById(R.id.new_counsel)).getText().toString());
            } catch (IOException unused) {
            }
            dialogInterface.cancel();
        }
    }

    /* renamed from: com.jmfes.digitalpen.CounselActivity$e */
    class DialogInterfaceOnClickListenerC2010e implements DialogInterface.OnClickListener {
        DialogInterfaceOnClickListenerC2010e() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i6) {
            dialogInterface.cancel();
        }
    }

    /* renamed from: com.jmfes.digitalpen.CounselActivity$f */
    class C2011f implements InterfaceC3082f {

        /* renamed from: com.jmfes.digitalpen.CounselActivity$f$a */
        class a extends C2621a<List<CounselBean>> {
            a() {
            }
        }

        /* renamed from: com.jmfes.digitalpen.CounselActivity$f$b */
        class b implements Runnable {

            /* renamed from: c */
            final /* synthetic */ C3075a0 f9688c;

            /* renamed from: f */
            final /* synthetic */ Integer f9689f;

            /* renamed from: g */
            final /* synthetic */ List f9690g;

            b(C3075a0 c3075a0, Integer num, List list) {
                this.f9688c = c3075a0;
                this.f9689f = num;
                this.f9690g = list;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (200 == this.f9688c.m15387j() && 200 == this.f9689f.intValue()) {
                    CounselActivity.this.f9675H.m12347D();
                    CounselActivity.this.f9675H.m12346C(this.f9690g);
                    CounselActivity.this.f9674G.m5976i1(0);
                }
            }
        }

        C2011f() {
        }

        @Override // okhttp3.InterfaceC3082f
        /* renamed from: a */
        public void mo11529a(InterfaceC3081e interfaceC3081e, C3075a0 c3075a0) {
            try {
                String m15415l = c3075a0.m15383c().m15415l();
                Log.d("CounselActivity_tag", "getCounsel: " + m15415l);
                CounselActivity.this.runOnUiThread(new b(c3075a0, (Integer) new JSONObject(m15415l).get("code"), (List) new C1906d().m11014i(new JSONObject(m15415l).getJSONObject("data").getJSONArray("list").toString(), new a().m13922e())));
            } catch (JSONException unused) {
            }
        }

        @Override // okhttp3.InterfaceC3082f
        /* renamed from: b */
        public void mo11530b(InterfaceC3081e interfaceC3081e, IOException iOException) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: u0 */
    public void m11627u0() {
        Log.i("CounselActivity_tag", "current thread is " + Thread.currentThread().getName());
        C1906d c1906d = new C1906d();
        UserBean m12385k = this.f9670C.m12385k();
        HashMap hashMap = new HashMap();
        hashMap.put("account", m12385k.getAccount());
        hashMap.put("state", "");
        Log.d("CounselActivity_tag", "json: " + hashMap.toString());
        String m11022r = c1906d.m11022r(hashMap);
        Log.d("CounselActivity_tag", "formdata: " + m11022r);
        this.f9673F = this.f9670C.m12384j();
        this.f9671D.m15917u(new C3117y.a().m15971h("https://www.jmfes.com//api/getCounsel").m15964a("Authorization", "bearer " + this.f9673F).m15969f(AbstractC3118z.m15973c(m11022r, f9669I)).m15965b()).mo15439f(new C2011f());
    }

    /* renamed from: v0 */
    private void m11628v0() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: w0 */
    public void m11629w0(CounselBean counselBean, String str) {
        String counselFr = counselBean.getCounselFr();
        Integer id = counselBean.getId();
        String m12383i = this.f9670C.m12383i();
        Log.i("CounselActivity_tag", "current thread is " + Thread.currentThread().getName());
        C1906d c1906d = new C1906d();
        UserBean m12385k = this.f9670C.m12385k();
        HashMap hashMap = new HashMap();
        hashMap.put("account", m12385k.getAccount());
        hashMap.put("receiver", counselFr);
        hashMap.put("pid", id);
        hashMap.put("counsel", str);
        hashMap.put("serialNumber", m12383i + "|" + Settings.Secure.getString(this.f9672E.getContentResolver(), "android_id"));
        StringBuilder sb = new StringBuilder();
        sb.append("json: ");
        sb.append(hashMap.toString());
        Log.d("CounselActivity_tag", sb.toString());
        String m11022r = c1906d.m11022r(hashMap);
        Log.d("CounselActivity_tag", "formdata: " + m11022r);
        this.f9673F = this.f9670C.m12384j();
        this.f9671D.m15917u(new C3117y.a().m15971h("https://www.jmfes.com//api/setCounsel").m15964a("Authorization", "bearer " + this.f9673F).m15969f(AbstractC3118z.m15973c(m11022r, f9669I)).m15965b()).mo15439f(new C2008c());
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.counsel);
        this.f9672E = this;
        m11628v0();
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.counselList);
        this.f9674G = recyclerView;
        Log.e("CounselActivity_tag", recyclerView.toString());
        this.f9674G.setLayoutManager(new LinearLayoutManager(this.f9672E, 1, false));
        C2286p c2286p = new C2286p();
        this.f9675H = c2286p;
        this.f9674G.setAdapter(c2286p);
        this.f9675H.m12350G(new C2006a());
        findViewById(R.id.btn_counsel_refresh).setOnClickListener(new ViewOnClickListenerC2007b());
        ActionBar m312d0 = m312d0();
        if (m312d0 != null) {
            m312d0.mo270w("辅导跟踪");
        }
        try {
            m11627u0();
        } catch (IOException unused) {
        }
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.toolbarback, menu);
        return true;
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != 16908332) {
            return true;
        }
        onBackPressed();
        return true;
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        if (this.f9670C.m12379e().booleanValue()) {
            ((ActivityManager) getApplicationContext().getSystemService("activity")).moveTaskToFront(getTaskId(), 0);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
    }

    /* renamed from: s0 */
    public void m11630s0(CounselBean counselBean) {
        DialogInterfaceC0131b.a aVar = new DialogInterfaceC0131b.a(this);
        aVar.m452f(R.drawable.ic_launcher);
        aVar.m459m("回复 " + counselBean.getCounselFr());
        View inflate = getLayoutInflater().inflate(R.layout.counsel_reply, (ViewGroup) null);
        aVar.m460n(inflate);
        aVar.m457k("发送", new DialogInterfaceOnClickListenerC2009d(inflate, counselBean));
        aVar.m455i("取消", new DialogInterfaceOnClickListenerC2010e());
        aVar.m461o();
    }

    /* renamed from: t0 */
    public void m11631t0(CounselBean counselBean) {
        Log.d("CounselActivity_tag", "SHOUDAO");
        try {
            try {
                C2261c0.m12264a(this.f9670C.m12385k().getAccount(), this.f9670C.m12383i() + "|" + Settings.Secure.getString(this.f9672E.getContentResolver(), "android_id"), "消息页面", "发送消息");
            } catch (Exception e6) {
                e6.printStackTrace();
            }
            m11629w0(counselBean, "收到");
        } catch (IOException unused) {
        }
    }
}
