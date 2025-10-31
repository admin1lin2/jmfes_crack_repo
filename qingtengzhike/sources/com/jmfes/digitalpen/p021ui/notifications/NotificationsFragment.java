package com.jmfes.digitalpen.p021ui.notifications;

import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.provider.Settings;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.DialogInterfaceC0131b;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.C0475b;
import androidx.core.content.C0502a;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.C0976d0;
import androidx.lifecycle.InterfaceC0992n;
import androidx.lifecycle.LiveData;
import com.google.gson.C1906d;
import com.jmfes.digitalpen.AboutActivity;
import com.jmfes.digitalpen.C2258b;
import com.jmfes.digitalpen.C2261c0;
import com.jmfes.digitalpen.C2291r0;
import com.jmfes.digitalpen.C2294t;
import com.jmfes.digitalpen.MainActivity;
import com.jmfes.digitalpen.UserBean;
import com.jmfes.digitalpen.p021ui.dashboard.C2307a;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Objects;
import okhttp3.AbstractC3118z;
import okhttp3.C3075a0;
import okhttp3.C3115w;
import okhttp3.C3116x;
import okhttp3.C3117y;
import okhttp3.InterfaceC3081e;
import okhttp3.InterfaceC3082f;
import org.json.JSONException;
import org.json.JSONObject;
import p103o3.C3063e;
import p117q3.C3284a;

/* loaded from: classes.dex */
public class NotificationsFragment extends Fragment {

    /* renamed from: u0 */
    public static final C3115w f11156u0 = C3115w.m15887e("application/json; charset=utf-8");

    /* renamed from: g0 */
    private C3063e f11157g0;

    /* renamed from: h0 */
    private Button f11158h0;

    /* renamed from: i0 */
    private Button f11159i0;

    /* renamed from: j0 */
    private Button f11160j0;

    /* renamed from: k0 */
    private ProgressDialog f11161k0;

    /* renamed from: n0 */
    private Context f11164n0;

    /* renamed from: o0 */
    private C2291r0 f11165o0;

    /* renamed from: q0 */
    private String f11167q0;

    /* renamed from: r0 */
    private String f11168r0;

    /* renamed from: s0 */
    private WebView f11169s0;

    /* renamed from: t0 */
    DialogInterfaceC0131b f11170t0;

    /* renamed from: l0 */
    private C2294t f11162l0 = C2294t.m12374d();

    /* renamed from: m0 */
    final C3116x f11163m0 = new C3116x();

    /* renamed from: p0 */
    private Handler f11166p0 = new Handler();

