package com.jmfes.digitalpen;

import android.R;
import android.app.ActivityManager;
import android.app.KeyguardManager;
import android.app.ProgressDialog;
import android.bluetooth.BluetoothAdapter;
import android.content.ComponentName;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.location.LocationManager;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.LinearInterpolator;
import android.widget.Button;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.DialogInterfaceC0131b;
import androidx.core.app.C0475b;
import androidx.core.content.C0502a;
import androidx.recyclerview.widget.AbstractC1128m;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.jmfes.digitalpen.C2269g0;
import com.tstudy.blepenlib.data.BleDevice;
import com.tstudy.blepenlib.exception.BleException;
import com.tstudy.blepenlib.utils.C2340a;
import com.tstudy.blepenlib.utils.C2343d;
import com.tstudy.blepenlib.utils.C2347h;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import p009b1.InterfaceC1339d;
import p009b1.InterfaceC1340e;
import p024d1.ViewOnClickListenerC2352b;
import p077k5.C2625c;
import p129s3.C3324b;
import p141u3.AbstractC3386e;
import p141u3.AbstractC3404w;
import p141u3.InterfaceC3382a0;
import p141u3.InterfaceC3383b;
import p141u3.InterfaceC3384c;
import p141u3.InterfaceC3390i;
import p141u3.InterfaceC3391j;
import p141u3.InterfaceC3392k;
import p141u3.InterfaceC3393l;
import p141u3.InterfaceC3394m;
import p141u3.InterfaceC3395n;
import p141u3.InterfaceC3396o;
import p141u3.InterfaceC3397p;
import p141u3.InterfaceC3398q;
import p141u3.InterfaceC3399r;
import p141u3.InterfaceC3400s;
import p141u3.InterfaceC3406y;
import p153w3.C3459b;
import p168z0.C3494a;
import p168z0.C3495b;

/* loaded from: classes.dex */
public class MainPenActivity extends AppCompatActivity implements View.OnClickListener {

    /* renamed from: C */
    private BleDevice f10188C;

    /* renamed from: E */
    private InterfaceC3399r f10190E;

    /* renamed from: F */
    private TextView f10191F;

    /* renamed from: G */
    private TextView f10192G;

    /* renamed from: H */
    private ImageView f10193H;

    /* renamed from: I */
    private Context f10194I;

    /* renamed from: J */
    private AbstractC3386e f10195J;

    /* renamed from: K */
    private ProgressDialog f10196K;

    /* renamed from: L */
    private ProgressDialog f10197L;

    /* renamed from: M */
    private String f10198M;

    /* renamed from: O */
    private Button f10200O;

    /* renamed from: P */
    private ImageView f10201P;

    /* renamed from: Q */
    private Animation f10202Q;

    /* renamed from: R */
    private C2269g0 f10203R;

    /* renamed from: S */
    private LinearLayout f10204S;

    /* renamed from: T */
    private FrameLayout f10205T;

    /* renamed from: U */
    private RelativeLayout f10206U;

    /* renamed from: V */
    private RecyclerView f10207V;

    /* renamed from: W */
    private InterfaceC3396o f10208W;

    /* renamed from: X */
    private InterfaceC3395n f10209X;

    /* renamed from: Y */
    private InterfaceC3392k f10210Y;

    /* renamed from: Z */
    private InterfaceC3382a0 f10211Z;

