package com.jmfes.digitalpen;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.ProgressDialog;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import com.google.gson.C1906d;
import java.io.IOException;
import java.util.HashMap;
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
import p100o0.C3049c;
import p100o0.C3051e;
import p103o3.C3060b;

/* loaded from: classes.dex */
public class MainActivity extends AppCompatActivity implements View.OnClickListener {

    /* renamed from: M */
    public static final C3115w f10127M = C3115w.m15887e("application/json; charset=utf-8");

    /* renamed from: D */
    C2291r0 f10129D;

    /* renamed from: E */
    private LinearLayout f10130E;

    /* renamed from: F */
    private ConstraintLayout f10131F;

    /* renamed from: G */
    private ProgressDialog f10132G;

    /* renamed from: H */
    private Context f10133H;

    /* renamed from: J */
    private String f10135J;

    /* renamed from: K */
    private C3060b f10136K;

    /* renamed from: L */
    NavController f10137L;

    /* renamed from: C */
    private C2294t f10128C = C2294t.m12374d();

    /* renamed from: I */
    final C3116x f10134I = new C3116x();

    /* renamed from: com.jmfes.digitalpen.MainActivity$a */
    class C2112a implements InterfaceC3082f {

        /* renamed from: a */
        final /* synthetic */ Map f10138a;

        /* renamed from: com.jmfes.digitalpen.MainActivity$a$a */
        class a extends C2621a<UserBean> {
            a() {
            }
        }

        /* renamed from: com.jmfes.digitalpen.MainActivity$a$b */
        class b implements Runnable {

            /* renamed from: c */
            final /* synthetic */ C3075a0 f10141c;

            /* renamed from: f */
            final /* synthetic */ Integer f10142f;

            b(C3075a0 c3075a0, Integer num) {
                this.f10141c = c3075a0;
                this.f10142f = num;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (200 == this.f10141c.m15387j()) {
                    this.f10142f.intValue();
                }
            }
        }

        C2112a(Map map) {
            this.f10138a = map;
        }

        @Override // okhttp3.InterfaceC3082f
        /* renamed from: a */
        public void mo11529a(InterfaceC3081e interfaceC3081e, C3075a0 c3075a0) {
            C2294t c2294t;
            Boolean bool;
            try {
                String m15415l = c3075a0.m15383c().m15415l();
                JSONObject jSONObject = new JSONObject(m15415l);
                Integer num = (Integer) jSONObject.get("code");
                JSONObject jSONObject2 = new JSONObject(jSONObject.get("data").toString());
                Log.d("MainActivity_tag", "resp respData: " + jSONObject2.toString());
                MainActivity.this.f10135J = jSONObject2.get("token").toString();
                Log.d("MainActivity_tag", "resp token: " + MainActivity.this.f10135J.toString());
                MainActivity.this.f10128C.m12394u(MainActivity.this.f10135J);
                this.f10138a.put("token", MainActivity.this.f10135J);
                if (200 == c3075a0.m15387j()) {
                    c2294t = MainActivity.this.f10128C;
                    bool = Boolean.TRUE;
                } else {
                    c2294t = MainActivity.this.f10128C;
                    bool = Boolean.FALSE;
                }
                c2294t.m12388n(bool);
                UserBean userBean = (UserBean) new C1906d().m11014i(new JSONObject(m15415l).getJSONObject("data").getJSONObject("loginuser").toString(), new a().m13922e());
                Log.e("MainActivity_tag", userBean.getAccount());
                Log.e("MainActivity_tag", userBean.getBlePenMac());
                MainActivity.this.f10128C.m12395v(userBean);
                MainActivity.this.runOnUiThread(new b(c3075a0, num));
                MainActivity.this.f10132G.dismiss();
            } catch (JSONException unused) {
            } catch (Throwable th) {
                MainActivity.this.f10132G.dismiss();
                throw th;
            }
            MainActivity.this.f10132G.dismiss();
        }

        @Override // okhttp3.InterfaceC3082f
        /* renamed from: b */
        public void mo11530b(InterfaceC3081e interfaceC3081e, IOException iOException) {
        }
    }

    /* renamed from: r0 */
    private void m11769r0(Activity activity) {
        View currentFocus = activity.getCurrentFocus();
        if (currentFocus != null) {
            ((InputMethodManager) activity.getSystemService("input_method")).hideSoftInputFromWindow(currentFocus.getWindowToken(), 0);
        }
    }

