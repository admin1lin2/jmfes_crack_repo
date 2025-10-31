package com.jmfes.digitalpen;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Bundle;
import android.provider.Settings;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import com.google.gson.C1906d;
import java.io.IOException;
import java.util.HashMap;
import okhttp3.AbstractC3118z;
import okhttp3.C3075a0;
import okhttp3.C3115w;
import okhttp3.C3116x;
import okhttp3.C3117y;
import okhttp3.InterfaceC3081e;
import okhttp3.InterfaceC3082f;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class AdviceActivity extends AppCompatActivity {

    /* renamed from: G */
    public static final C3115w f9464G = C3115w.m15887e("application/json; charset=utf-8");

    /* renamed from: C */
    private C2294t f9465C = C2294t.m12374d();

    /* renamed from: D */
    final C3116x f9466D = new C3116x();

    /* renamed from: E */
    private Context f9467E;

    /* renamed from: F */
    private String f9468F;

    /* renamed from: com.jmfes.digitalpen.AdviceActivity$a */
    class ViewOnClickListenerC1986a implements View.OnClickListener {
        ViewOnClickListenerC1986a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            try {
                AdviceActivity.this.m11534q0();
            } catch (IOException unused) {
            }
        }
    }

    /* renamed from: com.jmfes.digitalpen.AdviceActivity$b */
    class C1987b implements InterfaceC3082f {

        /* renamed from: com.jmfes.digitalpen.AdviceActivity$b$a */
        class a implements Runnable {

            /* renamed from: c */
            final /* synthetic */ C3075a0 f9471c;

            /* renamed from: f */
            final /* synthetic */ Integer f9472f;

            a(C3075a0 c3075a0, Integer num) {
                this.f9471c = c3075a0;
                this.f9472f = num;
            }

            @Override // java.lang.Runnable
            public void run() {
                Context context;
                String str = "提交失败";
                if (200 == this.f9471c.m15387j() && 200 == this.f9472f.intValue()) {
                    context = AdviceActivity.this.f9467E;
                    str = "提交成功";
                } else {
                    context = AdviceActivity.this.f9467E;
                }
                Toast.makeText(context, str, 1).show();
            }
        }

        C1987b() {
        }

        @Override // okhttp3.InterfaceC3082f
        /* renamed from: a */
        public void mo11529a(InterfaceC3081e interfaceC3081e, C3075a0 c3075a0) {
            try {
                AdviceActivity.this.runOnUiThread(new a(c3075a0, (Integer) new JSONObject(c3075a0.m15383c().m15415l()).get("code")));
            } catch (IOException | JSONException unused) {
            }
        }

        @Override // okhttp3.InterfaceC3082f
        /* renamed from: b */
        public void mo11530b(InterfaceC3081e interfaceC3081e, IOException iOException) {
        }
    }

    /* renamed from: p0 */
    private void m11533p0() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: q0 */
    public void m11534q0() {
        Log.i("AdviceActivity_tag", "current thread is " + Thread.currentThread().getName());
        String str = this.f9465C.m12383i() + "|" + Settings.Secure.getString(this.f9467E.getContentResolver(), "android_id");
        C1906d c1906d = new C1906d();
        UserBean m12385k = this.f9465C.m12385k();
        String obj = ((EditText) findViewById(R.id.advice_str)).getText().toString();
        HashMap hashMap = new HashMap();
        hashMap.put("account", m12385k.getAccount());
        hashMap.put("adviceStr", obj);
        hashMap.put("serialNumber", str + "|" + Settings.Secure.getString(this.f9467E.getContentResolver(), "android_id"));
        StringBuilder sb = new StringBuilder();
        sb.append("json: ");
        sb.append(hashMap.toString());
        Log.d("AdviceActivity_tag", sb.toString());
        String m11022r = c1906d.m11022r(hashMap);
        Log.d("AdviceActivity_tag", "formdata: " + m11022r);
        this.f9468F = this.f9465C.m12384j();
        this.f9466D.m15917u(new C3117y.a().m15971h("https://www.jmfes.com//api/setAdvice").m15964a("Authorization", "bearer " + this.f9468F).m15969f(AbstractC3118z.m15973c(m11022r, f9464G)).m15965b()).mo15439f(new C1987b());
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        m11533p0();
        setContentView(R.layout.advice);
        findViewById(R.id.btn_submit).setOnClickListener(new ViewOnClickListenerC1986a());
        this.f9467E = this;
        ActionBar m312d0 = m312d0();
        if (m312d0 != null) {
            m312d0.mo270w("问题反馈");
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
        if (this.f9465C.m12379e().booleanValue()) {
            ((ActivityManager) getApplicationContext().getSystemService("activity")).moveTaskToFront(getTaskId(), 0);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
    }
}
