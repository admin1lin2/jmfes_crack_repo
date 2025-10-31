package com.jmfes.digitalpen;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Toast;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import okhttp3.C3115w;
import okhttp3.C3116x;

/* loaded from: classes.dex */
public class OnlineClass extends AppCompatActivity {

    /* renamed from: J */
    public static final C3115w f10388J = C3115w.m15887e("application/json; charset=utf-8");

    /* renamed from: E */
    private Context f10391E;

    /* renamed from: F */
    C2291r0 f10392F;

    /* renamed from: I */
    WebView f10395I;

    /* renamed from: C */
    private C2294t f10389C = C2294t.m12374d();

    /* renamed from: D */
    final C3116x f10390D = new C3116x();

    /* renamed from: G */
    private String f10393G = null;

    /* renamed from: H */
    private String f10394H = "";

    /* renamed from: n0 */
    public static boolean m11917n0(Date date, Date date2, Date date3) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(new Date());
        int i6 = calendar.get(7);
        Log.d("OnlineClass", calendar.getTime().toString());
        Log.d("OnlineClass", i6 + "");
        if (i6 == 1 || i6 == 7) {
            return true;
        }
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTime(date);
        Calendar calendar3 = Calendar.getInstance();
        calendar3.setTime(date2);
        Calendar calendar4 = Calendar.getInstance();
        calendar4.setTime(date3);
        return calendar2.after(calendar3) && calendar2.before(calendar4);
    }

    /* renamed from: o0 */
    private void m11918o0() {
        getWindow();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i6, int i7, Intent intent) {
        super.onActivityResult(i6, i7, intent);
        if (i7 != -1) {
            if (i7 == 0 && i6 == 1) {
                Toast.makeText(this, "请用户开启忽略电池优化~", 1).show();
                return;
            }
            return;
        }
        if (i6 == 1) {
            Log.d("LockScreenActivity_tag", "开启省电模式成功");
        }
        if (i6 == 9) {
            Log.d("LockScreenActivity_tag", "开启成功11111");
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.f10395I.canGoBack()) {
            this.f10395I.goBack();
        } else {
            super.onBackPressed();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        boolean m11917n0;
        boolean m11917n02;
        super.onCreate(bundle);
        this.f10391E = this;
        this.f10392F = new C2291r0(this);
        setContentView(R.layout.onlineclass);
        m11918o0();
        ActionBar m312d0 = m312d0();
        if (m312d0 != null) {
            m312d0.mo270w("广州共享课堂-播放视频需要使用有线耳机");
        }
        this.f10395I = (WebView) findViewById(R.id.onWeb);
        Boolean bool = Boolean.FALSE;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("HH:mm");
        try {
            Date parse = simpleDateFormat.parse(simpleDateFormat.format(new Date()));
            Log.d("OnlineClass", parse.toString());
            m11917n0 = m11917n0(parse, simpleDateFormat.parse("12:00"), simpleDateFormat.parse("12:30"));
            m11917n02 = m11917n0(parse, simpleDateFormat.parse("17:40"), simpleDateFormat.parse("18:50"));
        } catch (Exception unused) {
        }
        if (!m11917n0 && !m11917n02) {
            Toast.makeText(this.f10391E, "共享课堂使用时间为每天12:00-12:30、17:40-18:30", 0).show();
            this.f10395I.getSettings().setJavaScriptEnabled(bool.booleanValue());
            this.f10395I.setLayerType(2, null);
            this.f10395I.setWebViewClient(new WebViewClient());
            this.f10395I.getSettings().setDatabaseEnabled(true);
            this.f10395I.getSettings().setDatabasePath(this.f10391E.getDir("cache", 0).getPath());
            this.f10395I.getSettings().setDomStorageEnabled(true);
            this.f10395I.getSettings().setCacheMode(-1);
            this.f10395I.getSettings().setUseWideViewPort(true);
            this.f10395I.getSettings().setLoadWithOverviewMode(true);
            this.f10395I.getSettings().setSupportZoom(true);
            this.f10395I.getSettings().setBuiltInZoomControls(true);
            this.f10395I.getSettings().setDisplayZoomControls(false);
            this.f10395I.setInitialScale(25);
            this.f10395I.getSettings().setAppCacheEnabled(true);
            this.f10395I.requestFocus();
            this.f10395I.loadUrl("https://gzclass.gztv.com/gksubjecmob/#/");
        }
        bool = Boolean.TRUE;
        this.f10395I.getSettings().setJavaScriptEnabled(bool.booleanValue());
        this.f10395I.setLayerType(2, null);
        this.f10395I.setWebViewClient(new WebViewClient());
        this.f10395I.getSettings().setDatabaseEnabled(true);
        this.f10395I.getSettings().setDatabasePath(this.f10391E.getDir("cache", 0).getPath());
        this.f10395I.getSettings().setDomStorageEnabled(true);
        this.f10395I.getSettings().setCacheMode(-1);
        this.f10395I.getSettings().setUseWideViewPort(true);
        this.f10395I.getSettings().setLoadWithOverviewMode(true);
        this.f10395I.getSettings().setSupportZoom(true);
        this.f10395I.getSettings().setBuiltInZoomControls(true);
        this.f10395I.getSettings().setDisplayZoomControls(false);
        this.f10395I.setInitialScale(25);
        this.f10395I.getSettings().setAppCacheEnabled(true);
        this.f10395I.requestFocus();
        this.f10395I.loadUrl("https://gzclass.gztv.com/gksubjecmob/#/");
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
        if (this.f10389C.m12379e().booleanValue()) {
            ((ActivityManager) getApplicationContext().getSystemService("activity")).moveTaskToFront(getTaskId(), 0);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onRequestPermissionsResult(int i6, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i6, strArr, iArr);
    }
}
