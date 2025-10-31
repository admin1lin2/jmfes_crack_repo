package com.jmfes.digitalpen;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.KeyguardManager;
import android.app.ProgressDialog;
import android.app.admin.DevicePolicyManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.location.LocationManager;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.util.Log;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.LinearInterpolator;
import android.view.inputmethod.InputMethodManager;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.GridView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.gson.C1906d;
import com.jmfes.digitalpen.C2256a;
import com.tstudy.blepenlib.data.BleDevice;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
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
public class MainHomeActivity extends AppCompatActivity implements View.OnClickListener {

    /* renamed from: d0 */
    public static final C3115w f10144d0 = C3115w.m15887e("application/json; charset=utf-8");

    /* renamed from: C */
    private BleDevice f10145C;

    /* renamed from: E */
    private Context f10147E;

    /* renamed from: F */
    private ProgressDialog f10148F;

    /* renamed from: H */
    private ImageView f10150H;

    /* renamed from: I */
    private Animation f10151I;

    /* renamed from: J */
    private C2256a f10152J;

    /* renamed from: K */
    private LinearLayout f10153K;

    /* renamed from: L */
    private FrameLayout f10154L;

    /* renamed from: M */
    private RelativeLayout f10155M;

    /* renamed from: N */
    private RecyclerView f10156N;

    /* renamed from: O */
    private String f10157O;

    /* renamed from: P */
    private String f10158P;

    /* renamed from: Q */
    private String f10159Q;

    /* renamed from: R */
    private TextView f10160R;

    /* renamed from: T */
    C2291r0 f10162T;

    /* renamed from: U */
    private DevicePolicyManager f10163U;

    /* renamed from: V */
    private ComponentName f10164V;

    /* renamed from: a0 */
    GridView f10169a0;

    /* renamed from: b0 */
    C2265e0 f10170b0;

    /* renamed from: c0 */
    ArrayList<HashMap<String, Object>> f10171c0;