    /* renamed from: D */
    private SimpleDateFormat f10189D = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.CHINA);

    /* renamed from: N */
    private boolean f10199N = true;

    /* renamed from: a0 */
    KeyguardManager f10212a0 = null;

    /* renamed from: b0 */
    private KeyguardManager.KeyguardLock f10213b0 = null;

    /* renamed from: c0 */
    ArrayList<Integer> f10214c0 = new ArrayList<>();

    /* renamed from: d0 */
    ArrayList<Integer> f10215d0 = new ArrayList<>();

    /* renamed from: e0 */
    ArrayList<Integer> f10216e0 = new ArrayList<>();

    /* renamed from: com.jmfes.digitalpen.MainPenActivity$a */
    class ViewOnClickListenerC2118a implements View.OnClickListener {
        ViewOnClickListenerC2118a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            MainPenActivity.this.startActivity(new Intent(MainPenActivity.this, (Class<?>) DrawActivity.class));
        }
    }

    /* renamed from: com.jmfes.digitalpen.MainPenActivity$a0 */
    class ViewOnClickListenerC2119a0 implements View.OnClickListener {
        ViewOnClickListenerC2119a0() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C3324b.m16736a0().m16798W(MainPenActivity.this.f10210Y);
        }
    }

    /* renamed from: com.jmfes.digitalpen.MainPenActivity$b */
    class ViewOnClickListenerC2120b implements View.OnClickListener {
        ViewOnClickListenerC2120b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C3324b.m16736a0().m16818j0();
        }
    }

    /* renamed from: com.jmfes.digitalpen.MainPenActivity$b0 */
    class ViewOnClickListenerC2121b0 implements View.OnClickListener {
        ViewOnClickListenerC2121b0() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            MainPenActivity.this.m11814X0();
        }
    }

    /* renamed from: com.jmfes.digitalpen.MainPenActivity$c */
    class ViewOnClickListenerC2122c implements View.OnClickListener {
        ViewOnClickListenerC2122c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C3324b.m16736a0().m16802Y0(System.currentTimeMillis());
        }
    }

    /* renamed from: com.jmfes.digitalpen.MainPenActivity$c0 */
    class ViewOnClickListenerC2123c0 implements View.OnClickListener {
        ViewOnClickListenerC2123c0() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            MainPenActivity.this.m11820e1();
        }
    }

    /* renamed from: com.jmfes.digitalpen.MainPenActivity$d */
    class ViewOnClickListenerC2124d implements View.OnClickListener {
        ViewOnClickListenerC2124d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C3324b.m16736a0().m16815g0();
        }
    }

    /* renamed from: com.jmfes.digitalpen.MainPenActivity$d0 */
    class ViewOnClickListenerC2125d0 implements View.OnClickListener {

        /* renamed from: com.jmfes.digitalpen.MainPenActivity$d0$a */
        class a implements InterfaceC3383b {
            a() {
            }

            @Override // p141u3.InterfaceC3383b
            /* renamed from: a */
            public void mo11840a(String str) {
                C2347h.m12575a(str);
            }
        }

        ViewOnClickListenerC2125d0() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C3324b.m16736a0().m16808c0(new a());
        }
    }

    /* renamed from: com.jmfes.digitalpen.MainPenActivity$e */
    class ViewOnClickListenerC2126e implements View.OnClickListener {
        ViewOnClickListenerC2126e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C3324b.m16736a0().m16789R();
        }
    }

    /* renamed from: com.jmfes.digitalpen.MainPenActivity$e0 */
    class C2127e0 extends AbstractC3404w {
        C2127e0() {
        }

        @Override // p141u3.InterfaceC3405x
        /* renamed from: a */
        public void mo11841a(BleDevice bleDevice) {
            MainPenActivity.this.f10203R.m12313D(bleDevice);
            MainPenActivity.this.f10207V.m5976i1(0);
        }

        @Override // p141u3.InterfaceC3405x
        /* renamed from: b */
        public void mo11842b(boolean z5) {
            MainPenActivity.this.f10203R.m12315F();
            MainPenActivity.this.f10201P.startAnimation(MainPenActivity.this.f10202Q);
            MainPenActivity.this.f10201P.setVisibility(0);
            MainPenActivity.this.f10200O.setText(MainPenActivity.this.getString(R.string.stop_scan));
        }

        @Override // p141u3.AbstractC3404w
        /* renamed from: c */
        public void mo11843c(BleDevice bleDevice) {
            super.mo11843c(bleDevice);
        }

        @Override // p141u3.AbstractC3404w
        /* renamed from: d */
        public void mo11844d(List<BleDevice> list) {
            MainPenActivity.this.f10201P.clearAnimation();
            MainPenActivity.this.f10201P.setVisibility(4);
            MainPenActivity.this.f10200O.setText(MainPenActivity.this.getString(R.string.start_scan));
        }
    }

    /* renamed from: com.jmfes.digitalpen.MainPenActivity$f */
    class ViewOnClickListenerC2128f implements View.OnClickListener {

        /* renamed from: com.jmfes.digitalpen.MainPenActivity$f$a */
        class a implements InterfaceC3384c {

            /* renamed from: com.jmfes.digitalpen.MainPenActivity$f$a$a, reason: collision with other inner class name */
            class RunnableC3527a implements Runnable {

                /* renamed from: c */
                final /* synthetic */ String f10230c;

                RunnableC3527a(String str) {
                    this.f10230c = str;
                }

                @Override // java.lang.Runnable
                public void run() {
                    C2347h.m12576b(this.f10230c, 0);
                }
            }

            a() {
            }

            @Override // p141u3.InterfaceC3384c
            /* renamed from: a */
            public void mo11845a(int i6, String str, String str2) {
                MainPenActivity.this.f10198M = str;
                MainPenActivity.this.runOnUiThread(new RunnableC3527a(str2));
            }
        }

        ViewOnClickListenerC2128f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C3324b.m16736a0().m16787Q(true, new a());
        }
    }

    /* renamed from: com.jmfes.digitalpen.MainPenActivity$f0 */
    class DialogInterfaceOnClickListenerC2129f0 implements DialogInterface.OnClickListener {

        /* renamed from: com.jmfes.digitalpen.MainPenActivity$f0$a */
        class a implements InterfaceC3406y {

            /* renamed from: com.jmfes.digitalpen.MainPenActivity$f0$a$a, reason: collision with other inner class name */
            class RunnableC3528a implements Runnable {
                RunnableC3528a() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    C2347h.m12576b("开始升级版本", 0);
                }
            }

            /* renamed from: com.jmfes.digitalpen.MainPenActivity$f0$a$b */
            class b implements Runnable {

                /* renamed from: c */
                final /* synthetic */ int f10235c;

                b(int i6) {
                    this.f10235c = i6;
                }

                @Override // java.lang.Runnable
                public void run() {
                    MainPenActivity.this.m11817b1(false, this.f10235c);
                }
            }

            /* renamed from: com.jmfes.digitalpen.MainPenActivity$f0$a$c */
            class c implements Runnable {

                /* renamed from: c */
                final /* synthetic */ int f10237c;

                c(int i6) {
                    this.f10237c = i6;
                }

                @Override // java.lang.Runnable
                public void run() {
                    String str;
                    MainPenActivity.this.m11817b1(true, 100);
                    if (this.f10237c == 0) {
                        str = "版本升级成功,请重新进入程序使用";
                    } else {
                        str = this.f10237c + ",版本升级失败,请重新进入程序重新关开机再来一遍";
                    }
                    C2347h.m12576b(str, 1);
                }
            }

            a() {
            }

            @Override // p141u3.InterfaceC3406y
            /* renamed from: a */
            public void mo11846a(int i6, String str, int i7) {
                Log.d("MainPenActivity_tag", "onUpdating: " + str + "    %" + i7);
                MainPenActivity.this.runOnUiThread(new b(i7));
            }

            @Override // p141u3.InterfaceC3406y
            /* renamed from: b */
            public void mo11847b(int i6, String str) {
                Log.d("MainPenActivity_tag", "onUpdateFinished: " + i6);
                MainPenActivity.this.runOnUiThread(new c(i6));
            }

            @Override // p141u3.InterfaceC3406y
            /* renamed from: c */
            public void mo11848c() {
                Log.d("MainPenActivity_tag", "onUpdateStart: ");
                MainPenActivity.this.runOnUiThread(new RunnableC3528a());
            }
        }

        DialogInterfaceOnClickListenerC2129f0() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i6) {
            if (TextUtils.isEmpty(MainPenActivity.this.f10198M)) {
                C2347h.m12576b("请先检查有新版本再更新", 0);
            } else {
                C3324b.m16736a0().m16809c1(MainPenActivity.this.f10198M, new a());
            }
        }
    }

    /* renamed from: com.jmfes.digitalpen.MainPenActivity$g */
    class ViewOnClickListenerC2130g implements View.OnClickListener {
        ViewOnClickListenerC2130g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            MainPenActivity.this.m11824i1();
        }
    }

    /* renamed from: com.jmfes.digitalpen.MainPenActivity$g0 */
    class C2131g0 extends AbstractC3386e {
        C2131g0() {
        }

        @Override // p141u3.AbstractC3386e
        /* renamed from: c */
        public void mo11849c(BleDevice bleDevice, BleException bleException) {
            MainPenActivity.this.f10201P.clearAnimation();
            MainPenActivity.this.f10201P.setVisibility(4);
            MainPenActivity.this.f10200O.setText(MainPenActivity.this.getString(R.string.start_scan));
            MainPenActivity.this.f10196K.dismiss();
            C2347h.m12576b(MainPenActivity.this.getString(R.string.connect_fail) + bleException.toString(), 1);
        }

        @Override // p141u3.AbstractC3386e
        /* renamed from: d */
        public void mo11850d(BleDevice bleDevice) {
            MainPenActivity.this.f10188C = bleDevice;
            MainPenActivity.this.f10196K.dismiss();
            MainPenActivity.this.f10203R.m12312C(0, bleDevice);
            C3324b.m16736a0().m16780M0();
            C2294t.m12374d().m12387m(bleDevice);
        }

        @Override // p141u3.AbstractC3386e
        /* renamed from: e */
        public void mo11851e(boolean z5, BleDevice bleDevice) {
            MainPenActivity mainPenActivity;
            int i6;
            MainPenActivity.this.f10196K.dismiss();
            MainPenActivity.this.f10203R.m12318I(bleDevice);
            Log.d("MainPenActivity_tag", "isActiveDisConnected:" + z5 + "    onDisConnected: " + bleDevice.m12535p());
            if (z5) {
                mainPenActivity = MainPenActivity.this;
                i6 = R.string.active_disconnected;
            } else {
                mainPenActivity = MainPenActivity.this;
                i6 = R.string.disconnected;
            }
            C2347h.m12576b(mainPenActivity.getString(i6), 1);
            if (MainPenActivity.this.f10205T.getVisibility() == 0) {
                MainPenActivity.this.f10205T.setVisibility(8);
                MainPenActivity.this.f10204S.setVisibility(0);
            }
            MainPenActivity.this.f10203R.m12315F();
        }

        @Override // p141u3.AbstractC3386e
        /* renamed from: f */
        public void mo11852f() {
            MainPenActivity.this.f10196K.setMessage("正在连接蓝牙点阵笔:" + MainPenActivity.this.f10188C.m12535p());
            MainPenActivity.this.f10196K.show();
        }
    }

    /* renamed from: com.jmfes.digitalpen.MainPenActivity$h */
    class ViewOnClickListenerC2132h implements View.OnClickListener {
        ViewOnClickListenerC2132h() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            MainPenActivity.this.m11821f1();
        }
    }

    /* renamed from: com.jmfes.digitalpen.MainPenActivity$h0 */
    class DialogInterfaceOnClickListenerC2133h0 implements DialogInterface.OnClickListener {
        DialogInterfaceOnClickListenerC2133h0() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i6) {
        }
    }

    /* renamed from: com.jmfes.digitalpen.MainPenActivity$i */
    class ViewOnClickListenerC2134i implements View.OnClickListener {
        ViewOnClickListenerC2134i() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C3324b.m16736a0().m16820l0();
        }
    }

    /* renamed from: com.jmfes.digitalpen.MainPenActivity$i0 */
    class DialogInterfaceOnClickListenerC2135i0 implements DialogInterface.OnClickListener {

        /* renamed from: c */
        final /* synthetic */ EditText f10244c;

        /* renamed from: com.jmfes.digitalpen.MainPenActivity$i0$a */
        class a implements InterfaceC3397p {

            /* renamed from: a */
            final /* synthetic */ int f10246a;

            a(int i6) {
                this.f10246a = i6;
            }

            @Override // p141u3.InterfaceC3397p
            /* renamed from: a */
            public void mo11853a(int i6) {
                String str;
                if (i6 == 0) {
                    str = "设置关机时间成功！当前是" + this.f10246a + " minute";
                } else {
                    str = i6 == 1 ? "设置关机时间失败！" : "非法设置值！";
                }
                C2347h.m12576b(str, 1);
            }
        }

        DialogInterfaceOnClickListenerC2135i0(EditText editText) {
            this.f10244c = editText;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i6) {
            StringBuilder sb;
            String str;
            String obj = this.f10244c.getText().toString();
            if (TextUtils.isEmpty(obj)) {
                sb = new StringBuilder();
                str = "输入数字不能为空！";
            } else {
                int parseInt = Integer.parseInt(obj);
                if (parseInt >= 0 && parseInt <= 360) {
                    C3324b.m16736a0().m16804Z0(parseInt, new a(parseInt));
                    return;
                } else {
                    sb = new StringBuilder();
                    str = "请输入数字范围0-360！当前是";
                }
            }
            sb.append(str);
            sb.append(obj);
            C2347h.m12576b(sb.toString(), 1);
        }
    }

    /* renamed from: com.jmfes.digitalpen.MainPenActivity$j */
    class ViewOnClickListenerC2136j implements View.OnClickListener {
        ViewOnClickListenerC2136j() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            MainPenActivity.this.m11825j1();
        }
    }

    /* renamed from: com.jmfes.digitalpen.MainPenActivity$j0 */
    class DialogInterfaceOnClickListenerC2137j0 implements DialogInterface.OnClickListener {

        /* renamed from: c */
        final /* synthetic */ EditText f10249c;

        /* renamed from: f */
        final /* synthetic */ EditText f10250f;

        /* renamed from: g */
        final /* synthetic */ EditText f10251g;

        /* renamed from: h */
        final /* synthetic */ EditText f10252h;

        /* renamed from: i */
        final /* synthetic */ EditText f10253i;

        DialogInterfaceOnClickListenerC2137j0(EditText editText, EditText editText2, EditText editText3, EditText editText4, EditText editText5) {
            this.f10249c = editText;
            this.f10250f = editText2;
            this.f10251g = editText3;
            this.f10252h = editText4;
            this.f10253i = editText5;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i6) {
            String obj = this.f10249c.getText().toString();
            String obj2 = this.f10250f.getText().toString();
            String obj3 = this.f10251g.getText().toString();
            String obj4 = this.f10252h.getText().toString();
            String obj5 = this.f10253i.getText().toString();
            if (TextUtils.isEmpty(obj) && TextUtils.isEmpty(obj2) && TextUtils.isEmpty(obj3) && TextUtils.isEmpty(obj4) && TextUtils.isEmpty(obj5)) {
                C2347h.m12576b("不能所有输入数字都为空！", 1);
                return;
            }
            HashMap<Integer, Integer> hashMap = new HashMap<>();
            if (!TextUtils.isEmpty(obj)) {
                int parseInt = Integer.parseInt(obj);
                if (parseInt < 1 || parseInt > 10) {
                    C2347h.m12576b("请输入数字范围1-10！当前是" + parseInt, 1);
                } else {
                    hashMap.put(1, Integer.valueOf(parseInt));
                }
            }
            if (!TextUtils.isEmpty(obj2)) {
                int parseInt2 = Integer.parseInt(obj2);
                if (parseInt2 < 1 || parseInt2 > 10) {
                    C2347h.m12576b("请输入数字范围1-10！当前是" + parseInt2, 1);
                } else {
                    hashMap.put(2, Integer.valueOf(parseInt2));
                }
            }
            if (!TextUtils.isEmpty(obj3)) {
                int parseInt3 = Integer.parseInt(obj3);
                if (parseInt3 < 1 || parseInt3 > 10) {
                    C2347h.m12576b("请输入数字范围1-10！当前是" + parseInt3, 1);
                } else {
                    hashMap.put(3, Integer.valueOf(parseInt3));
                }
            }
            if (!TextUtils.isEmpty(obj4)) {
                int parseInt4 = Integer.parseInt(obj4);
                if (parseInt4 < 1 || parseInt4 > 10) {
                    C2347h.m12576b("请输入数字范围1-10！当前是" + parseInt4, 1);
                } else {
                    hashMap.put(4, Integer.valueOf(parseInt4));
                }
            }
            if (!TextUtils.isEmpty(obj5)) {
                int parseInt5 = Integer.parseInt(obj5);
                if (parseInt5 < 1 || parseInt5 > 10) {
                    C2347h.m12576b("请输入数字范围1-10！当前是" + parseInt5, 1);
                } else {
                    hashMap.put(5, Integer.valueOf(parseInt5));
                }
            }
            for (Map.Entry<Integer, Integer> entry : hashMap.entrySet()) {
                Log.d("MainPenActivity_tag", "onClick: " + entry.getKey());
                Log.d("MainPenActivity_tag", "onClick: " + entry.getValue());
            }
            C3324b.m16736a0().m16797V0(hashMap, MainPenActivity.this.f10209X);
        }
    }

    /* renamed from: com.jmfes.digitalpen.MainPenActivity$k */
    class C2138k implements InterfaceC3382a0 {
        C2138k() {
        }

        @Override // p141u3.InterfaceC3382a0
        /* renamed from: a */
        public void mo11854a(boolean z5) {
            C2347h.m12575a(z5 ? "笔USB插入" : "笔USB拔出");
        }
    }

    /* renamed from: com.jmfes.digitalpen.MainPenActivity$k0 */
    class DialogInterfaceOnClickListenerC2139k0 implements DialogInterface.OnClickListener {

        /* renamed from: c */
        final /* synthetic */ EditText f10256c;

        /* renamed from: f */
        final /* synthetic */ EditText f10257f;

        /* renamed from: g */
        final /* synthetic */ EditText f10258g;

        /* renamed from: h */
        final /* synthetic */ EditText f10259h;

        /* renamed from: i */
        final /* synthetic */ EditText f10260i;

        /* renamed from: j */
        final /* synthetic */ EditText f10261j;

        /* renamed from: k */
        final /* synthetic */ EditText f10262k;

        /* renamed from: l */
        final /* synthetic */ EditText f10263l;

        /* renamed from: m */
        final /* synthetic */ EditText f10264m;

        /* renamed from: n */
        final /* synthetic */ EditText f10265n;

        DialogInterfaceOnClickListenerC2139k0(EditText editText, EditText editText2, EditText editText3, EditText editText4, EditText editText5, EditText editText6, EditText editText7, EditText editText8, EditText editText9, EditText editText10) {
            this.f10256c = editText;
            this.f10257f = editText2;
            this.f10258g = editText3;
            this.f10259h = editText4;
            this.f10260i = editText5;
            this.f10261j = editText6;
            this.f10262k = editText7;
            this.f10263l = editText8;
            this.f10264m = editText9;
            this.f10265n = editText10;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i6) {
            String obj = this.f10256c.getText().toString();
            String obj2 = this.f10257f.getText().toString();
            String obj3 = this.f10258g.getText().toString();
            String obj4 = this.f10259h.getText().toString();
            String obj5 = this.f10260i.getText().toString();
            String obj6 = this.f10261j.getText().toString();
            String obj7 = this.f10262k.getText().toString();
            String obj8 = this.f10263l.getText().toString();
            String obj9 = this.f10264m.getText().toString();
            String obj10 = this.f10265n.getText().toString();
            if (TextUtils.isEmpty(obj) && TextUtils.isEmpty(obj2) && TextUtils.isEmpty(obj3) && TextUtils.isEmpty(obj4) && TextUtils.isEmpty(obj5)) {
                C2347h.m12576b("不能所有输入数字都为空！", 1);
                return;
            }
            ArrayList arrayList = new ArrayList();
            if (!TextUtils.isEmpty(obj) && !TextUtils.isEmpty(obj6)) {
                int parseInt = Integer.parseInt(obj);
                int parseInt2 = Integer.parseInt(obj6);
                if (parseInt < 1 || parseInt > 10) {
                    C2347h.m12576b("请输入数字范围1-10！当前是" + parseInt, 1);
                } else {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(1);
                    arrayList2.add(Integer.valueOf(parseInt));
                    arrayList2.add(Integer.valueOf(parseInt2));
                    arrayList.add(arrayList2);
                }
            }
            if (!TextUtils.isEmpty(obj2)) {
                int parseInt3 = Integer.parseInt(obj2);
                int parseInt4 = Integer.parseInt(obj7);
                if (parseInt3 < 1 || parseInt3 > 10) {
                    C2347h.m12576b("请输入数字范围1-10！当前是" + parseInt3, 1);
                } else {
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(2);
                    arrayList3.add(Integer.valueOf(parseInt3));
                    arrayList3.add(Integer.valueOf(parseInt4));
                    arrayList.add(arrayList3);
                }
            }
            if (!TextUtils.isEmpty(obj3)) {
                int parseInt5 = Integer.parseInt(obj3);
                int parseInt6 = Integer.parseInt(obj8);
                if (parseInt5 < 1 || parseInt5 > 10) {
                    C2347h.m12576b("请输入数字范围1-10！当前是" + parseInt5, 1);
                } else {
                    ArrayList arrayList4 = new ArrayList();
                    arrayList4.add(3);
                    arrayList4.add(Integer.valueOf(parseInt5));
                    arrayList4.add(Integer.valueOf(parseInt6));
                    arrayList.add(arrayList4);
                }
            }
            if (!TextUtils.isEmpty(obj4)) {
                int parseInt7 = Integer.parseInt(obj4);
                int parseInt8 = Integer.parseInt(obj9);
                if (parseInt7 < 1 || parseInt7 > 10) {
                    C2347h.m12576b("请输入数字范围1-10！当前是" + parseInt7, 1);
                } else {
                    ArrayList arrayList5 = new ArrayList();
                    arrayList5.add(4);
                    arrayList5.add(Integer.valueOf(parseInt7));
                    arrayList5.add(Integer.valueOf(parseInt8));
                    arrayList.add(arrayList5);
                }
            }
            if (!TextUtils.isEmpty(obj5)) {
                int parseInt9 = Integer.parseInt(obj5);
                int parseInt10 = Integer.parseInt(obj10);
                if (parseInt9 < 1 || parseInt9 > 10) {
                    C2347h.m12576b("请输入数字范围1-10！当前是" + parseInt9, 1);
                } else {
                    ArrayList arrayList6 = new ArrayList();
                    arrayList6.add(5);
                    arrayList6.add(Integer.valueOf(parseInt9));
                    arrayList6.add(Integer.valueOf(parseInt10));
                    arrayList.add(arrayList6);
                }
            }
            C3324b.m16736a0().m16799W0(arrayList, MainPenActivity.this.f10209X);
        }
    }

    /* renamed from: com.jmfes.digitalpen.MainPenActivity$l */
    class C2140l implements InterfaceC3399r {

        /* renamed from: com.jmfes.digitalpen.MainPenActivity$l$a */
        class a implements Runnable {

            /* renamed from: c */
            final /* synthetic */ int f10268c;

            /* renamed from: f */
            final /* synthetic */ int f10269f;

            /* renamed from: g */
            final /* synthetic */ int f10270g;

            a(int i6, int i7, int i8) {
                this.f10268c = i6;
                this.f10269f = i7;
                this.f10270g = i8;
            }

            @Override // java.lang.Runnable
            public void run() {
                MainPenActivity.this.f10191F.setText(this.f10268c + "%");
                MainPenActivity.this.f10192G.setText(this.f10269f + "%，已使用字节数:" + this.f10270g);
            }
        }

        /* renamed from: com.jmfes.digitalpen.MainPenActivity$l$b */
        class b implements Runnable {

            /* renamed from: c */
            final /* synthetic */ String f10272c;

            /* renamed from: f */
            final /* synthetic */ String f10273f;

            b(String str, String str2) {
                this.f10272c = str;
                this.f10273f = str2;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (TextUtils.isEmpty(this.f10272c)) {
                    return;
                }
                C2347h.m12576b(this.f10273f, 0);
            }
        }

        C2140l() {
        }

        @Override // p141u3.InterfaceC3399r
        /* renamed from: a */
        public void mo11855a(int i6, int i7) {
            String str;
            if (i6 != 0) {
                if (i6 == 1) {
                    str = "设备启动";
                } else if (i6 == 2) {
                    int i8 = (i7 & 128) >> 7;
                    int i9 = i7 & 127;
                    str = (i8 == 1 ? "充电中" : "未充电") + "，电量：" + i9;
                } else if (i6 == 3) {
                    str = "开始插入USB 充电";
                } else if (i6 == 4) {
                    C2340a.m12545a("handleActiveReport: 断开蓝牙连接");
                    str = "断开蓝牙原因：" + (i7 != 0 ? i7 != 1 ? i7 != 2 ? i7 != 3 ? i7 != 4 ? i7 != 5 ? "" : "超时触发关机将主动断开蓝牙连接" : "指令关机/app主动关机触发关机将主动断开蓝牙连接" : "电池电量过低时将主动断开蓝牙连接" : "USB拔出触发关机将主动断开蓝牙连接" : "触发复位将主动断开蓝牙" : "霍尔/长按按键触发关机将主动断开蓝牙连接");
                } else if (i6 == 5) {
                    str = "电池电量低警告：";
                } else if (i6 == 8) {
                    str = "存储空间警告：";
                } else if (i6 != 9) {
                    return;
                } else {
                    str = "不支持的指令：";
                }
            } else if (i7 == 1) {
                str = "设备boot模式";
            } else if (i7 == 2) {
                str = "设备APP模式";
            } else if (i7 == 3) {
                str = "需要验证密码才能使用实时模式";
            } else if (i7 != 4) {
                return;
            } else {
                str = "设备非密码校验模式";
            }
            C2347h.m12575a(str);
        }

        @Override // p141u3.InterfaceC3399r
        /* renamed from: b */
        public void mo11856b(C3459b c3459b) {
            C2625c.m13927c().m13940k(c3459b);
        }

        @Override // p141u3.InterfaceC3399r
        /* renamed from: c */
        public void mo11857c(String str, String str2, String str3) {
            MainPenActivity.this.runOnUiThread(new b(str2, "hardVersion：" + str + "  softVersion:" + str2 + "   syncNum:" + str3));
        }

        @Override // p141u3.InterfaceC3399r
        /* renamed from: d */
        public void mo11858d(int i6, long j6) {
            String str;
            if (i6 == 1) {
                long currentTimeMillis = System.currentTimeMillis();
                if (Math.abs(j6 - currentTimeMillis) > 60000) {
                    C3324b.m16736a0().m16802Y0(currentTimeMillis);
                }
                str = MainPenActivity.this.f10189D.format(new Date(j6));
            } else {
                if (i6 != 2) {
                    return;
                }
                Log.d("MainPenActivity_tag", "onPenTimeOrPenOffTime: " + j6);
                str = "关机时间：" + j6 + " minute";
            }
            C2347h.m12576b(str, 0);
        }

        @Override // p141u3.InterfaceC3399r
        /* renamed from: e */
        public void mo11859e() {
            Log.d("MainPenActivity_tag", "onEndReceiveOfflineData: 结束接收离线数据");
        }

        @Override // p141u3.InterfaceC3399r
        /* renamed from: f */
        public void mo11860f(int i6, int i7, int i8) {
            Log.d("MainPenActivity_tag", "batteryPercent: " + i6 + "%");
            MainPenActivity.this.runOnUiThread(new a(i6, i7, i8));
        }

        @Override // p141u3.InterfaceC3399r
        /* renamed from: g */
        public void mo11861g(int i6, int i7, int i8, int i9) {
            C2625c.m13927c().m13940k(new C2284o(i6, i7, i8, i9));
        }

        @Override // p141u3.InterfaceC3399r
        /* renamed from: h */
        public void mo11862h(int i6, int i7) {
            C2347h.m12576b("总flash:" + i6 + "  已使用flash:" + i7, 0);
        }

        @Override // p141u3.InterfaceC3399r
        /* renamed from: i */
        public void mo11863i() {
            Log.d("MainPenActivity_tag", "onStartReceiveOfflineData: 开始接收离线数据");
        }
    }

    /* renamed from: com.jmfes.digitalpen.MainPenActivity$l0 */
    class DialogInterfaceOnClickListenerC2141l0 implements DialogInterface.OnClickListener {

        /* renamed from: c */
        final /* synthetic */ EditText f10275c;

        /* renamed from: f */
        final /* synthetic */ InterfaceC3390i f10276f;

        DialogInterfaceOnClickListenerC2141l0(EditText editText, InterfaceC3390i interfaceC3390i) {
            this.f10275c = editText;
            this.f10276f = interfaceC3390i;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i6) {
            StringBuilder sb;
            String str;
            String obj = this.f10275c.getText().toString();
            if (TextUtils.isEmpty(obj)) {
                sb = new StringBuilder();
                str = "输入数字不能为空！";
            } else {
                int parseInt = Integer.parseInt(obj);
                if (parseInt >= -1 && parseInt <= 8) {
                    C3324b.m16736a0().m16792S0(parseInt, this.f10276f);
                    return;
                } else {
                    sb = new StringBuilder();
                    str = "请输入数字范围【-1-8】，当前是";
                }
            }
            sb.append(str);
            sb.append(obj);
            C2347h.m12576b(sb.toString(), 1);
        }
    }

    /* renamed from: com.jmfes.digitalpen.MainPenActivity$m */
    class ViewOnClickListenerC2142m implements View.OnClickListener {
        ViewOnClickListenerC2142m() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            MainPenActivity.this.m11811U0();
        }
    }

    /* renamed from: com.jmfes.digitalpen.MainPenActivity$m0 */
    class DialogInterfaceOnClickListenerC2143m0 implements DialogInterface.OnClickListener {

        /* renamed from: c */
        final /* synthetic */ EditText f10279c;

        /* renamed from: com.jmfes.digitalpen.MainPenActivity$m0$a */
        class a implements InterfaceC3400s {
            a() {
            }

            @Override // p141u3.InterfaceC3400s
            /* renamed from: a */
            public void mo11864a(int i6, String str) {
                Log.d("MainPenActivity_tag", "onVerifyPassword:" + str);
                C2347h.m12576b("onVerifyPassword：" + str, 1);
            }
        }

        DialogInterfaceOnClickListenerC2143m0(EditText editText) {
            this.f10279c = editText;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i6) {
            String obj = this.f10279c.getText().toString();
            if (TextUtils.isEmpty(obj)) {
                C2347h.m12576b("输入密码不能为空！" + obj, 1);
                return;
            }
            Log.d("MainPenActivity_tag", "verifyPassword: " + obj);
            C3324b.m16736a0().m16811d1(C3324b.m16736a0().m16796V(obj), new a());
        }
    }

    /* renamed from: com.jmfes.digitalpen.MainPenActivity$n */
    class ViewOnClickListenerC2144n implements View.OnClickListener {

        /* renamed from: com.jmfes.digitalpen.MainPenActivity$n$a */
        class a implements InterfaceC3398q {
            a() {
            }

            @Override // p141u3.InterfaceC3398q
            /* renamed from: a */
            public void mo11865a(int i6, String str) {
                Log.d("MainPenActivity_tag", "onResetPassword:" + str);
                C2347h.m12576b("onResetPassword：" + str, 1);
            }
        }

        ViewOnClickListenerC2144n() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C3324b.m16736a0().m16784O0(new a());
        }
    }

    /* renamed from: com.jmfes.digitalpen.MainPenActivity$n0 */
    class DialogInterfaceOnClickListenerC2145n0 implements DialogInterface.OnClickListener {

        /* renamed from: c */
        final /* synthetic */ EditText f10284c;

        DialogInterfaceOnClickListenerC2145n0(EditText editText) {
            this.f10284c = editText;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i6) {
            String obj = this.f10284c.getText().toString();
            if (TextUtils.isEmpty(obj)) {
                C2347h.m12576b("输入笔名不能为空！" + obj, 1);
                return;
            }
            Log.d("MainPenActivity_tag", "changeName: " + obj);
            C3324b.m16736a0().m16800X0(obj, MainPenActivity.this.f10208W);
        }
    }

    /* renamed from: com.jmfes.digitalpen.MainPenActivity$o */
    class ViewOnClickListenerC2146o implements View.OnClickListener {

        /* renamed from: com.jmfes.digitalpen.MainPenActivity$o$a */
        class a implements InterfaceC3393l {
            a() {
            }

            @Override // p141u3.InterfaceC3393l
            /* renamed from: a */
            public void mo11866a(int i6, String str) {
                Log.d("MainPenActivity_tag", "onPenCooordMode: " + str);
                C2347h.m12576b(str, 0);
            }
        }

        ViewOnClickListenerC2146o() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C3324b.m16736a0().m16810d0(new a());
        }
    }

    /* renamed from: com.jmfes.digitalpen.MainPenActivity$o0 */
    class DialogInterfaceOnClickListenerC2147o0 implements DialogInterface.OnClickListener {

        /* renamed from: c */
        final /* synthetic */ EditText f10288c;

        /* renamed from: f */
        final /* synthetic */ EditText f10289f;

        /* renamed from: com.jmfes.digitalpen.MainPenActivity$o0$a */
        class a implements InterfaceC3391j {
            a() {
            }

            @Override // p141u3.InterfaceC3391j
            /* renamed from: a */
            public void mo11867a(int i6, String str) {
                Log.d("MainPenActivity_tag", "onChangePassword:" + str);
                C2347h.m12576b("onChangePassword：" + str, 1);
            }
        }

        DialogInterfaceOnClickListenerC2147o0(EditText editText, EditText editText2) {
            this.f10288c = editText;
            this.f10289f = editText2;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i6) {
            String str;
            String obj = this.f10288c.getText().toString();
            String obj2 = this.f10289f.getText().toString();
            if (TextUtils.isEmpty(obj) || TextUtils.isEmpty(obj2)) {
                str = "输入密码不能为空！";
            } else {
                if (obj.equals(obj2)) {
                    Log.d("MainPenActivity_tag", "changePassword: newPassword: " + obj);
                    Log.d("MainPenActivity_tag", "changePassword: newPassword2: " + obj2);
                    C3324b.m16736a0().m16785P(C3324b.m16736a0().m16796V(obj), new a());
                    return;
                }
                str = "输入的两遍新密码不一致！";
            }
            C2347h.m12576b(str, 1);
        }
    }

    /* renamed from: com.jmfes.digitalpen.MainPenActivity$p */
    class C2148p implements InterfaceC3390i {
        C2148p() {
        }

        @Override // p141u3.InterfaceC3390i
        /* renamed from: a */
        public void mo11868a(int i6) {
            Log.d("MainPenActivity_tag", "onPenBuzzerChange: " + i6);
            C2347h.m12576b(i6 == 0 ? "设置成功" : "设置失败", 0);
        }

        @Override // p141u3.InterfaceC3390i
        /* renamed from: b */
        public void mo11869b(boolean z5) {
            Log.d("MainPenActivity_tag", "onPenBuzzer: " + z5);
            C2347h.m12576b(z5 ? "蜂鸣器开" : "蜂鸣器关", 0);
        }
    }

    /* renamed from: com.jmfes.digitalpen.MainPenActivity$p0 */
    class C2149p0 implements InterfaceC1340e {

        /* renamed from: com.jmfes.digitalpen.MainPenActivity$p0$a */
        class a implements InterfaceC1339d {

            /* renamed from: a */
            final /* synthetic */ List f10294a;

            /* renamed from: b */
            final /* synthetic */ Date f10295b;

            a(List list, Date date) {
                this.f10294a = list;
                this.f10295b = date;
            }

            @Override // p009b1.InterfaceC1339d
            /* renamed from: a */
            public void mo7451a(int i6, int i7, int i8, View view) {
                ((Integer) this.f10294a.get(i6)).toString();
                C3324b.m16736a0().m16821m0(this.f10295b.getTime(), ((Integer) this.f10294a.get(i6)).intValue(), MainPenActivity.this.f10210Y);
            }
        }

        C2149p0() {
        }

        @Override // p009b1.InterfaceC1340e
        /* renamed from: a */
        public void mo7452a(Date date, View view) {
            ArrayList arrayList = new ArrayList();
            for (int i6 = 1; i6 <= 255; i6++) {
                arrayList.add(Integer.valueOf(i6));
            }
            ViewOnClickListenerC2352b m17288a = new C3494a(MainPenActivity.this, new a(arrayList, date)).m17292e("请选择持续天数").m17289b(16).m17291d(18).m17288a();
            m17288a.m12665z(arrayList, null);
            m17288a.m12660u();
        }
    }

    /* renamed from: com.jmfes.digitalpen.MainPenActivity$q */
    class ViewOnClickListenerC2150q implements View.OnClickListener {

        /* renamed from: c */
        final /* synthetic */ InterfaceC3390i f10297c;

        ViewOnClickListenerC2150q(InterfaceC3390i interfaceC3390i) {
            this.f10297c = interfaceC3390i;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            MainPenActivity.this.m11818c1(this.f10297c);
        }
    }

    /* renamed from: com.jmfes.digitalpen.MainPenActivity$q0 */
    class C2151q0 implements InterfaceC3396o {
        C2151q0() {
        }

        @Override // p141u3.InterfaceC3396o
        /* renamed from: a */
        public void mo11870a(int i6, String str) {
            C2347h.m12576b((i6 == 0 ? "获取名称" : "设置名称") + "  name:" + str, 0);
        }
    }

    /* renamed from: com.jmfes.digitalpen.MainPenActivity$r */
    class ViewOnClickListenerC2152r implements View.OnClickListener {

        /* renamed from: c */
        final /* synthetic */ InterfaceC3390i f10300c;

        ViewOnClickListenerC2152r(InterfaceC3390i interfaceC3390i) {
            this.f10300c = interfaceC3390i;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C3324b.m16736a0().m16806b0(this.f10300c);
        }
    }

    /* renamed from: com.jmfes.digitalpen.MainPenActivity$r0 */
    class C2153r0 implements InterfaceC3395n {
        C2153r0() {
        }

        @Override // p141u3.InterfaceC3395n
        /* renamed from: a */
        public void mo11871a(int i6, String str) {
            C2347h.m12576b("设置灯光 :" + str, 0);
        }

        @Override // p141u3.InterfaceC3395n
        /* renamed from: b */
        public void mo11872b(LinkedHashMap<Integer, Integer> linkedHashMap) {
            StringBuilder sb = new StringBuilder();
            for (Map.Entry<Integer, Integer> entry : linkedHashMap.entrySet()) {
                String m12562c = C2343d.m12562c(entry.getKey().intValue());
                String m12561b = C2343d.m12561b(entry.getValue().intValue());
                sb.append(m12562c);
                sb.append(":");
                sb.append(m12561b);
                sb.append(";\n");
            }
            MainPenActivity.this.m11822g1(sb.toString());
        }
    }

    /* renamed from: com.jmfes.digitalpen.MainPenActivity$s */
    class C2154s implements InterfaceC3394m {
        C2154s() {
        }

        @Override // p141u3.InterfaceC3394m
        /* renamed from: a */
        public void mo11873a(int i6) {
            Log.d("MainPenActivity_tag", "onPenFrequencyChange: " + i6);
            C2347h.m12576b(i6 == 0 ? "设置成功" : "设置失败", 0);
        }

        @Override // p141u3.InterfaceC3394m
        /* renamed from: b */
        public void mo11874b(int i6) {
            Log.d("MainPenActivity_tag", "onPenFrequency: " + i6);
            C2347h.m12576b(i6 + "", 0);
        }
    }

    /* renamed from: com.jmfes.digitalpen.MainPenActivity$s0 */
    class C2155s0 implements InterfaceC3392k {

        /* renamed from: com.jmfes.digitalpen.MainPenActivity$s0$a */
        class a implements InterfaceC1339d {

            /* renamed from: a */
            final /* synthetic */ ArrayList f10305a;

            a(ArrayList arrayList) {
                this.f10305a = arrayList;
            }

            @Override // p009b1.InterfaceC1339d
            /* renamed from: a */
            public void mo7451a(int i6, int i7, int i8, View view) {
                if (this.f10305a.size() == 0) {
                    return;
                }
                ((String) this.f10305a.get(i6)).toString();
            }
        }

        C2155s0() {
        }

        @Override // p141u3.InterfaceC3392k
        /* renamed from: a */
        public void mo11875a(LinkedHashMap<Long, Long> linkedHashMap) {
            ArrayList arrayList = new ArrayList();
            for (Map.Entry<Long, Long> entry : linkedHashMap.entrySet()) {
                arrayList.add(MainPenActivity.this.f10189D.format(Long.valueOf(entry.getKey().longValue() * 1000)) + " : " + entry.getValue());
            }
            ViewOnClickListenerC2352b m17288a = new C3494a(MainPenActivity.this, new a(arrayList)).m17290c(true).m17289b(16).m17291d(18).m17288a();
            m17288a.m12663A(arrayList, null, null);
            m17288a.m12660u();
        }
    }

    /* renamed from: com.jmfes.digitalpen.MainPenActivity$t */
    class ViewOnClickListenerC2156t implements View.OnClickListener {

        /* renamed from: c */
        final /* synthetic */ InterfaceC3394m f10307c;

        ViewOnClickListenerC2156t(InterfaceC3394m interfaceC3394m) {
            this.f10307c = interfaceC3394m;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            MainPenActivity.this.f10199N = !r3.f10199N;
            C3324b.m16736a0().m16794T0(MainPenActivity.this.f10199N, this.f10307c);
        }
    }

    /* renamed from: com.jmfes.digitalpen.MainPenActivity$t0 */
    class ViewOnClickListenerC2157t0 implements View.OnClickListener {
        ViewOnClickListenerC2157t0() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            MainPenActivity.this.startActivityForResult(new Intent("android.settings.LOCATION_SOURCE_SETTINGS"), 1);
        }
    }

    /* renamed from: com.jmfes.digitalpen.MainPenActivity$u */
    class ViewOnClickListenerC2158u implements View.OnClickListener {

        /* renamed from: c */
        final /* synthetic */ InterfaceC3394m f10310c;

        ViewOnClickListenerC2158u(InterfaceC3394m interfaceC3394m) {
            this.f10310c = interfaceC3394m;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C3324b.m16736a0().m16814f0(this.f10310c);
        }
    }

    /* renamed from: com.jmfes.digitalpen.MainPenActivity$u0 */
    class C2159u0 implements C2269g0.e {
        C2159u0() {
        }

        @Override // com.jmfes.digitalpen.C2269g0.e
        /* renamed from: a */
        public void mo11876a(BleDevice bleDevice) {
            if (C3324b.m16736a0().m16776I0(bleDevice)) {
                return;
            }
            C3324b.m16736a0().m16783O();
            MainPenActivity.this.m11813W0(bleDevice);
        }

        @Override // com.jmfes.digitalpen.C2269g0.e
        /* renamed from: b */
        public void mo11877b(BleDevice bleDevice) {
            if (MainPenActivity.this.f10204S.getVisibility() == 0) {
                MainPenActivity.this.f10204S.setVisibility(8);
                MainPenActivity.this.f10205T.setVisibility(0);
            }
        }

        @Override // com.jmfes.digitalpen.C2269g0.e
        /* renamed from: c */
        public void mo11878c(BleDevice bleDevice) {
            if (C3324b.m16736a0().m16776I0(bleDevice)) {
                C3324b.m16736a0().m16793T(bleDevice);
                MainPenActivity.this.f10203R.m12315F();
            }
        }
    }

    /* renamed from: com.jmfes.digitalpen.MainPenActivity$v */
    class ViewOnClickListenerC2160v implements View.OnClickListener {
        ViewOnClickListenerC2160v() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C3324b.m16736a0().m16812e0();
        }
    }

    /* renamed from: com.jmfes.digitalpen.MainPenActivity$v0 */
    class ViewOnClickListenerC2161v0 implements View.OnClickListener {
        ViewOnClickListenerC2161v0() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C3324b.m16736a0().m16778K0();
        }
    }

    /* renamed from: com.jmfes.digitalpen.MainPenActivity$w */
    class ViewOnClickListenerC2162w implements View.OnClickListener {
        ViewOnClickListenerC2162w() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C3324b.m16736a0().m16817i0(MainPenActivity.this.f10208W);
        }
    }

    /* renamed from: com.jmfes.digitalpen.MainPenActivity$x */
    class ViewOnClickListenerC2163x implements View.OnClickListener {
        ViewOnClickListenerC2163x() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            MainPenActivity.this.m11810T0();
        }
    }

    /* renamed from: com.jmfes.digitalpen.MainPenActivity$y */
    class ViewOnClickListenerC2164y implements View.OnClickListener {
        ViewOnClickListenerC2164y() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C3324b.m16736a0().m16816h0(MainPenActivity.this.f10209X);
        }
    }

    /* renamed from: com.jmfes.digitalpen.MainPenActivity$z */
    class ViewOnClickListenerC2165z implements View.OnClickListener {
        ViewOnClickListenerC2165z() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            MainPenActivity.this.m11819d1();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: T0 */
    public void m11810T0() {
        EditText editText = new EditText(this);
        editText.setInputType(1);
        editText.setHint("限制24长度的字符");
        new DialogInterfaceC0131b.a(this).m459m("请输入笔名称").m452f(R.drawable.ic_dialog_alert).m460n(editText).m457k("确定", new DialogInterfaceOnClickListenerC2145n0(editText)).m455i("取消", null).m461o();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: U0 */
    public void m11811U0() {
        EditText editText = new EditText(this);
        EditText editText2 = new EditText(this);
        editText.setInputType(3);
        editText.setHint("请输入笔新密码");
        editText2.setInputType(3);
        editText2.setHint("请再输入笔新密码");
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(1);
        linearLayout.addView(editText);
        linearLayout.addView(editText2);
        new DialogInterfaceC0131b.a(this).m459m("请输入笔原始密码和两遍新密码").m452f(R.drawable.ic_dialog_alert).m460n(linearLayout).m457k("确定", new DialogInterfaceOnClickListenerC2147o0(editText, editText2)).m455i("取消", null).m461o();
    }

    /* renamed from: V0 */
    private void m11812V0() {
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 23) {
            if (i6 >= 31) {
                if (C0502a.m2896a(this, "android.permission.BLUETOOTH_SCAN") != 0 || C0502a.m2896a(this, "android.permission.BLUETOOTH_CONNECT") != 0) {
                    if (C0475b.m2821r(this, "android.permission.BLUETOOTH_SCAN")) {
                        C2347h.m12576b("自Android 6.0开始需要打开位置权限才可以搜索到Ble设备", 1);
                    }
                    C0475b.m2819p(this, new String[]{"android.permission.BLUETOOTH_SCAN", "android.permission.BLUETOOTH_CONNECT"}, 3);
                    return;
                }
            } else if (i6 >= 28) {
                if (C0502a.m2896a(this, "android.permission.ACCESS_FINE_LOCATION") != 0) {
                    if (C0475b.m2821r(this, "android.permission.ACCESS_FINE_LOCATION")) {
                        C2347h.m12576b("自Android 6.0开始需要打开位置权限才可以搜索到Ble设备", 1);
                    }
                    C0475b.m2819p(this, new String[]{"android.permission.ACCESS_FINE_LOCATION"}, 2);
                    return;
                }
            } else if (C0502a.m2896a(this, "android.permission.ACCESS_FINE_LOCATION") != 0 || C0502a.m2896a(this, "android.permission.ACCESS_COARSE_LOCATION") != 0) {
                if (C0475b.m2821r(this, "android.permission.ACCESS_COARSE_LOCATION")) {
                    C2347h.m12576b("自Android 6.0开始需要打开位置权限才可以搜索到Ble设备", 1);
                }
                C0475b.m2819p(this, new String[]{"android.permission.ACCESS_FINE_LOCATION"}, 2);
                return;
            }
        }
        m11823h1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: W0 */
    public void m11813W0(BleDevice bleDevice) {
        if (this.f10188C != null) {
            C3324b.m16736a0().m16793T(this.f10188C);
        }
        this.f10188C = bleDevice;
        C3324b.m16736a0().m16791S(bleDevice, this.f10195J, this.f10190E);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: X0 */
    public void m11814X0() {
        Calendar calendar = Calendar.getInstance();
        calendar.add(5, -1);
        Calendar calendar2 = Calendar.getInstance();
        calendar2.add(1, -1);
        Calendar calendar3 = Calendar.getInstance();
        calendar2.set(2020, 0, 0);
        new C3495b(this, new C2149p0()).m17307o(new boolean[]{true, true, true, true, true, true}).m17297e(16).m17305m(18).m17306n("请选择起始日期时间").m17300h(true).m17304l(-16777216).m17302j(-16776961).m17296d(-16776961).m17303k(-1118482).m17295c(-1052689).m17298f(calendar).m17301i(calendar2, calendar3).m17299g("年", "月", "日", "时", "分", "秒").m17294b(false).m17293a().m12660u();
    }

    /* renamed from: Z0 */
    private void m11815Z0() {
        this.f10211Z = new C2138k();
        this.f10190E = new C2140l();
        this.f10195J = new C2131g0();
        this.f10208W = new C2151q0();
        this.f10209X = new C2153r0();
        this.f10210Y = new C2155s0();
    }

    /* renamed from: a1 */
    private void m11816a1() {
        RelativeLayout relativeLayout = (RelativeLayout) findViewById(R.id.ly_location_warn);
        this.f10206U = relativeLayout;
        relativeLayout.setOnClickListener(new ViewOnClickListenerC2157t0());
        this.f10204S = (LinearLayout) findViewById(R.id.layout_scan);
        this.f10205T = (FrameLayout) findViewById(R.id.layout_debugging);
        Button button = (Button) findViewById(R.id.btn_scan);
        this.f10200O = button;
        button.setText(getString(R.string.start_scan));
        this.f10200O.setOnClickListener(this);
        this.f10201P = (ImageView) findViewById(R.id.img_loading);
        Animation loadAnimation = AnimationUtils.loadAnimation(this, R.anim.rotate);
        this.f10202Q = loadAnimation;
        loadAnimation.setInterpolator(new LinearInterpolator());
        this.f10196K = new ProgressDialog(this);
        C2269g0 c2269g0 = new C2269g0();
        this.f10203R = c2269g0;
        c2269g0.m12319J(new C2159u0());
        this.f10207V = (RecyclerView) findViewById(R.id.list_device);
        this.f10207V.setLayoutManager(new LinearLayoutManager(this, 1, false));
        this.f10207V.setAdapter(this.f10203R);
        RecyclerView.AbstractC1096l itemAnimator = this.f10207V.getItemAnimator();
        if (itemAnimator != null) {
            itemAnimator.m6150v(0L);
            itemAnimator.m6151w(10L);
            itemAnimator.m6153y(10L);
            itemAnimator.m6154z(10L);
            ((AbstractC1128m) itemAnimator).m6647U(false);
        }
        this.f10191F = (TextView) findViewById(R.id.txt_battery);
        this.f10192G = (TextView) findViewById(R.id.txt_memory);
        this.f10193H = (ImageView) findViewById(R.id.img_hold);
        ((Button) findViewById(R.id.btn_read_memory_cache)).setOnClickListener(new ViewOnClickListenerC2161v0());
        ((Button) findViewById(R.id.enter_draw)).setOnClickListener(new ViewOnClickListenerC2118a());
        ((Button) findViewById(R.id.btn_close_stream)).setOnClickListener(new ViewOnClickListenerC2120b());
        ((Button) findViewById(R.id.btn_disconnect_ble)).setOnClickListener(new ViewOnClickListenerC2122c());
        ((Button) findViewById(R.id.btn_pen_info)).setOnClickListener(new ViewOnClickListenerC2124d());
        ((Button) findViewById(R.id.btn_delete_memory_cache)).setOnClickListener(new ViewOnClickListenerC2126e());
        ((Button) findViewById(R.id.btn_check_updata)).setOnClickListener(new ViewOnClickListenerC2128f());
        ((Button) findViewById(R.id.btn_updata)).setOnClickListener(new ViewOnClickListenerC2130g());
        ((Button) findViewById(R.id.btn_set_off_time)).setOnClickListener(new ViewOnClickListenerC2132h());
        ((Button) findViewById(R.id.btn_get_off_time)).setOnClickListener(new ViewOnClickListenerC2134i());
        ((Button) findViewById(R.id.btn_verify_password)).setOnClickListener(new ViewOnClickListenerC2136j());
        ((Button) findViewById(R.id.btn_change_password)).setOnClickListener(new ViewOnClickListenerC2142m());
        ((Button) findViewById(R.id.btn_reset_password)).setOnClickListener(new ViewOnClickListenerC2144n());
        ((Button) findViewById(R.id.btn_get_coord_mode)).setOnClickListener(new ViewOnClickListenerC2146o());
        Button button2 = (Button) findViewById(R.id.btn_set_buzzer);
        C2148p c2148p = new C2148p();
        button2.setOnClickListener(new ViewOnClickListenerC2150q(c2148p));
        ((Button) findViewById(R.id.btn_get_buzzer)).setOnClickListener(new ViewOnClickListenerC2152r(c2148p));
        Button button3 = (Button) findViewById(R.id.btn_set_frequency);
        C2154s c2154s = new C2154s();
        button3.setOnClickListener(new ViewOnClickListenerC2156t(c2154s));
        ((Button) findViewById(R.id.btn_get_frequency)).setOnClickListener(new ViewOnClickListenerC2158u(c2154s));
        ((Button) findViewById(R.id.btn_get_flash)).setOnClickListener(new ViewOnClickListenerC2160v());
        ((Button) findViewById(R.id.btn_get_name)).setOnClickListener(new ViewOnClickListenerC2162w());
        ((Button) findViewById(R.id.btn_set_name)).setOnClickListener(new ViewOnClickListenerC2163x());
        ((Button) findViewById(R.id.btn_get_lamp)).setOnClickListener(new ViewOnClickListenerC2164y());
        ((Button) findViewById(R.id.btn_set_lamp)).setOnClickListener(new ViewOnClickListenerC2165z());
        ((Button) findViewById(R.id.btn_get_coord_all_distribution)).setOnClickListener(new ViewOnClickListenerC2119a0());
        ((Button) findViewById(R.id.btn_get_coord_distribution_form)).setOnClickListener(new ViewOnClickListenerC2121b0());
        findViewById(R.id.btn_set_lamp_temporary).setOnClickListener(new ViewOnClickListenerC2123c0());
        findViewById(R.id.btn_get_pen_channel_name).setOnClickListener(new ViewOnClickListenerC2125d0());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b1 */
    public void m11817b1(boolean z5, int i6) {
        if (z5) {
            ProgressDialog progressDialog = this.f10197L;
            if (progressDialog == null || !progressDialog.isShowing()) {
                return;
            }
            this.f10197L.dismiss();
            return;
        }
        ProgressDialog progressDialog2 = this.f10197L;
        if (progressDialog2 != null && progressDialog2.isShowing()) {
            this.f10197L.setProgress(i6);
            return;
        }
        ProgressDialog progressDialog3 = new ProgressDialog(this.f10194I);
        this.f10197L = progressDialog3;
        progressDialog3.setProgressStyle(1);
        this.f10197L.setCancelable(false);
        this.f10197L.setCanceledOnTouchOutside(false);
        this.f10197L.setTitle("固件升级提示");
        this.f10197L.setMessage("固件升级过程中请保持手机常亮状态，预计时间2-3分钟，请耐心等待");
        this.f10197L.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c1 */
    public void m11818c1(InterfaceC3390i interfaceC3390i) {
        EditText editText = new EditText(this);
        editText.setInputType(3);
        new DialogInterfaceC0131b.a(this).m459m("设置蜂鸣").m454h("-1关闭，0开启，1-8单次有效蜂鸣次数").m452f(R.drawable.ic_dialog_alert).m460n(editText).m457k("确定", new DialogInterfaceOnClickListenerC2141l0(editText, interfaceC3390i)).m455i("取消", null).m461o();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d1 */
    public void m11819d1() {
        TextView textView = new TextView(this);
        textView.setText("1: 绿灯常亮; 2: 绿灯闪烁; 3: 蓝灯常亮; 4: 蓝灯闪烁; \n5: 红灯常亮; 6: 红灯闪烁; 7: 黄灯常亮; 8: 黄灯闪烁; \n9: 白灯常亮; 10: 白灯闪烁.");
        EditText editText = new EditText(this);
        EditText editText2 = new EditText(this);
        EditText editText3 = new EditText(this);
        EditText editText4 = new EditText(this);
        EditText editText5 = new EditText(this);
        editText.setInputType(3);
        editText.setHint(C2343d.m12562c(1));
        editText2.setInputType(3);
        editText2.setHint(C2343d.m12562c(2));
        editText3.setInputType(3);
        editText3.setHint(C2343d.m12562c(3));
        editText4.setInputType(3);
        editText4.setHint(C2343d.m12562c(4));
        editText5.setInputType(3);
        editText5.setHint(C2343d.m12562c(5));
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(1);
        linearLayout.addView(textView);
        linearLayout.addView(editText);
        linearLayout.addView(editText2);
        linearLayout.addView(editText3);
        linearLayout.addView(editText4);
        linearLayout.addView(editText5);
        new DialogInterfaceC0131b.a(this).m459m("设置笔端灯光").m452f(R.drawable.ic_dialog_alert).m460n(linearLayout).m457k("确定", new DialogInterfaceOnClickListenerC2137j0(editText, editText2, editText3, editText4, editText5)).m455i("取消", null).m461o();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e1 */
    public void m11820e1() {
        View inflate = getLayoutInflater().inflate(R.layout.layout_lamp_input, (ViewGroup) null);
        new DialogInterfaceC0131b.a(this).m459m("设置笔端灯光").m452f(R.drawable.ic_dialog_alert).m460n(inflate).m457k("确定", new DialogInterfaceOnClickListenerC2139k0((EditText) inflate.findViewById(R.id.et1), (EditText) inflate.findViewById(R.id.et2), (EditText) inflate.findViewById(R.id.et3), (EditText) inflate.findViewById(R.id.et4), (EditText) inflate.findViewById(R.id.et5), (EditText) inflate.findViewById(R.id.f14613e1), (EditText) inflate.findViewById(R.id.f14614e2), (EditText) inflate.findViewById(R.id.f14615e3), (EditText) inflate.findViewById(R.id.f14616e4), (EditText) inflate.findViewById(R.id.f14617e5))).m455i("取消", null).m461o();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f1 */
    public void m11821f1() {
        EditText editText = new EditText(this);
        editText.setInputType(3);
        new DialogInterfaceC0131b.a(this).m459m("设置关机时间").m452f(R.drawable.ic_dialog_alert).m460n(editText).m457k("确定", new DialogInterfaceOnClickListenerC2135i0(editText)).m455i("取消", null).m461o();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g1 */
    public void m11822g1(String str) {
        new DialogInterfaceC0131b.a(this).m459m("提示").m452f(R.drawable.ic_dialog_alert).m454h(str).m450d(true).m457k("确定", new DialogInterfaceOnClickListenerC2133h0()).m461o();
    }

    /* renamed from: h1 */
    private void m11823h1() {
        BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
        if (defaultAdapter == null) {
            C2347h.m12576b("检查设备是否支持蓝牙BLE", 1);
            return;
        }
        if (defaultAdapter.isEnabled()) {
            C3324b.m16736a0().m16788Q0(new C2127e0());
            return;
        }
        C2347h.m12576b(getString(R.string.please_open_blue), 1);
        Intent intent = new Intent("android.bluetooth.adapter.action.REQUEST_ENABLE");
        if (C0502a.m2896a(this, "android.permission.BLUETOOTH_CONNECT") != 0) {
            return;
        }
        startActivityForResult(intent, 4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i1 */
    public void m11824i1() {
        if (TextUtils.isEmpty(this.f10198M)) {
            C2347h.m12576b("请先检查有新版本再更新", 0);
        } else {
            new DialogInterfaceC0131b.a(this.f10194I).m459m("注意").m454h("将进入刷机模式？").m452f(R.drawable.ic_dialog_alert).m457k("确定", new DialogInterfaceOnClickListenerC2129f0()).m455i("取消", null).m461o();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j1 */
    public void m11825j1() {
        EditText editText = new EditText(this);
        editText.setInputType(3);
        new DialogInterfaceC0131b.a(this).m459m("请输入笔密码").m452f(R.drawable.ic_dialog_alert).m460n(editText).m457k("确定", new DialogInterfaceOnClickListenerC2143m0(editText)).m455i("取消", null).m461o();
    }

    /* renamed from: Y0 */
    public boolean m11839Y0(Context context) {
        LocationManager locationManager = (LocationManager) context.getApplicationContext().getSystemService("location");
        boolean isProviderEnabled = locationManager.isProviderEnabled("gps");
        boolean isProviderEnabled2 = locationManager.isProviderEnabled("passive");
        boolean isProviderEnabled3 = locationManager.isProviderEnabled("network");
        Log.d("MainPenActivity_tag", "gpsIsOpen: gps" + isProviderEnabled + "    passive" + isProviderEnabled2 + "     network " + isProviderEnabled3);
        return isProviderEnabled || isProviderEnabled3 || isProviderEnabled2;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i6, int i7, Intent intent) {
        super.onActivityResult(i6, i7, intent);
        if (i6 == 4) {
            if (i7 == -1) {
                m11812V0();
            } else {
                C2347h.m12576b("拒绝蓝牙权限", 0);
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == R.id.btn_dream) {
            ComponentName componentName = new ComponentName("com.android.settings", "com.android.settings.Settings$LockDesktopWallpaperSettingsActivity");
            Intent intent = new Intent();
            intent.setComponent(componentName);
            intent.setFlags(268435456);
            startActivity(intent);
            return;
        }
        if (id != R.id.btn_scan) {
            return;
        }
        if (this.f10200O.getText().equals(getString(R.string.start_scan))) {
            m11812V0();
        } else if (this.f10200O.getText().equals(getString(R.string.stop_scan))) {
            C3324b.m16736a0().m16783O();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ActionBar m312d0 = m312d0();
        if (m312d0 != null) {
            m312d0.mo270w("连接智码笔");
        }
        setContentView(R.layout.activity_mainpen);
        m11816a1();
        this.f10194I = this;
        if (!C3324b.m16736a0().m16777J0(this.f10194I, C2267f0.m12309a())) {
            C2347h.m12576b("初始化失败，请到开放平台申请授权或检查设备是否支持蓝牙BLE", 1);
            return;
        }
        C3324b.m16736a0().m16795U(true);
        m11815Z0();
        C3324b.m16736a0().m16781N(this.f10211Z);
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.toolbarback, menu);
        return true;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        Log.d("MainPenActivity_tag", "onDestroy: MainPenActivity");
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
        ((ActivityManager) getApplicationContext().getSystemService("activity")).moveTaskToFront(getTaskId(), 0);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onRequestPermissionsResult(int i6, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i6, strArr, iArr);
        if (i6 == 3) {
            if (iArr.length > 0 && iArr[0] == 0) {
                m11823h1();
            } else if (C0475b.m2821r(this, "android.permission.BLUETOOTH_SCAN")) {
                C2347h.m12576b("自Android 12开始需要蓝牙扫描权限才可以搜索到Ble设备", 1);
            }
        }
        if (i6 == 2) {
            if (iArr.length > 0 && iArr[0] == 0) {
                m11823h1();
            } else if (C0475b.m2821r(this, "android.permission.ACCESS_FINE_LOCATION")) {
                C2347h.m12576b("自Android 6.0开始需要打开位置权限才可以搜索到Ble设备", 1);
            }
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        RelativeLayout relativeLayout;
        int i6;
        super.onResume();
        C2269g0 c2269g0 = this.f10203R;
        if (c2269g0 != null) {
            c2269g0.m12315F();
        }
        if (m11839Y0(this.f10194I)) {
            relativeLayout = this.f10206U;
            i6 = 8;
        } else {
            relativeLayout = this.f10206U;
            i6 = 0;
        }
        relativeLayout.setVisibility(i6);
    }
}
