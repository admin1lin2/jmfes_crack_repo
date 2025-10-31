package com.jmfes.digitalpen;

import android.app.ActivityManager;
import android.app.KeyguardManager;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.provider.Settings;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.gson.C1906d;
import com.jmfes.digitalpen.C2283n0;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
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
public class DoneActivity extends AppCompatActivity implements View.OnClickListener {

    /* renamed from: S */
    public static final C3115w f9773S = C3115w.m15887e("application/json; charset=utf-8");

    /* renamed from: D */
    private Context f9775D;

    /* renamed from: F */
    private C2283n0 f9777F;

    /* renamed from: G */
    private FrameLayout f9778G;

    /* renamed from: H */
    private RecyclerView f9779H;

    /* renamed from: I */
    private String f9780I;

    /* renamed from: L */
    private String f9783L;

    /* renamed from: M */
    private long f9784M;

    /* renamed from: P */
    List<QuestionBean> f9787P;

    /* renamed from: Q */
    ActionBar f9788Q;

    /* renamed from: C */
    private SimpleDateFormat f9774C = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.CHINA);

    /* renamed from: E */
    private boolean f9776E = true;

    /* renamed from: J */
    private C2294t f9781J = C2294t.m12374d();

    /* renamed from: K */
    final C3116x f9782K = new C3116x();

    /* renamed from: N */
    KeyguardManager f9785N = null;

    /* renamed from: O */
    private KeyguardManager.KeyguardLock f9786O = null;

    /* renamed from: R */
    private List<QuestionBean> f9789R = new ArrayList();

    /* renamed from: com.jmfes.digitalpen.DoneActivity$a */
    class C2020a implements InterfaceC3082f {

        /* renamed from: com.jmfes.digitalpen.DoneActivity$a$a */
        class a extends C2621a<List<QuestionBean>> {
            a() {
            }
        }

        /* renamed from: com.jmfes.digitalpen.DoneActivity$a$b */
        class b implements Runnable {

            /* renamed from: c */
            final /* synthetic */ C3075a0 f9792c;

            /* renamed from: f */
            final /* synthetic */ Integer f9793f;

            b(C3075a0 c3075a0, Integer num) {
                this.f9792c = c3075a0;
                this.f9793f = num;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (200 == this.f9792c.m15387j() && 200 == this.f9793f.intValue()) {
                    Log.d("TodoActivity_tag", "checkpoint: " + DoneActivity.this.f9787P.size());
                    DoneActivity.this.f9777F.m12338D();
                    DoneActivity.this.f9777F.m12337C(DoneActivity.this.f9787P);
                    int i6 = 0;
                    DoneActivity.this.f9779H.m5976i1(0);
                    String str = "";
                    while (i6 < DoneActivity.this.f9787P.size()) {
                        QuestionBean questionBean = DoneActivity.this.f9787P.get(i6);
                        String title = questionBean.getTitle();
                        if (questionBean.getSave_answers() == "") {
                            questionBean.getSave_strokes0();
                        }
                        i6++;
                        str = title;
                    }
                    ActionBar actionBar = DoneActivity.this.f9788Q;
                    if (actionBar != null) {
                        actionBar.mo270w(str);
                    }
                }
            }
        }

        C2020a() {
        }

        @Override // okhttp3.InterfaceC3082f
        /* renamed from: a */
        public void mo11529a(InterfaceC3081e interfaceC3081e, C3075a0 c3075a0) {
            try {
                String m15415l = c3075a0.m15383c().m15415l();
                Integer num = (Integer) new JSONObject(m15415l).get("code");
                Log.d("TodoActivity_tag", "respStr: " + m15415l);
                DoneActivity.this.f9787P = (List) new C1906d().m11014i(new JSONObject(m15415l).getJSONObject("data").getJSONArray("list").toString(), new a().m13922e());
                DoneActivity.this.runOnUiThread(new b(c3075a0, num));
            } catch (JSONException unused) {
            }
        }

        @Override // okhttp3.InterfaceC3082f
        /* renamed from: b */
        public void mo11530b(InterfaceC3081e interfaceC3081e, IOException iOException) {
        }
    }

    /* renamed from: com.jmfes.digitalpen.DoneActivity$b */
    class C2021b implements C2283n0.c {
        C2021b() {
        }

        @Override // com.jmfes.digitalpen.C2283n0.c
        /* renamed from: a */
        public void mo11654a(QuestionBean questionBean) {
            Log.d("TodoActivity_tag", questionBean.toString());
            Intent intent = new Intent(DoneActivity.this, (Class<?>) DoneDetailActivity.class);
            DoneActivity.this.f9781J.m12385k().getAccount();
            Bundle bundle = new Bundle();
            DoneActivity.this.f9781J.m12391q(DoneActivity.this.f9787P);
            bundle.putInt("index", questionBean.getIndex().intValue());
            intent.putExtras(bundle);
            DoneActivity.this.startActivity(intent);
        }
    }

    /* renamed from: q0 */
    private void m11652q0() {
        this.f9784M = this.f9781J.m12376a().longValue();
        String str = this.f9783L;
        if (str == "" || str == null) {
            return;
        }
        Log.i("TodoActivity_tag", "current thread is " + Thread.currentThread().getName());
        C1906d c1906d = new C1906d();
        HashMap hashMap = new HashMap();
        hashMap.put("maincode", this.f9783L);
        hashMap.put("assignid", Long.valueOf(this.f9784M));
        String m11022r = c1906d.m11022r(hashMap);
        Log.d("TodoActivity_tag", "formdata: " + m11022r);
        this.f9780I = this.f9781J.m12384j();
        this.f9782K.m15917u(new C3117y.a().m15971h("https://www.jmfes.com//api/getAssignmentDetail").m15964a("Authorization", "bearer " + this.f9780I).m15969f(AbstractC3118z.m15973c(m11022r, f9773S)).m15965b()).mo15439f(new C2020a());
    }

    /* renamed from: r0 */
    private void m11653r0() {
        this.f9778G = (FrameLayout) findViewById(R.id.layout_debugging);
        this.f9779H = (RecyclerView) findViewById(R.id.toDoList);
        this.f9779H.setLayoutManager(new LinearLayoutManager(this.f9775D, 1, false));
        C2283n0 c2283n0 = new C2283n0();
        this.f9777F = c2283n0;
        this.f9779H.setAdapter(c2283n0);
        this.f9777F.m12341G(new C2021b());
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        view.getId();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ActionBar m312d0 = m312d0();
        this.f9788Q = m312d0;
        if (m312d0 != null) {
            m312d0.mo270w("题目明细");
        }
        setContentView(R.layout.activity_todo);
        m11653r0();
        this.f9775D = this;
        this.f9783L = getIntent().getExtras().getString("account");
        this.f9784M = this.f9781J.m12376a().longValue();
        try {
            m11652q0();
        } catch (IOException unused) {
        }
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.toolbarlinkpen, menu);
        return true;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        Log.d("TodoActivity_tag", "onDestroy: MainActivity");
        super.onDestroy();
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        Intent intent;
        int itemId = menuItem.getItemId();
        if (itemId == 16908332) {
            intent = new Intent(this, (Class<?>) AssignmentListActivity.class);
        } else {
            if (itemId != R.id.linkpen) {
                return true;
            }
            intent = new Intent(this, (Class<?>) MainPenActivity.class);
        }
        startActivity(intent);
        return true;
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        if (this.f9781J.m12379e().booleanValue()) {
            ((ActivityManager) getApplicationContext().getSystemService("activity")).moveTaskToFront(getTaskId(), 0);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onRequestPermissionsResult(int i6, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i6, strArr, iArr);
        if (i6 == 1 && iArr.length > 0 && iArr[0] == 0) {
            Log.d("permissions", "PERMISSION_GRANTED");
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        try {
            C2261c0.m12264a(this.f9781J.m12385k().getAccount(), this.f9781J.m12383i() + "|" + Settings.Secure.getString(this.f9775D.getContentResolver(), "android_id"), "作业任务（已完成）", "进入页面");
        } catch (Exception e6) {
            e6.printStackTrace();
        }
        try {
            m11652q0();
        } catch (IOException unused) {
        }
        Log.d("TodoActivity_tag", "refresh: " + this.f9784M);
        this.f9783L = getIntent().getExtras().getString("account");
        try {
            m11652q0();
        } catch (IOException unused2) {
        }
    }
}
