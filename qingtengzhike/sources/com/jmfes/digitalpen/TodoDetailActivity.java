package com.jmfes.digitalpen;

import android.app.ActivityManager;
import android.app.KeyguardManager;
import android.app.ProgressDialog;
import android.bluetooth.BluetoothAdapter;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.Display;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import android.webkit.WebView;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.C0475b;
import androidx.core.content.C0502a;
import com.google.gson.C1906d;
import com.jmfes.digitalpen.CanvasFrame;
import com.tstudy.blepenlib.data.BleDevice;
import com.tstudy.blepenlib.exception.BleException;
import com.tstudy.blepenlib.utils.C2340a;
import com.tstudy.blepenlib.utils.C2343d;
import com.tstudy.blepenlib.utils.C2347h;
import java.io.IOException;
import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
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
import org.greenrobot.eventbus.ThreadMode;
import p005a4.C0021a;
import p005a4.C0022b;
import p009b1.InterfaceC1339d;
import p012b4.C1344a;
import p012b4.C1345b;
import p012b4.C1346c;
import p019c4.C1382a;
import p019c4.C1384c;
import p024d1.ViewOnClickListenerC2352b;
import p077k5.C2625c;
import p077k5.InterfaceC2634l;
import p129s3.C3323a;
import p129s3.C3324b;
import p141u3.AbstractC3386e;
import p141u3.AbstractC3404w;
import p141u3.InterfaceC3382a0;
import p141u3.InterfaceC3392k;
import p141u3.InterfaceC3395n;
import p141u3.InterfaceC3396o;
import p141u3.InterfaceC3399r;
import p153w3.C3459b;
import p168z0.C3494a;

/* loaded from: classes.dex */
public class TodoDetailActivity extends AppCompatActivity implements View.OnClickListener {

    /* renamed from: u0 */
    public static float f10763u0 = BigDecimal.valueOf(1.4142857142857144d).setScale(3, 4).floatValue();

    /* renamed from: v0 */
    public static final C3115w f10764v0 = C3115w.m15887e("application/json; charset=utf-8");

    /* renamed from: I */
    private String f10771I;

    /* renamed from: J */
    private Context f10772J;

    /* renamed from: K */
    private ProgressDialog f10773K;

    /* renamed from: L */
    private LinearLayout f10774L;

    /* renamed from: M */
    private CanvasFrame.SignatureView f10775M;

    /* renamed from: N */
    private CanvasFrame f10776N;

    /* renamed from: O */
    private LinearLayout f10777O;

    /* renamed from: P */
    private CanvasFrame.SignatureView f10778P;

    /* renamed from: Q */
    private CanvasFrame f10779Q;

    /* renamed from: R */
    private LinearLayout f10780R;

    /* renamed from: S */
    private CanvasFrame.SignatureView f10781S;

    /* renamed from: T */
    private CanvasFrame f10782T;

    /* renamed from: U */
    private LinearLayout f10783U;

    /* renamed from: V */
    private CanvasFrame.SignatureView f10784V;

    /* renamed from: W */
    private CanvasFrame f10785W;

    /* renamed from: Y */
    private BleDevice f10787Y;

    /* renamed from: Z */
    private InterfaceC3399r f10788Z;

    /* renamed from: a0 */
    private AbstractC3386e f10789a0;

    /* renamed from: c0 */
    private FrameLayout f10791c0;

    /* renamed from: d0 */
    private InterfaceC3396o f10792d0;

    /* renamed from: e0 */
    private InterfaceC3395n f10793e0;

    /* renamed from: f0 */
    private InterfaceC3392k f10794f0;

    /* renamed from: g0 */
    private InterfaceC3382a0 f10795g0;

    /* renamed from: h0 */
    private String f10796h0;

    /* renamed from: m0 */
    List<QuestionBean> f10801m0;

    /* renamed from: n0 */
    QuestionBean f10802n0;

    /* renamed from: t0 */
    C3459b f10808t0;

    /* renamed from: C */
    private SimpleDateFormat f10765C = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss SSS", Locale.CHINA);

    /* renamed from: D */
    private int f10766D = 1920;

    /* renamed from: E */
    private int f10767E = 1080;

    /* renamed from: F */
    private int f10768F = 1920;

    /* renamed from: G */
    private int f10769G = 1080;

    /* renamed from: H */
    private Object f10770H = new Object();

    /* renamed from: X */
    private List<String> f10786X = new ArrayList();

    /* renamed from: b0 */
    private boolean f10790b0 = true;

    /* renamed from: i0 */
    private C2294t f10797i0 = C2294t.m12374d();

    /* renamed from: j0 */
    final C3116x f10798j0 = new C3116x();

    /* renamed from: k0 */
    KeyguardManager f10799k0 = null;

    /* renamed from: l0 */
    private KeyguardManager.KeyguardLock f10800l0 = null;

    /* renamed from: o0 */
    String f10803o0 = "";

    /* renamed from: p0 */
    Integer f10804p0 = 0;

    /* renamed from: q0 */
    public Map<Integer, String> f10805q0 = new HashMap();

    /* renamed from: r0 */
    String f10806r0 = "";

    /* renamed from: s0 */
    private List<QuestionBean> f10807s0 = new ArrayList();

    /* renamed from: com.jmfes.digitalpen.TodoDetailActivity$a */
    class C2231a implements InterfaceC3399r {

