package com.jmfes.digitalpen;

import android.app.ActivityManager;
import android.app.KeyguardManager;
import android.app.ProgressDialog;
import android.app.admin.DevicePolicyManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.LinearInterpolator;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Toast;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.gson.C1906d;
import com.haibin.calendarview.Calendar;
import com.haibin.calendarview.CalendarView;
import com.jmfes.digitalpen.C2256a;
import com.tstudy.blepenlib.data.BleDevice;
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
import p129s3.C3324b;

/* loaded from: classes.dex */
public class AssignmentListActivity extends AppCompatActivity implements View.OnClickListener {

    /* renamed from: X */
    public static final C3115w f9507X = C3115w.m15887e("application/json; charset=utf-8");

    /* renamed from: C */
    private BleDevice f9508C;

    /* renamed from: E */
    private Context f9510E;

    /* renamed from: F */
    private ProgressDialog f9511F;

    /* renamed from: H */
    private ImageView f9513H;

    /* renamed from: I */
    private Animation f9514I;

    /* renamed from: J */
    private C2256a f9515J;

    /* renamed from: K */
    private LinearLayout f9516K;

    /* renamed from: L */
    private FrameLayout f9517L;

    /* renamed from: M */
    private RecyclerView f9518M;

    /* renamed from: N */
    private String f9519N;

    /* renamed from: O */
    private String f9520O;

    /* renamed from: Q */
    CalendarView f9522Q;

    /* renamed from: R */
    private DevicePolicyManager f9523R;

    /* renamed from: S */
    private ComponentName f9524S;

