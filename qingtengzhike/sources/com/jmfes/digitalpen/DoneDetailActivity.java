package com.jmfes.digitalpen;

import android.app.ActivityManager;
import android.app.KeyguardManager;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.provider.Settings;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.Display;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import android.webkit.WebView;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import com.google.gson.C1906d;
import com.jmfes.digitalpen.CanvasFrame;
import java.io.IOException;
import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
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
import p005a4.C0021a;
import p005a4.C0022b;
import p012b4.C1344a;
import p012b4.C1345b;
import p012b4.C1346c;
import p019c4.C1382a;
import p019c4.C1384c;

/* loaded from: classes.dex */
public class DoneDetailActivity extends AppCompatActivity implements View.OnClickListener {

    /* renamed from: n0 */
    public static float f9796n0 = BigDecimal.valueOf(1.4142857142857144d).setScale(3, 4).floatValue();

    /* renamed from: o0 */
    public static final C3115w f9797o0 = C3115w.m15887e("application/json; charset=utf-8");

    /* renamed from: K */
    private Context f9806K;

    /* renamed from: L */
    private ProgressDialog f9807L;

    /* renamed from: M */
    private LinearLayout f9808M;

    /* renamed from: N */
    private CanvasFrame.SignatureView f9809N;

    /* renamed from: O */
    private CanvasFrame f9810O;

    /* renamed from: P */
    private LinearLayout f9811P;

    /* renamed from: Q */
    private CanvasFrame.SignatureView f9812Q;

    /* renamed from: R */
    private CanvasFrame f9813R;

    /* renamed from: S */
    private LinearLayout f9814S;

    /* renamed from: T */
    private CanvasFrame.SignatureView f9815T;

    /* renamed from: U */
    private CanvasFrame f9816U;

    /* renamed from: V */
    private LinearLayout f9817V;

    /* renamed from: W */
    private CanvasFrame.SignatureView f9818W;

    /* renamed from: X */
    private CanvasFrame f9819X;

    /* renamed from: a0 */
    private FrameLayout f9822a0;

    /* renamed from: b0 */
    private String f9823b0;

    /* renamed from: g0 */
    List<QuestionBean> f9828g0;

    /* renamed from: h0 */
    QuestionBean f9829h0;

    /* renamed from: C */
    private SimpleDateFormat f9798C = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss SSS", Locale.CHINA);

    /* renamed from: D */
    private int f9799D = 1920;

    /* renamed from: E */
    private int f9800E = 1080;

    /* renamed from: F */
    private int f9801F = 1920;

    /* renamed from: G */
    private int f9802G = 1080;

    /* renamed from: H */
    private int f9803H = 1920;

    /* renamed from: I */
    private int f9804I = 1080;

    /* renamed from: J */
    private Object f9805J = new Object();

    /* renamed from: Y */
    private List<String> f9820Y = new ArrayList();

    /* renamed from: Z */
    private boolean f9821Z = true;

    /* renamed from: c0 */
    private C2294t f9824c0 = C2294t.m12374d();

    /* renamed from: d0 */
    final C3116x f9825d0 = new C3116x();

    /* renamed from: e0 */
    KeyguardManager f9826e0 = null;

    /* renamed from: f0 */
    private KeyguardManager.KeyguardLock f9827f0 = null;

    /* renamed from: i0 */
    String f9830i0 = "";

    /* renamed from: j0 */
    Integer f9831j0 = 0;

    /* renamed from: k0 */
    public Map<Integer, String> f9832k0 = new HashMap();

    /* renamed from: l0 */
    public Map<Integer, String> f9833l0 = new HashMap();

    /* renamed from: m0 */
    private List<QuestionBean> f9834m0 = new ArrayList();

    /* renamed from: com.jmfes.digitalpen.DoneDetailActivity$a */
    class RunnableC2022a implements Runnable {

        /* renamed from: com.jmfes.digitalpen.DoneDetailActivity$a$a */
        class a implements ViewTreeObserver.OnGlobalLayoutListener {
            a() {
            }

            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                Log.d("DoneDetailActivity_tag", "onGlobalLayout: ");
                DoneDetailActivity.this.f9819X.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                DoneDetailActivity.this.f9819X.setLayout(DoneDetailActivity.this.f9817V.getWidth(), DoneDetailActivity.this.f9817V.getHeight());
                DoneDetailActivity.this.f9817V.setOnTouchListener(DoneDetailActivity.this.f9819X.f9609k);
                String save_strokes3 = DoneDetailActivity.this.f9829h0.getSave_strokes3();
                String save_marks = DoneDetailActivity.this.f9829h0.getSave_marks();
                DoneDetailActivity.this.f9818W.m11595i(save_strokes3);
                DoneDetailActivity.this.f9818W.m11594h(save_marks, DoneDetailActivity.this.f9801F, DoneDetailActivity.this.f9802G, "myCanvas3");
            }
        }

