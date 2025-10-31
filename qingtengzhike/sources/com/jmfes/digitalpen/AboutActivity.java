package com.jmfes.digitalpen;

import android.app.ActivityManager;
import android.app.ProgressDialog;
import android.content.ComponentName;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.DialogInterfaceC0131b;
import androidx.core.app.C0475b;
import androidx.core.content.C0502a;
import com.google.gson.C1906d;
import java.io.IOException;
import java.io.InputStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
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
public class AboutActivity extends AppCompatActivity implements View.OnClickListener {

    /* renamed from: N */
    public static final C3115w f9432N = C3115w.m15887e("application/json; charset=utf-8");

    /* renamed from: C */
    private Button f9433C;

    /* renamed from: D */
    private Button f9434D;

    /* renamed from: E */
    private Button f9435E;

    /* renamed from: F */
    private Button f9436F;

    /* renamed from: G */
    private ProgressDialog f9437G;

    /* renamed from: H */
    private C2294t f9438H = C2294t.m12374d();

    /* renamed from: I */
    final C3116x f9439I = new C3116x();

    /* renamed from: J */
    private Context f9440J;

    /* renamed from: K */
    private C2291r0 f9441K;

    /* renamed from: L */
    DialogInterfaceC0131b f9442L;

    /* renamed from: M */
    private Bitmap f9443M;

    /* renamed from: com.jmfes.digitalpen.AboutActivity$a */
    class DialogInterfaceOnClickListenerC1977a implements DialogInterface.OnClickListener {

        /* renamed from: c */
        final /* synthetic */ View f9444c;

        DialogInterfaceOnClickListenerC1977a(View view) {
            this.f9444c = view;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i6) {
            AboutActivity.this.m11514B0(((EditText) this.f9444c.findViewById(R.id.password)).getText().toString());
            dialogInterface.cancel();
        }
    }

