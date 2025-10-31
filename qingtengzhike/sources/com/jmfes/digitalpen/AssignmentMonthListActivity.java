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
public class AssignmentMonthListActivity extends AppCompatActivity implements View.OnClickListener {

    /* renamed from: Y */
    public static final C3115w f9538Y = C3115w.m15887e("application/json; charset=utf-8");

    /* renamed from: C */
    private BleDevice f9539C;

    /* renamed from: E */
    private Context f9541E;

    /* renamed from: F */
    private ProgressDialog f9542F;

    /* renamed from: H */
    private ImageView f9544H;

    /* renamed from: I */
    private Animation f9545I;

    /* renamed from: J */
    private C2256a f9546J;

    /* renamed from: K */
    private LinearLayout f9547K;

    /* renamed from: L */
    private FrameLayout f9548L;

    /* renamed from: M */
    private RecyclerView f9549M;

    /* renamed from: N */
    private String f9550N;

    /* renamed from: O */
    private String f9551O;

    /* renamed from: P */
    private String f9552P;

    /* renamed from: R */
    CalendarView f9554R;

    /* renamed from: S */
    private DevicePolicyManager f9555S;

    /* renamed from: T */
    private ComponentName f9556T;

    /* renamed from: D */
    private SimpleDateFormat f9540D = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.CHINA);

    /* renamed from: G */
    private boolean f9543G = true;

    /* renamed from: Q */
    private C2294t f9553Q = C2294t.m12374d();

    /* renamed from: U */
    final C3116x f9557U = new C3116x();

    /* renamed from: V */
    KeyguardManager f9558V = null;

    /* renamed from: W */
    private KeyguardManager.KeyguardLock f9559W = null;

    /* renamed from: X */
    private List<AssignmentBean> f9560X = new ArrayList();

    /* renamed from: com.jmfes.digitalpen.AssignmentMonthListActivity$a */
    class C1994a implements CalendarView.InterfaceC1951j {
        C1994a() {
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
                AssignmentMonthListActivity.this.f9552P = str;
                try {
                    AssignmentMonthListActivity.this.m11567w0();
                } catch (IOException unused) {
                }
            }
        }
    }

    /* renamed from: com.jmfes.digitalpen.AssignmentMonthListActivity$b */
    class C1995b implements InterfaceC3082f {

        /* renamed from: com.jmfes.digitalpen.AssignmentMonthListActivity$b$a */
        class a extends C2621a<List<AssignmentBean>> {
            a() {
            }
        }

        /* renamed from: com.jmfes.digitalpen.AssignmentMonthListActivity$b$b */
        class b implements Runnable {

            /* renamed from: c */
            final /* synthetic */ C3075a0 f9564c;

            /* renamed from: f */
            final /* synthetic */ Integer f9565f;

            /* renamed from: g */
            final /* synthetic */ List f9566g;

            /* renamed from: h */
            final /* synthetic */ String f9567h;

            b(C3075a0 c3075a0, Integer num, List list, String str) {
                this.f9564c = c3075a0;
                this.f9565f = num;
                this.f9566g = list;
                this.f9567h = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (200 == this.f9564c.m15387j() && 200 == this.f9565f.intValue()) {
                    AssignmentMonthListActivity.this.f9546J.m12239D();
                    AssignmentMonthListActivity.this.f9546J.m12238C(this.f9566g);
                    AssignmentMonthListActivity.this.f9549M.m5976i1(0);
                    if (this.f9567h.equals("")) {
                        HashMap hashMap = new HashMap();
                        for (int i6 = 0; i6 < this.f9566g.size(); i6++) {
                            int downloadyear = ((AssignmentBean) this.f9566g.get(i6)).getDownloadyear();
                            int downloadmonth = ((AssignmentBean) this.f9566g.get(i6)).getDownloadmonth();
                            int downloadday = ((AssignmentBean) this.f9566g.get(i6)).getDownloadday();
                            String str = ((AssignmentBean) this.f9566g.get(i6)).getSubjectshortname() + "...";
                            hashMap.put(AssignmentMonthListActivity.this.m11568x0(downloadyear, downloadmonth, downloadday, -16711936, str).toString(), AssignmentMonthListActivity.this.m11568x0(downloadyear, downloadmonth, downloadday, -16711936, str));
                        }
                        AssignmentMonthListActivity.this.f9554R.setSchemeDate(hashMap);
                    }
                }
            }
        }

        C1995b() {
        }

        @Override // okhttp3.InterfaceC3082f
        /* renamed from: a */
        public void mo11529a(InterfaceC3081e interfaceC3081e, C3075a0 c3075a0) {
            try {
                String m15415l = c3075a0.m15383c().m15415l();
                Log.d("AListActivity_tag", "getAssignmentByMaincode: " + m15415l);
                AssignmentMonthListActivity.this.runOnUiThread(new b(c3075a0, (Integer) new JSONObject(m15415l).get("code"), (List) new C1906d().m11014i(new JSONObject(m15415l).getJSONObject("data").getJSONArray("list").toString(), new a().m13922e()), new JSONObject(m15415l).getJSONObject("data").getString("assigndate")));
            } catch (JSONException unused) {
            }
        }

        @Override // okhttp3.InterfaceC3082f
        /* renamed from: b */
        public void mo11530b(InterfaceC3081e interfaceC3081e, IOException iOException) {
        }
    }

    /* renamed from: com.jmfes.digitalpen.AssignmentMonthListActivity$c */
    class C1996c implements C2256a.c {
        C1996c() {
        }

        @Override // com.jmfes.digitalpen.C2256a.c
        /* renamed from: a */
        public void mo11547a(AssignmentBean assignmentBean) {
            AssignmentMonthListActivity.this.f9553Q.m12377b();
            Log.d("AListActivity_tag", assignmentBean.toString());
            Intent intent = new Intent(AssignmentMonthListActivity.this.f9541E, (Class<?>) TodoActivity.class);
            String account = AssignmentMonthListActivity.this.f9553Q.m12385k().getAccount();
            Bundle bundle = new Bundle();
            bundle.putString("Mydata", "小伟");
            bundle.putInt("ID", 101);
            AssignmentMonthListActivity.this.f9553Q.m12386l(assignmentBean.getId());
            bundle.putString("title", assignmentBean.getTitle());
            bundle.putString("account", account);
            intent.putExtras(bundle);
            AssignmentMonthListActivity.this.startActivity(intent);
        }
    }

    /* renamed from: v0 */
    private void m11566v0() {
        Intent intent = new Intent("android.app.action.ADD_DEVICE_ADMIN");
        intent.putExtra("android.app.extra.DEVICE_ADMIN", this.f9556T);
        intent.putExtra("android.app.extra.ADD_EXPLANATION", "一键锁屏");
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: w0 */
    public void m11567w0() {
        String account = this.f9553Q.m12385k().getAccount();
        if (account == "" || account == null) {
            return;
        }
        Log.i("AListActivity_tag", "current thread is " + Thread.currentThread().getName());
        C1906d c1906d = new C1906d();
        HashMap hashMap = new HashMap();
        hashMap.put("maincode", account);
        hashMap.put("assigntypename", this.f9551O);
        hashMap.put("assigndate", this.f9552P);
        String m11022r = c1906d.m11022r(hashMap);
        Log.d("AListActivity_tag", "formdata: " + m11022r);
        this.f9550N = this.f9553Q.m12384j();
        this.f9557U.m15917u(new C3117y.a().m15971h("https://www.jmfes.com//api/getAssignmentByMaincode").m15964a("Authorization", "bearer " + this.f9550N).m15969f(AbstractC3118z.m15973c(m11022r, f9538Y)).m15965b()).mo15439f(new C1995b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: x0 */
    public Calendar m11568x0(int i6, int i7, int i8, int i9, String str) {
        Calendar calendar = new Calendar();
        calendar.setYear(i6);
        calendar.setMonth(i7);
        calendar.setDay(i8);
        calendar.setSchemeColor(i9);
        calendar.setScheme(str);
        return calendar;
    }

    /* renamed from: y0 */
    private void m11569y0() {
        this.f9547K = (LinearLayout) findViewById(R.id.layout_scan);
        this.f9548L = (FrameLayout) findViewById(R.id.layout_debugging);
        ((Button) findViewById(R.id.btn_refresh_list)).setOnClickListener(this);
        this.f9549M = (RecyclerView) findViewById(R.id.toDoList);
        this.f9549M.setLayoutManager(new LinearLayoutManager(this.f9541E, 1, false));
        C2256a c2256a = new C2256a();
        this.f9546J = c2256a;
        c2256a.m12242G(new C1996c());
        this.f9549M.setAdapter(this.f9546J);
        this.f9544H = (ImageView) findViewById(R.id.img_loading);
        Animation loadAnimation = AnimationUtils.loadAnimation(this, R.anim.rotate);
        this.f9545I = loadAnimation;
        loadAnimation.setInterpolator(new LinearInterpolator());
        this.f9542F = new ProgressDialog(this);
    }

    public void Bind(View view) {
        ComponentName componentName = this.f9556T;
        if (componentName != null) {
            this.f9555S.removeActiveAdmin(componentName);
            m11566v0();
        }
    }

    /* renamed from: n0 */
    public void m11570n0() {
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
                m11570n0();
                return;
            case R.id.btn_refresh_list /* 2131296412 */:
                try {
                    m11567w0();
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
        this.f9551O = string;
        if (string.equals("")) {
            this.f9551O = "作业练习";
        }
        ActionBar m312d0 = m312d0();
        if (m312d0 != null) {
            m312d0.mo270w(this.f9551O);
        }
        this.f9541E = this;
        setContentView(R.layout.activity_list);
        CalendarView calendarView = (CalendarView) findViewById(R.id.calendarView);
        this.f9554R = calendarView;
        this.f9552P = null;
        calendarView.setOnCalendarSelectListener(new C1994a());
        m11569y0();
        try {
            m11567w0();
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
        if (this.f9539C != null) {
            C3324b.m16736a0().m16793T(this.f9539C);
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
        if (this.f9553Q.m12379e().booleanValue()) {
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
        this.f9548L.setVisibility(0);
        this.f9547K.setVisibility(8);
    }
}
