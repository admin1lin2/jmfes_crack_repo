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
public class AssignmentDayListActivity extends AppCompatActivity implements View.OnClickListener {

    /* renamed from: Y */
    public static final C3115w f9475Y = C3115w.m15887e("application/json; charset=utf-8");

    /* renamed from: C */
    private BleDevice f9476C;

    /* renamed from: E */
    private Context f9478E;

    /* renamed from: F */
    private ProgressDialog f9479F;

    /* renamed from: H */
    private ImageView f9481H;

    /* renamed from: I */
    private Animation f9482I;

    /* renamed from: J */
    private C2256a f9483J;

    /* renamed from: K */
    private LinearLayout f9484K;

    /* renamed from: L */
    private FrameLayout f9485L;

    /* renamed from: M */
    private RecyclerView f9486M;

    /* renamed from: N */
    private String f9487N;

    /* renamed from: O */
    private String f9488O;

    /* renamed from: P */
    private String f9489P;

    /* renamed from: R */
    CalendarView f9491R;

    /* renamed from: S */
    private DevicePolicyManager f9492S;

    /* renamed from: T */
    private ComponentName f9493T;

    /* renamed from: D */
    private SimpleDateFormat f9477D = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.CHINA);

    /* renamed from: G */
    private boolean f9480G = true;

    /* renamed from: Q */
    private C2294t f9490Q = C2294t.m12374d();

    /* renamed from: U */
    final C3116x f9494U = new C3116x();

    /* renamed from: V */
    KeyguardManager f9495V = null;

    /* renamed from: W */
    private KeyguardManager.KeyguardLock f9496W = null;

    /* renamed from: X */
    private List<AssignmentBean> f9497X = new ArrayList();

    /* renamed from: com.jmfes.digitalpen.AssignmentDayListActivity$a */
    class C1988a implements CalendarView.InterfaceC1951j {
        C1988a() {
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
                AssignmentDayListActivity.this.f9489P = str;
                try {
                    AssignmentDayListActivity.this.m11543w0();
                } catch (IOException unused) {
                }
            }
        }
    }

    /* renamed from: com.jmfes.digitalpen.AssignmentDayListActivity$b */
    class C1989b implements InterfaceC3082f {

        /* renamed from: com.jmfes.digitalpen.AssignmentDayListActivity$b$a */
        class a extends C2621a<List<AssignmentBean>> {
            a() {
            }
        }

        /* renamed from: com.jmfes.digitalpen.AssignmentDayListActivity$b$b */
        class b implements Runnable {

            /* renamed from: c */
            final /* synthetic */ C3075a0 f9501c;

            /* renamed from: f */
            final /* synthetic */ Integer f9502f;

            /* renamed from: g */
            final /* synthetic */ List f9503g;

            /* renamed from: h */
            final /* synthetic */ String f9504h;

            b(C3075a0 c3075a0, Integer num, List list, String str) {
                this.f9501c = c3075a0;
                this.f9502f = num;
                this.f9503g = list;
                this.f9504h = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (200 == this.f9501c.m15387j() && 200 == this.f9502f.intValue()) {
                    AssignmentDayListActivity.this.f9483J.m12239D();
                    AssignmentDayListActivity.this.f9483J.m12238C(this.f9503g);
                    AssignmentDayListActivity.this.f9486M.m5976i1(0);
                    if (this.f9504h.equals("")) {
                        HashMap hashMap = new HashMap();
                        for (int i6 = 0; i6 < this.f9503g.size(); i6++) {
                            int downloadyear = ((AssignmentBean) this.f9503g.get(i6)).getDownloadyear();
                            int downloadmonth = ((AssignmentBean) this.f9503g.get(i6)).getDownloadmonth();
                            int downloadday = ((AssignmentBean) this.f9503g.get(i6)).getDownloadday();
                            String str = ((AssignmentBean) this.f9503g.get(i6)).getSubjectshortname() + "...";
                            hashMap.put(AssignmentDayListActivity.this.m11544x0(downloadyear, downloadmonth, downloadday, -16711936, str).toString(), AssignmentDayListActivity.this.m11544x0(downloadyear, downloadmonth, downloadday, -16711936, str));
                        }
                        AssignmentDayListActivity.this.f9491R.setSchemeDate(hashMap);
                    }
                }
            }
        }

        C1989b() {
        }

        @Override // okhttp3.InterfaceC3082f
        /* renamed from: a */
        public void mo11529a(InterfaceC3081e interfaceC3081e, C3075a0 c3075a0) {
            try {
                String m15415l = c3075a0.m15383c().m15415l();
                Log.d("AListActivity_tag", "getAssignmentByMaincode: " + m15415l);
                Integer num = (Integer) new JSONObject(m15415l).get("code");
                List list = (List) new C1906d().m11014i(new JSONObject(m15415l).getJSONObject("data").getJSONArray("list").toString(), new a().m13922e());
                String string = new JSONObject(m15415l).getJSONObject("data").getString("assigndate");
                Log.d("AListActivity_tag", "getAssignmentByMaincode return assigndate: " + string);
                AssignmentDayListActivity.this.runOnUiThread(new b(c3075a0, num, list, string));
            } catch (JSONException unused) {
            }
        }

        @Override // okhttp3.InterfaceC3082f
        /* renamed from: b */
        public void mo11530b(InterfaceC3081e interfaceC3081e, IOException iOException) {
        }
    }

    /* renamed from: com.jmfes.digitalpen.AssignmentDayListActivity$c */
    class C1990c implements C2256a.c {
        C1990c() {
        }

        @Override // com.jmfes.digitalpen.C2256a.c
        /* renamed from: a */
        public void mo11547a(AssignmentBean assignmentBean) {
            AssignmentDayListActivity.this.f9490Q.m12377b();
            Log.d("AListActivity_tag", assignmentBean.toString());
            Intent intent = new Intent(AssignmentDayListActivity.this.f9478E, (Class<?>) TodoActivity.class);
            String account = AssignmentDayListActivity.this.f9490Q.m12385k().getAccount();
            Bundle bundle = new Bundle();
            bundle.putString("Mydata", "小伟");
            bundle.putInt("ID", 101);
            AssignmentDayListActivity.this.f9490Q.m12386l(assignmentBean.getId());
            bundle.putString("title", assignmentBean.getTitle());
            bundle.putString("account", account);
            intent.putExtras(bundle);
            AssignmentDayListActivity.this.startActivity(intent);
        }
    }

    /* renamed from: v0 */
    private void m11542v0() {
        Intent intent = new Intent("android.app.action.ADD_DEVICE_ADMIN");
        intent.putExtra("android.app.extra.DEVICE_ADMIN", this.f9493T);
        intent.putExtra("android.app.extra.ADD_EXPLANATION", "一键锁屏");
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: w0 */
    public void m11543w0() {
        String account = this.f9490Q.m12385k().getAccount();
        if (account == "" || account == null) {
            return;
        }
        Log.i("AListActivity_tag", "current thread is " + Thread.currentThread().getName());
        C1906d c1906d = new C1906d();
        HashMap hashMap = new HashMap();
        hashMap.put("maincode", account);
        hashMap.put("assigntypename", this.f9488O);
        hashMap.put("assigndate", this.f9489P);
        String m11022r = c1906d.m11022r(hashMap);
        Log.d("AListActivity_tag", "formdata: " + m11022r);
        this.f9487N = this.f9490Q.m12384j();
        this.f9494U.m15917u(new C3117y.a().m15971h("https://www.jmfes.com//api/getAssignmentByMaincode").m15964a("Authorization", "bearer " + this.f9487N).m15969f(AbstractC3118z.m15973c(m11022r, f9475Y)).m15965b()).mo15439f(new C1989b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: x0 */
    public Calendar m11544x0(int i6, int i7, int i8, int i9, String str) {
        Calendar calendar = new Calendar();
        calendar.setYear(i6);
        calendar.setMonth(i7);
        calendar.setDay(i8);
        calendar.setSchemeColor(i9);
        calendar.setScheme(str);
        return calendar;
    }

    /* renamed from: y0 */
    private void m11545y0() {
        this.f9484K = (LinearLayout) findViewById(R.id.layout_scan);
        this.f9485L = (FrameLayout) findViewById(R.id.layout_debugging);
        ((Button) findViewById(R.id.btn_refresh_list)).setOnClickListener(this);
        this.f9486M = (RecyclerView) findViewById(R.id.toDoList);
        this.f9486M.setLayoutManager(new LinearLayoutManager(this.f9478E, 1, false));
        C2256a c2256a = new C2256a();
        this.f9483J = c2256a;
        c2256a.m12242G(new C1990c());
        this.f9486M.setAdapter(this.f9483J);
        this.f9481H = (ImageView) findViewById(R.id.img_loading);
        Animation loadAnimation = AnimationUtils.loadAnimation(this, R.anim.rotate);
        this.f9482I = loadAnimation;
        loadAnimation.setInterpolator(new LinearInterpolator());
        this.f9479F = new ProgressDialog(this);
    }

    public void Bind(View view) {
        ComponentName componentName = this.f9493T;
        if (componentName != null) {
            this.f9492S.removeActiveAdmin(componentName);
            m11542v0();
        }
    }

    /* renamed from: n0 */
    public void m11546n0() {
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
                m11546n0();
                return;
            case R.id.btn_refresh_list /* 2131296412 */:
                try {
                    m11543w0();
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
        this.f9488O = string;
        if (string.equals("")) {
            this.f9488O = "作业练习";
        }
        ActionBar m312d0 = m312d0();
        if (m312d0 != null) {
            m312d0.mo270w(this.f9488O);
        }
        this.f9478E = this;
        setContentView(R.layout.activity_list);
        CalendarView calendarView = (CalendarView) findViewById(R.id.calendarView);
        this.f9491R = calendarView;
        this.f9489P = null;
        calendarView.setOnCalendarSelectListener(new C1988a());
        m11545y0();
        try {
            m11543w0();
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
        if (this.f9476C != null) {
            C3324b.m16736a0().m16793T(this.f9476C);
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
        if (this.f9490Q.m12379e().booleanValue()) {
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
        this.f9485L.setVisibility(0);
        this.f9484K.setVisibility(8);
    }
}