    /* renamed from: D */
    private SimpleDateFormat f9509D = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.CHINA);

    /* renamed from: G */
    private boolean f9512G = true;

    /* renamed from: P */
    private C2294t f9521P = C2294t.m12374d();

    /* renamed from: T */
    final C3116x f9525T = new C3116x();

    /* renamed from: U */
    KeyguardManager f9526U = null;

    /* renamed from: V */
    private KeyguardManager.KeyguardLock f9527V = null;

    /* renamed from: W */
    private List<AssignmentBean> f9528W = new ArrayList();

    /* renamed from: com.jmfes.digitalpen.AssignmentListActivity$a */
    class C1991a implements CalendarView.InterfaceC1951j {
        C1991a() {
        }

        @Override // com.haibin.calendarview.CalendarView.InterfaceC1951j
        /* renamed from: a */
        public void mo11205a(Calendar calendar) {
        }

        @Override // com.haibin.calendarview.CalendarView.InterfaceC1951j
        /* renamed from: b */
        public void mo11206b(Calendar calendar, boolean z5) {
            String str = calendar.getYear() + "-" + String.format("%02d", Integer.valueOf(calendar.getMonth())) + "-" + String.format("%02d", Integer.valueOf(calendar.getDay()));
            String.valueOf(z5);
            if (z5) {
                AssignmentListActivity.this.f9520O = str;
                try {
                    AssignmentListActivity.this.m11555v0();
                } catch (IOException unused) {
                }
            }
        }
    }

    /* renamed from: com.jmfes.digitalpen.AssignmentListActivity$b */
    class C1992b implements InterfaceC3082f {

        /* renamed from: com.jmfes.digitalpen.AssignmentListActivity$b$a */
        class a extends C2621a<List<AssignmentBean>> {
            a() {
            }
        }

        /* renamed from: com.jmfes.digitalpen.AssignmentListActivity$b$b */
        class b implements Runnable {

            /* renamed from: c */
            final /* synthetic */ C3075a0 f9532c;

            /* renamed from: f */
            final /* synthetic */ Integer f9533f;

            /* renamed from: g */
            final /* synthetic */ List f9534g;

            /* renamed from: h */
            final /* synthetic */ String f9535h;

            b(C3075a0 c3075a0, Integer num, List list, String str) {
                this.f9532c = c3075a0;
                this.f9533f = num;
                this.f9534g = list;
                this.f9535h = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (200 == this.f9532c.m15387j() && 200 == this.f9533f.intValue()) {
                    AssignmentListActivity.this.f9515J.m12239D();
                    AssignmentListActivity.this.f9515J.m12238C(this.f9534g);
                    AssignmentListActivity.this.f9518M.m5976i1(0);
                    if (this.f9535h.equals("")) {
                        HashMap hashMap = new HashMap();
                        for (int i6 = 0; i6 < this.f9534g.size(); i6++) {
                            int downloadyear = ((AssignmentBean) this.f9534g.get(i6)).getDownloadyear();
                            int downloadmonth = ((AssignmentBean) this.f9534g.get(i6)).getDownloadmonth();
                            int downloadday = ((AssignmentBean) this.f9534g.get(i6)).getDownloadday();
                            String str = ((AssignmentBean) this.f9534g.get(i6)).getSubjectshortname() + "...";
                            hashMap.put(AssignmentListActivity.this.m11556w0(downloadyear, downloadmonth, downloadday, -16711936, str).toString(), AssignmentListActivity.this.m11556w0(downloadyear, downloadmonth, downloadday, -16711936, str));
                        }
                        AssignmentListActivity.this.f9522Q.setSchemeDate(hashMap);
                    }
                }
            }
        }

        C1992b() {
        }

        @Override // okhttp3.InterfaceC3082f
        /* renamed from: a */
        public void mo11529a(InterfaceC3081e interfaceC3081e, C3075a0 c3075a0) {
            try {
                String m15415l = c3075a0.m15383c().m15415l();
                Log.d("AListActivity_tag", "getAssignmentByMaincode: " + m15415l);
                AssignmentListActivity.this.runOnUiThread(new b(c3075a0, (Integer) new JSONObject(m15415l).get("code"), (List) new C1906d().m11014i(new JSONObject(m15415l).getJSONObject("data").getJSONArray("list").toString(), new a().m13922e()), new JSONObject(m15415l).getJSONObject("data").getString("assigndate")));
            } catch (JSONException unused) {
            }
        }

        @Override // okhttp3.InterfaceC3082f
        /* renamed from: b */
        public void mo11530b(InterfaceC3081e interfaceC3081e, IOException iOException) {
        }
    }

    /* renamed from: com.jmfes.digitalpen.AssignmentListActivity$c */
    class C1993c implements C2256a.c {
        C1993c() {
        }

        @Override // com.jmfes.digitalpen.C2256a.c
        /* renamed from: a */
        public void mo11547a(AssignmentBean assignmentBean) {
            AssignmentListActivity.this.f9521P.m12377b();
            Log.d("AListActivity_tag", assignmentBean.toString());
            Intent intent = new Intent(AssignmentListActivity.this, (Class<?>) DoneActivity.class);
            String account = AssignmentListActivity.this.f9521P.m12385k().getAccount();
            Bundle bundle = new Bundle();
            bundle.putString("Mydata", "小伟");
            bundle.putInt("ID", 101);
            AssignmentListActivity.this.f9521P.m12386l(assignmentBean.getId());
            bundle.putString("account", account);
            intent.putExtras(bundle);
            AssignmentListActivity.this.startActivity(intent);
        }
    }

    /* renamed from: u0 */
    private void m11554u0() {
        Intent intent = new Intent("android.app.action.ADD_DEVICE_ADMIN");
        intent.putExtra("android.app.extra.DEVICE_ADMIN", this.f9524S);
        intent.putExtra("android.app.extra.ADD_EXPLANATION", "一键锁屏");
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: v0 */
    public void m11555v0() {
        String account = this.f9521P.m12385k().getAccount();
        if (account == "" || account == null) {
            return;
        }
        Log.i("AListActivity_tag", "current thread is " + Thread.currentThread().getName());
        C1906d c1906d = new C1906d();
        HashMap hashMap = new HashMap();
        hashMap.put("maincode", account);
        hashMap.put("state", "FINISH");
        hashMap.put("assigndate", this.f9520O);
        String m11022r = c1906d.m11022r(hashMap);
        Log.d("AListActivity_tag", "formdata: " + m11022r);
        this.f9519N = this.f9521P.m12384j();
        this.f9525T.m15917u(new C3117y.a().m15971h("https://www.jmfes.com//api/getAssignmentByMaincode").m15964a("Authorization", "bearer " + this.f9519N).m15969f(AbstractC3118z.m15973c(m11022r, f9507X)).m15965b()).mo15439f(new C1992b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: w0 */
    public Calendar m11556w0(int i6, int i7, int i8, int i9, String str) {
        Calendar calendar = new Calendar();
        calendar.setYear(i6);
        calendar.setMonth(i7);
        calendar.setDay(i8);
        calendar.setSchemeColor(i9);
        calendar.setScheme(str);
        return calendar;
    }

    /* renamed from: x0 */
    private void m11557x0() {
        this.f9516K = (LinearLayout) findViewById(R.id.layout_scan);
        this.f9517L = (FrameLayout) findViewById(R.id.layout_debugging);
        ((Button) findViewById(R.id.btn_refresh_list)).setOnClickListener(this);
        this.f9518M = (RecyclerView) findViewById(R.id.toDoList);
        this.f9518M.setLayoutManager(new LinearLayoutManager(this.f9510E, 1, false));
        C2256a c2256a = new C2256a();
        this.f9515J = c2256a;
        c2256a.m12242G(new C1993c());
        this.f9518M.setAdapter(this.f9515J);
        this.f9513H = (ImageView) findViewById(R.id.img_loading);
        Animation loadAnimation = AnimationUtils.loadAnimation(this, R.anim.rotate);
        this.f9514I = loadAnimation;
        loadAnimation.setInterpolator(new LinearInterpolator());
        this.f9511F = new ProgressDialog(this);
    }

    public void Bind(View view) {
        ComponentName componentName = this.f9524S;
        if (componentName != null) {
            this.f9523R.removeActiveAdmin(componentName);
            m11554u0();
        }
    }

    /* renamed from: n0 */
    public void m11558n0() {
        startActivity(new Intent(this, (Class<?>) LockScreenActivity.class));
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i6, int i7, Intent intent) {
        super.onActivityResult(i6, i7, intent);
        if (i6 == 1 && i7 == 999) {
            Toast.makeText(this, intent.getStringExtra("GiveData"), 0).show();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Intent intent;
        switch (view.getId()) {
            case R.id.btn_dream /* 2131296382 */:
                m11558n0();
                return;
            case R.id.btn_refresh_list /* 2131296412 */:
                try {
                    m11555v0();
                    return;
                } catch (IOException unused) {
                    return;
                }
            case R.id.btn_setting /* 2131296429 */:
                intent = new Intent("android.settings.SETTINGS");
                break;
            case R.id.btn_time /* 2131296435 */:
                intent = new Intent("android.settings.DATE_SETTINGS");
                break;
            case R.id.btn_wifi /* 2131296442 */:
                intent = new Intent("android.settings.WIFI_SETTINGS");
                break;
            default:
                return;
        }
        startActivity(intent);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ActionBar m312d0 = m312d0();
        if (m312d0 != null) {
            m312d0.mo270w("作业清单");
        }
        this.f9510E = this;
        setContentView(R.layout.activity_list);
        CalendarView calendarView = (CalendarView) findViewById(R.id.calendarView);
        this.f9522Q = calendarView;
        this.f9520O = null;
        calendarView.setOnCalendarSelectListener(new C1991a());
        m11557x0();
        try {
            m11555v0();
        } catch (IOException unused) {
        }
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.toolbarback, menu);
        return true;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        if (this.f9508C != null) {
            C3324b.m16736a0().m16793T(this.f9508C);
        }
        Log.d("AListActivity_tag", "onDestroy: AssignmentListActivity");
        super.onDestroy();
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != 16908332) {
            return true;
        }
        startActivity(new Intent(this, (Class<?>) MainActivity.class));
        return true;
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        if (this.f9521P.m12379e().booleanValue()) {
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
        this.f9517L.setVisibility(0);
        this.f9516K.setVisibility(8);
        try {
            m11555v0();
        } catch (IOException unused) {
        }
    }
}
