package com.jmfes.digitalpen;

import android.app.ActivityManager;
import android.app.ProgressDialog;
import android.content.ComponentName;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.location.Criteria;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.provider.Settings;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.DialogInterfaceC0131b;
import androidx.core.app.C0475b;
import androidx.core.content.C0502a;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.gson.C1906d;
import com.jmfes.digitalpen.C2297u0;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.time.DayOfWeek;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.TextStyle;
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

/* loaded from: classes.dex */
public class LockScreenActivity extends AppCompatActivity {

    /* renamed from: S */
    public static final C3115w f10075S = C3115w.m15887e("application/json; charset=utf-8");

    /* renamed from: C */
    private ProgressDialog f10076C;

    /* renamed from: F */
    private Context f10079F;

    /* renamed from: G */
    C2291r0 f10080G;

    /* renamed from: H */
    private String f10081H;

    /* renamed from: I */
    private String f10082I;

    /* renamed from: L */
    private String f10085L;

    /* renamed from: M */
    private String f10086M;

    /* renamed from: N */
    private String f10087N;

    /* renamed from: O */
    private String f10088O;

    /* renamed from: P */
    ConnectWifiUtils f10089P;

    /* renamed from: Q */
    private RecyclerView f10090Q;

    /* renamed from: R */
    private C2297u0 f10091R;

    /* renamed from: D */
    private C2294t f10077D = C2294t.m12374d();

    /* renamed from: E */
    final C3116x f10078E = new C3116x();

    /* renamed from: J */
    private String f10083J = null;

    /* renamed from: K */
    private String f10084K = "";

