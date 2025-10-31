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
public class AssignmentWeekListActivity extends AppCompatActivity implements View.OnClickListener {

    /* renamed from: Y */
    public static final C3115w f9570Y = C3115w.m15887e("application/json; charset=utf-8");

    /* renamed from: C */
    private BleDevice f9571C;

    /* renamed from: E */
    private Context f9573E;

    /* renamed from: F */
    private ProgressDialog f9574F;

    /* renamed from: H */
    private ImageView f9576H;

    /* renamed from: I */
    private Animation f9577I;

    /* renamed from: J */
    private C2256a f9578J;

    /* renamed from: K */
    private LinearLayout f9579K;

    /* renamed from: L */
    private FrameLayout f9580L;

    /* renamed from: M */
    private RecyclerView f9581M;

    /* renamed from: N */
    private String f9582N;

    /* renamed from: O */
    private String f9583O;

    /* renamed from: P */
    private String f9584P;

    /* renamed from: R */
    CalendarView f9586R;

    /* renamed from: S */
    private DevicePolicyManager f9587S;

    /* renamed from: T */
    private ComponentName f9588T;

    /* renamed from: D */
    private SimpleDateFormat f9572D = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.CHINA);

    /* renamed from: G */
    private boolean f9575G = true;

    /* renamed from: Q */
    private C2294t f9585Q = C2294t.m12374d();

    /* renamed from: U */
    final C3116x f9589U = new C3116x();

    /* renamed from: V */
    KeyguardManager f9590V = null;

    /* renamed from: W */
    private KeyguardManager.KeyguardLock f9591W = null;

    /* renamed from: X */
    private List<AssignmentBean> f9592X = new ArrayList();

    /* renamed from: com.jmfes.digitalpen.AssignmentWeekListActivity$a */
    class C1997a implements CalendarView.InterfaceC1951j {
        C1997a() {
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
                AssignmentWeekListActivity.this.f9584P = str;
                try {
                    AssignmentWeekListActivity.this.m11579w0();
                } catch (IOException unused) {
                }
            }
        }
    }

    /* renamed from: com.jmfes.digitalpen.AssignmentWeekListActivity$b */
    class C1998b implements InterfaceC3082f {

        /* renamed from: com.jmfes.digitalpen.AssignmentWeekListActivity$b$a */
        class a extends C2621a<List<AssignmentBean>> {
            a() {
            }
        }

        /* renamed from: com.jmfes.digitalpen.AssignmentWeekListActivity$b$b */
        class b implements Runnable {

            /* renamed from: c */
            final /* synthetic */ C3075a0 f9596c;

            /* renamed from: f */
            final /* synthetic */ Integer f9597f;

            /* renamed from: g */
            final /* synthetic */ List f9598g;

            /* renamed from: h */
            final /* synthetic */ String f9599h;

            b(C3075a0 c3075a0, Integer num, List list, String str) {
                this.f9596c = c3075a0;
                this.f9597f = num;
                this.f9598g = list;
                this.f9599h = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (200 == this.f9596c.m15387j() && 200 == this.f9597f.intValue()) {
                    AssignmentWeekListActivity.this.f9578J.m12239D();
                    AssignmentWeekListActivity.this.f9578J.m12238C(this.f9598g);
                    AssignmentWeekListActivity.this.f9581M.m5976i1(0);
                    if (this.f9599h.equals("")) {
                        HashMap hashMap = new HashMap();
                        for (int i6 = 0; i6 < this.f9598g.size(); i6++) {
                            int downloadyear = ((AssignmentBean) this.f9598g.get(i6)).getDownloadyear();
                            int downloadmonth = ((AssignmentBean) this.f9598g.get(i6)).getDownloadmonth();
                            int downloadday = ((AssignmentBean) this.f9598g.get(i6)).getDownloadday();
                            String str = ((AssignmentBean) this.f9598g.get(i6)).getSubjectshortname() + "...";
                            hashMap.put(AssignmentWeekListActivity.this.m11580x0(downloadyear, downloadmonth, downloadday, -16711936, str).toString(), AssignmentWeekListActivity.this.m11580x0(downloadyear, downloadmonth, downloadday, -16711936, str));
                        }
                        AssignmentWeekListActivity.this.f9586R.setSchemeDate(hashMap);
                    }
                }
            }
        }

        C1998b() {
        }

        @Override // okhttp3.InterfaceC3082f
        /* renamed from: a */
        public void mo11529a(InterfaceC3081e interfaceC3081e, C3075a0 c3075a0) {
            try {
                String m15415l = c3075a0.m15383c().m15415l();
                Log.d("AListActivity_tag", "getAssignmentByMaincode: " + m15415l);
                AssignmentWeekListActivity.this.runOnUiThread(new b(c3075a0, (Integer) new JSONObject(m15415l).get("code"), (List) new C1906d().m11014i(new JSONObject(m15415l).getJSONObject("data").getJSONArray("list").toString(), new a().m13922e()), new JSONObject(m15415l).getJSONObject("data").getString("assigndate")));
            } catch (JSONException unused) {
            }
        }

        @Override // okhttp3.InterfaceC3082f
        /* renamed from: b */
        public void mo11530b(InterfaceC3081e interfaceC3081e, IOException iOException) {
        }
    }

    /* renamed from: com.jmfes.digitalpen.AssignmentWeekListActivity$c */
    class C1999c implements C2256a.c {
        C1999c() {
        }

        @Override // com.jmfes.digitalpen.C2256a.c
        /* renamed from: a */
        public void mo11547a(AssignmentBean assignmentBean) {
            AssignmentWeekListActivity.this.f9585Q.m12377b();
            Log.d("AListActivity_tag", assignmentBean.toString());
            Intent intent = new Intent(AssignmentWeekListActivity.this.f9573E, (Class<?>) TodoActivity.class);
            String account = AssignmentWeekListActivity.this.f9585Q.m12385k().getAccount();
            Bundle bundle = new Bundle();
            bundle.putString("Mydata", "小伟");
            bundle.putInt("ID", 101);
            AssignmentWeekListActivity.this.f9585Q.m12386l(assignmentBean.getId());
            bundle.putString("title", assignmentBean.getTitle());
            bundle.putString("account", account);
            intent.putExtras(bundle);
            AssignmentWeekListActivity.this.startActivity(intent);
        }
    }

    /* renamed from: v0 */
    private void m11578v0() {
        Intent intent = new Intent("android.app.action.ADD_DEVICE_ADMIN");
        intent.putExtra("android.app.extra.DEVICE_ADMIN", this.f9588T);
        intent.putExtra("android.app.extra.ADD_EXPLANATION", "一键锁屏");
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: w0 */
    public void m11579w0() {
        String account = this.f9585Q.m12385k().getAccount();
        if (account == "" || account == null) {
            return;
        }
        Log.i("AListActivity_tag", "current thread is " + Thread.currentThread().getName());
        C1906d c1906d = new C1906d();
        HashMap hashMap = new HashMap();
        hashMap.put("maincode", account);
        hashMap.put("assigntypename", this.f9583O);
        hashMap.put("assigndate", this.f9584P);
        String m11022r = c1906d.m11022r(hashMap);
        Log.d("AListActivity_tag", "formdata: " + m11022r);
        this.f9582N = this.f9585Q.m12384j();
        this.f9589U.m15917u(new C3117y.a().m15971h("https://www.jmfes.com//api/getAssignmentByMaincode").m15964a("Authorization", "bearer " + this.f9582N).m15969f(AbstractC3118z.m15973c(m11022r, f9570Y)).m15965b()).mo15439f(new C1998b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: x0 */
    public Calendar m11580x0(int i6, int i7, int i8, int i9, String str) {
        Calendar calendar = new Calendar();
        calendar.setYear(i6);
        calendar.setMonth(i7);
        calendar.setDay(i8);
        calendar.setSchemeColor(i9);
        calendar.setScheme(str);
        return calendar;
    }

    /* renamed from: y0 */
    private void m11581y0() {
        this.f9579K = (LinearLayout) findViewById(R.id.layout_scan);
        this.f9580L = (FrameLayout) findViewById(R.id.layout_debugging);
        ((Button) findViewById(R.id.btn_refresh_list)).setOnClickListener(this);
        this.f9581M = (RecyclerView) findViewById(R.id.toDoList);
        this.f9581M.setLayoutManager(new LinearLayoutManager(this.f9573E, 1, false));
        C2256a c2256a = new C2256a();
        this.f9578J = c2256a;
        c2256a.m12242G(new C1999c());
        this.f9581M.setAdapter(this.f9578J);
        this.f9576H = (ImageView) findViewById(R.id.img_loading);
        Animation loadAnimation = AnimationUtils.loadAnimation(this, R.anim.rotate);
        this.f9577I = loadAnimation;
        loadAnimation.setInterpolator(new LinearInterpolator());
        this.f9574F = new ProgressDialog(this);
    }

    public void Bind(View view) {
        ComponentName componentName = this.f9588T;
        if (componentName != null) {
            this.f9587S.removeActiveAdmin(componentName);
            m11578v0();
        }
    }

    /* renamed from: n0 */
    public void m11582n0() {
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
                m11582n0();
                return;
            case R.id.btn_refresh_list /* 2131296412 */:
                try {
                    m11579w0();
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
        String string = getIntent().getExtras().getString("assigntypename");
        this.f9583O = string;
        if (string.equals("")) {
            this.f9583O = "作业练习";
        }
        ActionBar m312d0 = m312d0();
        if (m312d0 != null) {
            m312d0.mo270w(this.f9583O);
        }
        this.f9573E = this;
        setContentView(R.layout.activity_list);
        CalendarView calendarView = (CalendarView) findViewById(R.id.calendarView);
        this.f9586R = calendarView;
        this.f9584P = null;
        calendarView.setOnCalendarSelectListener(new C1997a());
        m11581y0();
        try {
            m11579w0();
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
        if (this.f9571C != null) {
            C3324b.m16736a0().m16793T(this.f9571C);
        }
        Log.d("AListActivity_tag", "onDestroy: AssignmentListActivity");
        super.onDestroy();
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
        if (this.f9585Q.m12379e().booleanValue()) {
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
        this.f9580L.setVisibility(0);
        this.f9579K.setVisibility(8);
    }
}
