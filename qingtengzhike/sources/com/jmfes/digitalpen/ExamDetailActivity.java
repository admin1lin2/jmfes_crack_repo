package com.jmfes.digitalpen;

import android.app.ActivityManager;
import android.app.KeyguardManager;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.GridView;
import android.widget.ListAdapter;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import com.google.gson.C1906d;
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
public class ExamDetailActivity extends AppCompatActivity implements View.OnClickListener {

    /* renamed from: S */
    public static final C3115w f9890S = C3115w.m15887e("application/json; charset=utf-8");

    /* renamed from: D */
    private Context f9892D;

    /* renamed from: F */
    private FrameLayout f9894F;

    /* renamed from: G */
    private String f9895G;

    /* renamed from: L */
    List<ExamBean> f9900L;

    /* renamed from: M */
    int f9901M;

    /* renamed from: N */
    String f9902N;

    /* renamed from: O */
    GridView f9903O;

    /* renamed from: P */
    C2265e0 f9904P;

    /* renamed from: Q */
    ArrayList<HashMap<String, Object>> f9905Q;

    /* renamed from: C */
    private SimpleDateFormat f9891C = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.CHINA);

    /* renamed from: E */
    private boolean f9893E = true;

    /* renamed from: H */
    private C2294t f9896H = C2294t.m12374d();

    /* renamed from: I */
    final C3116x f9897I = new C3116x();

    /* renamed from: J */
    KeyguardManager f9898J = null;

    /* renamed from: K */
    private KeyguardManager.KeyguardLock f9899K = null;

    /* renamed from: R */
    private List<ExamBean> f9906R = new ArrayList();

    /* renamed from: com.jmfes.digitalpen.ExamDetailActivity$2 */
    class C20432 implements InterfaceC3082f {

        /* renamed from: com.jmfes.digitalpen.ExamDetailActivity$2$2, reason: invalid class name */
        class AnonymousClass2 implements Runnable {

            /* renamed from: c */
            final /* synthetic */ C3075a0 f9908c;

            /* renamed from: f */
            final /* synthetic */ Integer f9909f;

            AnonymousClass2(C3075a0 c3075a0, Integer num) {
                this.f9908c = c3075a0;
                this.f9909f = num;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (200 == this.f9908c.m15387j() && 200 == this.f9909f.intValue()) {
                    for (int i6 = 0; i6 < ExamDetailActivity.this.f9900L.size(); i6++) {
                        ExamDetailActivity.this.f9905Q = new ArrayList<HashMap<String, Object>>() { // from class: com.jmfes.digitalpen.ExamDetailActivity.2.2.1
                            {
                                add(new HashMap<String, Object>() { // from class: com.jmfes.digitalpen.ExamDetailActivity.2.2.1.1
                                    {
                                        put("image", Integer.valueOf(R.drawable.yuwen));
                                        put("text", "分数：" + ExamDetailActivity.this.f9900L.get(0).getYuwen());
                                        put("text2", "级排：" + ExamDetailActivity.this.f9900L.get(0).getYuwenrank());
                                        put("dest", DocumentListActivity.class);
                                    }
                                });
                                add(new HashMap<String, Object>() { // from class: com.jmfes.digitalpen.ExamDetailActivity.2.2.1.2
                                    {
                                        put("image", Integer.valueOf(R.drawable.shuxue));
                                        put("text", "分数：" + ExamDetailActivity.this.f9900L.get(0).getShuxue());
                                        put("text2", "级排：" + ExamDetailActivity.this.f9900L.get(0).getShuxuerank());
                                        put("dest", DocumentListActivity.class);
                                    }
                                });
                                add(new HashMap<String, Object>() { // from class: com.jmfes.digitalpen.ExamDetailActivity.2.2.1.3
                                    {
                                        put("image", Integer.valueOf(R.drawable.yingyu));
                                        put("text", "分数：" + ExamDetailActivity.this.f9900L.get(0).getYingyu());
                                        put("text2", "级排：" + ExamDetailActivity.this.f9900L.get(0).getYingyurank());
                                        put("dest", DocumentListActivity.class);
                                    }
                                });
                                add(new HashMap<String, Object>() { // from class: com.jmfes.digitalpen.ExamDetailActivity.2.2.1.4
                                    {
                                        put("image", Integer.valueOf(R.drawable.eyu));
                                        put("text", "分数：" + ExamDetailActivity.this.f9900L.get(0).getEyu());
                                        put("text2", "级排：" + ExamDetailActivity.this.f9900L.get(0).getEyurank());
                                        put("dest", DocumentListActivity.class);
                                    }
                                });
                                add(new HashMap<String, Object>() { // from class: com.jmfes.digitalpen.ExamDetailActivity.2.2.1.5
                                    {
                                        put("image", Integer.valueOf(R.drawable.zhengzhi));
                                        put("text", "分数：" + ExamDetailActivity.this.f9900L.get(0).getZhengzhi());
                                        put("text2", "级排：" + ExamDetailActivity.this.f9900L.get(0).getZhengzhirank());
                                        put("dest", DocumentListActivity.class);
                                    }
                                });
                                add(new HashMap<String, Object>() { // from class: com.jmfes.digitalpen.ExamDetailActivity.2.2.1.6
                                    {
                                        put("image", Integer.valueOf(R.drawable.lishi));
                                        put("text", "分数：" + ExamDetailActivity.this.f9900L.get(0).getLishi());
                                        put("text2", "级排：" + ExamDetailActivity.this.f9900L.get(0).getLishirank());
                                        put("dest", DocumentListActivity.class);
                                    }
                                });
                                add(new HashMap<String, Object>() { // from class: com.jmfes.digitalpen.ExamDetailActivity.2.2.1.7
                                    {
                                        put("image", Integer.valueOf(R.drawable.dili));
                                        put("text", "分数：" + ExamDetailActivity.this.f9900L.get(0).getDili());
                                        put("text2", "级排：" + ExamDetailActivity.this.f9900L.get(0).getDilirank());
                                        put("dest", DocumentListActivity.class);
                                    }
                                });
                                add(new HashMap<String, Object>() { // from class: com.jmfes.digitalpen.ExamDetailActivity.2.2.1.8
                                    {
                                        put("image", Integer.valueOf(R.drawable.wuli));
                                        put("text", "分数：" + ExamDetailActivity.this.f9900L.get(0).getWuli());
                                        put("text2", "级排：" + ExamDetailActivity.this.f9900L.get(0).getWulirank());
                                        put("dest", DocumentListActivity.class);
                                    }
                                });
                                add(new HashMap<String, Object>() { // from class: com.jmfes.digitalpen.ExamDetailActivity.2.2.1.9
                                    {
                                        put("image", Integer.valueOf(R.drawable.huaxue));
                                        put("text", "分数：" + ExamDetailActivity.this.f9900L.get(0).getHuaxue());
                                        put("text2", "级排：" + ExamDetailActivity.this.f9900L.get(0).getHuaxuerank());
                                        put("dest", DocumentListActivity.class);
                                    }
                                });
                                add(new HashMap<String, Object>() { // from class: com.jmfes.digitalpen.ExamDetailActivity.2.2.1.10
                                    {
                                        put("image", Integer.valueOf(R.drawable.shengwu));
                                        put("text", "分数：" + ExamDetailActivity.this.f9900L.get(0).getShengwu());
                                        put("text2", "级排：" + ExamDetailActivity.this.f9900L.get(0).getShengwurank());
                                        put("dest", DocumentListActivity.class);
                                    }
                                });
                            }
                        };
                    }
                    ExamDetailActivity examDetailActivity = ExamDetailActivity.this;
                    ExamDetailActivity examDetailActivity2 = ExamDetailActivity.this;
                    examDetailActivity.f9904P = new C2265e0(examDetailActivity2.f9905Q, examDetailActivity2.f9892D);
                    ExamDetailActivity examDetailActivity3 = ExamDetailActivity.this;
                    examDetailActivity3.f9903O.setAdapter((ListAdapter) examDetailActivity3.f9904P);
                }
            }
        }

        /* renamed from: com.jmfes.digitalpen.ExamDetailActivity$2$a */
        class a extends C2621a<List<ExamBean>> {
            a() {
            }
        }

        C20432() {
        }

        @Override // okhttp3.InterfaceC3082f
        /* renamed from: a */
        public void mo11529a(InterfaceC3081e interfaceC3081e, C3075a0 c3075a0) {
            try {
                String m15415l = c3075a0.m15383c().m15415l();
                Log.d("DocumentListA_tag", "respStr: " + m15415l);
                Integer num = (Integer) new JSONObject(m15415l).get("code");
                ExamDetailActivity.this.f9900L = (List) new C1906d().m11014i(new JSONObject(m15415l).getJSONObject("data").getJSONArray("list").toString(), new a().m13922e());
                ExamDetailActivity.this.runOnUiThread(new AnonymousClass2(c3075a0, num));
            } catch (JSONException unused) {
            }
        }

        @Override // okhttp3.InterfaceC3082f
        /* renamed from: b */
        public void mo11530b(InterfaceC3081e interfaceC3081e, IOException iOException) {
        }
    }

    /* renamed from: o0 */
    private void m11707o0() {
        String account = this.f9896H.m12385k().getAccount();
        if (account == "" || account == null) {
            return;
        }
        Log.i("DocumentListA_tag", "current thread is " + Thread.currentThread().getName());
        C1906d c1906d = new C1906d();
        HashMap hashMap = new HashMap();
        hashMap.put("maincode", account);
        hashMap.put("examid", Integer.valueOf(this.f9901M));
        String m11022r = c1906d.m11022r(hashMap);
        Log.d("DocumentListA_tag", "formdata: " + m11022r);
        this.f9895G = this.f9896H.m12384j();
        this.f9897I.m15917u(new C3117y.a().m15971h("https://www.jmfes.com//api/getStudentExamMarksByExamid").m15964a("Authorization", "bearer " + this.f9895G).m15969f(AbstractC3118z.m15973c(m11022r, f9890S)).m15965b()).mo15439f(new C20432());
    }

    /* renamed from: p0 */
    private void m11708p0() {
        this.f9894F = (FrameLayout) findViewById(R.id.layout_debugging);
        this.f9903O = (GridView) findViewById(R.id.gridView);
        this.f9905Q = new ArrayList<HashMap<String, Object>>() { // from class: com.jmfes.digitalpen.ExamDetailActivity.1
            {
                add(new HashMap<String, Object>() { // from class: com.jmfes.digitalpen.ExamDetailActivity.1.1
                    {
                        put("image", Integer.valueOf(R.drawable.yuwen));
                        put("subjectname", "语文");
                        put("dest", DocumentListActivity.class);
                    }
                });
                add(new HashMap<String, Object>() { // from class: com.jmfes.digitalpen.ExamDetailActivity.1.2
                    {
                        put("image", Integer.valueOf(R.drawable.shuxue));
                        put("subjectname", "数学");
                        put("dest", DocumentListActivity.class);
                    }
                });
                add(new HashMap<String, Object>() { // from class: com.jmfes.digitalpen.ExamDetailActivity.1.3
                    {
                        put("image", Integer.valueOf(R.drawable.yingyu));
                        put("subjectname", "英语");
                        put("dest", DocumentListActivity.class);
                    }
                });
                add(new HashMap<String, Object>() { // from class: com.jmfes.digitalpen.ExamDetailActivity.1.4
                    {
                        put("image", Integer.valueOf(R.drawable.eyu));
                        put("subjectname", "俄语");
                        put("dest", DocumentListActivity.class);
                    }
                });
                add(new HashMap<String, Object>() { // from class: com.jmfes.digitalpen.ExamDetailActivity.1.5
                    {
                        put("image", Integer.valueOf(R.drawable.zhengzhi));
                        put("subjectname", "政治");
                        put("dest", DocumentListActivity.class);
                    }
                });
                add(new HashMap<String, Object>() { // from class: com.jmfes.digitalpen.ExamDetailActivity.1.6
                    {
                        put("image", Integer.valueOf(R.drawable.lishi));
                        put("subjectname", "历史");
                        put("dest", DocumentListActivity.class);
                    }
                });
                add(new HashMap<String, Object>() { // from class: com.jmfes.digitalpen.ExamDetailActivity.1.7
                    {
                        put("image", Integer.valueOf(R.drawable.dili));
                        put("subjectname", "地理");
                        put("dest", DocumentListActivity.class);
                    }
                });
                add(new HashMap<String, Object>() { // from class: com.jmfes.digitalpen.ExamDetailActivity.1.8
                    {
                        put("image", Integer.valueOf(R.drawable.wuli));
                        put("subjectname", "物理");
                        put("dest", DocumentListActivity.class);
                    }
                });
                add(new HashMap<String, Object>() { // from class: com.jmfes.digitalpen.ExamDetailActivity.1.9
                    {
                        put("image", Integer.valueOf(R.drawable.huaxue));
                        put("subjectname", "化学");
                        put("dest", DocumentListActivity.class);
                    }
                });
                add(new HashMap<String, Object>() { // from class: com.jmfes.digitalpen.ExamDetailActivity.1.10
                    {
                        put("image", Integer.valueOf(R.drawable.shengwu));
                        put("subjectname", "生物");
                        put("dest", DocumentListActivity.class);
                    }
                });
            }
        };
        C2265e0 c2265e0 = new C2265e0(this.f9905Q, this.f9892D);
        this.f9904P = c2265e0;
        this.f9903O.setAdapter((ListAdapter) c2265e0);
        try {
            m11707o0();
        } catch (Exception e6) {
            Log.e("DocumentListA_tag", e6.getMessage());
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        view.getId();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f9892D = this;
        setContentView(R.layout.exam_detail);
        Bundle extras = getIntent().getExtras();
        this.f9901M = extras.getInt("examid");
        this.f9902N = extras.getString("examname");
        m11708p0();
        ActionBar m312d0 = m312d0();
        if (m312d0 != null) {
            m312d0.mo270w(this.f9902N);
        }
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.toolbarback, menu);
        return true;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        Log.d("DocumentListA_tag", "onDestroy: MainActivity");
        super.onDestroy();
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        int itemId = menuItem.getItemId();
        if (itemId == 16908332) {
            onBackPressed();
            return true;
        }
        if (itemId != R.id.linkpen) {
            return true;
        }
        startActivity(new Intent(this, (Class<?>) MainPenActivity.class));
        return true;
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        if (this.f9896H.m12379e().booleanValue()) {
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
    }
}