        RunnableC2022a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int i6 = DoneDetailActivity.this.f9800E;
            int i7 = DoneDetailActivity.this.f9799D;
            if (i7 <= i6 && DoneDetailActivity.this.f9800E <= ((int) (DoneDetailActivity.f9796n0 * DoneDetailActivity.this.f9799D))) {
                i7 = (int) (DoneDetailActivity.this.f9800E / DoneDetailActivity.f9796n0);
            } else {
                i6 = (int) (DoneDetailActivity.f9796n0 * DoneDetailActivity.this.f9799D);
            }
            Log.e("DoneDetailActivity_tag", "width：" + i7 + "  height：" + i6);
            Log.e("DoneDetailActivity_tag", "mHeight：" + DoneDetailActivity.this.f9800E + "  SCALE：" + DoneDetailActivity.f9796n0 + "   mWidth：" + DoneDetailActivity.this.f9799D);
            StringBuilder sb = new StringBuilder();
            sb.append("width：");
            sb.append(i7);
            sb.append("  height：");
            sb.append(i6);
            Log.e("DoneDetailActivity_tag", sb.toString());
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(i7, i6);
            layoutParams.addRule(13);
            DoneDetailActivity.this.f9817V.setLayoutParams(layoutParams);
            DoneDetailActivity.this.f9819X = new CanvasFrame(DoneDetailActivity.this.f9806K);
            DoneDetailActivity doneDetailActivity = DoneDetailActivity.this;
            doneDetailActivity.f9818W = doneDetailActivity.f9819X.f9607i;
            DoneDetailActivity.this.f9817V.addView(DoneDetailActivity.this.f9819X);
            DoneDetailActivity.this.f9801F = i7;
            DoneDetailActivity.this.f9802G = i6;
            DoneDetailActivity.this.f9819X.getViewTreeObserver().addOnGlobalLayoutListener(new a());
        }
    }

    /* renamed from: com.jmfes.digitalpen.DoneDetailActivity$b */
    class C2023b implements InterfaceC3082f {

        /* renamed from: a */
        final /* synthetic */ String f9837a;

        /* renamed from: com.jmfes.digitalpen.DoneDetailActivity$b$a */
        class a implements Runnable {

            /* renamed from: c */
            final /* synthetic */ C3075a0 f9839c;

            /* renamed from: f */
            final /* synthetic */ Integer f9840f;

            a(C3075a0 c3075a0, Integer num) {
                this.f9839c = c3075a0;
                this.f9840f = num;
            }

            @Override // java.lang.Runnable
            public void run() {
                Context context;
                String str;
                if (200 != this.f9839c.m15387j()) {
                    context = DoneDetailActivity.this.f9806K;
                    str = "暂未找到相关题。";
                } else {
                    if (200 == this.f9840f.intValue()) {
                        Toast.makeText(DoneDetailActivity.this.f9806K, "找到相关题目", 1).show();
                        Intent intent = new Intent(DoneDetailActivity.this.f9806K, (Class<?>) TodoActivity.class);
                        String account = DoneDetailActivity.this.f9824c0.m12385k().getAccount();
                        Log.d("DoneDetailActivity_tag", "assign_id: " + C2023b.this.f9837a);
                        Log.d("DoneDetailActivity_tag", "account: " + account);
                        DoneDetailActivity.this.f9824c0.m12386l(Long.valueOf(Long.parseLong(C2023b.this.f9837a)));
                        Bundle bundle = new Bundle();
                        bundle.putString("account", account);
                        intent.putExtras(bundle);
                        Log.d("DoneDetailActivity_tag", "startActivity start: " + C2023b.this.f9837a);
                        DoneDetailActivity.this.startActivity(intent);
                        Log.d("DoneDetailActivity_tag", "startActivity end: " + C2023b.this.f9837a);
                        return;
                    }
                    context = DoneDetailActivity.this.f9806K;
                    str = "暂未找到相关题目";
                }
                Toast.makeText(context, str, 1).show();
            }
        }

        C2023b(String str) {
            this.f9837a = str;
        }

        @Override // okhttp3.InterfaceC3082f
        /* renamed from: a */
        public void mo11529a(InterfaceC3081e interfaceC3081e, C3075a0 c3075a0) {
            try {
                String m15415l = c3075a0.m15383c().m15415l();
                Log.d("DoneDetailActivity_tag", "respStr: " + m15415l);
                Integer num = (Integer) new JSONObject(m15415l).get("code");
                Log.d("DoneDetailActivity_tag", "result: " + num);
                DoneDetailActivity.this.runOnUiThread(new a(c3075a0, num));
            } catch (JSONException unused) {
            }
        }

        @Override // okhttp3.InterfaceC3082f
        /* renamed from: b */
        public void mo11530b(InterfaceC3081e interfaceC3081e, IOException iOException) {
        }
    }

    /* renamed from: com.jmfes.digitalpen.DoneDetailActivity$c */
    class ViewOnClickListenerC2024c implements View.OnClickListener {
        ViewOnClickListenerC2024c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Intent intent = new Intent(DoneDetailActivity.this, (Class<?>) ToCorrectDetailActivity.class);
            DoneDetailActivity.this.f9824c0.m12385k().getAccount();
            Bundle bundle = new Bundle();
            DoneDetailActivity doneDetailActivity = DoneDetailActivity.this;
            doneDetailActivity.f9829h0 = doneDetailActivity.f9828g0.get(doneDetailActivity.f9831j0.intValue() - 1);
            bundle.putInt("index", DoneDetailActivity.this.f9829h0.getIndex().intValue());
            bundle.putString("flag_correct", "Y");
            try {
                C2261c0.m12264a(C2294t.m12374d().m12385k().getAccount(), C2294t.m12374d().m12383i(), "题目详情", "进行题目订正");
            } catch (Exception e6) {
                e6.printStackTrace();
            }
            intent.putExtras(bundle);
            DoneDetailActivity.this.startActivity(intent);
        }
    }

    /* renamed from: com.jmfes.digitalpen.DoneDetailActivity$d */
    class ViewOnClickListenerC2025d implements View.OnClickListener {
        ViewOnClickListenerC2025d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            try {
                C2261c0.m12264a(C2294t.m12374d().m12385k().getAccount(), C2294t.m12374d().m12383i(), "错题回顾", "开始举一反三练习");
            } catch (Exception e6) {
                e6.printStackTrace();
            }
            DoneDetailActivity.this.m11695V0("parallel");
        }
    }

    /* renamed from: com.jmfes.digitalpen.DoneDetailActivity$e */
    class ViewOnClickListenerC2026e implements View.OnClickListener {
        ViewOnClickListenerC2026e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            try {
                C2261c0.m12264a(C2294t.m12374d().m12385k().getAccount(), C2294t.m12374d().m12383i(), "错题回顾", "开始举一反三练习");
            } catch (Exception e6) {
                e6.printStackTrace();
            }
            DoneDetailActivity.this.m11695V0("more");
        }
    }

    /* renamed from: com.jmfes.digitalpen.DoneDetailActivity$f */
    class ViewOnClickListenerC2027f implements View.OnClickListener {
        ViewOnClickListenerC2027f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (DoneDetailActivity.this.f9831j0.intValue() < DoneDetailActivity.this.f9828g0.size()) {
                DoneDetailActivity doneDetailActivity = DoneDetailActivity.this;
                doneDetailActivity.f9831j0 = Integer.valueOf(doneDetailActivity.f9831j0.intValue() + 1);
                DoneDetailActivity doneDetailActivity2 = DoneDetailActivity.this;
                doneDetailActivity2.f9829h0 = doneDetailActivity2.f9828g0.get(doneDetailActivity2.f9831j0.intValue() - 1);
                DoneDetailActivity.this.f9820Y.clear();
                DoneDetailActivity.this.m11678Y0();
                DoneDetailActivity.this.m11679Z0();
                DoneDetailActivity.this.m11680a1();
                DoneDetailActivity.this.m11681b1();
            }
        }
    }

    /* renamed from: com.jmfes.digitalpen.DoneDetailActivity$g */
    class ViewOnClickListenerC2028g implements View.OnClickListener {
        ViewOnClickListenerC2028g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (DoneDetailActivity.this.f9831j0.intValue() > 1) {
                DoneDetailActivity doneDetailActivity = DoneDetailActivity.this;
                doneDetailActivity.f9831j0 = Integer.valueOf(doneDetailActivity.f9831j0.intValue() - 1);
                DoneDetailActivity doneDetailActivity2 = DoneDetailActivity.this;
                doneDetailActivity2.f9829h0 = doneDetailActivity2.f9828g0.get(doneDetailActivity2.f9831j0.intValue() - 1);
                DoneDetailActivity.this.f9820Y.clear();
                DoneDetailActivity.this.m11678Y0();
                DoneDetailActivity.this.m11679Z0();
                DoneDetailActivity.this.m11680a1();
                DoneDetailActivity.this.m11681b1();
            }
        }
    }

    /* renamed from: com.jmfes.digitalpen.DoneDetailActivity$h */
    class ViewOnClickListenerC2029h implements View.OnClickListener {
        ViewOnClickListenerC2029h() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
        }
    }

    /* renamed from: com.jmfes.digitalpen.DoneDetailActivity$i */
    class RunnableC2030i implements Runnable {

        /* renamed from: com.jmfes.digitalpen.DoneDetailActivity$i$a */
        class a implements ViewTreeObserver.OnGlobalLayoutListener {
            a() {
            }

            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                Log.d("DoneDetailActivity_tag", "onGlobalLayout: ");
                DoneDetailActivity.this.f9810O.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                DoneDetailActivity.this.f9810O.setLayout(DoneDetailActivity.this.f9808M.getWidth(), DoneDetailActivity.this.f9808M.getHeight());
                DoneDetailActivity.this.f9808M.setOnTouchListener(DoneDetailActivity.this.f9810O.f9609k);
                String save_strokes0 = DoneDetailActivity.this.f9829h0.getSave_strokes0();
                String save_marks = DoneDetailActivity.this.f9829h0.getSave_marks();
                DoneDetailActivity.this.f9809N.m11595i(save_strokes0);
                DoneDetailActivity.this.f9809N.m11594h(save_marks, DoneDetailActivity.this.f9801F, DoneDetailActivity.this.f9802G, "myCanvas0");
            }
        }

        RunnableC2030i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int i6 = DoneDetailActivity.this.f9800E;
            int i7 = DoneDetailActivity.this.f9799D;
            if (i7 <= i6 && DoneDetailActivity.this.f9800E <= ((int) (DoneDetailActivity.f9796n0 * DoneDetailActivity.this.f9799D))) {
                i7 = (int) (DoneDetailActivity.this.f9800E / DoneDetailActivity.f9796n0);
            } else {
                i6 = (int) (DoneDetailActivity.f9796n0 * DoneDetailActivity.this.f9799D);
            }
            Log.e("DoneDetailActivity_tag", "width：" + i7 + "  height：" + i6);
            Log.e("DoneDetailActivity_tag", "mHeight：" + DoneDetailActivity.this.f9800E + "  SCALE：" + DoneDetailActivity.f9796n0 + "   mWidth：" + DoneDetailActivity.this.f9799D);
            StringBuilder sb = new StringBuilder();
            sb.append("width：");
            sb.append(i7);
            sb.append("  height：");
            sb.append(i6);
            Log.e("DoneDetailActivity_tag", sb.toString());
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(i7, i6);
            layoutParams.addRule(13);
            DoneDetailActivity.this.f9808M.setLayoutParams(layoutParams);
            DoneDetailActivity.this.f9810O = new CanvasFrame(DoneDetailActivity.this.f9806K);
            DoneDetailActivity doneDetailActivity = DoneDetailActivity.this;
            doneDetailActivity.f9809N = doneDetailActivity.f9810O.f9607i;
            DoneDetailActivity.this.f9809N.f9623r = "myCanvas0";
            DoneDetailActivity.this.f9808M.addView(DoneDetailActivity.this.f9810O);
            DoneDetailActivity.this.f9801F = i7;
            DoneDetailActivity.this.f9802G = i6;
            DoneDetailActivity.this.f9810O.getViewTreeObserver().addOnGlobalLayoutListener(new a());
        }
    }

    /* renamed from: com.jmfes.digitalpen.DoneDetailActivity$j */
    class RunnableC2031j implements Runnable {

        /* renamed from: com.jmfes.digitalpen.DoneDetailActivity$j$a */
        class a implements ViewTreeObserver.OnGlobalLayoutListener {
            a() {
            }

            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                Log.d("DoneDetailActivity_tag", "onGlobalLayout: ");
                DoneDetailActivity.this.f9813R.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                DoneDetailActivity.this.f9813R.setLayout(DoneDetailActivity.this.f9811P.getWidth(), DoneDetailActivity.this.f9811P.getHeight());
                DoneDetailActivity.this.f9811P.setOnTouchListener(DoneDetailActivity.this.f9813R.f9609k);
                String save_strokes1 = DoneDetailActivity.this.f9829h0.getSave_strokes1();
                String save_marks = DoneDetailActivity.this.f9829h0.getSave_marks();
                DoneDetailActivity.this.f9812Q.m11595i(save_strokes1);
                DoneDetailActivity.this.f9812Q.m11594h(save_marks, DoneDetailActivity.this.f9801F, DoneDetailActivity.this.f9802G, "myCanvas1");
            }
        }

        RunnableC2031j() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int i6 = DoneDetailActivity.this.f9800E;
            int i7 = DoneDetailActivity.this.f9799D;
            if (i7 <= i6 && DoneDetailActivity.this.f9800E <= ((int) (DoneDetailActivity.f9796n0 * DoneDetailActivity.this.f9799D))) {
                i7 = (int) (DoneDetailActivity.this.f9800E / DoneDetailActivity.f9796n0);
            } else {
                i6 = (int) (DoneDetailActivity.f9796n0 * DoneDetailActivity.this.f9799D);
            }
            Log.e("DoneDetailActivity_tag", "width：" + i7 + "  height：" + i6);
            Log.e("DoneDetailActivity_tag", "mHeight：" + DoneDetailActivity.this.f9800E + "  SCALE：" + DoneDetailActivity.f9796n0 + "   mWidth：" + DoneDetailActivity.this.f9799D);
            StringBuilder sb = new StringBuilder();
            sb.append("width：");
            sb.append(i7);
            sb.append("  height：");
            sb.append(i6);
            Log.e("DoneDetailActivity_tag", sb.toString());
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(i7, i6);
            layoutParams.addRule(13);
            DoneDetailActivity.this.f9811P.setLayoutParams(layoutParams);
            DoneDetailActivity.this.f9813R = new CanvasFrame(DoneDetailActivity.this.f9806K);
            DoneDetailActivity doneDetailActivity = DoneDetailActivity.this;
            doneDetailActivity.f9812Q = doneDetailActivity.f9813R.f9607i;
            DoneDetailActivity.this.f9812Q.f9623r = "myCanvas1";
            DoneDetailActivity.this.f9811P.addView(DoneDetailActivity.this.f9813R);
            DoneDetailActivity.this.f9801F = i7;
            DoneDetailActivity.this.f9802G = i6;
            DoneDetailActivity.this.f9813R.getViewTreeObserver().addOnGlobalLayoutListener(new a());
        }
    }

    /* renamed from: com.jmfes.digitalpen.DoneDetailActivity$k */
    class RunnableC2032k implements Runnable {

        /* renamed from: com.jmfes.digitalpen.DoneDetailActivity$k$a */
        class a implements ViewTreeObserver.OnGlobalLayoutListener {
            a() {
            }

            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                Log.d("DoneDetailActivity_tag", "onGlobalLayout: ");
                DoneDetailActivity.this.f9816U.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                DoneDetailActivity.this.f9816U.setLayout(DoneDetailActivity.this.f9814S.getWidth(), DoneDetailActivity.this.f9814S.getHeight());
                DoneDetailActivity.this.f9814S.setOnTouchListener(DoneDetailActivity.this.f9816U.f9609k);
                String save_strokes2 = DoneDetailActivity.this.f9829h0.getSave_strokes2();
                String save_marks = DoneDetailActivity.this.f9829h0.getSave_marks();
                DoneDetailActivity.this.f9815T.m11595i(save_strokes2);
                DoneDetailActivity.this.f9815T.m11594h(save_marks, DoneDetailActivity.this.f9801F, DoneDetailActivity.this.f9802G, "myCanvas2");
            }
        }

        RunnableC2032k() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int i6 = DoneDetailActivity.this.f9800E;
            int i7 = DoneDetailActivity.this.f9799D;
            if (i7 <= i6 && DoneDetailActivity.this.f9800E <= ((int) (DoneDetailActivity.f9796n0 * DoneDetailActivity.this.f9799D))) {
                i7 = (int) (DoneDetailActivity.this.f9800E / DoneDetailActivity.f9796n0);
            } else {
                i6 = (int) (DoneDetailActivity.f9796n0 * DoneDetailActivity.this.f9799D);
            }
            Log.e("DoneDetailActivity_tag", "width：" + i7 + "  height：" + i6);
            Log.e("DoneDetailActivity_tag", "mHeight：" + DoneDetailActivity.this.f9800E + "  SCALE：" + DoneDetailActivity.f9796n0 + "   mWidth：" + DoneDetailActivity.this.f9799D);
            StringBuilder sb = new StringBuilder();
            sb.append("width：");
            sb.append(i7);
            sb.append("  height：");
            sb.append(i6);
            Log.e("DoneDetailActivity_tag", sb.toString());
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(i7, i6);
            layoutParams.addRule(13);
            DoneDetailActivity.this.f9814S.setLayoutParams(layoutParams);
            DoneDetailActivity.this.f9816U = new CanvasFrame(DoneDetailActivity.this.f9806K);
            DoneDetailActivity doneDetailActivity = DoneDetailActivity.this;
            doneDetailActivity.f9815T = doneDetailActivity.f9816U.f9607i;
            DoneDetailActivity.this.f9814S.addView(DoneDetailActivity.this.f9816U);
            DoneDetailActivity.this.f9801F = i7;
            DoneDetailActivity.this.f9802G = i6;
            DoneDetailActivity.this.f9816U.getViewTreeObserver().addOnGlobalLayoutListener(new a());
        }
    }

    /* renamed from: U0 */
    private String m11675U0(String str) {
        new DisplayMetrics();
        float f6 = getResources().getDisplayMetrics().density;
        if (str == null) {
            str = "";
        }
        return "<html><head><meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0, user-scalable=no\"> <link rel=\"stylesheet\" href=\"https://www.jmfes.com/preview.css\"><style>  body{ margin:10px; word-break:break-all;width: 90%;  height:min-content;}   span { white-space: break-spaces;  } video {  width: 100%; }  img{max-width: 80%;} table {  width: 100%;max-width:380px; } </style></head><body>" + str + "</body></html>";
    }

    /* renamed from: W0 */
    private void m11676W0() {
        this.f9822a0 = (FrameLayout) findViewById(R.id.layout_debugging);
        WindowManager windowManager = (WindowManager) getSystemService("window");
        if (windowManager != null) {
            Display defaultDisplay = windowManager.getDefaultDisplay();
            this.f9799D = defaultDisplay.getWidth();
            this.f9800E = defaultDisplay.getHeight();
        }
        ((Button) findViewById(R.id.btn_clear_canvas)).setOnClickListener(new ViewOnClickListenerC2029h());
        this.f9807L = new ProgressDialog(this);
        this.f9820Y.clear();
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.note0);
        this.f9808M = linearLayout;
        linearLayout.post(new RunnableC2030i());
        LinearLayout linearLayout2 = (LinearLayout) findViewById(R.id.note1);
        this.f9811P = linearLayout2;
        linearLayout2.post(new RunnableC2031j());
        LinearLayout linearLayout3 = (LinearLayout) findViewById(R.id.note2);
        this.f9814S = linearLayout3;
        linearLayout3.post(new RunnableC2032k());
        LinearLayout linearLayout4 = (LinearLayout) findViewById(R.id.note3);
        this.f9817V = linearLayout4;
        linearLayout4.post(new RunnableC2022a());
    }

    /* renamed from: X0 */
    private void m11677X0() {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        Integer num;
        String[] strArr;
        String str8;
        TextView textView;
        String str9;
        String str10;
        StringBuilder sb;
        String str11;
        List<C1345b> list;
        List<C1384c> list2;
        String str12;
        String str13;
        int i6;
        String str14;
        String str15;
        WebView webView = (WebView) findViewById(R.id.webView_stem);
        webView.loadDataWithBaseURL(null, m11675U0(""), "text/html", "UTF-8", null);
        WebView webView2 = (WebView) findViewById(R.id.webView_answer);
        webView2.loadDataWithBaseURL(null, m11675U0(""), "text/html", "UTF-8", null);
        WebView webView3 = (WebView) findViewById(R.id.webView_explanation);
        webView3.loadDataWithBaseURL(null, m11675U0(""), "text/html", "UTF-8", null);
        TextView textView2 = (TextView) findViewById(getResources().getIdentifier("selectedAnswer", "id", getPackageName()));
        textView2.setText("");
        for (int i7 = 0; i7 < 21; i7++) {
            WebView webView4 = (WebView) findViewById(getResources().getIdentifier("opWebview" + i7, "id", getPackageName()));
            if (webView4 != null && webView4.getVisibility() == 0) {
                webView4.loadDataWithBaseURL(null, m11675U0(""), "text/html", "UTF-8", null);
                webView4.setVisibility(8);
            }
            for (int i8 = 0; i8 < 10; i8++) {
                WebView webView5 = (WebView) findViewById(getResources().getIdentifier("opWebview" + i7 + "_" + i8, "id", getPackageName()));
                if (webView5 != null && webView5.getVisibility() == 0) {
                    webView4.loadDataWithBaseURL(null, m11675U0(""), "text/html", "UTF-8", null);
                    webView5.setVisibility(8);
                }
            }
        }
        this.f9824c0.m12386l(this.f9829h0.getAssignid());
        this.f9824c0.m12392r(this.f9829h0.getQuestionid());
        String source = this.f9829h0.getSource();
        String custom_answer = this.f9829h0.getCustom_answer();
        this.f9829h0.getCustom_sub_counts();
        String name = this.f9829h0.getName();
        String stem = this.f9829h0.getStem();
        String answer = this.f9829h0.getAnswer();
        String explanation = this.f9829h0.getExplanation();
        Log.d("DoneDetailActivity_tag", answer);
        Log.d("DoneDetailActivity_tag", explanation);
        String standard_answers = this.f9829h0.getStandard_answers();
        String save_answers = this.f9829h0.getSave_answers();
        this.f9830i0 = "";
        Log.e("DoneDetailActivity_tag", "standard_answers1:" + standard_answers);
        Log.e("DoneDetailActivity_tag", "user_save_answers:" + save_answers);
        if (!source.equals("xkw")) {
            String str16 = "opWebview";
            String str17 = "id";
            TextView textView3 = textView2;
            webView.loadDataWithBaseURL(null, m11675U0(stem), "text/html", "UTF-8", null);
            String str18 = ". </span>";
            String str19 = "<span class=\"qml-op\">";
            String str20 = ":";
            webView2.loadDataWithBaseURL(null, m11675U0(answer), "text/html", "UTF-8", null);
            webView3.loadDataWithBaseURL(null, m11675U0(explanation), "text/html", "UTF-8", null);
            Log.i("DoneDetailActivity_tag", "typename=" + name);
            if (name.indexOf("选题") > -1) {
                this.f9830i0 = custom_answer;
                int i9 = 0;
                while (i9 < 4) {
                    Resources resources = getResources();
                    StringBuilder sb2 = new StringBuilder();
                    String str21 = str16;
                    sb2.append(str21);
                    sb2.append(i9);
                    WebView webView6 = (WebView) findViewById(resources.getIdentifier(sb2.toString(), str17, getPackageName()));
                    webView6.setVisibility(0);
                    String str22 = ((char) (i9 + 65)) + "";
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(str19);
                    sb3.append(str22);
                    String str23 = str18;
                    sb3.append(str23);
                    webView6.loadDataWithBaseURL(null, m11675U0(sb3.toString()), "text/html", "UTF-8", null);
                    webView6.setAlpha(1.0f);
                    webView6.setBackgroundColor(-1);
                    if (save_answers.indexOf(str22) > -1) {
                        webView6.setAlpha(0.9f);
                        textView = textView3;
                        textView.setText(save_answers);
                    } else {
                        textView = textView3;
                    }
                    i9++;
                    textView3 = textView;
                    str16 = str21;
                    str18 = str23;
                }
                return;
            }
            String str24 = str18;
            if (name.indexOf("复合题") <= -1) {
                Log.e("DoneDetailActivity_tag", "type：" + this.f9829h0.getQuestiontypename());
                return;
            }
            this.f9832k0.clear();
            if (save_answers != "") {
                str5 = ";";
                String[] split = save_answers.split(str5);
                StringBuilder sb4 = new StringBuilder();
                str6 = "parts.toString:";
                sb4.append(str6);
                sb4.append(split.toString());
                Log.e("DoneDetailActivity_tag", sb4.toString());
                int i10 = 0;
                while (i10 < split.length) {
                    Log.e("DoneDetailActivity_tag", str6 + i10 + str20 + split[i10]);
                    String str25 = split[i10];
                    this.f9832k0.put(Integer.valueOf(str25.replaceAll("[a-zA-Z]", "")), str25.replaceAll("\\d", ""));
                    i10++;
                    split = split;
                    str19 = str19;
                    str24 = str24;
                }
                str = str24;
                str2 = str19;
                str3 = "[a-zA-Z]";
                str4 = "\\d";
            } else {
                str = str24;
                str2 = str19;
                str3 = "[a-zA-Z]";
                str4 = "\\d";
                str5 = ";";
                str6 = "parts.toString:";
            }
            if (this.f9832k0.size() > 0) {
                Iterator<Integer> it = this.f9832k0.keySet().iterator();
                String str26 = "";
                while (it.hasNext()) {
                    Integer next = it.next();
                    StringBuilder sb5 = new StringBuilder();
                    sb5.append(str26);
                    Iterator<Integer> it2 = it;
                    StringBuilder sb6 = new StringBuilder();
                    sb6.append(next);
                    String str27 = str17;
                    sb6.append(this.f9832k0.get(next));
                    sb5.append(String.format("%1$7s", sb6.toString()));
                    String sb7 = sb5.toString();
                    if (next.intValue() % 5 == 0) {
                        sb7 = sb7 + "\n";
                    }
                    str26 = sb7;
                    it = it2;
                    str17 = str27;
                }
                str7 = str17;
                textView3.setText(str26);
            } else {
                str7 = str17;
            }
            this.f9830i0 = custom_answer;
            Log.e("DoneDetailActivity_tag", "custom_answer:" + custom_answer);
            String[] strArr2 = new String[0];
            if (custom_answer != null) {
                if (custom_answer.indexOf(str5) > -1) {
                    strArr2 = custom_answer.split(str5);
                }
                Log.e("DoneDetailActivity_tag", "custom_parts:" + strArr2.toString());
                int i11 = 0;
                while (i11 < strArr2.length) {
                    Log.e("DoneDetailActivity_tag", str6 + i11 + str20 + strArr2[i11]);
                    String str28 = strArr2[i11];
                    Integer valueOf = Integer.valueOf(str28.replaceAll(str3, ""));
                    str28.replaceAll(str4, "");
                    String str29 = str7;
                    WebView webView7 = (WebView) findViewById(getResources().getIdentifier(str16 + valueOf, str29, getPackageName()));
                    webView7.setAlpha(1.0f);
                    webView7.setBackgroundColor(-1);
                    webView7.setVisibility(0);
                    StringBuilder sb8 = new StringBuilder();
                    sb8.append("<span class=\"qml-op\">小题 ");
                    sb8.append(valueOf);
                    String str30 = str;
                    sb8.append(str30);
                    webView7.loadDataWithBaseURL(null, m11675U0(sb8.toString()), "text/html", "UTF-8", null);
                    webView7.setOnTouchListener(null);
                    int i12 = 0;
                    while (i12 < 4) {
                        Resources resources2 = getResources();
                        StringBuilder sb9 = new StringBuilder();
                        sb9.append(str16);
                        sb9.append(valueOf);
                        String str31 = str20;
                        sb9.append("_");
                        sb9.append(i12);
                        WebView webView8 = (WebView) findViewById(resources2.getIdentifier(sb9.toString(), str29, getPackageName()));
                        webView8.setVisibility(0);
                        String str32 = ((char) (i12 + 65)) + "";
                        webView8.setAlpha(1.0f);
                        webView8.setBackgroundColor(-1);
                        valueOf.intValue();
                        if (this.f9832k0.size() > 0) {
                            String str33 = "";
                            for (Integer num2 : this.f9832k0.keySet()) {
                                String[] strArr3 = strArr2;
                                Integer num3 = valueOf;
                                if (num2 == valueOf) {
                                    if (this.f9832k0.get(num2).indexOf(str32) > -1) {
                                        webView8.setAlpha(0.9f);
                                        str33 = "<span class=\"qml-op\"> ⭕ </span>";
                                    } else {
                                        webView8.setAlpha(1.0f);
                                        webView8.setBackgroundColor(-1);
                                        str33 = "<span class=\"qml-op\">  </span>";
                                    }
                                }
                                valueOf = num3;
                                strArr2 = strArr3;
                            }
                            num = valueOf;
                            strArr = strArr2;
                            str8 = str33;
                        } else {
                            num = valueOf;
                            strArr = strArr2;
                            str8 = "";
                        }
                        webView8.loadDataWithBaseURL(null, m11675U0(str8 + str2 + str32 + str30), "text/html", "UTF-8", null);
                        i12++;
                        valueOf = num;
                        strArr2 = strArr;
                        str20 = str31;
                    }
                    i11++;
                    str = str30;
                    str7 = str29;
                    strArr2 = strArr2;
                }
                return;
            }
            return;
        }
        C0021a c0021a = new C0021a(new C0022b());
        C1382a m136b = c0021a.m136b(stem);
        C1346c m135a = c0021a.m135a(answer);
        String str34 = save_answers;
        webView.loadDataWithBaseURL(null, m11675U0(m136b.m7581a()), "text/html", "UTF-8", null);
        String str35 = "\\d";
        String str36 = "_";
        webView2.loadDataWithBaseURL(null, m11675U0(answer), "text/html", "UTF-8", null);
        Log.e("questionBeanExplanation", explanation);
        webView3.loadDataWithBaseURL(null, m11675U0(explanation), "text/html", "UTF-8", null);
        String m7585e = m136b.m7585e();
        String str37 = "选择题";
        if (m7585e == "选择题") {
            List<C1345b> m7471a = m135a.m7471a();
            for (int i13 = 0; i13 < m7471a.size(); i13++) {
                List<C1344a> m7469a = m7471a.get(i13).m7469a();
                for (int i14 = 0; i14 < m7469a.size(); i14++) {
                    this.f9830i0 += m7469a.get(i14).m7464a();
                }
            }
            Log.e("DoneDetailActivity_tag", "standardAnswer1.toString:" + this.f9830i0.toString());
            List<C1384c> m7592a = m136b.m7582b().m7592a();
            int i15 = 0;
            while (i15 < m7592a.size()) {
                C1384c c1384c = m7592a.get(i15);
                WebView webView9 = (WebView) findViewById(getResources().getIdentifier("opWebview" + i15, "id", getPackageName()));
                webView9.setVisibility(0);
                String str38 = ((char) (i15 + 65)) + "";
                if (this.f9830i0.indexOf(str38) > -1) {
                    str15 = "<span class=\"qml-op\"> ✔ </span>";
                    str14 = str34;
                } else {
                    str14 = str34;
                    if (str14.indexOf(str38) > -1) {
                        webView9.setAlpha(0.9f);
                        str15 = "<span class=\"qml-op\"> ☒ </span>";
                    } else {
                        str15 = "<span class=\"qml-op\">  </span>";
                    }
                }
                textView2.setText(str14);
                webView9.loadDataWithBaseURL(null, m11675U0(str15 + "<span class=\"qml-op\">" + c1384c.m7596b() + ". </span>" + c1384c.m7595a()), "text/html", "UTF-8", null);
                webView9.setAlpha(1.0f);
                webView9.setBackgroundColor(-1);
                i15++;
                str34 = str14;
            }
            return;
        }
        if (m7585e != "复合题") {
            if (m7585e == "填空题") {
                Log.e("DoneDetailActivity_tag", "type填空题：" + this.f9829h0.getQuestiontypename());
                if (this.f9829h0.getQuestiontypename() == null || !this.f9829h0.getQuestiontypename().equals("判断题")) {
                    return;
                }
                List<C1345b> m7471a2 = m135a.m7471a();
                for (int i16 = 0; i16 < m7471a2.size(); i16++) {
                    List<C1344a> m7469a2 = m7471a2.get(i16).m7469a();
                    for (int i17 = 0; i17 < m7469a2.size(); i17++) {
                        this.f9830i0 += m7469a2.get(i17).m7464a();
                    }
                    Log.e("DoneDetailActivity_tag", "type填空题22：" + this.f9830i0);
                }
                if (this.f9830i0.indexOf("错误") > -1) {
                    this.f9830i0 = "错误";
                } else {
                    this.f9830i0 = "正确";
                }
                Log.e("DoneDetailActivity_tag", "type填空题33：" + this.f9830i0);
                WebView webView10 = (WebView) findViewById(getResources().getIdentifier("opWebview0", "id", getPackageName()));
                webView10.setVisibility(0);
                webView10.loadDataWithBaseURL(null, m11675U0("<span class=\"qml-op\">正确</span>"), "text/html", "UTF-8", null);
                webView10.setAlpha(1.0f);
                webView10.setBackgroundColor(-1);
                if (str34.indexOf("正确") > -1) {
                    webView10.setAlpha(0.9f);
                    textView2.setText(str34);
                }
                WebView webView11 = (WebView) findViewById(getResources().getIdentifier("opWebview1", "id", getPackageName()));
                webView11.setVisibility(0);
                webView11.loadDataWithBaseURL(null, m11675U0("<span class=\"qml-op\">错误</span>"), "text/html", "UTF-8", null);
                webView11.setAlpha(1.0f);
                webView11.setBackgroundColor(-1);
                if (str34.indexOf("错误") > -1) {
                    webView11.setAlpha(0.9f);
                    textView2.setText(str34);
                    return;
                }
                return;
            }
            return;
        }
        List<C1345b> m7471a3 = m135a.m7471a();
        this.f9832k0.clear();
        if (str34 != "") {
            str10 = ";";
            String[] split2 = str34.split(str10);
            StringBuilder sb10 = new StringBuilder();
            String str39 = "parts.toString:";
            sb10.append(str39);
            str9 = "<span class=\"qml-op\">";
            sb10.append(split2.toString());
            Log.e("DoneDetailActivity_tag", sb10.toString());
            int i18 = 0;
            while (i18 < split2.length) {
                StringBuilder sb11 = new StringBuilder();
                sb11.append(str39);
                sb11.append(i18);
                String str40 = str39;
                sb11.append(":");
                sb11.append(split2[i18]);
                Log.e("DoneDetailActivity_tag", sb11.toString());
                String str41 = split2[i18];
                this.f9832k0.put(Integer.valueOf(str41.replaceAll("[a-zA-Z]", "")), str41.replaceAll(str35, ""));
                i18++;
                split2 = split2;
                str35 = str35;
                str39 = str40;
            }
        } else {
            str9 = "<span class=\"qml-op\">";
            str10 = ";";
        }
        if (this.f9832k0.size() > 0) {
            Iterator<Integer> it3 = this.f9832k0.keySet().iterator();
            String str42 = "";
            while (it3.hasNext()) {
                Integer next2 = it3.next();
                StringBuilder sb12 = new StringBuilder();
                sb12.append(str42);
                StringBuilder sb13 = new StringBuilder();
                sb13.append(next2);
                Iterator<Integer> it4 = it3;
                sb13.append(this.f9832k0.get(next2));
                sb12.append(String.format("%1$7s", sb13.toString()));
                String sb14 = sb12.toString();
                if (next2.intValue() % 5 == 0) {
                    sb14 = sb14 + "\n";
                }
                str42 = sb14;
                it3 = it4;
            }
            textView2.setText(str42);
        }
        List<C1382a> m7584d = m136b.m7584d();
        int i19 = 0;
        while (i19 < m7584d.size()) {
            C1382a c1382a = m7584d.get(i19);
            C1345b c1345b = m7471a3.get(i19);
            List<C1382a> list3 = m7584d;
            WebView webView12 = (WebView) findViewById(getResources().getIdentifier("opWebview" + i19, "id", getPackageName()));
            webView12.setAlpha(1.0f);
            webView12.setBackgroundColor(-1);
            webView12.setVisibility(0);
            if (c1382a.m7581a() == null) {
                sb = new StringBuilder();
                sb.append("<span class=\"qml-op\">小题 ");
                sb.append(i19 + 1);
                sb.append(". </span>");
            } else {
                sb = new StringBuilder();
                sb.append("<span class=\"qml-op\">*&nbsp;&nbsp;</span>");
                sb.append(c1382a.m7581a());
            }
            webView12.loadDataWithBaseURL(null, m11675U0(sb.toString()), "text/html", "UTF-8", null);
            webView12.setOnTouchListener(null);
            String m7585e2 = c1382a.m7585e();
            this.f9833l0.clear();
            if (m7585e2 == str37) {
                List<C1344a> m7469a3 = c1345b.m7469a();
                int i20 = 0;
                while (i20 < m7469a3.size()) {
                    C1344a c1344a = m7469a3.get(i20);
                    StringBuilder sb15 = new StringBuilder();
                    List<C1344a> list4 = m7469a3;
                    sb15.append(this.f9830i0);
                    int i21 = i19 + 1;
                    sb15.append(i21);
                    sb15.append(c1344a.m7464a());
                    sb15.append(str10);
                    this.f9830i0 = sb15.toString();
                    this.f9833l0.put(Integer.valueOf(i21), c1344a.m7464a());
                    i20++;
                    m7469a3 = list4;
                    m7471a3 = m7471a3;
                }
                list = m7471a3;
                Log.e("DoneDetailActivity_tag", "standardAnswer.toString:" + this.f9830i0.toString());
                List<C1384c> m7592a2 = c1382a.m7582b().m7592a();
                int i22 = 0;
                while (i22 < m7592a2.size()) {
                    C1384c c1384c2 = m7592a2.get(i22);
                    WebView webView13 = (WebView) findViewById(getResources().getIdentifier("opWebview" + i19 + str36 + i22, "id", getPackageName()));
                    webView13.setVisibility(0);
                    webView13.setAlpha(1.0f);
                    webView13.setBackgroundColor(-1);
                    String str43 = ((char) (i22 + 65)) + "";
                    StringBuilder sb16 = new StringBuilder();
                    String str44 = str36;
                    sb16.append("subStandardAnswer.toString:");
                    sb16.append(this.f9833l0.toString());
                    Log.e("DoneDetailActivity_tag", sb16.toString());
                    Log.e("DoneDetailActivity_tag", "subAnswer.toString:" + this.f9832k0.toString());
                    Log.e("DoneDetailActivity_tag", "subAnswer.toString:" + this.f9832k0.toString());
                    if (this.f9833l0.size() > 0) {
                        Log.e("DoneDetailActivity_tag", "subStandardAnswer.size():" + this.f9833l0.size());
                        Iterator<Integer> it5 = this.f9833l0.keySet().iterator();
                        str13 = "";
                        while (it5.hasNext()) {
                            Iterator<Integer> it6 = it5;
                            Integer next3 = it5.next();
                            List<C1384c> list5 = m7592a2;
                            String str45 = str37;
                            if (next3.intValue() == i19 + 1) {
                                Log.e("DoneDetailActivity_tag", "subStandardAnswer.k:" + i19);
                                Log.e("DoneDetailActivity_tag", "subStandardAnswer.selectChar:" + str43);
                                Log.e("DoneDetailActivity_tag", "subStandardAnswer.get(key):" + this.f9833l0.get(next3));
                                Log.e("DoneDetailActivity_tag", "subAnswer.get(key):" + this.f9832k0.get(next3));
                                String str46 = this.f9833l0.get(next3);
                                String str47 = this.f9832k0.get(next3);
                                if (str46 != null) {
                                    i6 = -1;
                                    if (this.f9833l0.get(next3).indexOf(str43) > -1) {
                                        str13 = "<span class=\"qml-op\"> ✔  </span>";
                                    }
                                } else {
                                    i6 = -1;
                                }
                                str13 = (str47 == null || this.f9832k0.get(next3).indexOf(str43) <= i6) ? "<span class=\"qml-op\">  </span>" : "<span class=\"qml-op\"> ☒ </span>";
                            }
                            m7592a2 = list5;
                            it5 = it6;
                            str37 = str45;
                        }
                        list2 = m7592a2;
                        str12 = str37;
                    } else {
                        list2 = m7592a2;
                        str12 = str37;
                        str13 = "";
                    }
                    webView13.loadDataWithBaseURL(null, m11675U0(str13 + str9 + c1384c2.m7596b() + ". </span>" + c1384c2.m7595a()), "text/html", "UTF-8", null);
                    i22++;
                    str36 = str44;
                    m7592a2 = list2;
                    str37 = str12;
                }
                str11 = str36;
            } else {
                str11 = str36;
                list = m7471a3;
            }
            i19++;
            str9 = str9;
            m7584d = list3;
            str36 = str11;
            m7471a3 = list;
            str37 = str37;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Y0 */
    public void m11678Y0() {
        ActionBar m312d0 = m312d0();
        if (m312d0 != null) {
            m312d0.mo270w(this.f9829h0.getQuestiontypename());
        }
        m11677X0();
        String save_strokes0 = this.f9829h0.getSave_strokes0();
        String save_marks = this.f9829h0.getSave_marks();
        CanvasFrame.SignatureView signatureView = this.f9809N;
        if (signatureView != null) {
            signatureView.m11589b();
            this.f9809N.m11595i(save_strokes0);
            this.f9809N.m11594h(save_marks, this.f9801F, this.f9802G, "myCanvas0");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Z0 */
    public void m11679Z0() {
        String save_strokes1 = this.f9829h0.getSave_strokes1();
        String save_marks = this.f9829h0.getSave_marks();
        CanvasFrame.SignatureView signatureView = this.f9812Q;
        if (signatureView != null) {
            signatureView.m11589b();
            this.f9812Q.m11595i(save_strokes1);
            this.f9812Q.m11594h(save_marks, this.f9801F, this.f9802G, "myCanvas1");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a1 */
    public void m11680a1() {
        String save_strokes2 = this.f9829h0.getSave_strokes2();
        String save_marks = this.f9829h0.getSave_marks();
        CanvasFrame.SignatureView signatureView = this.f9815T;
        if (signatureView != null) {
            signatureView.m11589b();
            this.f9815T.m11595i(save_strokes2);
            this.f9815T.m11594h(save_marks, this.f9801F, this.f9802G, "myCanvas2");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b1 */
    public void m11681b1() {
        String save_strokes3 = this.f9829h0.getSave_strokes3();
        String save_marks = this.f9829h0.getSave_marks();
        CanvasFrame.SignatureView signatureView = this.f9818W;
        if (signatureView != null) {
            signatureView.m11589b();
            this.f9818W.m11595i(save_strokes3);
            this.f9818W.m11594h(save_marks, this.f9801F, this.f9802G, "myCanvas3");
        }
    }

    /* renamed from: V0 */
    public void m11695V0(String str) {
        String account = this.f9824c0.m12385k().getAccount();
        if (account == "" || account == null) {
            return;
        }
        this.f9823b0 = this.f9824c0.m12384j();
        String str2 = account + (System.currentTimeMillis() / 1000);
        String m12382h = this.f9824c0.m12382h();
        Log.i("DoneDetailActivity_tag", "current thread is " + Thread.currentThread().getName());
        C1906d c1906d = new C1906d();
        HashMap hashMap = new HashMap();
        hashMap.put("assignid", str2);
        hashMap.put("username", account);
        hashMap.put("question_id", m12382h);
        hashMap.put("type", str);
        String m11022r = c1906d.m11022r(hashMap);
        Log.d("DoneDetailActivity_tag", "formdata: " + m11022r);
        Log.d("DoneDetailActivity_tag", "token: " + this.f9823b0);
        this.f9825d0.m15917u(new C3117y.a().m15971h("https://www.jmfes.com//api/getPersonalAssignment").m15964a("Authorization", "bearer " + this.f9823b0).m15969f(AbstractC3118z.m15973c(m11022r, f9797o0)).m15965b()).mo15439f(new C2023b(str2));
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        view.getId();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ActionBar m312d0 = m312d0();
        if (m312d0 != null) {
            m312d0.mo270w("批阅记录");
        }
        setContentView(R.layout.todo_question_detail);
        this.f9806K = this;
        this.f9831j0 = Integer.valueOf(getIntent().getExtras().getInt("index"));
        List<QuestionBean> m12381g = this.f9824c0.m12381g();
        this.f9828g0 = m12381g;
        this.f9829h0 = m12381g.get(this.f9831j0.intValue() - 1);
        findViewById(R.id.layout_done).setVisibility(0);
        findViewById(R.id.btn_correct).setOnClickListener(new ViewOnClickListenerC2024c());
        findViewById(R.id.btn_parallel).setOnClickListener(new ViewOnClickListenerC2025d());
        findViewById(R.id.btn_more).setOnClickListener(new ViewOnClickListenerC2026e());
        findViewById(R.id.btn_next).setOnClickListener(new ViewOnClickListenerC2027f());
        findViewById(R.id.btn_last).setOnClickListener(new ViewOnClickListenerC2028g());
        m11676W0();
        this.f9820Y.clear();
        m11678Y0();
        m11679Z0();
        m11680a1();
        m11681b1();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.toolbarlinkpen, menu);
        return true;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        Log.d("DoneDetailActivity_tag", "onDestroy: MainActivity");
        super.onDestroy();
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
        if (this.f9824c0.m12379e().booleanValue()) {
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
        try {
            C2261c0.m12264a(this.f9824c0.m12385k().getAccount(), this.f9824c0.m12383i() + "|" + Settings.Secure.getString(this.f9806K.getContentResolver(), "android_id"), "作业任务详细（已完成）", "进入页面");
        } catch (Exception e6) {
            e6.printStackTrace();
        }
    }
}
