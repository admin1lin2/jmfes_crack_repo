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
import android.widget.RadioButton;
import android.widget.RadioGroup;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.gson.C1906d;
import com.jmfes.digitalpen.C2290r;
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
public class ExamListActivity extends AppCompatActivity implements View.OnClickListener {

    /* renamed from: Q */
    public static final C3115w f9912Q = C3115w.m15887e("application/json; charset=utf-8");

    /* renamed from: D */
    private Context f9914D;

    /* renamed from: F */
    private C2290r f9916F;

    /* renamed from: G */
    private RecyclerView f9917G;

    /* renamed from: H */
    private String f9918H;

    /* renamed from: K */
    private String f9921K;

    /* renamed from: L */
    private String f9922L;

    /* renamed from: O */
    List<ExamBean> f9925O;

    /* renamed from: C */
    private SimpleDateFormat f9913C = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.CHINA);

    /* renamed from: E */
    private boolean f9915E = true;

    /* renamed from: I */
    private C2294t f9919I = C2294t.m12374d();

    /* renamed from: J */
    final C3116x f9920J = new C3116x();

    /* renamed from: M */
    KeyguardManager f9923M = null;

    /* renamed from: N */
    private KeyguardManager.KeyguardLock f9924N = null;

    /* renamed from: P */
    private List<ExamBean> f9926P = new ArrayList();

    /* renamed from: com.jmfes.digitalpen.ExamListActivity$a */
    class C2044a implements InterfaceC3082f {

        /* renamed from: com.jmfes.digitalpen.ExamListActivity$a$a */
        class a extends C2621a<List<ExamBean>> {
            a() {
            }
        }

        /* renamed from: com.jmfes.digitalpen.ExamListActivity$a$b */
        class b implements Runnable {

            /* renamed from: c */
            final /* synthetic */ C3075a0 f9929c;

            /* renamed from: f */
            final /* synthetic */ Integer f9930f;

            b(C3075a0 c3075a0, Integer num) {
                this.f9929c = c3075a0;
                this.f9930f = num;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (200 == this.f9929c.m15387j() && 200 == this.f9930f.intValue()) {
                    ExamListActivity.this.f9916F.m12365D();
                    ExamListActivity.this.f9916F.m12364C(ExamListActivity.this.f9925O);
                    ExamListActivity.this.f9917G.m5976i1(0);
                }
            }
        }

        C2044a() {
        }

        @Override // okhttp3.InterfaceC3082f
        /* renamed from: a */
        public void mo11529a(InterfaceC3081e interfaceC3081e, C3075a0 c3075a0) {
            try {
                String m15415l = c3075a0.m15383c().m15415l();
                Log.d("ExamListA_tag", "respStr: " + m15415l);
                Integer num = (Integer) new JSONObject(m15415l).get("code");
                ExamListActivity.this.f9925O = (List) new C1906d().m11014i(new JSONObject(m15415l).getJSONObject("data").getJSONArray("list").toString(), new a().m13922e());
                ExamListActivity.this.runOnUiThread(new b(c3075a0, num));
            } catch (JSONException unused) {
            }
        }

        @Override // okhttp3.InterfaceC3082f
        /* renamed from: b */
        public void mo11530b(InterfaceC3081e interfaceC3081e, IOException iOException) {
        }
    }

    /* renamed from: com.jmfes.digitalpen.ExamListActivity$b */
    class C2045b implements RadioGroup.OnCheckedChangeListener {
        C2045b() {
        }

        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup radioGroup, int i6) {
            RadioButton radioButton = (RadioButton) ExamListActivity.this.findViewById(i6);
            if (radioButton != null) {
                ExamListActivity.this.f9922L = radioButton.getTag().toString();
                try {
                    ExamListActivity.this.m11713r0();
                } catch (IOException unused) {
                }
            }
        }
    }

    /* renamed from: com.jmfes.digitalpen.ExamListActivity$c */
    class C2046c implements C2290r.c {
        C2046c() {
        }

        @Override // com.jmfes.digitalpen.C2290r.c
        /* renamed from: a */
        public void mo11715a(ExamBean examBean) {
            Log.d("ExamListA_tag", examBean.toString());
            Intent intent = new Intent(ExamListActivity.this, (Class<?>) ExamDetailActivity.class);
            Bundle bundle = new Bundle();
            bundle.putInt("index", 1);
            bundle.putInt("examid", examBean.getExamid().intValue());
            bundle.putString("examname", examBean.getExamname());
            intent.putExtras(bundle);
            ExamListActivity.this.startActivity(intent);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: r0 */
    public void m11713r0() {
        String account = this.f9919I.m12385k().getAccount();
        if (account == "" || account == null) {
            return;
        }
        Log.i("ExamListA_tag", "current thread is " + Thread.currentThread().getName());
        C1906d c1906d = new C1906d();
        HashMap hashMap = new HashMap();
        hashMap.put("maincode", account);
        hashMap.put("gradename", this.f9922L);
        String m11022r = c1906d.m11022r(hashMap);
        Log.d("ExamListA_tag", "formdata: " + m11022r);
        this.f9918H = this.f9919I.m12384j();
        this.f9920J.m15917u(new C3117y.a().m15971h("https://www.jmfes.com//api/getStudentExamMarksByMaincode").m15964a("Authorization", "bearer " + this.f9918H).m15969f(AbstractC3118z.m15973c(m11022r, f9912Q)).m15965b()).mo15439f(new C2044a());
    }

    /* renamed from: s0 */
    private void m11714s0() {
        ((RadioGroup) findViewById(R.id.radioGroup)).setOnCheckedChangeListener(new C2045b());
        this.f9917G = (RecyclerView) findViewById(R.id.toDoList1);
        this.f9917G.setLayoutManager(new LinearLayoutManager(this.f9914D, 1, false));
        C2290r c2290r = new C2290r();
        this.f9916F = c2290r;
        this.f9917G.setAdapter(c2290r);
        this.f9916F.m12368G(new C2046c());
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        view.getId();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.exam_list);
        this.f9914D = this;
        m11714s0();
        getIntent().getExtras();
        ActionBar m312d0 = m312d0();
        if (m312d0 != null) {
            m312d0.mo270w(this.f9921K);
        }
        try {
            m11713r0();
        } catch (Exception e6) {
            Log.e("ExamListA_tag", e6.getMessage());
        }
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.toolbarback, menu);
        return true;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        Log.d("ExamListA_tag", "onDestroy: MainActivity");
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
        if (this.f9919I.m12379e().booleanValue()) {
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