    /* renamed from: com.jmfes.digitalpen.AboutActivity$b */
    class DialogInterfaceOnClickListenerC1978b implements DialogInterface.OnClickListener {
        DialogInterfaceOnClickListenerC1978b() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i6) {
            dialogInterface.cancel();
        }
    }

    /* renamed from: com.jmfes.digitalpen.AboutActivity$c */
    class C1979c implements InterfaceC3082f {

        /* renamed from: a */
        final /* synthetic */ UserBean f9447a;

        /* renamed from: b */
        final /* synthetic */ String f9448b;

        /* renamed from: com.jmfes.digitalpen.AboutActivity$c$a */
        class a implements Runnable {

            /* renamed from: c */
            final /* synthetic */ C3075a0 f9450c;

            /* renamed from: f */
            final /* synthetic */ Integer f9451f;

            a(C3075a0 c3075a0, Integer num) {
                this.f9450c = c3075a0;
                this.f9451f = num;
            }

            @Override // java.lang.Runnable
            public void run() {
                Context context;
                String str = "修改失败";
                if (200 == this.f9450c.m15387j() && 200 == this.f9451f.intValue()) {
                    C2292s.m12372a(C1979c.this.f9447a.getAccount(), AboutActivity.this.getExternalFilesDir(null), "account.txt");
                    C1979c c1979c = C1979c.this;
                    C2292s.m12372a(c1979c.f9448b, AboutActivity.this.getExternalFilesDir(null), "password.txt");
                    context = AboutActivity.this.f9440J;
                    str = "修改成功";
                } else {
                    context = AboutActivity.this.f9440J;
                }
                Toast.makeText(context, str, 1).show();
            }
        }

        C1979c(UserBean userBean, String str) {
            this.f9447a = userBean;
            this.f9448b = str;
        }

        @Override // okhttp3.InterfaceC3082f
        /* renamed from: a */
        public void mo11529a(InterfaceC3081e interfaceC3081e, C3075a0 c3075a0) {
            try {
                AboutActivity.this.runOnUiThread(new a(c3075a0, (Integer) new JSONObject(c3075a0.m15383c().m15415l()).get("code")));
            } catch (IOException | JSONException unused) {
            }
        }

        @Override // okhttp3.InterfaceC3082f
        /* renamed from: b */
        public void mo11530b(InterfaceC3081e interfaceC3081e, IOException iOException) {
        }
    }

    /* renamed from: com.jmfes.digitalpen.AboutActivity$d */
    class DialogInterfaceOnClickListenerC1980d implements DialogInterface.OnClickListener {

        /* renamed from: c */
        final /* synthetic */ View f9453c;

        DialogInterfaceOnClickListenerC1980d(View view) {
            this.f9453c = view;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i6) {
            AboutActivity.this.m11515C0(((EditText) this.f9453c.findViewById(R.id.password)).getText().toString());
            dialogInterface.cancel();
        }
    }

    /* renamed from: com.jmfes.digitalpen.AboutActivity$e */
    class DialogInterfaceOnClickListenerC1981e implements DialogInterface.OnClickListener {
        DialogInterfaceOnClickListenerC1981e() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i6) {
            dialogInterface.cancel();
        }
    }

    /* renamed from: com.jmfes.digitalpen.AboutActivity$f */
    class C1982f implements InterfaceC3082f {

        /* renamed from: com.jmfes.digitalpen.AboutActivity$f$a */
        class a implements Runnable {

            /* renamed from: c */
            final /* synthetic */ C3075a0 f9457c;

            /* renamed from: f */
            final /* synthetic */ Integer f9458f;

            a(C3075a0 c3075a0, Integer num) {
                this.f9457c = c3075a0;
                this.f9458f = num;
            }

            @Override // java.lang.Runnable
            public void run() {
                Context context;
                String str = "修改失败";
                if (200 == this.f9457c.m15387j() && 200 == this.f9458f.intValue()) {
                    context = AboutActivity.this.f9440J;
                    str = "修改成功";
                } else {
                    context = AboutActivity.this.f9440J;
                }
                Toast.makeText(context, str, 1).show();
            }
        }

        C1982f() {
        }

        @Override // okhttp3.InterfaceC3082f
        /* renamed from: a */
        public void mo11529a(InterfaceC3081e interfaceC3081e, C3075a0 c3075a0) {
            try {
                AboutActivity.this.runOnUiThread(new a(c3075a0, (Integer) new JSONObject(c3075a0.m15383c().m15415l()).get("code")));
            } catch (IOException | JSONException unused) {
            }
        }

        @Override // okhttp3.InterfaceC3082f
        /* renamed from: b */
        public void mo11530b(InterfaceC3081e interfaceC3081e, IOException iOException) {
        }
    }

    /* renamed from: com.jmfes.digitalpen.AboutActivity$g */
    class DialogInterfaceOnClickListenerC1983g implements DialogInterface.OnClickListener {
        DialogInterfaceOnClickListenerC1983g() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i6) {
            AboutActivity.this.m11524x0();
        }
    }

    /* renamed from: com.jmfes.digitalpen.AboutActivity$h */
    class DialogInterfaceOnClickListenerC1984h implements DialogInterface.OnClickListener {
        DialogInterfaceOnClickListenerC1984h() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i6) {
            AboutActivity.this.m11524x0();
            AboutActivity.this.startActivity(new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.parse("package:" + AboutActivity.this.getPackageName())));
        }
    }

    /* renamed from: com.jmfes.digitalpen.AboutActivity$i */
    class C1985i implements InterfaceC3082f {

        /* renamed from: com.jmfes.digitalpen.AboutActivity$i$a */
        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
            }
        }

        C1985i() {
        }

        @Override // okhttp3.InterfaceC3082f
        /* renamed from: a */
        public void mo11529a(InterfaceC3081e interfaceC3081e, C3075a0 c3075a0) {
            InputStream m15414c = c3075a0.m15383c().m15414c();
            if (200 == c3075a0.m15387j()) {
                AboutActivity.this.f9443M = BitmapFactory.decodeStream(m15414c);
                if (C2289q0.m12360d(AboutActivity.this.f9440J, AboutActivity.this.f9443M)) {
                    ComponentName componentName = new ComponentName("com.android.settings", "com.android.settings.Settings$LockDesktopWallpaperSettingsActivity");
                    Intent intent = new Intent();
                    intent.setComponent(componentName);
                    intent.setFlags(268435456);
                    AboutActivity.this.startActivity(intent);
                } else {
                    Log.d("saveBitmapToAlbum", "false");
                }
            }
            AboutActivity.this.f9437G.dismiss();
        }

        @Override // okhttp3.InterfaceC3082f
        /* renamed from: b */
        public void mo11530b(InterfaceC3081e interfaceC3081e, IOException iOException) {
            AboutActivity.this.runOnUiThread(new a());
            AboutActivity.this.f9437G.dismiss();
        }
    }

    /* renamed from: A0 */
    private void m11513A0() {
        if (this.f9442L == null) {
            this.f9442L = new DialogInterfaceC0131b.a(this).m459m("提示信息").m454h("当前应用缺少必要权限，该功能暂时无法使用。如若需要，请单击【确定】按钮前往设置中心进行权限授权。").m457k("设置", new DialogInterfaceOnClickListenerC1984h()).m455i("取消", new DialogInterfaceOnClickListenerC1983g()).m447a();
        }
        this.f9442L.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: B0 */
    public void m11514B0(String str) {
        if (str == "" || str == null) {
            return;
        }
        UserBean m12385k = this.f9438H.m12385k();
        Log.i("AboutActivity_tag", "current thread is " + Thread.currentThread().getName());
        C1906d c1906d = new C1906d();
        HashMap hashMap = new HashMap();
        hashMap.put("username", m12385k.getAccount());
        hashMap.put("newpassword", str);
        String m11022r = c1906d.m11022r(hashMap);
        Log.d("AboutActivity_tag", "formdata: " + m11022r);
        String m12384j = this.f9438H.m12384j();
        this.f9439I.m15917u(new C3117y.a().m15971h("https://www.jmfes.com//user/resetUserPwd").m15964a("Authorization", "bearer " + m12384j).m15969f(AbstractC3118z.m15973c(m11022r, f9432N)).m15965b()).mo15439f(new C1979c(m12385k, str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: C0 */
    public void m11515C0(String str) {
        if (str == "" || str == null) {
            return;
        }
        UserBean m12385k = this.f9438H.m12385k();
        Log.i("AboutActivity_tag", "current thread is " + Thread.currentThread().getName());
        C1906d c1906d = new C1906d();
        HashMap hashMap = new HashMap();
        hashMap.put("username", m12385k.getAccount());
        hashMap.put("newpassword", str);
        String m11022r = c1906d.m11022r(hashMap);
        Log.d("AboutActivity_tag", "formdata: " + m11022r);
        String m12384j = this.f9438H.m12384j();
        this.f9439I.m15917u(new C3117y.a().m15971h("https://www.jmfes.com//user/resetUserUnlockPwd").m15964a("Authorization", "bearer " + m12384j).m15969f(AbstractC3118z.m15973c(m11022r, f9432N)).m15965b()).mo15439f(new C1982f());
    }

    /* renamed from: w0 */
    public static boolean m11523w0(Date date, Date date2, Date date3) {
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

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: x0 */
    public void m11524x0() {
        this.f9442L.cancel();
    }

    /* renamed from: y0 */
    private void m11525y0(String str) {
        this.f9437G.setMessage("加载图片:" + str);
        this.f9437G.show();
        Log.i("AboutActivity_tag", "current thread is " + Thread.currentThread().getName());
        C1906d c1906d = new C1906d();
        HashMap hashMap = new HashMap();
        hashMap.put("account", str);
        String m11022r = c1906d.m11022r(hashMap);
        Log.d("AboutActivity_tag", "formdata: " + m11022r);
        this.f9439I.m15917u(new C3117y.a().m15971h("https://www.jmfes.com//download/getImage").m15969f(AbstractC3118z.m15973c(m11022r, f9432N)).m15965b()).mo15439f(new C1985i());
    }

    /* renamed from: z0 */
    private void m11526z0() {
        Button button = (Button) findViewById(R.id.btn_update);
        this.f9433C = button;
        button.setOnClickListener(this);
        Button button2 = (Button) findViewById(R.id.btn_modify_password);
        this.f9434D = button2;
        button2.setOnClickListener(this);
        Button button3 = (Button) findViewById(R.id.btn_modify_password2);
        this.f9435E = button3;
        button3.setOnClickListener(this);
        Button button4 = (Button) findViewById(R.id.btn_advices);
        this.f9436F = button4;
        button4.setOnClickListener(this);
        this.f9437G = new ProgressDialog(this);
    }

    /* renamed from: n0 */
    public void m11527n0() {
        DialogInterfaceC0131b.a aVar = new DialogInterfaceC0131b.a(this);
        aVar.m452f(R.drawable.ic_launcher);
        aVar.m459m("登录密码（请输入包含数字或字母的8位数密码）");
        View inflate = getLayoutInflater().inflate(R.layout.login_password, (ViewGroup) null);
        aVar.m460n(inflate);
        aVar.m457k("确定", new DialogInterfaceOnClickListenerC1977a(inflate));
        aVar.m455i("取消", new DialogInterfaceOnClickListenerC1978b());
        aVar.m461o();
    }

    /* renamed from: o0 */
    public void m11528o0() {
        DialogInterfaceC0131b.a aVar = new DialogInterfaceC0131b.a(this);
        aVar.m452f(R.drawable.ic_launcher);
        aVar.m459m("锁屏密码（请输入锁屏密码）");
        View inflate = getLayoutInflater().inflate(R.layout.unlock_password, (ViewGroup) null);
        aVar.m460n(inflate);
        aVar.m457k("确定", new DialogInterfaceOnClickListenerC1980d(inflate));
        aVar.m455i("取消", new DialogInterfaceOnClickListenerC1981e());
        aVar.m461o();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.btn_advices /* 2131296367 */:
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("HH:mm");
                Date parse = simpleDateFormat.parse(simpleDateFormat.format(new Date()));
                Date parse2 = simpleDateFormat.parse("09:30");
                Date parse3 = simpleDateFormat.parse("14:00");
                Date parse4 = simpleDateFormat.parse("15:00");
                Date parse5 = simpleDateFormat.parse("21:00");
                boolean m11523w0 = m11523w0(parse, parse2, parse3);
                boolean m11523w02 = m11523w0(parse, parse4, parse5);
                System.out.println("当前时间是否在时间段内: " + m11523w0);
                if (!m11523w0 && !m11523w02) {
                    Toast.makeText(this, "意见反馈时间段为每天09:30-14:00、15:00-21:00", 0).show();
                    break;
                } else {
                    startActivity(new Intent(this.f9440J, (Class<?>) AdviceActivity.class));
                    break;
                }
            case R.id.btn_modify_password /* 2131296400 */:
                m11527n0();
                break;
            case R.id.btn_modify_password2 /* 2131296401 */:
                m11528o0();
                break;
            case R.id.btn_update /* 2131296437 */:
                Log.d("AboutActivity_tag", "update start");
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
                            break;
                        } else {
                            C0475b.m2819p(this, strArr, 100);
                            break;
                        }
                    }
                } catch (Exception e6) {
                    Toast.makeText(this, "自动更新异常：" + e6.getMessage(), 0).show();
                    return;
                }
                break;
            case R.id.btn_wallpaper /* 2131296439 */:
                try {
                    m11525y0(Math.random() + "");
                    break;
                } catch (IOException | Exception unused) {
                    return;
                }
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ActionBar m312d0 = m312d0();
        if (m312d0 != null) {
            m312d0.mo270w("设置");
        }
        setContentView(R.layout.about);
        m11526z0();
        this.f9440J = this;
        this.f9441K = new C2291r0(this);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        if (this.f9438H.m12379e().booleanValue()) {
            ((ActivityManager) getApplicationContext().getSystemService("activity")).moveTaskToFront(getTaskId(), 0);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i6, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i6, strArr, iArr);
        if (100 == i6) {
            boolean z5 = false;
            for (int i7 : iArr) {
                if (i7 == -1) {
                    z5 = true;
                }
            }
            if (z5) {
                m11513A0();
            } else {
                new C2258b(this).m12258a();
            }
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
    }
}