        /* renamed from: com.jmfes.digitalpen.TodoDetailActivity$a$a */
        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
            }
        }

        /* renamed from: com.jmfes.digitalpen.TodoDetailActivity$a$b */
        class b implements Runnable {

            /* renamed from: c */
            final /* synthetic */ String f10811c;

            /* renamed from: f */
            final /* synthetic */ String f10812f;

            b(String str, String str2) {
                this.f10811c = str;
                this.f10812f = str2;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (TextUtils.isEmpty(this.f10811c)) {
                    return;
                }
                C2347h.m12576b(this.f10812f, 0);
            }
        }

        C2231a() {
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
            TodoDetailActivity.this.runOnUiThread(new b(str2, "hardVersion：" + str + "  softVersion:" + str2 + "   syncNum:" + str3));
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
                str = TodoDetailActivity.this.f10765C.format(new Date(j6));
            } else {
                if (i6 != 2) {
                    return;
                }
                Log.d("TodoDetailActivity_tag", "onPenTimeOrPenOffTime: " + j6);
                str = "关机时间：" + j6 + " minute";
            }
            C2347h.m12576b(str, 0);
        }

        @Override // p141u3.InterfaceC3399r
        /* renamed from: e */
        public void mo11859e() {
            Log.d("TodoDetailActivity_tag", "onEndReceiveOfflineData: 结束接收离线数据");
        }

        @Override // p141u3.InterfaceC3399r
        /* renamed from: f */
        public void mo11860f(int i6, int i7, int i8) {
            Log.d("TodoDetailActivity_tag", "batteryPercent: " + i6 + "%");
            TodoDetailActivity.this.runOnUiThread(new a());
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
            Log.d("TodoDetailActivity_tag", "onStartReceiveOfflineData: 开始接收离线数据");
        }
    }

    /* renamed from: com.jmfes.digitalpen.TodoDetailActivity$b */
    class C2232b extends AbstractC3386e {
        C2232b() {
        }

        @Override // p141u3.AbstractC3386e
        /* renamed from: c */
        public void mo11849c(BleDevice bleDevice, BleException bleException) {
            C2347h.m12576b(TodoDetailActivity.this.getString(R.string.connect_fail) + bleException.toString(), 1);
        }

        @Override // p141u3.AbstractC3386e
        /* renamed from: d */
        public void mo11850d(BleDevice bleDevice) {
            TodoDetailActivity.this.f10787Y = bleDevice;
            Log.e("TodoDetailActivity_tag", "onConnectSuccess:" + TodoDetailActivity.this.f10787Y.m12534o());
            C3324b.m16736a0().m16780M0();
            C2294t.m12374d().m12387m(bleDevice);
        }

        @Override // p141u3.AbstractC3386e
        /* renamed from: e */
        public void mo11851e(boolean z5, BleDevice bleDevice) {
            TodoDetailActivity todoDetailActivity;
            int i6;
            Log.d("TodoDetailActivity_tag", "isActiveDisConnected:" + z5 + "    onDisConnected: " + bleDevice.m12535p());
            if (z5) {
                todoDetailActivity = TodoDetailActivity.this;
                i6 = R.string.active_disconnected;
            } else {
                todoDetailActivity = TodoDetailActivity.this;
                i6 = R.string.disconnected;
            }
            C2347h.m12576b(todoDetailActivity.getString(i6), 1);
        }

        @Override // p141u3.AbstractC3386e
        /* renamed from: f */
        public void mo11852f() {
        }
    }

    /* renamed from: com.jmfes.digitalpen.TodoDetailActivity$c */
    class C2233c implements InterfaceC3396o {
        C2233c() {
        }

        @Override // p141u3.InterfaceC3396o
        /* renamed from: a */
        public void mo11870a(int i6, String str) {
            C2347h.m12576b((i6 == 0 ? "获取名称" : "设置名称") + "  name:" + str, 0);
        }
    }

    /* renamed from: com.jmfes.digitalpen.TodoDetailActivity$d */
    class C2234d implements InterfaceC3395n {
        C2234d() {
        }

        @Override // p141u3.InterfaceC3395n
        /* renamed from: a */
        public void mo11871a(int i6, String str) {
            C2347h.m12576b("设置灯光 :" + str, 0);
        }

        @Override // p141u3.InterfaceC3395n
        /* renamed from: b */
        public void mo11872b(LinkedHashMap<Integer, Integer> linkedHashMap) {
            for (Map.Entry<Integer, Integer> entry : linkedHashMap.entrySet()) {
                C2343d.m12562c(entry.getKey().intValue());
                C2343d.m12561b(entry.getValue().intValue());
            }
        }
    }

    /* renamed from: com.jmfes.digitalpen.TodoDetailActivity$e */
    class C2235e implements InterfaceC3392k {

        /* renamed from: com.jmfes.digitalpen.TodoDetailActivity$e$a */
        class a implements InterfaceC1339d {

            /* renamed from: a */
            final /* synthetic */ ArrayList f10818a;

            a(ArrayList arrayList) {
                this.f10818a = arrayList;
            }

            @Override // p009b1.InterfaceC1339d
            /* renamed from: a */
            public void mo7451a(int i6, int i7, int i8, View view) {
                if (this.f10818a.size() == 0) {
                    return;
                }
                ((String) this.f10818a.get(i6)).toString();
            }
        }

        C2235e() {
        }

        @Override // p141u3.InterfaceC3392k
        /* renamed from: a */
        public void mo11875a(LinkedHashMap<Long, Long> linkedHashMap) {
            ArrayList arrayList = new ArrayList();
            for (Map.Entry<Long, Long> entry : linkedHashMap.entrySet()) {
                arrayList.add(TodoDetailActivity.this.f10765C.format(Long.valueOf(entry.getKey().longValue() * 1000)) + " : " + entry.getValue());
            }
            ViewOnClickListenerC2352b m17288a = new C3494a(TodoDetailActivity.this, new a(arrayList)).m17290c(true).m17289b(16).m17291d(18).m17288a();
            m17288a.m12663A(arrayList, null, null);
            m17288a.m12660u();
        }
    }

    /* renamed from: com.jmfes.digitalpen.TodoDetailActivity$f */
    class C2236f extends AbstractC3404w {

        /* renamed from: a */
        final /* synthetic */ String f10820a;

        C2236f(String str) {
            this.f10820a = str;
        }

        @Override // p141u3.InterfaceC3405x
        /* renamed from: a */
        public void mo11841a(BleDevice bleDevice) {
            Log.e("TodoDetailActivity_tag", bleDevice.m12534o());
            if (bleDevice.m12534o().equals(this.f10820a)) {
                Log.e("TodoDetailActivity_tag", "find pen");
                TodoDetailActivity.this.m12195V0(bleDevice);
            }
        }

        @Override // p141u3.InterfaceC3405x
        /* renamed from: b */
        public void mo11842b(boolean z5) {
        }

        @Override // p141u3.AbstractC3404w
        /* renamed from: c */
        public void mo11843c(BleDevice bleDevice) {
            super.mo11843c(bleDevice);
        }

        @Override // p141u3.AbstractC3404w
        /* renamed from: d */
        public void mo11844d(List<BleDevice> list) {
        }
    }

    /* renamed from: com.jmfes.digitalpen.TodoDetailActivity$g */
    class ViewOnTouchListenerC2237g implements View.OnTouchListener {

        /* renamed from: c */
        final /* synthetic */ String f10822c;

        /* renamed from: f */
        final /* synthetic */ List f10823f;

        ViewOnTouchListenerC2237g(String str, List list) {
            this.f10822c = str;
            this.f10823f = list;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            TextView textView;
            String replace;
            String str;
            Log.i("TodoDetailActivity_tag", "event=" + motionEvent);
            if (motionEvent.getAction() != 1) {
                return false;
            }
            Log.d("Todo", this.f10822c);
            String str2 = "<span class=\"qml-op\"> ☑ </span>";
            String str3 = "opWebview";
            if (this.f10822c.indexOf("多") == -1) {
                String resourceEntryName = TodoDetailActivity.this.getResources().getResourceEntryName(view.getId());
                int parseInt = Integer.parseInt(resourceEntryName.replace("opWebview", ""));
                int i6 = 0;
                while (i6 < this.f10823f.size()) {
                    C1384c c1384c = (C1384c) this.f10823f.get(i6);
                    TodoDetailActivity todoDetailActivity = TodoDetailActivity.this;
                    String str4 = str2;
                    String str5 = str3;
                    WebView webView = (WebView) todoDetailActivity.findViewById(todoDetailActivity.getResources().getIdentifier(str3 + i6, "id", TodoDetailActivity.this.getPackageName()));
                    webView.loadDataWithBaseURL(null, TodoDetailActivity.this.m12196W0((parseInt == i6 ? str4 : "") + "<span class=\"qml-op\">" + c1384c.m7596b() + ". </span>" + c1384c.m7595a()), "text/html", "UTF-8", null);
                    webView.setAlpha(1.0f);
                    webView.setBackgroundColor(-1);
                    i6++;
                    str2 = str4;
                    str3 = str5;
                }
                view.setAlpha(0.9f);
                TodoDetailActivity todoDetailActivity2 = TodoDetailActivity.this;
                TextView textView2 = (TextView) todoDetailActivity2.findViewById(todoDetailActivity2.getResources().getIdentifier("selectedAnswer", "id", TodoDetailActivity.this.getPackageName()));
                String str6 = ((char) (parseInt + 65)) + "";
                Log.d("v.getId()", view.getId() + resourceEntryName + str6);
                textView2.setText(str6);
                TodoDetailActivity todoDetailActivity3 = TodoDetailActivity.this;
                todoDetailActivity3.m12222i1(str6, todoDetailActivity3.f10803o0);
                return false;
            }
            String str7 = "<span class=\"qml-op\"> ☑ </span>";
            float alpha = view.getAlpha();
            Log.d("alpha", alpha + "");
            if (alpha == 1.0f) {
                String resourceEntryName2 = TodoDetailActivity.this.getResources().getResourceEntryName(view.getId());
                String str8 = "opWebview";
                int parseInt2 = Integer.parseInt(resourceEntryName2.replace(str8, ""));
                int i7 = 0;
                while (i7 < this.f10823f.size()) {
                    C1384c c1384c2 = (C1384c) this.f10823f.get(i7);
                    TodoDetailActivity todoDetailActivity4 = TodoDetailActivity.this;
                    String str9 = str8;
                    WebView webView2 = (WebView) todoDetailActivity4.findViewById(todoDetailActivity4.getResources().getIdentifier(str8 + i7, "id", TodoDetailActivity.this.getPackageName()));
                    if (parseInt2 == i7) {
                        TodoDetailActivity todoDetailActivity5 = TodoDetailActivity.this;
                        StringBuilder sb = new StringBuilder();
                        str = str7;
                        sb.append(str);
                        sb.append("<span class=\"qml-op\">");
                        sb.append(c1384c2.m7596b());
                        sb.append(". </span>");
                        sb.append(c1384c2.m7595a());
                        webView2.loadDataWithBaseURL(null, todoDetailActivity5.m12196W0(sb.toString()), "text/html", "UTF-8", null);
                    } else {
                        str = str7;
                    }
                    i7++;
                    str7 = str;
                    str8 = str9;
                }
                view.setAlpha(0.9f);
                TodoDetailActivity todoDetailActivity6 = TodoDetailActivity.this;
                textView = (TextView) todoDetailActivity6.findViewById(todoDetailActivity6.getResources().getIdentifier("selectedAnswer", "id", TodoDetailActivity.this.getPackageName()));
                String str10 = (String) textView.getText();
                String str11 = ((char) (parseInt2 + 65)) + "";
                Log.d("v.getId()", view.getId() + resourceEntryName2 + str11);
                StringBuilder sb2 = new StringBuilder();
                sb2.append(str10);
                sb2.append(str11);
                char[] charArray = sb2.toString().toCharArray();
                Arrays.sort(charArray);
                StringBuilder sb3 = new StringBuilder();
                for (char c6 : charArray) {
                    sb3.append(c6);
                }
                replace = sb3.toString();
            } else {
                String resourceEntryName3 = TodoDetailActivity.this.getResources().getResourceEntryName(view.getId());
                String str12 = "opWebview";
                int parseInt3 = Integer.parseInt(resourceEntryName3.replace(str12, ""));
                int i8 = 0;
                while (i8 < this.f10823f.size()) {
                    C1384c c1384c3 = (C1384c) this.f10823f.get(i8);
                    TodoDetailActivity todoDetailActivity7 = TodoDetailActivity.this;
                    String str13 = str12;
                    WebView webView3 = (WebView) todoDetailActivity7.findViewById(todoDetailActivity7.getResources().getIdentifier(str12 + i8, "id", TodoDetailActivity.this.getPackageName()));
                    if (parseInt3 == i8) {
                        webView3.loadDataWithBaseURL(null, TodoDetailActivity.this.m12196W0("<span class=\"qml-op\">  </span><span class=\"qml-op\">" + c1384c3.m7596b() + ". </span>" + c1384c3.m7595a()), "text/html", "UTF-8", null);
                    }
                    i8++;
                    str12 = str13;
                }
                view.setAlpha(1.0f);
                view.setBackgroundColor(-1);
                TodoDetailActivity todoDetailActivity8 = TodoDetailActivity.this;
                textView = (TextView) todoDetailActivity8.findViewById(todoDetailActivity8.getResources().getIdentifier("selectedAnswer", "id", TodoDetailActivity.this.getPackageName()));
                String str14 = (String) textView.getText();
                String str15 = ((char) (parseInt3 + 65)) + "";
                Log.d("v.getId()", view.getId() + resourceEntryName3 + str15);
                replace = str14.replace(str15, "");
            }
            System.out.println(replace);
            textView.setText(replace);
            TodoDetailActivity todoDetailActivity9 = TodoDetailActivity.this;
            todoDetailActivity9.m12222i1(replace, todoDetailActivity9.f10803o0);
            return false;
        }
    }

    /* renamed from: com.jmfes.digitalpen.TodoDetailActivity$h */
    class ViewOnTouchListenerC2238h implements View.OnTouchListener {

        /* renamed from: c */
        final /* synthetic */ String f10825c;

        /* renamed from: f */
        final /* synthetic */ List f10826f;

        /* renamed from: g */
        final /* synthetic */ int f10827g;

        ViewOnTouchListenerC2238h(String str, List list, int i6) {
            this.f10825c = str;
            this.f10826f = list;
            this.f10827g = i6;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            String str;
            String str2;
            String str3;
            String str4;
            String str5;
            Log.i("TodoDetailActivity_tag", "event=" + motionEvent);
            if (motionEvent.getAction() != 1) {
                return false;
            }
            Log.d("Todo", this.f10825c);
            String str6 = ";";
            String str7 = "%1$7s";
            String str8 = "opWebview";
            String str9 = "v.getId()";
            String str10 = "";
            if (this.f10825c.indexOf("多") == -1) {
                String resourceEntryName = TodoDetailActivity.this.getResources().getResourceEntryName(view.getId());
                int parseInt = Integer.parseInt(resourceEntryName.substring(resourceEntryName.indexOf("_") + 1));
                String str11 = "\n";
                int i6 = 0;
                while (i6 < this.f10826f.size()) {
                    C1384c c1384c = (C1384c) this.f10826f.get(i6);
                    String str12 = str6;
                    TodoDetailActivity todoDetailActivity = TodoDetailActivity.this;
                    String str13 = str7;
                    Resources resources = todoDetailActivity.getResources();
                    String str14 = str9;
                    StringBuilder sb = new StringBuilder();
                    sb.append(str8);
                    String str15 = str8;
                    sb.append(this.f10827g);
                    sb.append("_");
                    sb.append(i6);
                    WebView webView = (WebView) todoDetailActivity.findViewById(resources.getIdentifier(sb.toString(), "id", TodoDetailActivity.this.getPackageName()));
                    webView.loadDataWithBaseURL(null, TodoDetailActivity.this.m12196W0((parseInt == i6 ? "<span class=\"qml-op\"> ☑ </span>" : "") + "<span class=\"qml-op\">" + c1384c.m7596b() + ". </span>" + c1384c.m7595a()), "text/html", "UTF-8", null);
                    webView.setAlpha(1.0f);
                    webView.setBackgroundColor(-1);
                    i6++;
                    str6 = str12;
                    str7 = str13;
                    str9 = str14;
                    str8 = str15;
                }
                String str16 = str6;
                String str17 = str7;
                view.setAlpha(0.9f);
                TodoDetailActivity todoDetailActivity2 = TodoDetailActivity.this;
                TextView textView = (TextView) todoDetailActivity2.findViewById(todoDetailActivity2.getResources().getIdentifier("selectedAnswer", "id", TodoDetailActivity.this.getPackageName()));
                String str18 = ((char) (parseInt + 65)) + "";
                Log.d(str9, view.getId() + resourceEntryName + str18);
                TodoDetailActivity.this.f10805q0.put(Integer.valueOf(this.f10827g + 1), str18);
                Log.d("subAnswer:", TodoDetailActivity.this.f10805q0.toString());
                str = "";
                for (Integer num : TodoDetailActivity.this.f10805q0.keySet()) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(str10);
                    String str19 = str17;
                    sb2.append(String.format(str19, num + TodoDetailActivity.this.f10805q0.get(num)));
                    str10 = sb2.toString();
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(str);
                    sb3.append(num);
                    sb3.append(TodoDetailActivity.this.f10805q0.get(num));
                    String str20 = str16;
                    sb3.append(str20);
                    str = sb3.toString();
                    if (num.intValue() % 5 == 0) {
                        StringBuilder sb4 = new StringBuilder();
                        sb4.append(str10);
                        str5 = str11;
                        sb4.append(str5);
                        str10 = sb4.toString();
                    } else {
                        str5 = str11;
                    }
                    str16 = str20;
                    str17 = str19;
                    str11 = str5;
                }
                Log.d("answer:", str10);
                textView.setText(str10);
            } else {
                String str21 = "<span class=\"qml-op\"> ☑ </span>";
                String str22 = "v.getId()";
                String str23 = "\n";
                String str24 = ";";
                String str25 = "%1$7s";
                float alpha = view.getAlpha();
                Log.d("alpha", alpha + "");
                if (alpha == 1.0f) {
                    String resourceEntryName2 = TodoDetailActivity.this.getResources().getResourceEntryName(view.getId());
                    int parseInt2 = Integer.parseInt(resourceEntryName2.substring(resourceEntryName2.indexOf("_") + 1));
                    int i7 = 0;
                    while (i7 < this.f10826f.size()) {
                        C1384c c1384c2 = (C1384c) this.f10826f.get(i7);
                        String str26 = str23;
                        TodoDetailActivity todoDetailActivity3 = TodoDetailActivity.this;
                        String str27 = str24;
                        Resources resources2 = todoDetailActivity3.getResources();
                        String str28 = str25;
                        StringBuilder sb5 = new StringBuilder();
                        String str29 = str22;
                        sb5.append("opWebview");
                        sb5.append(this.f10827g);
                        sb5.append("_");
                        sb5.append(i7);
                        WebView webView2 = (WebView) todoDetailActivity3.findViewById(resources2.getIdentifier(sb5.toString(), "id", TodoDetailActivity.this.getPackageName()));
                        if (parseInt2 == i7) {
                            TodoDetailActivity todoDetailActivity4 = TodoDetailActivity.this;
                            StringBuilder sb6 = new StringBuilder();
                            str4 = str21;
                            sb6.append(str4);
                            sb6.append("<span class=\"qml-op\">");
                            sb6.append(c1384c2.m7596b());
                            sb6.append(". </span>");
                            sb6.append(c1384c2.m7595a());
                            webView2.loadDataWithBaseURL(null, todoDetailActivity4.m12196W0(sb6.toString()), "text/html", "UTF-8", null);
                        } else {
                            str4 = str21;
                        }
                        i7++;
                        str21 = str4;
                        str23 = str26;
                        str24 = str27;
                        str25 = str28;
                        str22 = str29;
                    }
                    String str30 = str22;
                    String str31 = str24;
                    String str32 = str25;
                    String str33 = str23;
                    view.setAlpha(0.9f);
                    TodoDetailActivity todoDetailActivity5 = TodoDetailActivity.this;
                    TextView textView2 = (TextView) todoDetailActivity5.findViewById(todoDetailActivity5.getResources().getIdentifier("selectedAnswer", "id", TodoDetailActivity.this.getPackageName()));
                    String str34 = ((char) (parseInt2 + 65)) + "";
                    Log.d(str30, view.getId() + resourceEntryName2 + str34);
                    String str35 = TodoDetailActivity.this.f10805q0.get(Integer.valueOf(this.f10827g + 1));
                    if (str35 == null) {
                        str35 = "";
                    }
                    char[] charArray = (str35 + str34).toCharArray();
                    Arrays.sort(charArray);
                    StringBuilder sb7 = new StringBuilder();
                    for (char c6 : charArray) {
                        sb7.append(c6);
                    }
                    String sb8 = sb7.toString();
                    System.out.println(sb8);
                    TodoDetailActivity.this.f10805q0.put(Integer.valueOf(this.f10827g + 1), sb8);
                    String str36 = "";
                    for (Integer num2 : TodoDetailActivity.this.f10805q0.keySet()) {
                        StringBuilder sb9 = new StringBuilder();
                        sb9.append(str10);
                        String str37 = str32;
                        sb9.append(String.format(str37, num2 + TodoDetailActivity.this.f10805q0.get(num2)));
                        str10 = sb9.toString();
                        StringBuilder sb10 = new StringBuilder();
                        sb10.append(str36);
                        sb10.append(num2);
                        sb10.append(TodoDetailActivity.this.f10805q0.get(num2));
                        String str38 = str31;
                        sb10.append(str38);
                        str36 = sb10.toString();
                        if (num2.intValue() % 5 == 0) {
                            StringBuilder sb11 = new StringBuilder();
                            sb11.append(str10);
                            str3 = str33;
                            sb11.append(str3);
                            str10 = sb11.toString();
                        } else {
                            str3 = str33;
                        }
                        str31 = str38;
                        str32 = str37;
                        str33 = str3;
                    }
                    textView2.setText(str10);
                    TodoDetailActivity todoDetailActivity6 = TodoDetailActivity.this;
                    todoDetailActivity6.m12222i1(str36, todoDetailActivity6.f10803o0);
                    return false;
                }
                String str39 = str22;
                String resourceEntryName3 = TodoDetailActivity.this.getResources().getResourceEntryName(view.getId());
                int parseInt3 = Integer.parseInt(resourceEntryName3.substring(resourceEntryName3.indexOf("_") + 1));
                int i8 = 0;
                while (i8 < this.f10826f.size()) {
                    C1384c c1384c3 = (C1384c) this.f10826f.get(i8);
                    String str40 = str23;
                    TodoDetailActivity todoDetailActivity7 = TodoDetailActivity.this;
                    String str41 = str24;
                    Resources resources3 = todoDetailActivity7.getResources();
                    String str42 = str25;
                    StringBuilder sb12 = new StringBuilder();
                    String str43 = str39;
                    sb12.append("opWebview");
                    sb12.append(this.f10827g);
                    sb12.append("_");
                    sb12.append(i8);
                    WebView webView3 = (WebView) todoDetailActivity7.findViewById(resources3.getIdentifier(sb12.toString(), "id", TodoDetailActivity.this.getPackageName()));
                    if (parseInt3 == i8) {
                        webView3.loadDataWithBaseURL(null, TodoDetailActivity.this.m12196W0("<span class=\"qml-op\">  </span><span class=\"qml-op\">" + c1384c3.m7596b() + ". </span>" + c1384c3.m7595a()), "text/html", "UTF-8", null);
                    }
                    i8++;
                    str23 = str40;
                    str24 = str41;
                    str25 = str42;
                    str39 = str43;
                }
                String str44 = str39;
                String str45 = str24;
                String str46 = str25;
                String str47 = str23;
                view.setAlpha(1.0f);
                view.setBackgroundColor(-1);
                TodoDetailActivity todoDetailActivity8 = TodoDetailActivity.this;
                TextView textView3 = (TextView) todoDetailActivity8.findViewById(todoDetailActivity8.getResources().getIdentifier("selectedAnswer", "id", TodoDetailActivity.this.getPackageName()));
                String str48 = ((char) (parseInt3 + 65)) + "";
                Log.d(str44, view.getId() + resourceEntryName3 + str48);
                String str49 = TodoDetailActivity.this.f10805q0.get(Integer.valueOf(this.f10827g + 1));
                if (str49 == null) {
                    str49 = "";
                }
                String replace = str49.replace(str48, "");
                System.out.println(replace);
                TodoDetailActivity.this.f10805q0.put(Integer.valueOf(this.f10827g + 1), replace);
                str = "";
                for (Integer num3 : TodoDetailActivity.this.f10805q0.keySet()) {
                    StringBuilder sb13 = new StringBuilder();
                    sb13.append(str10);
                    String str50 = str46;
                    sb13.append(String.format(str50, num3 + TodoDetailActivity.this.f10805q0.get(num3)));
                    str10 = sb13.toString();
                    StringBuilder sb14 = new StringBuilder();
                    sb14.append(str);
                    sb14.append(num3);
                    sb14.append(TodoDetailActivity.this.f10805q0.get(num3));
                    String str51 = str45;
                    sb14.append(str51);
                    str = sb14.toString();
                    if (num3.intValue() % 5 == 0) {
                        StringBuilder sb15 = new StringBuilder();
                        sb15.append(str10);
                        str2 = str47;
                        sb15.append(str2);
                        str10 = sb15.toString();
                    } else {
                        str2 = str47;
                    }
                    str47 = str2;
                    str46 = str50;
                    str45 = str51;
                }
                textView3.setText(str10);
            }
            TodoDetailActivity todoDetailActivity9 = TodoDetailActivity.this;
            todoDetailActivity9.m12222i1(str, todoDetailActivity9.f10803o0);
            return false;
        }
    }

    /* renamed from: com.jmfes.digitalpen.TodoDetailActivity$i */
    class ViewOnTouchListenerC2239i implements View.OnTouchListener {

        /* renamed from: c */
        final /* synthetic */ String f10829c;

        ViewOnTouchListenerC2239i(String str) {
            this.f10829c = str;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            Log.i("TodoDetailActivity_tag", "event=" + motionEvent);
            if (motionEvent.getAction() != 1) {
                return false;
            }
            Log.d("Todo", this.f10829c);
            TodoDetailActivity todoDetailActivity = TodoDetailActivity.this;
            WebView webView = (WebView) todoDetailActivity.findViewById(todoDetailActivity.getResources().getIdentifier("opWebview1", "id", TodoDetailActivity.this.getPackageName()));
            webView.setAlpha(1.0f);
            webView.setBackgroundColor(-1);
            view.setAlpha(0.9f);
            TodoDetailActivity todoDetailActivity2 = TodoDetailActivity.this;
            ((TextView) todoDetailActivity2.findViewById(todoDetailActivity2.getResources().getIdentifier("selectedAnswer", "id", TodoDetailActivity.this.getPackageName()))).setText("正确");
            TodoDetailActivity todoDetailActivity3 = TodoDetailActivity.this;
            todoDetailActivity3.m12222i1("正确", todoDetailActivity3.f10803o0);
            return false;
        }
    }

    /* renamed from: com.jmfes.digitalpen.TodoDetailActivity$j */
    class ViewOnTouchListenerC2240j implements View.OnTouchListener {

        /* renamed from: c */
        final /* synthetic */ String f10831c;

        ViewOnTouchListenerC2240j(String str) {
            this.f10831c = str;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            Log.i("TodoDetailActivity_tag", "event=" + motionEvent);
            if (motionEvent.getAction() != 1) {
                return false;
            }
            Log.d("Todo", this.f10831c);
            TodoDetailActivity todoDetailActivity = TodoDetailActivity.this;
            WebView webView = (WebView) todoDetailActivity.findViewById(todoDetailActivity.getResources().getIdentifier("opWebview0", "id", TodoDetailActivity.this.getPackageName()));
            webView.setAlpha(1.0f);
            webView.setBackgroundColor(-1);
            view.setAlpha(0.9f);
            TodoDetailActivity todoDetailActivity2 = TodoDetailActivity.this;
            ((TextView) todoDetailActivity2.findViewById(todoDetailActivity2.getResources().getIdentifier("selectedAnswer", "id", TodoDetailActivity.this.getPackageName()))).setText("错误");
            TodoDetailActivity todoDetailActivity3 = TodoDetailActivity.this;
            todoDetailActivity3.m12222i1("错误", todoDetailActivity3.f10803o0);
            return false;
        }
    }

    /* renamed from: com.jmfes.digitalpen.TodoDetailActivity$k */
    class ViewOnClickListenerC2241k implements View.OnClickListener {
        ViewOnClickListenerC2241k() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (TodoDetailActivity.this.f10804p0.intValue() < TodoDetailActivity.this.f10801m0.size()) {
                TodoDetailActivity todoDetailActivity = TodoDetailActivity.this;
                todoDetailActivity.f10804p0 = Integer.valueOf(todoDetailActivity.f10804p0.intValue() + 1);
                TodoDetailActivity todoDetailActivity2 = TodoDetailActivity.this;
                todoDetailActivity2.f10802n0 = todoDetailActivity2.f10801m0.get(todoDetailActivity2.f10804p0.intValue() - 1);
                TodoDetailActivity.this.f10786X.clear();
                TodoDetailActivity.this.m12200a1();
                TodoDetailActivity.this.m12201b1();
                TodoDetailActivity.this.m12202c1();
                TodoDetailActivity.this.m12203d1();
            }
        }
    }

    /* renamed from: com.jmfes.digitalpen.TodoDetailActivity$l */
    class ViewOnTouchListenerC2242l implements View.OnTouchListener {

        /* renamed from: c */
        final /* synthetic */ String f10834c;

        ViewOnTouchListenerC2242l(String str) {
            this.f10834c = str;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            TextView textView;
            String replace;
            Log.i("TodoDetailActivity_tag", "event=" + motionEvent);
            if (motionEvent.getAction() == 1) {
                Log.d("Todo", this.f10834c);
                if (this.f10834c.indexOf("多") == -1) {
                    for (int i6 = 0; i6 < 4; i6++) {
                        TodoDetailActivity todoDetailActivity = TodoDetailActivity.this;
                        WebView webView = (WebView) todoDetailActivity.findViewById(todoDetailActivity.getResources().getIdentifier("opWebview" + i6, "id", TodoDetailActivity.this.getPackageName()));
                        webView.setAlpha(1.0f);
                        webView.setBackgroundColor(-1);
                    }
                    view.setAlpha(0.9f);
                    TodoDetailActivity todoDetailActivity2 = TodoDetailActivity.this;
                    TextView textView2 = (TextView) todoDetailActivity2.findViewById(todoDetailActivity2.getResources().getIdentifier("selectedAnswer", "id", TodoDetailActivity.this.getPackageName()));
                    String resourceEntryName = TodoDetailActivity.this.getResources().getResourceEntryName(view.getId());
                    String str = ((char) (Integer.parseInt(resourceEntryName.replace("opWebview", "")) + 65)) + "";
                    Log.d("v.getId()", view.getId() + resourceEntryName + str);
                    textView2.setText(str);
                    TodoDetailActivity todoDetailActivity3 = TodoDetailActivity.this;
                    todoDetailActivity3.m12222i1(str, todoDetailActivity3.f10803o0);
                } else {
                    float alpha = view.getAlpha();
                    Log.d("alpha", alpha + "");
                    if (alpha == 1.0f) {
                        view.setAlpha(0.9f);
                        TodoDetailActivity todoDetailActivity4 = TodoDetailActivity.this;
                        textView = (TextView) todoDetailActivity4.findViewById(todoDetailActivity4.getResources().getIdentifier("selectedAnswer", "id", TodoDetailActivity.this.getPackageName()));
                        String str2 = (String) textView.getText();
                        String resourceEntryName2 = TodoDetailActivity.this.getResources().getResourceEntryName(view.getId());
                        String str3 = ((char) (Integer.parseInt(resourceEntryName2.replace("opWebview", "")) + 65)) + "";
                        Log.d("v.getId()", view.getId() + resourceEntryName2 + str3);
                        StringBuilder sb = new StringBuilder();
                        sb.append(str2);
                        sb.append(str3);
                        char[] charArray = sb.toString().toCharArray();
                        Arrays.sort(charArray);
                        StringBuilder sb2 = new StringBuilder();
                        for (char c6 : charArray) {
                            sb2.append(c6);
                        }
                        replace = sb2.toString();
                    } else {
                        view.setAlpha(1.0f);
                        view.setBackgroundColor(-1);
                        TodoDetailActivity todoDetailActivity5 = TodoDetailActivity.this;
                        textView = (TextView) todoDetailActivity5.findViewById(todoDetailActivity5.getResources().getIdentifier("selectedAnswer", "id", TodoDetailActivity.this.getPackageName()));
                        String str4 = (String) textView.getText();
                        String resourceEntryName3 = TodoDetailActivity.this.getResources().getResourceEntryName(view.getId());
                        String str5 = ((char) (Integer.parseInt(resourceEntryName3.replace("opWebview", "")) + 65)) + "";
                        Log.d("v.getId()", view.getId() + resourceEntryName3 + str5);
                        replace = str4.replace(str5, "");
                    }
                    System.out.println(replace);
                    textView.setText(replace);
                    TodoDetailActivity todoDetailActivity6 = TodoDetailActivity.this;
                    todoDetailActivity6.m12222i1(replace, todoDetailActivity6.f10803o0);
                }
            }
            return false;
        }
    }

    /* renamed from: com.jmfes.digitalpen.TodoDetailActivity$m */
    class ViewOnTouchListenerC2243m implements View.OnTouchListener {

        /* renamed from: c */
        final /* synthetic */ String f10836c;

        /* renamed from: f */
        final /* synthetic */ int f10837f;

        ViewOnTouchListenerC2243m(String str, int i6) {
            this.f10836c = str;
            this.f10837f = i6;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            TextView textView;
            String str;
            Log.i("TodoDetailActivity_tag", "event=" + motionEvent);
            if (motionEvent.getAction() != 1) {
                return false;
            }
            Log.d("Todo", this.f10836c);
            String str2 = "";
            if (this.f10836c.indexOf("多") == -1) {
                for (int i6 = 0; i6 < 4; i6++) {
                    TodoDetailActivity todoDetailActivity = TodoDetailActivity.this;
                    WebView webView = (WebView) todoDetailActivity.findViewById(todoDetailActivity.getResources().getIdentifier("opWebview" + this.f10837f + "_" + i6, "id", TodoDetailActivity.this.getPackageName()));
                    webView.setAlpha(1.0f);
                    webView.setBackgroundColor(-1);
                }
                view.setAlpha(0.9f);
                TodoDetailActivity todoDetailActivity2 = TodoDetailActivity.this;
                textView = (TextView) todoDetailActivity2.findViewById(todoDetailActivity2.getResources().getIdentifier("selectedAnswer", "id", TodoDetailActivity.this.getPackageName()));
                String resourceEntryName = TodoDetailActivity.this.getResources().getResourceEntryName(view.getId());
                String str3 = ((char) (Integer.parseInt(resourceEntryName.substring(resourceEntryName.indexOf("_") + 1)) + 65)) + "";
                Log.d("v.getId()", view.getId() + resourceEntryName + str3);
                TodoDetailActivity.this.f10805q0.put(Integer.valueOf(this.f10837f), str3);
                Log.d("subAnswer:", TodoDetailActivity.this.f10805q0.toString());
                str = "";
                for (Integer num : TodoDetailActivity.this.f10805q0.keySet()) {
                    String str4 = str2 + String.format("%1$7s", num + TodoDetailActivity.this.f10805q0.get(num));
                    str = str + num + TodoDetailActivity.this.f10805q0.get(num) + ";";
                    str2 = num.intValue() % 5 == 0 ? str4 + "\n" : str4;
                }
                Log.d("answer:", str2);
            } else {
                float alpha = view.getAlpha();
                Log.d("alpha", alpha + "");
                if (alpha == 1.0f) {
                    view.setAlpha(0.9f);
                    TodoDetailActivity todoDetailActivity3 = TodoDetailActivity.this;
                    textView = (TextView) todoDetailActivity3.findViewById(todoDetailActivity3.getResources().getIdentifier("selectedAnswer", "id", TodoDetailActivity.this.getPackageName()));
                    String resourceEntryName2 = TodoDetailActivity.this.getResources().getResourceEntryName(view.getId());
                    String str5 = ((char) (Integer.parseInt(resourceEntryName2.substring(resourceEntryName2.indexOf("_") + 1)) + 65)) + "";
                    Log.d("v.getId()", view.getId() + resourceEntryName2 + str5);
                    String str6 = TodoDetailActivity.this.f10805q0.get(Integer.valueOf(this.f10837f + 1));
                    if (str6 == null) {
                        str6 = "";
                    }
                    char[] charArray = (str6 + str5).toCharArray();
                    Arrays.sort(charArray);
                    StringBuilder sb = new StringBuilder();
                    for (char c6 : charArray) {
                        sb.append(c6);
                    }
                    String sb2 = sb.toString();
                    System.out.println(sb2);
                    TodoDetailActivity.this.f10805q0.put(Integer.valueOf(this.f10837f + 1), sb2);
                    str = "";
                    for (Integer num2 : TodoDetailActivity.this.f10805q0.keySet()) {
                        String str7 = str2 + String.format("%1$7s", num2 + TodoDetailActivity.this.f10805q0.get(num2));
                        str = str + num2 + TodoDetailActivity.this.f10805q0.get(num2) + ";";
                        str2 = num2.intValue() % 5 == 0 ? str7 + "\n" : str7;
                    }
                } else {
                    view.setAlpha(1.0f);
                    view.setBackgroundColor(-1);
                    TodoDetailActivity todoDetailActivity4 = TodoDetailActivity.this;
                    textView = (TextView) todoDetailActivity4.findViewById(todoDetailActivity4.getResources().getIdentifier("selectedAnswer", "id", TodoDetailActivity.this.getPackageName()));
                    String resourceEntryName3 = TodoDetailActivity.this.getResources().getResourceEntryName(view.getId());
                    String str8 = ((char) (Integer.parseInt(resourceEntryName3.substring(resourceEntryName3.indexOf("_") + 1)) + 65)) + "";
                    Log.d("v.getId()", view.getId() + resourceEntryName3 + str8);
                    String str9 = TodoDetailActivity.this.f10805q0.get(Integer.valueOf(this.f10837f + 1));
                    if (str9 == null) {
                        str9 = "";
                    }
                    String replace = str9.replace(str8, "");
                    System.out.println(replace);
                    TodoDetailActivity.this.f10805q0.put(Integer.valueOf(this.f10837f + 1), replace);
                    str = "";
                    for (Integer num3 : TodoDetailActivity.this.f10805q0.keySet()) {
                        String str10 = str2 + String.format("%1$7s", num3 + TodoDetailActivity.this.f10805q0.get(num3));
                        str = str + num3 + TodoDetailActivity.this.f10805q0.get(num3) + ";";
                        str2 = num3.intValue() % 5 == 0 ? str10 + "\n" : str10;
                    }
                }
            }
            textView.setText(str2);
            TodoDetailActivity todoDetailActivity5 = TodoDetailActivity.this;
            todoDetailActivity5.m12222i1(str, todoDetailActivity5.f10803o0);
            return false;
        }
    }

    /* renamed from: com.jmfes.digitalpen.TodoDetailActivity$n */
    class ViewOnClickListenerC2244n implements View.OnClickListener {
        ViewOnClickListenerC2244n() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (TodoDetailActivity.this.f10804p0.intValue() > 1) {
                TodoDetailActivity todoDetailActivity = TodoDetailActivity.this;
                todoDetailActivity.f10804p0 = Integer.valueOf(todoDetailActivity.f10804p0.intValue() - 1);
                TodoDetailActivity todoDetailActivity2 = TodoDetailActivity.this;
                todoDetailActivity2.f10802n0 = todoDetailActivity2.f10801m0.get(todoDetailActivity2.f10804p0.intValue() - 1);
                TodoDetailActivity.this.f10786X.clear();
                TodoDetailActivity.this.m12200a1();
                TodoDetailActivity.this.m12201b1();
                TodoDetailActivity.this.m12202c1();
                TodoDetailActivity.this.m12203d1();
            }
        }
    }

    /* renamed from: com.jmfes.digitalpen.TodoDetailActivity$o */
    class ViewOnClickListenerC2245o implements View.OnClickListener {
        ViewOnClickListenerC2245o() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            TodoDetailActivity.this.f10786X.clear();
            TodoDetailActivity.this.f10775M.m11589b();
            TodoDetailActivity.this.m12218e1();
            TodoDetailActivity.this.f10778P.m11589b();
            TodoDetailActivity.this.m12219f1();
            TodoDetailActivity.this.f10781S.m11589b();
            TodoDetailActivity.this.m12220g1();
            TodoDetailActivity.this.f10784V.m11589b();
            TodoDetailActivity.this.m12221h1();
        }
    }

    /* renamed from: com.jmfes.digitalpen.TodoDetailActivity$p */
    class RunnableC2246p implements Runnable {

        /* renamed from: com.jmfes.digitalpen.TodoDetailActivity$p$a */
        class a implements ViewTreeObserver.OnGlobalLayoutListener {
            a() {
            }

            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                Log.d("TodoDetailActivity_tag", "onGlobalLayout: ");
                TodoDetailActivity.this.f10776N.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                TodoDetailActivity.this.f10776N.setLayout(TodoDetailActivity.this.f10774L.getWidth(), TodoDetailActivity.this.f10774L.getHeight());
                TodoDetailActivity.this.f10774L.setOnTouchListener(TodoDetailActivity.this.f10776N.f9609k);
                TodoDetailActivity.this.f10775M.m11595i(TodoDetailActivity.this.f10802n0.getSave_strokes0());
                TodoDetailActivity.this.m12218e1();
            }
        }

        RunnableC2246p() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int i6 = TodoDetailActivity.this.f10767E;
            int i7 = TodoDetailActivity.this.f10766D;
            if (i7 <= i6 && TodoDetailActivity.this.f10767E <= ((int) (TodoDetailActivity.f10763u0 * TodoDetailActivity.this.f10766D))) {
                i7 = (int) (TodoDetailActivity.this.f10767E / TodoDetailActivity.f10763u0);
            } else {
                i6 = (int) (TodoDetailActivity.f10763u0 * TodoDetailActivity.this.f10766D);
            }
            Log.e("TodoDetailActivity_tag", "width：" + i7 + "  height：" + i6);
            Log.e("TodoDetailActivity_tag", "mHeight：" + TodoDetailActivity.this.f10767E + "  SCALE：" + TodoDetailActivity.f10763u0 + "   mWidth：" + TodoDetailActivity.this.f10766D);
            StringBuilder sb = new StringBuilder();
            sb.append("width：");
            sb.append(i7);
            sb.append("  height：");
            sb.append(i6);
            Log.e("TodoDetailActivity_tag", sb.toString());
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(i7, i6);
            layoutParams.addRule(13);
            TodoDetailActivity.this.f10774L.setLayoutParams(layoutParams);
            TodoDetailActivity.this.f10776N = new CanvasFrame(TodoDetailActivity.this.f10772J);
            TodoDetailActivity todoDetailActivity = TodoDetailActivity.this;
            todoDetailActivity.f10775M = todoDetailActivity.f10776N.f9607i;
            TodoDetailActivity.this.f10774L.addView(TodoDetailActivity.this.f10776N);
            TodoDetailActivity.this.f10776N.getViewTreeObserver().addOnGlobalLayoutListener(new a());
        }
    }

    /* renamed from: com.jmfes.digitalpen.TodoDetailActivity$q */
    class RunnableC2247q implements Runnable {

        /* renamed from: com.jmfes.digitalpen.TodoDetailActivity$q$a */
        class a implements ViewTreeObserver.OnGlobalLayoutListener {
            a() {
            }

            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                Log.d("TodoDetailActivity_tag", "onGlobalLayout: ");
                TodoDetailActivity.this.f10779Q.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                TodoDetailActivity.this.f10779Q.setLayout(TodoDetailActivity.this.f10777O.getWidth(), TodoDetailActivity.this.f10777O.getHeight());
                TodoDetailActivity.this.f10777O.setOnTouchListener(TodoDetailActivity.this.f10779Q.f9609k);
                TodoDetailActivity.this.f10778P.m11595i(TodoDetailActivity.this.f10802n0.getSave_strokes1());
                TodoDetailActivity.this.m12219f1();
            }
        }

        RunnableC2247q() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int i6 = TodoDetailActivity.this.f10767E;
            int i7 = TodoDetailActivity.this.f10766D;
            if (i7 <= i6 && TodoDetailActivity.this.f10767E <= ((int) (TodoDetailActivity.f10763u0 * TodoDetailActivity.this.f10766D))) {
                i7 = (int) (TodoDetailActivity.this.f10767E / TodoDetailActivity.f10763u0);
            } else {
                i6 = (int) (TodoDetailActivity.f10763u0 * TodoDetailActivity.this.f10766D);
            }
            Log.e("TodoDetailActivity_tag", "width：" + i7 + "  height：" + i6);
            Log.e("TodoDetailActivity_tag", "mHeight：" + TodoDetailActivity.this.f10767E + "  SCALE：" + TodoDetailActivity.f10763u0 + "   mWidth：" + TodoDetailActivity.this.f10766D);
            StringBuilder sb = new StringBuilder();
            sb.append("width：");
            sb.append(i7);
            sb.append("  height：");
            sb.append(i6);
            Log.e("TodoDetailActivity_tag", sb.toString());
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(i7, i6);
            layoutParams.addRule(13);
            TodoDetailActivity.this.f10777O.setLayoutParams(layoutParams);
            TodoDetailActivity.this.f10779Q = new CanvasFrame(TodoDetailActivity.this.f10772J);
            TodoDetailActivity todoDetailActivity = TodoDetailActivity.this;
            todoDetailActivity.f10778P = todoDetailActivity.f10779Q.f9607i;
            TodoDetailActivity.this.f10777O.addView(TodoDetailActivity.this.f10779Q);
            TodoDetailActivity.this.f10779Q.getViewTreeObserver().addOnGlobalLayoutListener(new a());
        }
    }

    /* renamed from: com.jmfes.digitalpen.TodoDetailActivity$r */
    class RunnableC2248r implements Runnable {

        /* renamed from: com.jmfes.digitalpen.TodoDetailActivity$r$a */
        class a implements ViewTreeObserver.OnGlobalLayoutListener {
            a() {
            }

            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                Log.d("TodoDetailActivity_tag", "onGlobalLayout: ");
                TodoDetailActivity.this.f10782T.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                TodoDetailActivity.this.f10782T.setLayout(TodoDetailActivity.this.f10780R.getWidth(), TodoDetailActivity.this.f10780R.getHeight());
                TodoDetailActivity.this.f10780R.setOnTouchListener(TodoDetailActivity.this.f10782T.f9609k);
                TodoDetailActivity.this.f10781S.m11595i(TodoDetailActivity.this.f10802n0.getSave_strokes2());
                TodoDetailActivity.this.m12220g1();
            }
        }

        RunnableC2248r() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int i6 = TodoDetailActivity.this.f10767E;
            int i7 = TodoDetailActivity.this.f10766D;
            if (i7 <= i6 && TodoDetailActivity.this.f10767E <= ((int) (TodoDetailActivity.f10763u0 * TodoDetailActivity.this.f10766D))) {
                i7 = (int) (TodoDetailActivity.this.f10767E / TodoDetailActivity.f10763u0);
            } else {
                i6 = (int) (TodoDetailActivity.f10763u0 * TodoDetailActivity.this.f10766D);
            }
            Log.e("TodoDetailActivity_tag", "width：" + i7 + "  height：" + i6);
            Log.e("TodoDetailActivity_tag", "mHeight：" + TodoDetailActivity.this.f10767E + "  SCALE：" + TodoDetailActivity.f10763u0 + "   mWidth：" + TodoDetailActivity.this.f10766D);
            StringBuilder sb = new StringBuilder();
            sb.append("width：");
            sb.append(i7);
            sb.append("  height：");
            sb.append(i6);
            Log.e("TodoDetailActivity_tag", sb.toString());
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(i7, i6);
            layoutParams.addRule(13);
            TodoDetailActivity.this.f10780R.setLayoutParams(layoutParams);
            TodoDetailActivity.this.f10782T = new CanvasFrame(TodoDetailActivity.this.f10772J);
            TodoDetailActivity todoDetailActivity = TodoDetailActivity.this;
            todoDetailActivity.f10781S = todoDetailActivity.f10782T.f9607i;
            TodoDetailActivity.this.f10780R.addView(TodoDetailActivity.this.f10782T);
            TodoDetailActivity.this.f10782T.getViewTreeObserver().addOnGlobalLayoutListener(new a());
        }
    }

    /* renamed from: com.jmfes.digitalpen.TodoDetailActivity$s */
    class RunnableC2249s implements Runnable {

        /* renamed from: com.jmfes.digitalpen.TodoDetailActivity$s$a */
        class a implements ViewTreeObserver.OnGlobalLayoutListener {
            a() {
            }

            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                Log.d("TodoDetailActivity_tag", "onGlobalLayout: ");
                TodoDetailActivity.this.f10785W.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                TodoDetailActivity.this.f10785W.setLayout(TodoDetailActivity.this.f10783U.getWidth(), TodoDetailActivity.this.f10783U.getHeight());
                TodoDetailActivity.this.f10783U.setOnTouchListener(TodoDetailActivity.this.f10785W.f9609k);
                TodoDetailActivity.this.f10784V.m11595i(TodoDetailActivity.this.f10802n0.getSave_strokes3());
                TodoDetailActivity.this.m12221h1();
            }
        }

        RunnableC2249s() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int i6 = TodoDetailActivity.this.f10767E;
            int i7 = TodoDetailActivity.this.f10766D;
            if (i7 <= i6 && TodoDetailActivity.this.f10767E <= ((int) (TodoDetailActivity.f10763u0 * TodoDetailActivity.this.f10766D))) {
                i7 = (int) (TodoDetailActivity.this.f10767E / TodoDetailActivity.f10763u0);
            } else {
                i6 = (int) (TodoDetailActivity.f10763u0 * TodoDetailActivity.this.f10766D);
            }
            Log.e("TodoDetailActivity_tag", "width：" + i7 + "  height：" + i6);
            Log.e("TodoDetailActivity_tag", "mHeight：" + TodoDetailActivity.this.f10767E + "  SCALE：" + TodoDetailActivity.f10763u0 + "   mWidth：" + TodoDetailActivity.this.f10766D);
            StringBuilder sb = new StringBuilder();
            sb.append("width：");
            sb.append(i7);
            sb.append("  height：");
            sb.append(i6);
            Log.e("TodoDetailActivity_tag", sb.toString());
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(i7, i6);
            layoutParams.addRule(13);
            TodoDetailActivity.this.f10783U.setLayoutParams(layoutParams);
            TodoDetailActivity.this.f10785W = new CanvasFrame(TodoDetailActivity.this.f10772J);
            TodoDetailActivity todoDetailActivity = TodoDetailActivity.this;
            todoDetailActivity.f10784V = todoDetailActivity.f10785W.f9607i;
            TodoDetailActivity.this.f10783U.addView(TodoDetailActivity.this.f10785W);
            TodoDetailActivity.this.f10785W.getViewTreeObserver().addOnGlobalLayoutListener(new a());
        }
    }

    /* renamed from: com.jmfes.digitalpen.TodoDetailActivity$t */
    class C2250t implements InterfaceC3082f {
        C2250t() {
        }

        @Override // okhttp3.InterfaceC3082f
        /* renamed from: a */
        public void mo11529a(InterfaceC3081e interfaceC3081e, C3075a0 c3075a0) {
            Log.d("TodoDetailActivity_tag", "respStr: " + c3075a0.m15383c().m15415l());
        }

        @Override // okhttp3.InterfaceC3082f
        /* renamed from: b */
        public void mo11530b(InterfaceC3081e interfaceC3081e, IOException iOException) {
        }
    }

    /* renamed from: com.jmfes.digitalpen.TodoDetailActivity$u */
    class C2251u implements InterfaceC3382a0 {
        C2251u() {
        }

        @Override // p141u3.InterfaceC3382a0
        /* renamed from: a */
        public void mo11854a(boolean z5) {
            C2347h.m12575a(z5 ? "笔USB插入" : "笔USB拔出");
        }
    }

    /* renamed from: U0 */
    private void m12194U0() {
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
        m12204j1(this.f10806r0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: V0 */
    public void m12195V0(BleDevice bleDevice) {
        this.f10787Y = bleDevice;
        C3324b.m16736a0().m16791S(bleDevice, this.f10789a0, this.f10788Z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: W0 */
    public String m12196W0(String str) {
        Log.d("bodyHTML", str);
        new DisplayMetrics();
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        float f6 = displayMetrics.density;
        int i6 = displayMetrics.densityDpi;
        int i7 = displayMetrics.widthPixels;
        int i8 = displayMetrics.heightPixels;
        Log.e("TodoDetailActivity_tag", f6 + "px");
        Log.e("TodoDetailActivity_tag", i6 + "px");
        Log.e("TodoDetailActivity_tag", i7 + "px");
        Log.e("TodoDetailActivity_tag", i8 + "px");
        if (str == null) {
            str = "";
        }
        String str2 = "<html><head><meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0, user-scalable=no\"> <link rel=\"stylesheet\" href=\"https://www.jmfes.com/preview.css\"><style>  body{ margin:10px; word-break:break-all;width: 90%;  height:min-content;}   span { white-space: break-spaces;  } video {  width: 100%; }  img{max-width: 80%;} table {  width: 100%;max-width:380px; } </style></head><body>" + str + "</body></html>";
        Log.d("TodoDetailActivity_tag", str2);
        return str2;
    }

    /* renamed from: X0 */
    private void m12197X0() {
        this.f10795g0 = new C2251u();
        this.f10788Z = new C2231a();
        this.f10789a0 = new C2232b();
        this.f10792d0 = new C2233c();
        this.f10793e0 = new C2234d();
        this.f10794f0 = new C2235e();
    }

    /* renamed from: Y0 */
    private void m12198Y0() {
        this.f10791c0 = (FrameLayout) findViewById(R.id.layout_debugging);
        WindowManager windowManager = (WindowManager) getSystemService("window");
        if (windowManager != null) {
            Display defaultDisplay = windowManager.getDefaultDisplay();
            this.f10766D = defaultDisplay.getWidth();
            this.f10767E = defaultDisplay.getHeight();
        }
        ((Button) findViewById(R.id.btn_clear_canvas)).setOnClickListener(new ViewOnClickListenerC2245o());
        this.f10773K = new ProgressDialog(this);
        List<BleDevice> m16691g = C3323a.m16681l().m16691g();
        if (m16691g.size() > 0) {
            Log.d("TodoDetailActivity_tag", "bleDevice 已连接" + m16691g.get(0).m12534o());
        } else {
            Log.d("TodoDetailActivity_tag", "bleDevice is null");
            String blePenMac = this.f10797i0.m12385k().getBlePenMac();
            this.f10806r0 = blePenMac;
            if (blePenMac == "" || blePenMac == null) {
                startActivity(new Intent(this, (Class<?>) MainPenActivity.class));
            } else {
                m12194U0();
            }
        }
        this.f10786X.clear();
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.note0);
        this.f10774L = linearLayout;
        linearLayout.post(new RunnableC2246p());
        LinearLayout linearLayout2 = (LinearLayout) findViewById(R.id.note1);
        this.f10777O = linearLayout2;
        linearLayout2.post(new RunnableC2247q());
        LinearLayout linearLayout3 = (LinearLayout) findViewById(R.id.note2);
        this.f10780R = linearLayout3;
        linearLayout3.post(new RunnableC2248r());
        LinearLayout linearLayout4 = (LinearLayout) findViewById(R.id.note3);
        this.f10783U = linearLayout4;
        linearLayout4.post(new RunnableC2249s());
    }

    /* renamed from: Z0 */
    private void m12199Z0() {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        Integer num;
        String str9;
        StringBuilder sb;
        List<C1382a> list;
        String str10;
        String str11;
        WebView webView = (WebView) findViewById(R.id.webView_stem);
        webView.loadDataWithBaseURL(null, m12196W0(""), "text/html", "UTF-8", null);
        String str12 = "id";
        TextView textView = (TextView) findViewById(getResources().getIdentifier("selectedAnswer", "id", getPackageName()));
        textView.setText("");
        int i6 = 0;
        while (true) {
            str = "opWebview";
            if (i6 >= 21) {
                break;
            }
            WebView webView2 = (WebView) findViewById(getResources().getIdentifier("opWebview" + i6, "id", getPackageName()));
            if (webView2 != null && webView2.getVisibility() == 0) {
                webView2.loadDataWithBaseURL(null, m12196W0(""), "text/html", "UTF-8", null);
                webView2.setVisibility(8);
            }
            for (int i7 = 0; i7 < 10; i7++) {
                WebView webView3 = (WebView) findViewById(getResources().getIdentifier("opWebview" + i6 + "_" + i7, "id", getPackageName()));
                if (webView3 != null && webView3.getVisibility() == 0) {
                    webView2.loadDataWithBaseURL(null, m12196W0(""), "text/html", "UTF-8", null);
                    webView3.setVisibility(8);
                }
            }
            i6++;
        }
        this.f10797i0.m12386l(this.f10802n0.getAssignid());
        this.f10797i0.m12392r(this.f10802n0.getQuestionid());
        String source = this.f10802n0.getSource();
        String custom_answer = this.f10802n0.getCustom_answer();
        this.f10802n0.getCustom_sub_counts();
        String name = this.f10802n0.getName();
        String stem = this.f10802n0.getStem();
        String answer = this.f10802n0.getAnswer();
        String save_answers = this.f10802n0.getSave_answers();
        this.f10803o0 = "";
        Log.e("TodoDetailActivity_tag", "user_save_answers:" + save_answers);
        String str13 = "[a-zA-Z]";
        String str14 = ":";
        if (!source.equals("xkw")) {
            String str15 = ". </span>";
            String str16 = "opWebview";
            String str17 = "<span class=\"qml-op\">";
            webView.loadDataWithBaseURL(null, m12196W0(stem), "text/html", "UTF-8", null);
            Log.i("TodoDetailActivity_tag", "typename=" + name);
            if (name.indexOf("选题") > -1) {
                this.f10803o0 = custom_answer;
                int i8 = 0;
                while (i8 < 4) {
                    Resources resources = getResources();
                    StringBuilder sb2 = new StringBuilder();
                    String str18 = str16;
                    sb2.append(str18);
                    sb2.append(i8);
                    WebView webView4 = (WebView) findViewById(resources.getIdentifier(sb2.toString(), "id", getPackageName()));
                    webView4.setVisibility(0);
                    String str19 = ((char) (i8 + 65)) + "";
                    webView4.loadDataWithBaseURL(null, m12196W0(str17 + str19 + str15), "text/html", "UTF-8", null);
                    webView4.setAlpha(1.0f);
                    webView4.setBackgroundColor(-1);
                    if (save_answers.indexOf(str19) > -1) {
                        webView4.setAlpha(0.9f);
                        textView.setText(save_answers);
                    }
                    webView4.setOnTouchListener(new ViewOnTouchListenerC2242l(name));
                    i8++;
                    str16 = str18;
                }
                return;
            }
            if (name.indexOf("复合题") <= -1) {
                Log.e("TodoDetailActivity_tag", "type：" + this.f10802n0.getQuestiontypename());
                return;
            }
            this.f10805q0.clear();
            if (save_answers != "") {
                str7 = ";";
                String[] split = save_answers.split(str7);
                StringBuilder sb3 = new StringBuilder();
                str6 = "parts.toString:";
                sb3.append(str6);
                sb3.append(split.toString());
                Log.e("TodoDetailActivity_tag", sb3.toString());
                int i9 = 0;
                while (i9 < split.length) {
                    StringBuilder sb4 = new StringBuilder();
                    sb4.append(str6);
                    sb4.append(i9);
                    String str20 = str14;
                    sb4.append(str20);
                    String str21 = name;
                    sb4.append(split[i9]);
                    Log.e("TodoDetailActivity_tag", sb4.toString());
                    String str22 = split[i9];
                    String str23 = str13;
                    this.f10805q0.put(Integer.valueOf(str22.replaceAll(str23, "")), str22.replaceAll("\\d", ""));
                    i9++;
                    str17 = str17;
                    split = split;
                    str15 = str15;
                    str14 = str20;
                    str13 = str23;
                    name = str21;
                }
                str2 = str15;
                str3 = name;
                str4 = str13;
                str5 = str14;
            } else {
                str2 = str15;
                str3 = name;
                str4 = str13;
                str5 = str14;
                str6 = "parts.toString:";
                str7 = ";";
            }
            String str24 = str17;
            if (this.f10805q0.size() > 0) {
                Iterator<Integer> it = this.f10805q0.keySet().iterator();
                String str25 = "";
                while (it.hasNext()) {
                    Integer next = it.next();
                    StringBuilder sb5 = new StringBuilder();
                    sb5.append(str25);
                    Iterator<Integer> it2 = it;
                    StringBuilder sb6 = new StringBuilder();
                    sb6.append(next);
                    String str26 = str12;
                    sb6.append(this.f10805q0.get(next));
                    sb5.append(String.format("%1$7s", sb6.toString()));
                    String sb7 = sb5.toString();
                    if (next.intValue() % 5 == 0) {
                        sb7 = sb7 + "\n";
                    }
                    str25 = sb7;
                    it = it2;
                    str12 = str26;
                }
                str8 = str12;
                textView.setText(str25);
            } else {
                str8 = "id";
            }
            this.f10803o0 = custom_answer;
            Log.e("TodoDetailActivity_tag", "custom_answer:" + custom_answer);
            String[] strArr = new String[0];
            if (custom_answer != null) {
                if (custom_answer.indexOf(str7) > -1) {
                    strArr = custom_answer.split(str7);
                }
                Log.e("TodoDetailActivity_tag", "custom_parts:" + strArr.toString());
                int i10 = 0;
                while (i10 < strArr.length) {
                    Log.e("TodoDetailActivity_tag", str6 + i10 + str5 + strArr[i10]);
                    String str27 = strArr[i10];
                    Integer valueOf = Integer.valueOf(str27.replaceAll(str4, ""));
                    str27.replaceAll("\\d", "");
                    String str28 = str8;
                    WebView webView5 = (WebView) findViewById(getResources().getIdentifier(str16 + valueOf, str28, getPackageName()));
                    webView5.setAlpha(1.0f);
                    webView5.setBackgroundColor(-1);
                    webView5.setVisibility(0);
                    StringBuilder sb8 = new StringBuilder();
                    sb8.append("<span class=\"qml-op\">小题 ");
                    sb8.append(valueOf);
                    String str29 = str2;
                    sb8.append(str29);
                    webView5.loadDataWithBaseURL(null, m12196W0(sb8.toString()), "text/html", "UTF-8", null);
                    webView5.setOnTouchListener(null);
                    int i11 = 0;
                    while (i11 < 4) {
                        Resources resources2 = getResources();
                        StringBuilder sb9 = new StringBuilder();
                        sb9.append(str16);
                        sb9.append(valueOf);
                        String str30 = str5;
                        sb9.append("_");
                        sb9.append(i11);
                        WebView webView6 = (WebView) findViewById(resources2.getIdentifier(sb9.toString(), str28, getPackageName()));
                        webView6.setVisibility(0);
                        String str31 = ((char) (i11 + 65)) + "";
                        webView6.setAlpha(1.0f);
                        webView6.setBackgroundColor(-1);
                        int intValue = valueOf.intValue();
                        String[] strArr2 = strArr;
                        if (this.f10805q0.size() > 0) {
                            Iterator<Integer> it3 = this.f10805q0.keySet().iterator();
                            String str32 = "";
                            while (it3.hasNext()) {
                                Iterator<Integer> it4 = it3;
                                Integer next2 = it3.next();
                                Integer num2 = valueOf;
                                if (next2 == valueOf) {
                                    if (this.f10805q0.get(next2).indexOf(str31) > -1) {
                                        webView6.setAlpha(0.9f);
                                        str32 = "<span class=\"qml-op\"> ☑ </span>";
                                    } else {
                                        webView6.setAlpha(1.0f);
                                        webView6.setBackgroundColor(-1);
                                        str32 = "<span class=\"qml-op\">  </span>";
                                    }
                                }
                                valueOf = num2;
                                it3 = it4;
                            }
                            num = valueOf;
                            str9 = str32;
                        } else {
                            num = valueOf;
                            str9 = "";
                        }
                        webView6.loadDataWithBaseURL(null, m12196W0(str9 + str24 + str31 + str29), "text/html", "UTF-8", null);
                        webView6.setOnTouchListener(new ViewOnTouchListenerC2243m(str3, intValue));
                        i11++;
                        strArr = strArr2;
                        str5 = str30;
                        valueOf = num;
                    }
                    i10++;
                    str2 = str29;
                    strArr = strArr;
                    str8 = str28;
                }
                return;
            }
            return;
        }
        C0021a c0021a = new C0021a(new C0022b());
        C1382a m136b = c0021a.m136b(stem);
        C1346c m135a = c0021a.m135a(answer);
        String str33 = "_";
        float f6 = 1.0f;
        webView.loadDataWithBaseURL(null, m12196W0(m136b.m7581a()), "text/html", "UTF-8", null);
        String m7585e = m136b.m7585e();
        Log.i("TodoDetailActivity_tag", "type=" + m7585e);
        String str34 = "选择题";
        if (m7585e == "选择题") {
            List<C1345b> m7471a = m135a.m7471a();
            for (int i12 = 0; i12 < m7471a.size(); i12++) {
                List<C1344a> m7469a = m7471a.get(i12).m7469a();
                for (int i13 = 0; i13 < m7469a.size(); i13++) {
                    this.f10803o0 += m7469a.get(i13).m7464a();
                }
            }
            List<C1384c> m7592a = m136b.m7582b().m7592a();
            int i14 = 0;
            while (i14 < m7592a.size()) {
                C1384c c1384c = m7592a.get(i14);
                WebView webView7 = (WebView) findViewById(getResources().getIdentifier("opWebview" + i14, "id", getPackageName()));
                webView7.setVisibility(0);
                webView7.setAlpha(f6);
                webView7.setBackgroundColor(-1);
                String str35 = ((char) (i14 + 65)) + "";
                webView7.loadDataWithBaseURL(null, m12196W0((save_answers.indexOf(str35) > -1 ? "<span class=\"qml-op\"> ☑ </span>" : "") + "<span class=\"qml-op\">" + c1384c.m7596b() + ". </span>" + c1384c.m7595a()), "text/html", "UTF-8", null);
                if (save_answers.indexOf(str35) > -1) {
                    webView7.setAlpha(0.9f);
                    textView.setText(save_answers);
                }
                webView7.setOnTouchListener(new ViewOnTouchListenerC2237g(name, m7592a));
                i14++;
                f6 = 1.0f;
            }
            return;
        }
        if (m7585e != "复合题") {
            if (m7585e == "填空题") {
                Log.e("TodoDetailActivity_tag", "type填空题：" + this.f10802n0.getQuestiontypename());
                if (this.f10802n0.getQuestiontypename() == null || !this.f10802n0.getQuestiontypename().equals("判断题")) {
                    return;
                }
                List<C1345b> m7471a2 = m135a.m7471a();
                for (int i15 = 0; i15 < m7471a2.size(); i15++) {
                    List<C1344a> m7469a2 = m7471a2.get(i15).m7469a();
                    for (int i16 = 0; i16 < m7469a2.size(); i16++) {
                        this.f10803o0 += m7469a2.get(i16).m7464a();
                    }
                    Log.e("TodoDetailActivity_tag", "type填空题22：" + this.f10803o0);
                }
                if (this.f10803o0.indexOf("错误") > -1) {
                    this.f10803o0 = "错误";
                } else {
                    this.f10803o0 = "正确";
                }
                Log.e("TodoDetailActivity_tag", "type填空题33：" + this.f10803o0);
                WebView webView8 = (WebView) findViewById(getResources().getIdentifier("opWebview0", "id", getPackageName()));
                webView8.setVisibility(0);
                webView8.loadDataWithBaseURL(null, m12196W0("<span class=\"qml-op\">正确</span>"), "text/html", "UTF-8", null);
                webView8.setAlpha(1.0f);
                webView8.setBackgroundColor(-1);
                if (save_answers.indexOf("正确") > -1) {
                    webView8.setAlpha(0.9f);
                    textView.setText(save_answers);
                }
                webView8.setOnTouchListener(new ViewOnTouchListenerC2239i(name));
                WebView webView9 = (WebView) findViewById(getResources().getIdentifier("opWebview1", "id", getPackageName()));
                webView9.setVisibility(0);
                webView9.loadDataWithBaseURL(null, m12196W0("<span class=\"qml-op\">错误</span>"), "text/html", "UTF-8", null);
                webView9.setAlpha(1.0f);
                webView9.setBackgroundColor(-1);
                if (save_answers.indexOf("错误") > -1) {
                    webView9.setAlpha(0.9f);
                    textView.setText(save_answers);
                }
                webView9.setOnTouchListener(new ViewOnTouchListenerC2240j(name));
                return;
            }
            return;
        }
        List<C1345b> m7471a3 = m135a.m7471a();
        this.f10805q0.clear();
        String str36 = ";";
        if (save_answers != "") {
            String[] split2 = save_answers.split(str36);
            StringBuilder sb10 = new StringBuilder();
            String str37 = "parts.toString:";
            sb10.append(str37);
            sb10.append(split2.toString());
            Log.e("TodoDetailActivity_tag", sb10.toString());
            int i17 = 0;
            while (i17 < split2.length) {
                StringBuilder sb11 = new StringBuilder();
                sb11.append(str37);
                sb11.append(i17);
                String str38 = str37;
                sb11.append(str14);
                sb11.append(split2[i17]);
                Log.e("TodoDetailActivity_tag", sb11.toString());
                String str39 = split2[i17];
                String str40 = str13;
                str13 = str40;
                this.f10805q0.put(Integer.valueOf(str39.replaceAll(str40, "")), str39.replaceAll("\\d", ""));
                i17++;
                split2 = split2;
                str37 = str38;
            }
        }
        if (this.f10805q0.size() > 0) {
            Iterator<Integer> it5 = this.f10805q0.keySet().iterator();
            String str41 = "";
            while (it5.hasNext()) {
                Integer next3 = it5.next();
                StringBuilder sb12 = new StringBuilder();
                sb12.append(str41);
                StringBuilder sb13 = new StringBuilder();
                sb13.append(next3);
                Iterator<Integer> it6 = it5;
                sb13.append(this.f10805q0.get(next3));
                sb12.append(String.format("%1$7s", sb13.toString()));
                String sb14 = sb12.toString();
                if (next3.intValue() % 5 == 0) {
                    sb14 = sb14 + "\n";
                }
                str41 = sb14;
                it5 = it6;
            }
            textView.setText(str41);
        }
        List<C1382a> m7584d = m136b.m7584d();
        int i18 = 0;
        while (i18 < m7584d.size()) {
            C1382a c1382a = m7584d.get(i18);
            C1345b c1345b = m7471a3.get(i18);
            List<C1345b> list2 = m7471a3;
            WebView webView10 = (WebView) findViewById(getResources().getIdentifier(str + i18, "id", getPackageName()));
            webView10.setAlpha(1.0f);
            webView10.setBackgroundColor(-1);
            webView10.setVisibility(0);
            if (c1382a.m7581a() == null) {
                sb = new StringBuilder();
                sb.append("<span class=\"qml-op\">小题 ");
                sb.append(i18 + 1);
                sb.append(". </span>");
            } else {
                sb = new StringBuilder();
                sb.append("<span class=\"qml-op\">*&nbsp;&nbsp;</span>");
                sb.append(c1382a.m7581a());
            }
            webView10.loadDataWithBaseURL(null, m12196W0(sb.toString()), "text/html", "UTF-8", null);
            webView10.setOnTouchListener(null);
            if (c1382a.m7585e() == str34) {
                int i19 = 0;
                for (List<C1344a> m7469a3 = c1345b.m7469a(); i19 < m7469a3.size(); m7469a3 = m7469a3) {
                    this.f10803o0 += (i18 + 1) + m7469a3.get(i19).m7464a() + str36;
                    i19++;
                }
                List<C1384c> m7592a2 = c1382a.m7582b().m7592a();
                int i20 = 0;
                while (i20 < m7592a2.size()) {
                    C1384c c1384c2 = m7592a2.get(i20);
                    Resources resources3 = getResources();
                    StringBuilder sb15 = new StringBuilder();
                    sb15.append(str);
                    sb15.append(i18);
                    String str42 = str;
                    String str43 = str33;
                    sb15.append(str43);
                    sb15.append(i20);
                    String str44 = str34;
                    WebView webView11 = (WebView) findViewById(resources3.getIdentifier(sb15.toString(), "id", getPackageName()));
                    webView11.setVisibility(0);
                    webView11.setAlpha(1.0f);
                    webView11.setBackgroundColor(-1);
                    String str45 = ((char) (i20 + 65)) + "";
                    if (this.f10805q0.size() > 0) {
                        Iterator<Integer> it7 = this.f10805q0.keySet().iterator();
                        String str46 = "";
                        while (it7.hasNext()) {
                            List<C1382a> list3 = m7584d;
                            Integer next4 = it7.next();
                            String str47 = str36;
                            Iterator<Integer> it8 = it7;
                            if (next4.intValue() == i18 + 1) {
                                if (this.f10805q0.get(next4).indexOf(str45) > -1) {
                                    webView11.setAlpha(0.9f);
                                    str46 = "<span class=\"qml-op\"> ☑ </span>";
                                } else {
                                    webView11.setAlpha(1.0f);
                                    webView11.setBackgroundColor(-1);
                                    str46 = "<span class=\"qml-op\">  </span>";
                                }
                            }
                            it7 = it8;
                            m7584d = list3;
                            str36 = str47;
                        }
                        list = m7584d;
                        str10 = str36;
                        str11 = str46;
                    } else {
                        list = m7584d;
                        str10 = str36;
                        str11 = "";
                    }
                    webView11.loadDataWithBaseURL(null, m12196W0(str11 + "<span class=\"qml-op\">" + c1384c2.m7596b() + ". </span>" + c1384c2.m7595a()), "text/html", "UTF-8", null);
                    webView11.setOnTouchListener(new ViewOnTouchListenerC2238h(name, m7592a2, i18));
                    i20++;
                    str33 = str43;
                    m7584d = list;
                    str = str42;
                    str34 = str44;
                    str36 = str10;
                }
            }
            i18++;
            str33 = str33;
            m7584d = m7584d;
            m7471a3 = list2;
            str = str;
            str34 = str34;
            str36 = str36;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a1 */
    public void m12200a1() {
        ActionBar m312d0 = m312d0();
        if (m312d0 != null) {
            m312d0.mo270w(this.f10802n0.getQuestiontypename());
        }
        m12199Z0();
        String save_strokes0 = this.f10802n0.getSave_strokes0();
        CanvasFrame.SignatureView signatureView = this.f10775M;
        if (signatureView != null) {
            signatureView.m11589b();
            this.f10775M.m11595i(save_strokes0);
            m12218e1();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b1 */
    public void m12201b1() {
        ActionBar m312d0 = m312d0();
        if (m312d0 != null) {
            m312d0.mo270w(this.f10802n0.getQuestiontypename());
        }
        m12199Z0();
        String save_strokes1 = this.f10802n0.getSave_strokes1();
        CanvasFrame.SignatureView signatureView = this.f10778P;
        if (signatureView != null) {
            signatureView.m11589b();
            this.f10778P.m11595i(save_strokes1);
            m12219f1();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c1 */
    public void m12202c1() {
        ActionBar m312d0 = m312d0();
        if (m312d0 != null) {
            m312d0.mo270w(this.f10802n0.getQuestiontypename());
        }
        m12199Z0();
        String save_strokes2 = this.f10802n0.getSave_strokes2();
        CanvasFrame.SignatureView signatureView = this.f10781S;
        if (signatureView != null) {
            signatureView.m11589b();
            this.f10781S.m11595i(save_strokes2);
            m12220g1();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d1 */
    public void m12203d1() {
        ActionBar m312d0 = m312d0();
        if (m312d0 != null) {
            m312d0.mo270w(this.f10802n0.getQuestiontypename());
        }
        m12199Z0();
        String save_strokes3 = this.f10802n0.getSave_strokes3();
        CanvasFrame.SignatureView signatureView = this.f10784V;
        if (signatureView != null) {
            signatureView.m11589b();
            this.f10784V.m11595i(save_strokes3);
            m12221h1();
        }
    }

    /* renamed from: j1 */
    private void m12204j1(String str) {
        BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
        if (defaultAdapter == null) {
            C2347h.m12576b("检查设备是否支持蓝牙BLE", 1);
            return;
        }
        if (defaultAdapter.isEnabled()) {
            C3324b.m16736a0().m16788Q0(new C2236f(str));
            return;
        }
        C2347h.m12576b(getString(R.string.please_open_blue), 1);
        Intent intent = new Intent("android.bluetooth.adapter.action.REQUEST_ENABLE");
        if (C0502a.m2896a(this, "android.permission.BLUETOOTH_CONNECT") != 0) {
            C0475b.m2819p(this, new String[]{"android.permission.BLUETOOTH_SCAN", "android.permission.BLUETOOTH_CONNECT"}, 3);
        } else {
            startActivityForResult(intent, 4);
        }
    }

    /* renamed from: e1 */
    public void m12218e1() {
        String str = this.f10775M.f9624s;
        if (!this.f10786X.contains(str) && str != null && str != "") {
            this.f10786X.add(str);
        }
        Log.e("TodoDetailActivity_tag", "minX：" + this.f10775M.f9619n + "  maxX：" + this.f10775M.f9621p + "  minY：" + this.f10775M.f9620o + "  maxY：" + this.f10775M.f9622q);
        CanvasFrame.SignatureView signatureView = this.f10775M;
        int i6 = signatureView.f9621p;
        int i7 = signatureView.f9619n;
        int i8 = (signatureView.f9622q - signatureView.f9620o) + 500;
        if (i8 < 0) {
            i8 = 1000;
        }
        int i9 = this.f10767E;
        int i10 = this.f10766D;
        if (i10 > i9) {
            i9 = (int) (f10763u0 * i10);
        } else {
            float f6 = f10763u0;
            if (i9 > ((int) (i10 * f6))) {
                i9 = (int) (f6 * i10);
            } else {
                i10 = (int) (i9 / f6);
            }
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(i10, (i9 * i8) / DrawActivity.f9855C);
        layoutParams.addRule(13);
        this.f10774L.setLayoutParams(layoutParams);
        this.f10775M.m11591e();
        CanvasFrame.SignatureView signatureView2 = this.f10775M;
        signatureView2.m11592f(-(((signatureView2.f9622q + signatureView2.f9620o) - DrawActivity.f9855C) / 2));
    }

    /* renamed from: f1 */
    public void m12219f1() {
        String str = this.f10778P.f9624s;
        if (!this.f10786X.contains(str) && str != null && str != "") {
            this.f10786X.add(str);
        }
        Log.e("TodoDetailActivity_tag", "minX：" + this.f10778P.f9619n + "  maxX：" + this.f10778P.f9621p + "  minY：" + this.f10778P.f9620o + "  maxY：" + this.f10778P.f9622q);
        CanvasFrame.SignatureView signatureView = this.f10778P;
        int i6 = signatureView.f9621p;
        int i7 = signatureView.f9619n;
        int i8 = (signatureView.f9622q - signatureView.f9620o) + 500;
        if (i8 < 0) {
            i8 = 1000;
        }
        int i9 = this.f10767E;
        int i10 = this.f10766D;
        if (i10 > i9) {
            i9 = (int) (f10763u0 * i10);
        } else {
            float f6 = f10763u0;
            if (i9 > ((int) (i10 * f6))) {
                i9 = (int) (f6 * i10);
            } else {
                i10 = (int) (i9 / f6);
            }
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(i10, (i9 * i8) / DrawActivity.f9855C);
        layoutParams.addRule(13);
        this.f10777O.setLayoutParams(layoutParams);
        this.f10778P.m11591e();
        CanvasFrame.SignatureView signatureView2 = this.f10778P;
        signatureView2.m11592f(-(((signatureView2.f9622q + signatureView2.f9620o) - DrawActivity.f9855C) / 2));
    }

    /* renamed from: g1 */
    public void m12220g1() {
        String str = this.f10781S.f9624s;
        if (!this.f10786X.contains(str) && str != null && str != "") {
            this.f10786X.add(str);
        }
        Log.e("TodoDetailActivity_tag", "minX：" + this.f10781S.f9619n + "  maxX：" + this.f10781S.f9621p + "  minY：" + this.f10781S.f9620o + "  maxY：" + this.f10781S.f9622q);
        CanvasFrame.SignatureView signatureView = this.f10781S;
        int i6 = signatureView.f9621p;
        int i7 = signatureView.f9619n;
        int i8 = (signatureView.f9622q - signatureView.f9620o) + 500;
        if (i8 < 0) {
            i8 = 1000;
        }
        int i9 = this.f10767E;
        int i10 = this.f10766D;
        if (i10 > i9) {
            i9 = (int) (f10763u0 * i10);
        } else {
            float f6 = f10763u0;
            if (i9 > ((int) (i10 * f6))) {
                i9 = (int) (f6 * i10);
            } else {
                i10 = (int) (i9 / f6);
            }
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(i10, (i9 * i8) / DrawActivity.f9855C);
        layoutParams.addRule(13);
        this.f10780R.setLayoutParams(layoutParams);
        this.f10781S.m11591e();
        CanvasFrame.SignatureView signatureView2 = this.f10781S;
        signatureView2.m11592f(-(((signatureView2.f9622q + signatureView2.f9620o) - DrawActivity.f9855C) / 2));
    }

    /* renamed from: h1 */
    public void m12221h1() {
        String str = this.f10784V.f9624s;
        if (!this.f10786X.contains(str) && str != null && str != "") {
            this.f10786X.add(str);
        }
        Log.e("TodoDetailActivity_tag", "minX：" + this.f10784V.f9619n + "  maxX：" + this.f10784V.f9621p + "  minY：" + this.f10784V.f9620o + "  maxY：" + this.f10784V.f9622q);
        CanvasFrame.SignatureView signatureView = this.f10784V;
        int i6 = signatureView.f9621p;
        int i7 = signatureView.f9619n;
        int i8 = (signatureView.f9622q - signatureView.f9620o) + 500;
        if (i8 < 0) {
            i8 = 1000;
        }
        int i9 = this.f10767E;
        int i10 = this.f10766D;
        if (i10 > i9) {
            i9 = (int) (f10763u0 * i10);
        } else {
            float f6 = f10763u0;
            if (i9 > ((int) (i10 * f6))) {
                i9 = (int) (f6 * i10);
            } else {
                i10 = (int) (i9 / f6);
            }
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(i10, (i9 * i8) / DrawActivity.f9855C);
        layoutParams.addRule(13);
        this.f10783U.setLayoutParams(layoutParams);
        this.f10784V.m11591e();
        CanvasFrame.SignatureView signatureView2 = this.f10784V;
        signatureView2.m11592f(-(((signatureView2.f9622q + signatureView2.f9620o) - DrawActivity.f9855C) / 2));
    }

    /* renamed from: i1 */
    public void m12222i1(String str, String str2) {
        this.f10802n0.setSave_answers(str);
        String account = this.f10797i0.m12385k().getAccount();
        if (account == "" || account == null) {
            return;
        }
        this.f10796h0 = this.f10797i0.m12384j();
        Long m12376a = this.f10797i0.m12376a();
        String m12382h = this.f10797i0.m12382h();
        Log.i("TodoDetailActivity_tag", "current thread is " + Thread.currentThread().getName());
        C1906d c1906d = new C1906d();
        HashMap hashMap = new HashMap();
        hashMap.put("username", account);
        hashMap.put("assign_id", m12376a);
        hashMap.put("question_id", m12382h);
        hashMap.put("save_answers", str);
        hashMap.put("standard_answers", str2);
        String m11022r = c1906d.m11022r(hashMap);
        Log.d("TodoDetailActivity_tag", "formdata: " + m11022r);
        Log.d("TodoDetailActivity_tag", "token: " + this.f10796h0);
        this.f10798j0.m15917u(new C3117y.a().m15971h("https://www.jmfes.com//api/setSaveAnswers").m15964a("Authorization", "bearer " + this.f10796h0).m15969f(AbstractC3118z.m15973c(m11022r, f10764v0)).m15965b()).mo15439f(new C2250t());
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        view.getId();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        Log.d("todotest", "5");
        super.onCreate(bundle);
        Log.d("todotest", "6");
        Log.d("todotest", "todotest1");
        setContentView(R.layout.todo_question_detail);
        C2625c.m13927c().m13941o(this);
        this.f10772J = this;
        boolean m16777J0 = C3324b.m16736a0().m16777J0(this.f10772J, C2267f0.m12309a());
        Log.d("initSuccess", m16777J0 + "");
        if (m16777J0) {
            C3324b.m16736a0().m16795U(true);
            m12197X0();
            C3324b.m16736a0().m16781N(this.f10795g0);
        } else {
            C2347h.m12576b("初始化失败，请到开放平台申请授权或检查设备是否支持蓝牙BLE", 1);
        }
        Bundle extras = getIntent().getExtras();
        extras.getString("Mydata");
        extras.getInt("ID");
        extras.getString("account");
        extras.getInt("assignId");
        this.f10804p0 = Integer.valueOf(extras.getInt("index"));
        List<QuestionBean> m12381g = this.f10797i0.m12381g();
        this.f10801m0 = m12381g;
        QuestionBean questionBean = m12381g.get(this.f10804p0.intValue() - 1);
        this.f10802n0 = questionBean;
        Log.d("questionBean", questionBean.toString());
        findViewById(R.id.btn_next).setOnClickListener(new ViewOnClickListenerC2241k());
        findViewById(R.id.btn_last).setOnClickListener(new ViewOnClickListenerC2244n());
        m12198Y0();
        this.f10786X.clear();
        m12200a1();
        m12201b1();
        m12202c1();
        m12203d1();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.toolbarlinkpen, menu);
        return true;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        Log.d("TodoDetailActivity_tag", "onDestroy: MainActivity");
        C2625c.m13927c().m13942q(this);
        super.onDestroy();
    }

    @InterfaceC2634l(threadMode = ThreadMode.MAIN)
    public void onGetMessage(C2284o c2284o) {
        Log.d("TodoDetailActivity_tag", "onGetMessage: " + c2284o);
    }

    @InterfaceC2634l(threadMode = ThreadMode.MAIN)
    public void onGetMessage(C3459b c3459b) {
        int i6 = c3459b.f14403a;
        int i7 = 0;
        if (i6 == 0) {
            this.f10771I = "down";
            this.f10808t0 = c3459b;
        } else if (i6 != 1) {
            this.f10771I = " up ";
            if (i6 == 2) {
                String str = c3459b.f14404b;
                if (!this.f10786X.contains(str) && str != null && str != "") {
                    this.f10786X.add(str);
                }
                Log.d("TodoDetailActivity_tag", "pageAddress：" + str);
                Log.d("TodoDetailActivity_tag", "pageAddressList：" + this.f10786X);
                int indexOf = this.f10786X.indexOf(str);
                if (indexOf == 0) {
                    this.f10775M.m11588a(c3459b);
                    this.f10802n0.setSave_strokes0(this.f10775M.m11596j(0));
                }
                if (indexOf == 1) {
                    this.f10778P.m11588a(c3459b);
                    this.f10802n0.setSave_strokes1(this.f10778P.m11596j(1));
                }
                if (indexOf == 2) {
                    this.f10781S.m11588a(c3459b);
                    this.f10802n0.setSave_strokes3(this.f10781S.m11596j(2));
                }
                if (indexOf == 3) {
                    this.f10784V.m11588a(c3459b);
                    this.f10802n0.setSave_strokes3(this.f10784V.m11596j(3));
                }
                i7 = indexOf;
            }
        } else {
            this.f10771I = "move";
            C3459b c3459b2 = this.f10808t0;
            if (c3459b2 != null && c3459b.f14408f == c3459b2.f14408f) {
                c3459b2.f14404b = c3459b.f14404b;
            }
            String str2 = c3459b.f14404b;
            if (!this.f10786X.contains(str2) && str2 != null && str2 != "") {
                this.f10786X.add(str2);
            }
            Log.d("TodoDetailActivity_tag", "pageAddress：" + str2);
            Log.d("TodoDetailActivity_tag", "pageAddressList：" + this.f10786X);
            i7 = this.f10786X.indexOf(str2);
            if (i7 == 0) {
                C3459b c3459b3 = this.f10808t0;
                if (c3459b3 != null) {
                    this.f10775M.m11588a(c3459b3);
                    this.f10808t0 = null;
                }
                this.f10775M.m11588a(c3459b);
                m12218e1();
            }
            if (i7 == 1) {
                C3459b c3459b4 = this.f10808t0;
                if (c3459b4 != null) {
                    this.f10778P.m11588a(c3459b4);
                    this.f10808t0 = null;
                }
                this.f10778P.m11588a(c3459b);
                m12219f1();
            }
            if (i7 == 2) {
                C3459b c3459b5 = this.f10808t0;
                if (c3459b5 != null) {
                    this.f10781S.m11588a(c3459b5);
                    this.f10808t0 = null;
                }
                this.f10781S.m11588a(c3459b);
                m12220g1();
            }
            if (i7 == 3) {
                C3459b c3459b6 = this.f10808t0;
                if (c3459b6 != null) {
                    this.f10784V.m11588a(c3459b6);
                    this.f10808t0 = null;
                }
                this.f10784V.m11588a(c3459b);
                m12221h1();
            }
        }
        Log.d("onCoordDrawMessage_tag", "page_index=" + i7 + ";onCoordDraw: x=" + c3459b.f14405c + "  y=" + c3459b.f14406d + "  force=" + c3459b.f14407e + "  pageAddress=" + c3459b.f14404b + "  time=" + c3459b.f14409g + "  stroke=" + c3459b.f14408f + "  state=" + this.f10771I);
        StringBuilder sb = new StringBuilder();
        sb.append("onGetMessage: ");
        sb.append(c3459b.toString());
        Log.d("TodoDetailActivity_tag", sb.toString());
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        int itemId = menuItem.getItemId();
        if (itemId == 16908332) {
            onBackPressed();
            return true;
        }
        if (itemId == R.id.linkpen) {
            startActivity(new Intent(this, (Class<?>) MainPenActivity.class));
            return true;
        }
        if (itemId != R.id.protect) {
            return true;
        }
        startActivityForResult(new Intent(this, (Class<?>) LockScreenActivity.class), 2);
        return true;
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        if (this.f10797i0.m12379e().booleanValue()) {
            ((ActivityManager) getApplicationContext().getSystemService("activity")).moveTaskToFront(getTaskId(), 0);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onRequestPermissionsResult(int i6, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i6, strArr, iArr);
        if (i6 == 3) {
            if (iArr.length > 0 && iArr[0] == 0) {
                m12204j1(this.f10806r0);
            } else if (C0475b.m2821r(this, "android.permission.BLUETOOTH_SCAN")) {
                C2347h.m12576b("自Android 12开始需要蓝牙扫描权限才可以搜索到Ble设备", 1);
            }
        }
        if (i6 == 2) {
            if (iArr.length > 0 && iArr[0] == 0) {
                m12204j1(this.f10806r0);
            } else if (C0475b.m2821r(this, "android.permission.ACCESS_FINE_LOCATION")) {
                C2347h.m12576b("自Android 6.0开始需要打开位置权限才可以搜索到Ble设备", 1);
            }
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        try {
            C2261c0.m12264a(this.f10797i0.m12385k().getAccount(), this.f10797i0.m12383i() + "|" + Settings.Secure.getString(this.f10772J.getContentResolver(), "android_id"), "作业任务明细（未完成）", "进入页面");
        } catch (Exception e6) {
            e6.printStackTrace();
        }
    }
}
