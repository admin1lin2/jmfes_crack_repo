package com.jmfes.digitalpen;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Bundle;
import android.provider.Settings;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.webkit.WebView;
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
public class WordActivity extends AppCompatActivity {

    /* renamed from: I */
    public static final C3115w f10852I = C3115w.m15887e("application/json; charset=utf-8");

    /* renamed from: C */
    private C2294t f10853C = C2294t.m12374d();

    /* renamed from: D */
    final C3116x f10854D = new C3116x();

    /* renamed from: E */
    private Context f10855E;

    /* renamed from: F */
    private String f10856F;

    /* renamed from: G */
    private WebView f10857G;

    /* renamed from: H */
    private String f10858H;

    /* renamed from: com.jmfes.digitalpen.WordActivity$a */
    class ViewOnClickListenerC2252a implements View.OnClickListener {
        ViewOnClickListenerC2252a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            try {
                WordActivity.this.m12229t0();
            } catch (IOException unused) {
            }
        }
    }

    /* renamed from: com.jmfes.digitalpen.WordActivity$b */
    class C2253b implements InterfaceC3082f {

        /* renamed from: com.jmfes.digitalpen.WordActivity$b$a */
        class a implements Runnable {

            /* renamed from: c */
            final /* synthetic */ C3075a0 f10861c;

            /* renamed from: f */
            final /* synthetic */ Integer f10862f;

            a(C3075a0 c3075a0, Integer num) {
                this.f10861c = c3075a0;
                this.f10862f = num;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (200 != this.f10861c.m15387j() || 200 != this.f10862f.intValue()) {
                    Toast.makeText(WordActivity.this.f10855E, "查询失败", 1).show();
                    return;
                }
                WebView webView = WordActivity.this.f10857G;
                WordActivity wordActivity = WordActivity.this;
                webView.loadDataWithBaseURL(null, wordActivity.m12230u0(wordActivity.f10858H), "text/html", "UTF-8", null);
            }
        }

        C2253b() {
        }

        @Override // okhttp3.InterfaceC3082f
        /* renamed from: a */
        public void mo11529a(InterfaceC3081e interfaceC3081e, C3075a0 c3075a0) {
            try {
                JSONObject jSONObject = new JSONObject(c3075a0.m15383c().m15415l());
                Integer num = (Integer) jSONObject.get("code");
                WordActivity.this.f10858H = new JSONObject(jSONObject.get("data").toString()).get("reportDesc").toString();
                Log.d("WordActivity_tag", "reportDescStr" + WordActivity.this.f10858H);
                WordActivity.this.runOnUiThread(new a(c3075a0, num));
            } catch (IOException | JSONException unused) {
            }
        }

        @Override // okhttp3.InterfaceC3082f
        /* renamed from: b */
        public void mo11530b(InterfaceC3081e interfaceC3081e, IOException iOException) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: t0 */
    public void m12229t0() {
        Log.i("WordActivity_tag", "current thread is " + Thread.currentThread().getName());
        String str = this.f10853C.m12383i() + "|" + Settings.Secure.getString(this.f10855E.getContentResolver(), "android_id");
        C1906d c1906d = new C1906d();
        UserBean m12385k = this.f10853C.m12385k();
        String obj = ((EditText) findViewById(R.id.word_str)).getText().toString();
        HashMap hashMap = new HashMap();
        hashMap.put("account", m12385k.getAccount());
        hashMap.put("wordStr", obj);
        hashMap.put("serialNumber", str + "|" + Settings.Secure.getString(this.f10855E.getContentResolver(), "android_id"));
        StringBuilder sb = new StringBuilder();
        sb.append("json: ");
        sb.append(hashMap.toString());
        Log.d("WordActivity_tag", sb.toString());
        String m11022r = c1906d.m11022r(hashMap);
        Log.d("WordActivity_tag", "formdata: " + m11022r);
        this.f10856F = this.f10853C.m12384j();
        this.f10854D.m15917u(new C3117y.a().m15971h("https://www.jmfes.com//api/getEnglishWord").m15964a("Authorization", "bearer " + this.f10856F).m15969f(AbstractC3118z.m15973c(m11022r, f10852I)).m15965b()).mo15439f(new C2253b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: u0 */
    public String m12230u0(String str) {
        new DisplayMetrics();
        float f6 = getResources().getDisplayMetrics().density;
        if (str == null) {
            str = "";
        }
        return "<html><head><meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0, user-scalable=no\"> <link rel=\"stylesheet\" href=\"https://www.jmfes.com/preview.css\"><style>  body{ margin:10px; word-break:break-all;width: 380px;  height:100%;}   span { white-space: break-spaces;  } video {  width: 100%; }  img{max-width: 80%;} table {  width: 100%;max-width:380px; } </style></head><body>" + str + "</body></html>";
    }

    /* renamed from: v0 */
    private void m12231v0() {
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        m12231v0();
        setContentView(R.layout.word);
        this.f10857G = (WebView) findViewById(R.id.text_result);
        findViewById(R.id.btn_submit).setOnClickListener(new ViewOnClickListenerC2252a());
        this.f10855E = this;
        ActionBar m312d0 = m312d0();
        if (m312d0 != null) {
            m312d0.mo270w("单词查询");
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
        if (this.f10853C.m12379e().booleanValue()) {
            ((ActivityManager) getApplicationContext().getSystemService("activity")).moveTaskToFront(getTaskId(), 0);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
    }
}