    /* renamed from: s0 */
    private void m11770s0() {
        String str;
        this.f10130E = (LinearLayout) findViewById(R.id.layout_login);
        this.f10131F = (ConstraintLayout) findViewById(R.id.main_container);
        ((Button) findViewById(R.id.btn_login)).setOnClickListener(this);
        this.f10132G = new ProgressDialog(this);
        C2291r0 c2291r0 = new C2291r0(this.f10133H);
        this.f10129D = c2291r0;
        Map<String, String> m12370b = c2291r0.m12370b();
        EditText editText = (EditText) findViewById(R.id.input_username);
        EditText editText2 = (EditText) findViewById(R.id.input_password);
        if (m12370b.size() > 0) {
            editText.setText(m12370b.get("account"));
            str = m12370b.get("password");
        } else {
            str = "";
            editText.setText("");
        }
        editText2.setText(str);
    }

    /* renamed from: t0 */
    private void m11771t0(String str, String str2) {
        this.f10132G.setMessage("正在登录:" + str);
        this.f10132G.show();
        String m12383i = this.f10128C.m12383i();
        this.f10129D.m12371c(str, str2);
        String str3 = Build.HARDWARE;
        Log.d("HARDWARE:", str3);
        Log.d("DISPLAY:", Build.DISPLAY);
        Log.d("ID:", Build.ID);
        Log.d("USER:", Build.USER);
        Log.d("ANDROID_ID:", m12383i + "|" + Settings.Secure.getString(this.f10133H.getContentResolver(), "android_id"));
        StringBuilder sb = new StringBuilder();
        sb.append(Build.VERSION.SDK_INT);
        sb.append("");
        Log.d("VERSION.SDK_INT:", sb.toString());
        Log.d("VERSION.RELEASE:", Build.VERSION.RELEASE + "");
        Log.i("MainActivity_tag", "current thread is " + Thread.currentThread().getName());
        C1906d c1906d = new C1906d();
        HashMap hashMap = new HashMap();
        hashMap.put("account", str);
        hashMap.put("password", str2);
        hashMap.put("hardware", str3);
        hashMap.put("display", m12383i);
        hashMap.put("serialnumber", m12383i);
        hashMap.put("android_id", Settings.Secure.getString(this.f10133H.getContentResolver(), "android_id"));
        C2292s.m12372a(str, getExternalFilesDir(null), "account.txt");
        C2292s.m12372a(str2, getExternalFilesDir(null), "password.txt");
        String m11022r = c1906d.m11022r(hashMap);
        Log.d("MainActivity_tag", "formdata: " + m11022r);
        this.f10134I.m15917u(new C3117y.a().m15971h("https://www.jmfes.com//user/loginT811").m15969f(AbstractC3118z.m15973c(m11022r, f10127M)).m15965b()).mo15439f(new C2112a(hashMap));
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() != R.id.btn_login) {
            return;
        }
        EditText editText = (EditText) findViewById(R.id.input_username);
        EditText editText2 = (EditText) findViewById(R.id.input_password);
        String obj = editText.getText().toString();
        String obj2 = editText2.getText().toString();
        m11769r0(this);
        try {
            try {
                C2261c0.m12264a(this.f10128C.m12385k().getAccount(), this.f10128C.m12383i() + "|" + Settings.Secure.getString(this.f10133H.getContentResolver(), "android_id"), "主页面", "尝试登录" + editText);
            } catch (Exception e6) {
                e6.printStackTrace();
            }
            m11771t0(obj, obj2);
        } catch (IOException unused) {
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f10133H = this;
        C3060b m15310c = C3060b.m15310c(getLayoutInflater());
        this.f10136K = m15310c;
        setContentView(m15310c.m15312b());
        ((EditText) findViewById(R.id.input_password)).setText("");
        m11770s0();
        try {
            m11771t0(this.f10128C.m12385k().getAccount(), "");
            C3049c m15292a = new C3049c.a(R.id.navigation_home, R.id.navigation_dashboard, R.id.navigation_notifications).m15292a();
            NavController m5604b = Navigation.m5604b(this, R.id.nav_host_fragment_activity_main);
            this.f10137L = m5604b;
            C3051e.m15297e(this, m5604b, m15292a);
            C3051e.m15298f(this.f10136K.f13201h, this.f10137L);
        } catch (IOException e6) {
            throw new RuntimeException(e6);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i6, KeyEvent keyEvent) {
        Log.d("MainActivity_tag", "keyCode:" + i6 + "");
        if (i6 == 4) {
            return false;
        }
        return super.onKeyDown(i6, keyEvent);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        if (this.f10128C.m12379e().booleanValue()) {
            ((ActivityManager) getApplicationContext().getSystemService("activity")).moveTaskToFront(getTaskId(), 0);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
    }
}