    /* renamed from: D */
    private SimpleDateFormat f10146D = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.CHINA);

    /* renamed from: G */
    private boolean f10149G = true;

    /* renamed from: S */
    private C2294t f10161S = C2294t.m12374d();

    /* renamed from: W */
    final C3116x f10165W = new C3116x();

    /* renamed from: X */
    KeyguardManager f10166X = null;

    /* renamed from: Y */
    private KeyguardManager.KeyguardLock f10167Y = null;

    /* renamed from: Z */
    private List<AssignmentBean> f10168Z = new ArrayList();

    /* renamed from: com.jmfes.digitalpen.MainHomeActivity$a */
    class C2113a implements InterfaceC3082f {

        /* renamed from: a */
        final /* synthetic */ Map f10172a;

        /* renamed from: com.jmfes.digitalpen.MainHomeActivity$a$a */
        class a extends C2621a<UserBean> {
            a() {
            }
        }

        /* renamed from: com.jmfes.digitalpen.MainHomeActivity$a$b */
        class b implements Runnable {

            /* renamed from: c */
            final /* synthetic */ C3075a0 f10175c;

            /* renamed from: f */
            final /* synthetic */ Integer f10176f;

            /* renamed from: g */
            final /* synthetic */ UserBean f10177g;

            b(C3075a0 c3075a0, Integer num, UserBean userBean) {
                this.f10175c = c3075a0;
                this.f10176f = num;
                this.f10177g = userBean;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (200 != this.f10175c.m15387j() || 200 != this.f10176f.intValue()) {
                    Toast.makeText(MainHomeActivity.this.f10147E, "登录失败", 1).show();
                    return;
                }
                if (MainHomeActivity.this.f10153K.getVisibility() == 0) {
                    MainHomeActivity.this.f10153K.setVisibility(8);
                    MainHomeActivity.this.f10154L.setVisibility(0);
                    ActionBar m312d0 = MainHomeActivity.this.m312d0();
                    if (m312d0 != null) {
                        m312d0.mo270w(this.f10177g.getNickname());
                    }
                }
            }
        }

        C2113a(Map map) {
            this.f10172a = map;
        }

        @Override // okhttp3.InterfaceC3082f
        /* renamed from: a */
        public void mo11529a(InterfaceC3081e interfaceC3081e, C3075a0 c3075a0) {
            try {
                MainHomeActivity mainHomeActivity = MainHomeActivity.this;
                mainHomeActivity.f10162T.m12371c(mainHomeActivity.f10157O, MainHomeActivity.this.f10158P);
                String m15415l = c3075a0.m15383c().m15415l();
                JSONObject jSONObject = new JSONObject(m15415l);
                Integer num = (Integer) jSONObject.get("code");
                MainHomeActivity.this.f10159Q = new JSONObject(jSONObject.get("data").toString()).get("token").toString();
                Log.d("MainActivity_tag", "resp token: " + MainHomeActivity.this.f10159Q.toString());
                MainHomeActivity.this.f10161S.m12394u(MainHomeActivity.this.f10159Q);
                this.f10172a.put("token", MainHomeActivity.this.f10159Q);
                MainHomeActivity.this.f10161S.m12388n(Boolean.TRUE);
                UserBean userBean = (UserBean) new C1906d().m11014i(new JSONObject(m15415l).getJSONObject("data").getJSONObject("loginuser").toString(), new a().m13922e());
                Log.e("MainActivity_tag", userBean.getAccount());
                Log.e("MainActivity_tag", userBean.getBlePenMac());
                MainHomeActivity.this.f10161S.m12395v(userBean);
                MainHomeActivity.this.runOnUiThread(new b(c3075a0, num, userBean));
                MainHomeActivity.this.m11773B0();
                MainHomeActivity.this.f10148F.dismiss();
            } catch (JSONException unused) {
            }
        }

        @Override // okhttp3.InterfaceC3082f
        /* renamed from: b */
        public void mo11530b(InterfaceC3081e interfaceC3081e, IOException iOException) {
        }
    }

    /* renamed from: com.jmfes.digitalpen.MainHomeActivity$b */
    class C2114b implements InterfaceC3082f {

        /* renamed from: com.jmfes.digitalpen.MainHomeActivity$b$a */
        class a extends C2621a<List<AssignmentBean>> {
            a() {
            }
        }

        /* renamed from: com.jmfes.digitalpen.MainHomeActivity$b$b */
        class b implements Runnable {

            /* renamed from: c */
            final /* synthetic */ C3075a0 f10181c;

            /* renamed from: f */
            final /* synthetic */ Integer f10182f;

            /* renamed from: g */
            final /* synthetic */ List f10183g;

            b(C3075a0 c3075a0, Integer num, List list) {
                this.f10181c = c3075a0;
                this.f10182f = num;
                this.f10183g = list;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (200 == this.f10181c.m15387j() && 200 == this.f10182f.intValue()) {
                    MainHomeActivity.this.f10152J.m12239D();
                    MainHomeActivity.this.f10152J.m12238C(this.f10183g);
                    MainHomeActivity.this.f10156N.m5976i1(0);
                }
            }
        }

        C2114b() {
        }

        @Override // okhttp3.InterfaceC3082f
        /* renamed from: a */
        public void mo11529a(InterfaceC3081e interfaceC3081e, C3075a0 c3075a0) {
            try {
                String m15415l = c3075a0.m15383c().m15415l();
                Log.d("MainActivity_tag", "getAssignmentByMaincode: " + m15415l);
                MainHomeActivity.this.runOnUiThread(new b(c3075a0, (Integer) new JSONObject(m15415l).get("code"), (List) new C1906d().m11014i(new JSONObject(m15415l).getJSONObject("data").getJSONArray("list").toString(), new a().m13922e())));
            } catch (JSONException unused) {
            }
        }

        @Override // okhttp3.InterfaceC3082f
        /* renamed from: b */
        public void mo11530b(InterfaceC3081e interfaceC3081e, IOException iOException) {
        }
    }

    /* renamed from: com.jmfes.digitalpen.MainHomeActivity$c */
    class ViewOnClickListenerC2115c implements View.OnClickListener {
        ViewOnClickListenerC2115c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            MainHomeActivity.this.startActivityForResult(new Intent("android.settings.LOCATION_SOURCE_SETTINGS"), 1);
        }
    }

    /* renamed from: com.jmfes.digitalpen.MainHomeActivity$d */
    class C2116d implements AdapterView.OnItemClickListener {
        C2116d() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i6, long j6) {
            MainHomeActivity.this.f10170b0.m12307a(i6);
            MainHomeActivity.this.f10170b0.notifyDataSetChanged();
            Log.e("MainActivity_tag", adapterView.toString());
            Log.e("MainActivity_tag", i6 + "");
            Log.e("MainActivity_tag", j6 + "");
            if (i6 == 0) {
                MainHomeActivity.this.startActivity(new Intent(MainHomeActivity.this, (Class<?>) AssignmentListActivity.class));
            }
        }
    }

    /* renamed from: com.jmfes.digitalpen.MainHomeActivity$e */
    class C2117e implements C2256a.c {
        C2117e() {
        }

        @Override // com.jmfes.digitalpen.C2256a.c
        /* renamed from: a */
        public void mo11547a(AssignmentBean assignmentBean) {
            MainHomeActivity.this.f10161S.m12377b();
            Log.d("MainActivity_tag", assignmentBean.toString());
            Intent intent = new Intent(MainHomeActivity.this, (Class<?>) TodoActivity.class);
            String account = MainHomeActivity.this.f10161S.m12385k().getAccount();
            Bundle bundle = new Bundle();
            bundle.putString("Mydata", "小伟");
            bundle.putInt("ID", 101);
            MainHomeActivity.this.f10161S.m12386l(assignmentBean.getId());
            bundle.putString("title", assignmentBean.getTitle());
            bundle.putString("account", account);
            intent.putExtras(bundle);
            MainHomeActivity.this.startActivity(intent);
        }
    }

    /* renamed from: A0 */
    private void m11772A0() {
        Intent intent = new Intent("android.app.action.ADD_DEVICE_ADMIN");
        intent.putExtra("android.app.extra.DEVICE_ADMIN", this.f10164V);
        intent.putExtra("android.app.extra.ADD_EXPLANATION", "一键锁屏");
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: B0 */
    public void m11773B0() {
        String account = this.f10161S.m12385k().getAccount();
        if (account == "" || account == null) {
            return;
        }
        Log.i("MainActivity_tag", "current thread is " + Thread.currentThread().getName());
        C1906d c1906d = new C1906d();
        HashMap hashMap = new HashMap();
        hashMap.put("maincode", account);
        String m11022r = c1906d.m11022r(hashMap);
        Log.d("MainActivity_tag", "formdata: " + m11022r);
        this.f10159Q = this.f10161S.m12384j();
        this.f10165W.m15917u(new C3117y.a().m15971h("https://www.jmfes.com//api/getAssignmentByMaincode").m15964a("Authorization", "bearer " + this.f10159Q).m15969f(AbstractC3118z.m15973c(m11022r, f10144d0)).m15965b()).mo15439f(new C2114b());
    }

    /* renamed from: D0 */
    private void m11774D0(Activity activity) {
        View currentFocus = activity.getCurrentFocus();
        if (currentFocus != null) {
            ((InputMethodManager) activity.getSystemService("input_method")).hideSoftInputFromWindow(currentFocus.getWindowToken(), 0);
        }
    }

    /* renamed from: E0 */
    private void m11775E0() {
        this.f10153K = (LinearLayout) findViewById(R.id.layout_scan);
        this.f10154L = (FrameLayout) findViewById(R.id.layout_debugging);
        RelativeLayout relativeLayout = (RelativeLayout) findViewById(R.id.ly_location_warn);
        this.f10155M = relativeLayout;
        relativeLayout.setOnClickListener(new ViewOnClickListenerC2115c());
        ((Button) findViewById(R.id.btn_scan)).setOnClickListener(this);
        ((Button) findViewById(R.id.btn_setting)).setOnClickListener(this);
        ((Button) findViewById(R.id.btn_wifi)).setOnClickListener(this);
        ((Button) findViewById(R.id.btn_time)).setOnClickListener(this);
        ((Button) findViewById(R.id.btn_dream)).setOnClickListener(this);
        ((Button) findViewById(R.id.btn_refresh)).setOnClickListener(this);
        ((Button) findViewById(R.id.btn_wallpaper)).setOnClickListener(this);
        ((Button) findViewById(R.id.btn_refresh_list)).setOnClickListener(this);
        this.f10169a0 = (GridView) findViewById(R.id.gridView);
        this.f10171c0 = new ArrayList<>();
        HashMap<String, Object> hashMap = new HashMap<>();
        hashMap.put("image", Integer.valueOf(R.drawable.ic_launcher));
        hashMap.put("text", "" + new String[]{"作业清单"}[0]);
        this.f10171c0.add(hashMap);
        C2265e0 c2265e0 = new C2265e0(this.f10171c0, this);
        this.f10170b0 = c2265e0;
        this.f10169a0.setAdapter((ListAdapter) c2265e0);
        this.f10169a0.setOnItemClickListener(new C2116d());
        this.f10156N = (RecyclerView) findViewById(R.id.toDoList);
        this.f10156N.setLayoutManager(new LinearLayoutManager(this.f10147E, 1, false));
        C2256a c2256a = new C2256a();
        this.f10152J = c2256a;
        c2256a.m12242G(new C2117e());
        this.f10156N.setAdapter(this.f10152J);
        this.f10150H = (ImageView) findViewById(R.id.img_loading);
        Animation loadAnimation = AnimationUtils.loadAnimation(this, R.anim.rotate);
        this.f10151I = loadAnimation;
        loadAnimation.setInterpolator(new LinearInterpolator());
        this.f10148F = new ProgressDialog(this);
        C2291r0 c2291r0 = new C2291r0(this.f10147E);
        this.f10162T = c2291r0;
        Map<String, String> m12370b = c2291r0.m12370b();
        EditText editText = (EditText) findViewById(R.id.input_username);
        EditText editText2 = (EditText) findViewById(R.id.input_password);
        if (m12370b.size() > 0) {
            editText.setText(m12370b.get("account"));
        } else {
            editText.setText("");
            editText2.setText("");
        }
    }

    /* renamed from: F0 */
    private void m11776F0(String str, String str2) {
        this.f10148F.setMessage("正在登录:" + str);
        this.f10148F.show();
        String str3 = Build.HARDWARE;
        Log.d("HARDWARE:", str3);
        String str4 = Build.DISPLAY;
        Log.d("DISPLAY:", str4);
        Log.d("ID:", Build.ID);
        Log.d("USER:", Build.USER);
        Log.d("ANDROID_ID:", Settings.Secure.getString(this.f10147E.getContentResolver(), "android_id"));
        Log.d("VERSION.SDK_INT:", Build.VERSION.SDK_INT + "");
        Log.d("VERSION.RELEASE:", Build.VERSION.RELEASE + "");
        Log.i("MainActivity_tag", "current thread is " + Thread.currentThread().getName());
        C1906d c1906d = new C1906d();
        HashMap hashMap = new HashMap();
        hashMap.put("account", str);
        hashMap.put("password", str2);
        hashMap.put("hardware", str3);
        hashMap.put("display", str4);
        hashMap.put("android_id", Settings.Secure.getString(this.f10147E.getContentResolver(), "android_id"));
        String m11022r = c1906d.m11022r(hashMap);
        Log.d("MainActivity_tag", "formdata: " + m11022r);
        this.f10165W.m15917u(new C3117y.a().m15971h("https://www.jmfes.com//user/login").m15969f(AbstractC3118z.m15973c(m11022r, f10144d0)).m15965b()).mo15439f(new C2113a(hashMap));
    }

    public void Bind(View view) {
        ComponentName componentName = this.f10164V;
        if (componentName != null) {
            this.f10163U.removeActiveAdmin(componentName);
            m11772A0();
        }
    }

    /* renamed from: C0 */
    public boolean m11789C0(Context context) {
        LocationManager locationManager = (LocationManager) context.getApplicationContext().getSystemService("location");
        boolean isProviderEnabled = locationManager.isProviderEnabled("gps");
        boolean isProviderEnabled2 = locationManager.isProviderEnabled("passive");
        boolean isProviderEnabled3 = locationManager.isProviderEnabled("network");
        Log.d("MainActivity_tag", "gpsIsOpen: gps" + isProviderEnabled + "    passive" + isProviderEnabled2 + "     network " + isProviderEnabled3);
        return isProviderEnabled || isProviderEnabled3 || isProviderEnabled2;
    }

    /* renamed from: n0 */
    public void m11790n0() {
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
        try {
            switch (view.getId()) {
                case R.id.btn_dream /* 2131296382 */:
                    m11790n0();
                    return;
                case R.id.btn_refresh_list /* 2131296412 */:
                    m11773B0();
                    return;
                case R.id.btn_scan /* 2131296419 */:
                    Log.d("MainActivity_tag", "onClickLoginStart ");
                    this.f10160R = (TextView) findViewById(R.id.login_result);
                    EditText editText = (EditText) findViewById(R.id.input_username);
                    EditText editText2 = (EditText) findViewById(R.id.input_password);
                    this.f10157O = editText.getText().toString();
                    this.f10158P = editText2.getText().toString();
                    Log.d("MainActivity_tag", "onClickLogin: " + this.f10157O + ":" + this.f10158P);
                    StringBuilder sb = new StringBuilder();
                    sb.append("current thread is ");
                    sb.append(Thread.currentThread().getName());
                    Log.i("MainActivity_tag", sb.toString());
                    m11774D0(this);
                    m11776F0(this.f10157O, this.f10158P);
                    return;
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
        } catch (IOException unused) {
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f10147E = this;
        setContentView(R.layout.activity_main_home);
        ((EditText) findViewById(R.id.input_password)).setText("");
        m11775E0();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.toolbar, menu);
        return true;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        if (this.f10145C != null) {
            C3324b.m16736a0().m16793T(this.f10145C);
        }
        Log.d("MainActivity_tag", "onDestroy: MainActivity");
        super.onDestroy();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i6, KeyEvent keyEvent) {
        Log.d("MainActivity_tag", "keyCode:" + i6 + "");
        if (i6 == 4) {
            return false;
        }
        return super.onKeyDown(i6, keyEvent);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0041, code lost:
    
        return true;
     */
    @Override // android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onOptionsItemSelected(android.view.MenuItem r4) {
        /*
            r3 = this;
            int r4 = r4.getItemId()
            r0 = 0
            r1 = 1
            switch(r4) {
                case 2131296270: goto L37;
                case 2131296651: goto L23;
                case 2131296921: goto L17;
                case 2131297151: goto La;
                default: goto L9;
            }
        L9:
            goto L41
        La:
            android.content.Intent r4 = new android.content.Intent
            java.lang.String r2 = "android.settings.WIFI_SETTINGS"
            r4.<init>(r2)
            r3.startActivity(r4)
            java.lang.String r4 = "wifi"
            goto L2f
        L17:
            android.content.Intent r4 = new android.content.Intent
            java.lang.Class<com.jmfes.digitalpen.LockScreenActivity> r0 = com.jmfes.digitalpen.LockScreenActivity.class
            r4.<init>(r3, r0)
            r0 = 2
            r3.startActivityForResult(r4, r0)
            goto L41
        L23:
            android.content.Intent r4 = new android.content.Intent
            java.lang.Class<com.jmfes.digitalpen.MainPenActivity> r2 = com.jmfes.digitalpen.MainPenActivity.class
            r4.<init>(r3, r2)
            r3.startActivity(r4)
            java.lang.String r4 = "linkpen"
        L2f:
            android.widget.Toast r4 = android.widget.Toast.makeText(r3, r4, r0)
            r4.show()
            goto L41
        L37:
            android.content.Intent r4 = new android.content.Intent
            java.lang.Class<com.jmfes.digitalpen.AboutActivity> r0 = com.jmfes.digitalpen.AboutActivity.class
            r4.<init>(r3, r0)
            r3.startActivityForResult(r4, r1)
        L41:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.jmfes.digitalpen.MainHomeActivity.onOptionsItemSelected(android.view.MenuItem):boolean");
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        if (this.f10161S.m12379e().booleanValue()) {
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
        if (m11789C0(this.f10147E)) {
            this.f10155M.setVisibility(8);
        } else {
            this.f10155M.setVisibility(0);
        }
        if (this.f10161S.m12378c().booleanValue()) {
            this.f10154L.setVisibility(0);
            this.f10153K.setVisibility(8);
            try {
                m11773B0();
            } catch (IOException unused) {
            }
        } else {
            this.f10154L.setVisibility(8);
            this.f10153K.setVisibility(0);
        }
        Map<String, String> m12370b = this.f10162T.m12370b();
        EditText editText = (EditText) findViewById(R.id.input_username);
        EditText editText2 = (EditText) findViewById(R.id.input_password);
        Log.e("MainActivity_tag", m12370b.toString());
        if (m12370b.size() > 0) {
            editText.setText(m12370b.get("account"));
        } else {
            editText.setText("");
        }
        editText2.setText("");
    }
}