    /* renamed from: com.jmfes.digitalpen.ui.notifications.NotificationsFragment$a */
    class ViewOnClickListenerC2323a implements View.OnClickListener {
        ViewOnClickListenerC2323a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NotificationsFragment.this.f11162l0.m12388n(Boolean.FALSE);
            NotificationsFragment.this.f11165o0.m12369a();
            NotificationsFragment.this.f11162l0.m12395v(new UserBean());
            NotificationsFragment.this.m4559C1(new Intent(NotificationsFragment.this.f11164n0, (Class<?>) MainActivity.class));
        }
    }

    /* renamed from: com.jmfes.digitalpen.ui.notifications.NotificationsFragment$b */
    class ViewOnClickListenerC2324b implements View.OnClickListener {
        ViewOnClickListenerC2324b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Log.d("NoteFrag_tag", "update start");
            try {
                if (Build.VERSION.SDK_INT >= 23) {
                    String[] strArr = {"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.ACCESS_WIFI_STATE", "android.permission.INTERNET"};
                    ArrayList arrayList = new ArrayList();
                    for (int i6 = 0; i6 < 4; i6++) {
                        if (C0502a.m2896a(NotificationsFragment.this.f11164n0, strArr[i6]) != 0) {
                            arrayList.add(strArr[i6]);
                        }
                    }
                    if (arrayList.size() <= 0) {
                        new C2258b(NotificationsFragment.this.f11164n0).m12258a();
                    } else {
                        C0475b.m2819p(NotificationsFragment.this.m4624i(), strArr, 100);
                    }
                }
            } catch (Exception e6) {
                Toast.makeText(NotificationsFragment.this.f11164n0, "自动更新异常：" + e6.getMessage(), 0).show();
            }
        }
    }

    /* renamed from: com.jmfes.digitalpen.ui.notifications.NotificationsFragment$c */
    class ViewOnClickListenerC2325c implements View.OnClickListener {
        ViewOnClickListenerC2325c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (NotificationsFragment.this.f11162l0.m12385k().getAccount().equals("22230078")) {
                C2294t.m12374d().m12389o(Boolean.FALSE);
                NotificationsFragment.this.m4559C1(new Intent("android.settings.SETTINGS"));
            } else {
                NotificationsFragment.this.m4559C1(new Intent(NotificationsFragment.this.f11164n0, (Class<?>) AboutActivity.class));
            }
        }
    }

    /* renamed from: com.jmfes.digitalpen.ui.notifications.NotificationsFragment$d */
    class RunnableC2326d implements Runnable {
        RunnableC2326d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                NotificationsFragment.this.m12447Q1();
            } catch (IOException unused) {
            }
        }
    }

    /* renamed from: com.jmfes.digitalpen.ui.notifications.NotificationsFragment$e */
    class C2327e implements InterfaceC3082f {

        /* renamed from: com.jmfes.digitalpen.ui.notifications.NotificationsFragment$e$a */
        class a implements Runnable {

            /* renamed from: c */
            final /* synthetic */ C3075a0 f11176c;

            /* renamed from: f */
            final /* synthetic */ Integer f11177f;

            a(C3075a0 c3075a0, Integer num) {
                this.f11176c = c3075a0;
                this.f11177f = num;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (200 == this.f11176c.m15387j() && 200 == this.f11177f.intValue()) {
                    WebView webView = NotificationsFragment.this.f11169s0;
                    NotificationsFragment notificationsFragment = NotificationsFragment.this;
                    webView.loadDataWithBaseURL(null, notificationsFragment.m12446P1(notificationsFragment.f11167q0), "text/html", "UTF-8", null);
                }
            }
        }

        C2327e() {
        }

        @Override // okhttp3.InterfaceC3082f
        /* renamed from: a */
        public void mo11529a(InterfaceC3081e interfaceC3081e, C3075a0 c3075a0) {
            try {
                String m15415l = c3075a0.m15383c().m15415l();
                Log.d("NoteFrag_tag", "getstudentReport: " + m15415l);
                JSONObject jSONObject = new JSONObject(m15415l);
                Integer num = (Integer) jSONObject.get("code");
                NotificationsFragment.this.f11167q0 = new JSONObject(jSONObject.get("data").toString()).get("reportDesc").toString();
                Log.d("NoteFrag_tag", "reportDescStr" + NotificationsFragment.this.f11167q0);
                FragmentActivity m4624i = NotificationsFragment.this.m4624i();
                if (m4624i != null) {
                    m4624i.runOnUiThread(new a(c3075a0, num));
                }
            } catch (JSONException unused) {
            }
        }

        @Override // okhttp3.InterfaceC3082f
        /* renamed from: b */
        public void mo11530b(InterfaceC3081e interfaceC3081e, IOException iOException) {
        }
    }

    /* renamed from: com.jmfes.digitalpen.ui.notifications.NotificationsFragment$f */
    class DialogInterfaceOnClickListenerC2328f implements DialogInterface.OnClickListener {
        DialogInterfaceOnClickListenerC2328f() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i6) {
            NotificationsFragment.this.m12445O1();
        }
    }

    /* renamed from: com.jmfes.digitalpen.ui.notifications.NotificationsFragment$g */
    class DialogInterfaceOnClickListenerC2329g implements DialogInterface.OnClickListener {
        DialogInterfaceOnClickListenerC2329g() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i6) {
            NotificationsFragment.this.m12445O1();
            NotificationsFragment.this.m4559C1(new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.parse("package:" + NotificationsFragment.this.m4624i().getPackageName())));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: O1 */
    public void m12445O1() {
        this.f11170t0.cancel();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: P1 */
    public String m12446P1(String str) {
        new DisplayMetrics();
        float f6 = m4579M().getDisplayMetrics().density;
        if (str == null) {
            str = "";
        }
        return "<html><head><meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0, user-scalable=no\"> <link rel=\"stylesheet\" href=\"https://www.jmfes.com/preview.css\"><style>  body{ margin:10px; word-break:break-all;width: 380px;  height:100%;}   span { white-space: break-spaces;  } video {  width: 100%; }  img{max-width: 80%;} table {  width: 100%;max-width:380px; } </style></head><body>" + str + "</body></html>";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Q1 */
    public void m12447Q1() {
        Log.i("NoteFrag_tag", "current thread is " + Thread.currentThread().getName());
        C1906d c1906d = new C1906d();
        UserBean m12385k = this.f11162l0.m12385k();
        HashMap hashMap = new HashMap();
        hashMap.put("account", m12385k.getAccount());
        hashMap.put("state", "unread");
        Log.d("NoteFrag_tag", "json: " + hashMap.toString());
        String m11022r = c1906d.m11022r(hashMap);
        Log.d("NoteFrag_tag", "formdata: " + m11022r);
        this.f11168r0 = this.f11162l0.m12384j();
        this.f11163m0.m15917u(new C3117y.a().m15971h("https://www.jmfes.com//api/getstudentReport").m15964a("Authorization", "bearer " + this.f11168r0).m15969f(AbstractC3118z.m15973c(m11022r, f11156u0)).m15965b()).mo15439f(new C2327e());
    }

    /* renamed from: R1 */
    private void m12448R1() {
        C3063e c3063e = this.f11157g0;
        this.f11169s0 = c3063e.f13229l;
        Button button = c3063e.f13220c;
        this.f11158h0 = button;
        button.setOnClickListener(new ViewOnClickListenerC2323a());
        Button button2 = this.f11157g0.f13222e;
        this.f11159i0 = button2;
        button2.setOnClickListener(new ViewOnClickListenerC2324b());
        Button button3 = this.f11157g0.f13221d;
        this.f11160j0 = button3;
        button3.setOnClickListener(new ViewOnClickListenerC2325c());
        UserBean m12385k = this.f11162l0.m12385k();
        C3063e c3063e2 = this.f11157g0;
        TextView textView = c3063e2.f13219b;
        TextView textView2 = c3063e2.f13228k;
        TextView textView3 = c3063e2.f13224g;
        TextView textView4 = c3063e2.f13227j;
        textView.setText(m12385k.getAccount());
        textView2.setText(m12385k.getNickname());
        textView3.setText(m12385k.getGrade() + m12385k.getClassname());
        textView4.setText(m12385k.getBlePenMac());
        this.f11161k0 = new ProgressDialog(this.f11164n0);
    }

    /* renamed from: S1 */
    private void m12449S1() {
        if (this.f11170t0 == null) {
            this.f11170t0 = new DialogInterfaceC0131b.a(this.f11164n0).m459m("提示信息").m454h("当前应用缺少必要权限，该功能暂时无法使用。如若需要，请单击【确定】按钮前往设置中心进行权限授权。").m457k("设置", new DialogInterfaceOnClickListenerC2329g()).m455i("取消", new DialogInterfaceOnClickListenerC2328f()).m447a();
        }
        this.f11170t0.show();
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: J0 */
    public void mo4574J0(int i6, String[] strArr, int[] iArr) {
        super.mo4574J0(i6, strArr, iArr);
        if (100 == i6) {
            boolean z5 = false;
            for (int i7 : iArr) {
                if (i7 == -1) {
                    z5 = true;
                }
            }
            if (z5) {
                m12449S1();
            } else {
                new C2258b(this.f11164n0).m12258a();
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: K0 */
    public void mo4576K0() {
        super.mo4576K0();
        C2294t.m12374d().m12389o(Boolean.TRUE);
        try {
            C2261c0.m12264a(this.f11162l0.m12385k().getAccount(), this.f11162l0.m12383i() + "|" + Settings.Secure.getString(this.f11164n0.getContentResolver(), "android_id"), "作业页面", "进入作业页面");
        } catch (Exception e6) {
            e6.printStackTrace();
        }
        m12450T1();
    }

    /* renamed from: T1 */
    public void m12450T1() {
        this.f11166p0.post(new RunnableC2326d());
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: t0 */
    public View mo4654t0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C3284a c3284a = (C3284a) new C0976d0(this).m5288a(C3284a.class);
        this.f11164n0 = m4645q();
        C3063e m15320c = C3063e.m15320c(layoutInflater, viewGroup, false);
        this.f11157g0 = m15320c;
        ConstraintLayout m15321b = m15320c.m15321b();
        TextView textView = this.f11157g0.f13230m;
        LiveData<String> m16570g = c3284a.m16570g();
        InterfaceC0992n m4598W = m4598W();
        Objects.requireNonNull(textView);
        m16570g.m5230e(m4598W, new C2307a(textView));
        m12448R1();
        this.f11165o0 = new C2291r0(this.f11164n0);
        return m15321b;
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: w0 */
    public void mo4662w0() {
        super.mo4662w0();
        this.f11157g0 = null;
    }
}