    /* renamed from: com.jmfes.digitalpen.LockScreenActivity$a */
    class DialogInterfaceOnClickListenerC2095a implements DialogInterface.OnClickListener {
        DialogInterfaceOnClickListenerC2095a() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i6) {
            dialogInterface.cancel();
        }
    }

    /* renamed from: com.jmfes.digitalpen.LockScreenActivity$b */
    class RunnableC2096b implements Runnable {

        /* renamed from: c */
        final /* synthetic */ Handler f10093c;

        RunnableC2096b(Handler handler) {
            this.f10093c = handler;
        }

        @Override // java.lang.Runnable
        public void run() {
            String str;
            LocalDateTime now;
            DateTimeFormatter ofPattern;
            DateTimeFormatter ofPattern2;
            DayOfWeek dayOfWeek;
            String format;
            TextStyle textStyle;
            String displayName;
            String format2;
            if (Build.VERSION.SDK_INT >= 26) {
                now = LocalDateTime.now();
                ofPattern = DateTimeFormatter.ofPattern("yyyy-MM-dd");
                ofPattern2 = DateTimeFormatter.ofPattern("HH:mm");
                dayOfWeek = now.getDayOfWeek();
                StringBuilder sb = new StringBuilder();
                format = now.format(ofPattern);
                sb.append(format);
                sb.append("\t");
                textStyle = TextStyle.FULL;
                displayName = dayOfWeek.getDisplayName(textStyle, Locale.getDefault());
                sb.append(displayName);
                sb.append("\t");
                format2 = now.format(ofPattern2);
                sb.append(format2);
                str = sb.toString();
            } else {
                str = null;
            }
            ((TextView) LockScreenActivity.this.findViewById(R.id.time_status)).setText(str);
            this.f10093c.postDelayed(this, 60000L);
        }
    }

    /* renamed from: com.jmfes.digitalpen.LockScreenActivity$c */
    class C2097c implements InterfaceC3082f {

        /* renamed from: a */
        final /* synthetic */ Map f10095a;

        /* renamed from: com.jmfes.digitalpen.LockScreenActivity$c$a */
        class a extends C2621a<UserBean> {
            a() {
            }
        }

        /* renamed from: com.jmfes.digitalpen.LockScreenActivity$c$b */
        class b implements Runnable {

            /* renamed from: c */
            final /* synthetic */ C3075a0 f10098c;

            /* renamed from: f */
            final /* synthetic */ Integer f10099f;

            b(C3075a0 c3075a0, Integer num) {
                this.f10098c = c3075a0;
                this.f10099f = num;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (200 != this.f10098c.m15387j() || 200 != this.f10099f.intValue()) {
                    Toast.makeText(LockScreenActivity.this.f10079F, "登录失败", 1).show();
                    return;
                }
                UserBean m12385k = LockScreenActivity.this.f10077D.m12385k();
                TextView textView = (TextView) LockScreenActivity.this.findViewById(R.id.account);
                TextView textView2 = (TextView) LockScreenActivity.this.findViewById(R.id.nickname);
                TextView textView3 = (TextView) LockScreenActivity.this.findViewById(R.id.classname);
                TextView textView4 = (TextView) LockScreenActivity.this.findViewById(R.id.mac);
                textView.setText(m12385k.getAccount());
                textView2.setText(m12385k.getNickname());
                C2292s.m12372a(m12385k.getNickname(), LockScreenActivity.this.getExternalFilesDir(null), "nickname.txt");
                textView3.setText(m12385k.getGrade() + m12385k.getClassname());
                textView4.setText(m12385k.getBlePenMac());
                ((TextView) LockScreenActivity.this.findViewById(R.id.versionNameDesc)).setText("系统公告：" + LockScreenActivity.this.f10082I);
            }
        }

        C2097c(Map map) {
            this.f10095a = map;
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
                Log.d("LockScreenActivity_tag", "resp respData: " + jSONObject2.toString());
                LockScreenActivity.this.f10081H = jSONObject2.get("token").toString();
                LockScreenActivity.this.f10082I = jSONObject2.get("versionDesc").toString();
                Log.d("LockScreenActivity_tag", "resp token: " + LockScreenActivity.this.f10081H.toString());
                LockScreenActivity.this.f10077D.m12394u(LockScreenActivity.this.f10081H);
                this.f10095a.put("token", LockScreenActivity.this.f10081H);
                if (200 == c3075a0.m15387j()) {
                    c2294t = LockScreenActivity.this.f10077D;
                    bool = Boolean.TRUE;
                } else {
                    c2294t = LockScreenActivity.this.f10077D;
                    bool = Boolean.FALSE;
                }
                c2294t.m12388n(bool);
                UserBean userBean = (UserBean) new C1906d().m11014i(new JSONObject(m15415l).getJSONObject("data").getJSONObject("loginuser").toString(), new a().m13922e());
                Log.e("LockScreenActivity_tag", userBean.getAccount());
                Log.e("LockScreenActivity_tag", userBean.getBlePenMac());
                LockScreenActivity.this.f10077D.m12395v(userBean);
                LockScreenActivity.this.runOnUiThread(new b(c3075a0, num));
            } catch (JSONException unused) {
            }
        }

        @Override // okhttp3.InterfaceC3082f
        /* renamed from: b */
        public void mo11530b(InterfaceC3081e interfaceC3081e, IOException iOException) {
        }
    }

    /* renamed from: com.jmfes.digitalpen.LockScreenActivity$d */
    class C2098d implements InterfaceC3082f {
        C2098d() {
        }

        @Override // okhttp3.InterfaceC3082f
        /* renamed from: a */
        public void mo11529a(InterfaceC3081e interfaceC3081e, C3075a0 c3075a0) {
            try {
                Log.e("LockScreenActivity_tag", c3075a0.m15383c().m15415l());
            } catch (Exception unused) {
            }
        }

        @Override // okhttp3.InterfaceC3082f
        /* renamed from: b */
        public void mo11530b(InterfaceC3081e interfaceC3081e, IOException iOException) {
        }
    }

    /* renamed from: com.jmfes.digitalpen.LockScreenActivity$e */
    class C2099e implements InterfaceC3082f {

        /* renamed from: com.jmfes.digitalpen.LockScreenActivity$e$a */
        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                Toast.makeText(LockScreenActivity.this.f10079F, "重置失败,请检查网络", 1).show();
            }
        }

        /* renamed from: com.jmfes.digitalpen.LockScreenActivity$e$b */
        class b implements Runnable {

            /* renamed from: c */
            final /* synthetic */ C3075a0 f10104c;

            /* renamed from: f */
            final /* synthetic */ Integer f10105f;

            b(C3075a0 c3075a0, Integer num) {
                this.f10104c = c3075a0;
                this.f10105f = num;
            }

            @Override // java.lang.Runnable
            public void run() {
                Context context;
                String str = "重置失败";
                if (200 == this.f10104c.m15387j() && 200 == this.f10105f.intValue()) {
                    ((TextView) LockScreenActivity.this.findViewById(R.id.account)).setText(LockScreenActivity.this.f10085L);
                    ((EditText) LockScreenActivity.this.findViewById(R.id.unLockPassword)).setText("");
                    try {
                        LockScreenActivity lockScreenActivity = LockScreenActivity.this;
                        lockScreenActivity.m11737H0(lockScreenActivity.f10085L, LockScreenActivity.this.f10086M);
                    } catch (IOException unused) {
                    }
                    context = LockScreenActivity.this.f10079F;
                    str = "重置设备用户成功";
                } else {
                    context = LockScreenActivity.this.f10079F;
                }
                Toast.makeText(context, str, 1).show();
            }
        }

        C2099e() {
        }

        @Override // okhttp3.InterfaceC3082f
        /* renamed from: a */
        public void mo11529a(InterfaceC3081e interfaceC3081e, C3075a0 c3075a0) {
            try {
                JSONObject jSONObject = new JSONObject(c3075a0.m15383c().m15415l());
                Integer num = (Integer) jSONObject.get("code");
                JSONObject jSONObject2 = new JSONObject(jSONObject.get("data").toString());
                Log.d("LockScreenActivity_tag", "resp respData: " + jSONObject2.toString());
                LockScreenActivity.this.f10085L = jSONObject2.get("account").toString();
                LockScreenActivity.this.f10086M = jSONObject2.get("password").toString();
                Log.d("LockScreenActivity_tag", "resp save_account: " + LockScreenActivity.this.f10085L.toString());
                Log.d("LockScreenActivity_tag", "resp save_password: " + LockScreenActivity.this.f10086M.toString());
                LockScreenActivity.this.runOnUiThread(new b(c3075a0, num));
            } catch (IOException | JSONException unused) {
            }
        }

        @Override // okhttp3.InterfaceC3082f
        /* renamed from: b */
        public void mo11530b(InterfaceC3081e interfaceC3081e, IOException iOException) {
            LockScreenActivity.this.runOnUiThread(new a());
        }
    }

    /* renamed from: com.jmfes.digitalpen.LockScreenActivity$f */
    class C2100f implements InterfaceC3082f {
        C2100f() {
        }

        @Override // okhttp3.InterfaceC3082f
        /* renamed from: a */
        public void mo11529a(InterfaceC3081e interfaceC3081e, C3075a0 c3075a0) {
        }

        @Override // okhttp3.InterfaceC3082f
        /* renamed from: b */
        public void mo11530b(InterfaceC3081e interfaceC3081e, IOException iOException) {
        }
    }

    /* renamed from: com.jmfes.digitalpen.LockScreenActivity$g */
    class C2101g implements LocationListener {
        C2101g() {
        }

        @Override // android.location.LocationListener
        public void onLocationChanged(Location location) {
            LockScreenActivity.this.m11743P0();
        }
    }

    /* renamed from: com.jmfes.digitalpen.LockScreenActivity$h */
    class ViewOnClickListenerC2102h implements View.OnClickListener {
        ViewOnClickListenerC2102h() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            try {
                C2261c0.m12264a(LockScreenActivity.this.f10085L, LockScreenActivity.this.f10083J, "锁屏页面", "点击重置设备用户");
                LockScreenActivity.this.m11742M0();
            } catch (IOException unused) {
            }
        }
    }

    /* renamed from: com.jmfes.digitalpen.LockScreenActivity$i */
    class ViewOnClickListenerC2103i implements View.OnClickListener {
        ViewOnClickListenerC2103i() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C2261c0.m12264a(LockScreenActivity.this.f10085L, LockScreenActivity.this.f10083J, "锁屏页面", "尝试解锁设备");
            PackageManager packageManager = LockScreenActivity.this.f10079F.getPackageManager();
            List<ApplicationInfo> installedApplications = LockScreenActivity.this.getPackageManager().getInstalledApplications(128);
            for (int i6 = 0; i6 < installedApplications.size(); i6++) {
                Log.e("appinfo", installedApplications.get(i6).loadLabel(packageManager).toString());
            }
            try {
                String str = Build.HARDWARE;
                Log.e("Build.HARDWARE", str);
                if (str.equals("ums9230_1h10")) {
                    LockScreenActivity lockScreenActivity = LockScreenActivity.this;
                    LockScreenActivity.this.m11738I0(lockScreenActivity.m11735E0(lockScreenActivity.f10079F), "launcherIcon");
                }
                LockScreenActivity.this.startActivity(new Intent(LockScreenActivity.this, (Class<?>) MainActivity.class));
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: com.jmfes.digitalpen.LockScreenActivity$j */
    class ViewOnClickListenerC2104j implements View.OnClickListener {
        ViewOnClickListenerC2104j() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C2261c0.m12264a(LockScreenActivity.this.f10085L, LockScreenActivity.this.f10083J, "锁屏页面", "打开WiFi设置");
        }
    }

    /* renamed from: com.jmfes.digitalpen.LockScreenActivity$k */
    class ViewOnClickListenerC2105k implements View.OnClickListener {
        ViewOnClickListenerC2105k() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C2294t.m12374d().m12389o(Boolean.FALSE);
            LockScreenActivity.this.startActivity(new Intent("android.settings.SETTINGS"));
        }
    }

    /* renamed from: com.jmfes.digitalpen.LockScreenActivity$l */
    class ViewOnClickListenerC2106l implements View.OnClickListener {
        ViewOnClickListenerC2106l() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            LockScreenActivity.this.startActivity(new Intent("android.settings.DISPLAY_SETTINGS"));
        }
    }

    /* renamed from: com.jmfes.digitalpen.LockScreenActivity$m */
    class ViewOnClickListenerC2107m implements View.OnClickListener {
        ViewOnClickListenerC2107m() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
        }
    }

    /* renamed from: com.jmfes.digitalpen.LockScreenActivity$n */
    class ViewOnClickListenerC2108n implements View.OnClickListener {
        ViewOnClickListenerC2108n() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            LockScreenActivity.this.f10089P.m11618d(((EditText) LockScreenActivity.this.findViewById(R.id.wifi_ssid)).getText().toString(), ((EditText) LockScreenActivity.this.findViewById(R.id.wifi_password)).getText().toString());
            LockScreenActivity.this.f10089P.m11620h();
        }
    }

    /* renamed from: com.jmfes.digitalpen.LockScreenActivity$o */
    class C2109o implements C2297u0.c {
        C2109o() {
        }

        @Override // com.jmfes.digitalpen.C2297u0.c
        /* renamed from: a */
        public void mo11762a(WifiBean wifiBean) {
            Log.d("LockScreenActivity_tag", wifiBean.toString());
            LockScreenActivity.this.m11761R0(wifiBean);
        }
    }

    /* renamed from: com.jmfes.digitalpen.LockScreenActivity$p */
    class DialogInterfaceOnClickListenerC2110p implements DialogInterface.OnClickListener {

        /* renamed from: c */
        final /* synthetic */ View f10117c;

        DialogInterfaceOnClickListenerC2110p(View view) {
            this.f10117c = view;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i6) {
            EditText editText = (EditText) this.f10117c.findViewById(R.id.ssid);
            EditText editText2 = (EditText) this.f10117c.findViewById(R.id.password);
            LockScreenActivity.this.f10089P.m11618d(editText.getText().toString(), editText2.getText().toString());
            LockScreenActivity.this.f10089P.m11620h();
            dialogInterface.cancel();
        }
    }

    /* renamed from: D0 */
    private void m11734D0() {
        if (C0502a.m2896a(this, "android.permission.ACCESS_FINE_LOCATION") != 0) {
            C0475b.m2819p(this, new String[]{"android.permission.ACCESS_FINE_LOCATION"}, 2);
            return;
        }
        if (C0502a.m2896a(this, "android.permission.BLUETOOTH_SCAN") != 0 || C0502a.m2896a(this, "android.permission.BLUETOOTH_CONNECT") != 0) {
            Toast.makeText(this.f10079F, "软件需要打开位置权限才可以搜索到智能笔设备,请联系信息中心处理", 1).show();
            return;
        }
        if (Build.VERSION.SDK_INT >= 23) {
            String[] strArr = {"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.ACCESS_WIFI_STATE", "android.permission.INTERNET"};
            ArrayList arrayList = new ArrayList();
            for (int i6 = 0; i6 < 4; i6++) {
                if (C0502a.m2896a(this, strArr[i6]) != 0) {
                    arrayList.add(strArr[i6]);
                }
            }
            if (arrayList.size() <= 0) {
                return;
            }
            C0475b.m2819p(this, strArr, 100);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: E0 */
    public List<String> m11735E0(Context context) {
        ArrayList arrayList = new ArrayList();
        for (ApplicationInfo applicationInfo : context.getPackageManager().getInstalledApplications(128)) {
            if ((applicationInfo.flags & 1) == 0) {
                arrayList.add(applicationInfo.packageName + "|" + ((Object) context.getPackageManager().getApplicationLabel(applicationInfo)));
            }
        }
        return arrayList;
    }

    /* renamed from: F0 */
    private void m11736F0() {
        getWindow();
        this.f10076C = new ProgressDialog(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: H0 */
    public void m11737H0(String str, String str2) {
        Log.e("LockScreenActivity_tag", str + "||" + str2);
        String m12383i = this.f10077D.m12383i();
        this.f10080G.m12371c(str, str2);
        String str3 = Build.HARDWARE;
        Log.d("HARDWARE:", str3);
        String str4 = Build.DISPLAY;
        Log.d("DISPLAY:", str4);
        Log.d("ID:", Build.ID);
        Log.d("USER:", Build.USER);
        Log.d("SERIALNUMBER:", m12383i);
        Log.d("ANDROID_ID:", Settings.Secure.getString(this.f10079F.getContentResolver(), "android_id"));
        Log.d("VERSION.SDK_INT:", Build.VERSION.SDK_INT + "");
        Log.d("VERSION.RELEASE:", Build.VERSION.RELEASE + "");
        Log.i("LockScreenActivity_tag", "current thread is " + Thread.currentThread().getName());
        C1906d c1906d = new C1906d();
        HashMap hashMap = new HashMap();
        hashMap.put("account", str);
        hashMap.put("password", str2);
        hashMap.put("app_version", this.f10088O);
        hashMap.put("hardware", str3);
        hashMap.put("display", str4);
        hashMap.put("serialnumber", m12383i);
        hashMap.put("android_id", Settings.Secure.getString(this.f10079F.getContentResolver(), "android_id"));
        hashMap.put("wifissid", this.f10089P.m11619f());
        C2292s.m12372a(str, getExternalFilesDir(null), "account.txt");
        C2292s.m12372a(str2, getExternalFilesDir(null), "password.txt");
        String m11022r = c1906d.m11022r(hashMap);
        Log.d("LockScreenActivity_tag", "formdata: " + m11022r);
        this.f10078E.m15917u(new C3117y.a().m15971h("https://www.jmfes.com//user/loginT811").m15969f(AbstractC3118z.m15973c(m11022r, f10075S)).m15965b()).mo15439f(new C2097c(hashMap));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: I0 */
    public void m11738I0(List<String> list, String str) {
        if (list == null) {
            Log.d("LockScreenActivity_tag", str + " packagesList is null");
            return;
        }
        int size = list.size();
        Log.d("LockScreenActivity_tag", str + " packageSize=" + size);
        for (int i6 = 0; i6 < size; i6++) {
            Log.d("LockScreenActivity_tag", "The " + i6 + " package is: " + list.get(i6));
            if (!list.get(i6).equals("com.jmfes.digitalpen|一实在线") && !list.get(i6).equals("com.moji.hmct|天气")) {
                m11741L0(list.get(i6).toString());
            }
        }
    }

    /* renamed from: J0 */
    private String m11739J0(String str) {
        if (str == "") {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        try {
            if (Build.VERSION.SDK_INT >= 23) {
                String[] strArr = {"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.ACCESS_WIFI_STATE", "android.permission.INTERNET"};
                ArrayList arrayList = new ArrayList();
                for (int i6 = 0; i6 < 4; i6++) {
                    if (C0502a.m2896a(this.f10079F, strArr[i6]) != 0) {
                        arrayList.add(strArr[i6]);
                    }
                }
                if (arrayList.size() <= 0) {
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(new File(str))));
                    while (true) {
                        String readLine = bufferedReader.readLine();
                        if (readLine == null) {
                            break;
                        }
                        sb.append(readLine);
                    }
                } else {
                    C0475b.m2819p(this, strArr, 100);
                }
            }
        } catch (Exception e6) {
            e6.printStackTrace();
        }
        return sb.toString();
    }

    /* renamed from: K0 */
    private void m11740K0(String str, String str2) {
        Log.i("LockScreenActivity_tag", "current thread is " + Thread.currentThread().getName());
        C1906d c1906d = new C1906d();
        this.f10077D.m12385k();
        HashMap hashMap = new HashMap();
        hashMap.put("serialnumber", str);
        hashMap.put("gps_desc", str2);
        Log.d("LockScreenActivity_tag", "json: " + hashMap.toString());
        String m11022r = c1906d.m11022r(hashMap);
        Log.d("LockScreenActivity_tag", "formdata: " + m11022r);
        this.f10078E.m15917u(new C3117y.a().m15971h("https://www.jmfes.com//api/save_location").m15969f(AbstractC3118z.m15973c(m11022r, f10075S)).m15965b()).mo15439f(new C2100f());
    }

    /* renamed from: L0 */
    private void m11741L0(String str) {
        Log.i("LockScreenActivity_tag", "current thread is " + Thread.currentThread().getName());
        C1906d c1906d = new C1906d();
        UserBean m12385k = this.f10077D.m12385k();
        HashMap hashMap = new HashMap();
        hashMap.put("account", m12385k.getAccount() + "|" + Settings.Secure.getString(this.f10079F.getContentResolver(), "android_id"));
        hashMap.put("packageName", str);
        Log.d("LockScreenActivity_tag", "json: " + hashMap.toString());
        String m11022r = c1906d.m11022r(hashMap);
        Log.d("LockScreenActivity_tag", "formdata: " + m11022r);
        this.f10078E.m15917u(new C3117y.a().m15971h("https://www.jmfes.com//api/setPackageLog").m15969f(AbstractC3118z.m15973c(m11022r, f10075S)).m15965b()).mo15439f(new C2098d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: M0 */
    public void m11742M0() {
        Log.i("LockScreenActivity_tag", "current thread is " + Thread.currentThread().getName());
        C1906d c1906d = new C1906d();
        HashMap hashMap = new HashMap();
        hashMap.put("account", this.f10085L);
        hashMap.put("serialnumber", this.f10083J);
        hashMap.put("android_id", Settings.Secure.getString(this.f10079F.getContentResolver(), "android_id"));
        hashMap.put("unlockpassword", "");
        Log.d("LockScreenActivity_tag", "json: " + hashMap.toString());
        String m11022r = c1906d.m11022r(hashMap);
        Log.d("LockScreenActivity_tag", "formdata: " + m11022r);
        this.f10078E.m15917u(new C3117y.a().m15971h("https://www.jmfes.com//api/unlockandresetT811").m15969f(AbstractC3118z.m15973c(m11022r, f10075S)).m15965b()).mo15439f(new C2099e());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: P0 */
    public void m11743P0() {
        LocationManager locationManager = (LocationManager) getSystemService("location");
        if (C0502a.m2896a(this, "android.permission.ACCESS_FINE_LOCATION") != 0) {
            this.f10084K = "no permission";
            C0475b.m2819p(this, new String[]{"android.permission.ACCESS_FINE_LOCATION"}, 2);
            return;
        }
        Log.e("GPS", locationManager.getAllProviders().toString());
        String bestProvider = locationManager.getBestProvider(new Criteria(), true);
        locationManager.isProviderEnabled("gps");
        locationManager.isProviderEnabled("passive");
        locationManager.isProviderEnabled("network");
        Log.e("GPS locationProvider1", bestProvider);
        Log.e("GPS locationProvider2", bestProvider);
        Location lastKnownLocation = locationManager.getLastKnownLocation(bestProvider);
        if (lastKnownLocation != null) {
            StringBuilder sb = new StringBuilder();
            sb.append("当前位置信息：\n");
            sb.append("经度：" + lastKnownLocation.getLongitude() + "\n");
            sb.append("纬度：" + lastKnownLocation.getLatitude() + "\n");
            sb.append("定位精度：" + lastKnownLocation.getAccuracy() + "\n");
            Log.e("GPS", sb.toString());
            String sb2 = sb.toString();
            this.f10084K = sb2;
            try {
                m11740K0(this.f10083J, sb2);
            } catch (IOException unused) {
            }
        }
        locationManager.requestLocationUpdates(bestProvider, 60000L, 8.0f, new C2101g());
    }

    /* renamed from: G0 */
    public boolean m11757G0() {
        IntentFilter intentFilter = new IntentFilter("android.intent.action.MAIN");
        intentFilter.addCategory("android.intent.category.HOME");
        ArrayList arrayList = new ArrayList();
        arrayList.add(intentFilter);
        ArrayList arrayList2 = new ArrayList();
        getPackageManager().getPreferredActivities(arrayList, arrayList2, null);
        return arrayList2.contains(new ComponentName(this, getClass().getName()));
    }

    /* renamed from: N0 */
    public void m11758N0() {
        Log.d("LockScreenActivity_tag", "updateIfly start");
        try {
            if (Build.VERSION.SDK_INT >= 23) {
                String[] strArr = {"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.ACCESS_WIFI_STATE", "android.permission.INTERNET"};
                ArrayList arrayList = new ArrayList();
                for (int i6 = 0; i6 < 4; i6++) {
                    if (C0502a.m2896a(this, strArr[i6]) != 0) {
                        arrayList.add(strArr[i6]);
                    }
                }
                if (arrayList.size() <= 0) {
                    new C2262d(this).m12279a();
                } else {
                    C0475b.m2819p(this, strArr, 100);
                }
            }
        } catch (Exception e6) {
            Toast.makeText(this, "自动更新口语100异常：" + e6.getMessage(), 0).show();
        }
    }

    /* renamed from: O0 */
    public void m11759O0() {
        Log.d("LockScreenActivity_tag", "updateIfly start");
        try {
            if (Build.VERSION.SDK_INT >= 23) {
                String[] strArr = {"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.ACCESS_WIFI_STATE", "android.permission.INTERNET"};
                ArrayList arrayList = new ArrayList();
                for (int i6 = 0; i6 < 4; i6++) {
                    if (C0502a.m2896a(this, strArr[i6]) != 0) {
                        arrayList.add(strArr[i6]);
                    }
                }
                if (arrayList.size() <= 0) {
                    new C2264e(this).m12303a();
                } else {
                    C0475b.m2819p(this, strArr, 100);
                }
            }
        } catch (Exception e6) {
            Toast.makeText(this, "自动更新输入法异常：" + e6.getMessage(), 0).show();
        }
    }

    /* renamed from: Q0 */
    public void m11760Q0() {
        Log.d("LockScreenActivity_tag", "updateVersion start");
        try {
            if (Build.VERSION.SDK_INT >= 23) {
                String[] strArr = {"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.ACCESS_WIFI_STATE", "android.permission.INTERNET"};
                ArrayList arrayList = new ArrayList();
                for (int i6 = 0; i6 < 4; i6++) {
                    if (C0502a.m2896a(this, strArr[i6]) != 0) {
                        arrayList.add(strArr[i6]);
                    }
                }
                if (arrayList.size() <= 0) {
                    new C2258b(this).m12258a();
                } else {
                    C0475b.m2819p(this, strArr, 100);
                }
            }
        } catch (Exception e6) {
            Toast.makeText(this, "自动更新异常：" + e6.getMessage(), 0).show();
        }
    }

    /* renamed from: R0 */
    public void m11761R0(WifiBean wifiBean) {
        DialogInterfaceC0131b.a aVar = new DialogInterfaceC0131b.a(this);
        aVar.m452f(R.drawable.ic_launcher);
        aVar.m459m("连接Wifi");
        View inflate = getLayoutInflater().inflate(R.layout.wifi_password, (ViewGroup) null);
        ((EditText) inflate.findViewById(R.id.ssid)).setText(wifiBean.getSsid());
        aVar.m460n(inflate);
        aVar.m457k("连接", new DialogInterfaceOnClickListenerC2110p(inflate));
        aVar.m455i("取消", new DialogInterfaceOnClickListenerC2095a());
        aVar.m461o();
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
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f10079F = this;
        this.f10080G = new C2291r0(this);
        this.f10079F.startService(new Intent(this, (Class<?>) LockScreenService.class));
        m11736F0();
        setContentView(R.layout.lock_screen);
        m11734D0();
        if (Build.HARDWARE.equals("HITV306N")) {
            m11743P0();
        }
        findViewById(R.id.btn_reset_user).setOnClickListener(new ViewOnClickListenerC2102h());
        findViewById(R.id.btn_home).setOnClickListener(new ViewOnClickListenerC2103i());
        findViewById(R.id.btn_wifi).setOnClickListener(new ViewOnClickListenerC2104j());
        findViewById(R.id.btn_settings).setOnClickListener(new ViewOnClickListenerC2105k());
        findViewById(R.id.btn_screen).setOnClickListener(new ViewOnClickListenerC2106l());
        findViewById(R.id.btn_rule).setOnClickListener(new ViewOnClickListenerC2107m());
        findViewById(R.id.btn_connect).setOnClickListener(new ViewOnClickListenerC2108n());
        this.f10090Q = (RecyclerView) findViewById(R.id.wifiList);
        this.f10090Q.setLayoutManager(new LinearLayoutManager(this.f10079F, 1, false));
        C2297u0 c2297u0 = new C2297u0();
        this.f10091R = c2297u0;
        this.f10090Q.setAdapter(c2297u0);
        this.f10091R.m12402E(new C2109o());
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.toolbarlock, menu);
        return true;
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        int itemId = menuItem.getItemId();
        if (itemId == R.id.arivoc) {
            m11758N0();
            return true;
        }
        if (itemId == R.id.fcitx5) {
            m11759O0();
            return true;
        }
        if (itemId != R.id.wifi) {
            return true;
        }
        startActivity(new Intent("android.settings.WIFI_SETTINGS"));
        Toast.makeText(this, "wifi", 0).show();
        C2261c0.m12264a(this.f10085L, this.f10083J, "锁屏页面", "打开WiFi设置");
        return true;
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        if (this.f10077D.m12379e().booleanValue()) {
            ((ActivityManager) getApplicationContext().getSystemService("activity")).moveTaskToFront(getTaskId(), 0);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onRequestPermissionsResult(int i6, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i6, strArr, iArr);
        if (i6 == 3 && ((iArr.length <= 0 || iArr[0] != 0) && C0475b.m2821r(this, "android.permission.BLUETOOTH_SCAN"))) {
            Toast.makeText(this.f10079F, "自Android 12开始需要蓝牙扫描权限才可以搜索到Ble设备", 1).show();
        }
        if (i6 == 2) {
            if (iArr.length > 0 && iArr[0] == 0) {
                m11743P0();
            } else if (C0475b.m2821r(this, "android.permission.ACCESS_FINE_LOCATION")) {
                Toast.makeText(this.f10079F, "自Android 6.0开始需要打开位置权限才可以搜索到Ble设备", 1).show();
            }
        }
        if (i6 == 100) {
            if ((iArr.length <= 0 || iArr[0] != 0) && C0475b.m2821r(this, "android.permission.READ_EXTERNAL_STORAGE")) {
                Toast.makeText(this.f10079F, "应用需要读写存储权限", 1).show();
            }
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        String serial;
        findViewById(R.id.btn_reset_user).setVisibility(8);
        super.onResume();
        C2294t.m12374d().m12389o(Boolean.TRUE);
        m11760Q0();
        TextView textView = (TextView) findViewById(R.id.versionName);
        TextView textView2 = (TextView) findViewById(R.id.versionNameDesc);
        PackageManager packageManager = this.f10079F.getPackageManager();
        String packageName = this.f10079F.getPackageName();
        String str = Build.DISPLAY;
        try {
            PackageInfo packageInfo = packageManager.getPackageInfo(packageName, 0);
            Boolean valueOf = Boolean.valueOf(m11757G0());
            StringBuilder sb = new StringBuilder();
            sb.append("当前版本：");
            sb.append(packageInfo.versionName);
            sb.append("|");
            sb.append(str);
            sb.append("|");
            sb.append(valueOf.booleanValue() ? "默认桌面" : "非默认桌面");
            textView.setText(sb.toString());
            this.f10088O = packageInfo.versionName;
            textView2.setText("系统公告：");
        } catch (PackageManager.NameNotFoundException unused) {
        }
        this.f10089P = new ConnectWifiUtils(this.f10079F);
        ((TextView) findViewById(R.id.wifi_status)).setText("已连接WiFi：" + this.f10089P.m11619f());
        Intent registerReceiver = this.f10079F.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        float intExtra = ((float) (registerReceiver.getIntExtra("level", -1) * 100)) / ((float) registerReceiver.getIntExtra("scale", -1));
        int intExtra2 = registerReceiver.getIntExtra("status", -1);
        boolean z5 = intExtra2 == 2 || intExtra2 == 5;
        registerReceiver.getIntExtra("plugged", -1);
        TextView textView3 = (TextView) findViewById(R.id.battery_status);
        StringBuilder sb2 = new StringBuilder();
        sb2.append("当前电量：");
        sb2.append(intExtra);
        sb2.append("%");
        sb2.append(z5 ? "充电中" : "");
        textView3.setText(sb2.toString());
        Handler handler = new Handler();
        handler.post(new RunnableC2096b(handler));
        TextView textView4 = (TextView) findViewById(R.id.serial_number);
        if (Build.VERSION.SDK_INT >= 26) {
            try {
                serial = Build.getSerial();
                this.f10083J = serial;
            } catch (Exception unused2) {
                this.f10083J = Settings.Secure.getString(this.f10079F.getContentResolver(), "android_id");
            }
        }
        this.f10077D.m12393s(this.f10083J);
        textView4.setText("序列号：" + this.f10083J + "|" + Settings.Secure.getString(this.f10079F.getContentResolver(), "android_id"));
        String str2 = getExternalFilesDir(null) + "/account.txt";
        String str3 = getExternalFilesDir(null) + "/password.txt";
        String str4 = getExternalFilesDir(null) + "/nickname.txt";
        this.f10085L = m11739J0(str2);
        this.f10086M = m11739J0(str3);
        this.f10087N = m11739J0(str4);
        Log.d("SAVE_INFO", this.f10085L + "|" + this.f10086M + "|" + this.f10087N);
        try {
            m11737H0(this.f10085L, this.f10086M);
        } catch (IOException unused3) {
        }
        UserBean m12385k = this.f10077D.m12385k();
        TextView textView5 = (TextView) findViewById(R.id.account);
        TextView textView6 = (TextView) findViewById(R.id.nickname);
        TextView textView7 = (TextView) findViewById(R.id.classname);
        TextView textView8 = (TextView) findViewById(R.id.mac);
        textView5.setText((this.f10085L.equals("") || this.f10085L.equals(null)) ? m12385k.getAccount() : this.f10085L);
        textView6.setText((this.f10087N.equals("") || this.f10087N.equals(null)) ? m12385k.getNickname() : this.f10087N);
        textView7.setText(m12385k.getGrade() + m12385k.getClassname());
        textView8.setText(m12385k.getBlePenMac());
        ((EditText) findViewById(R.id.unLockPassword)).setText("");
        this.f10079F.startService(new Intent(this, (Class<?>) LockScreenService.class));
        findViewById(R.id.layout_info).setVisibility(0);
        findViewById(R.id.layout_wifi).setVisibility(8);
        C2261c0.m12264a(this.f10085L, this.f10083J, "锁屏页面", "进入页面");
    }
}
