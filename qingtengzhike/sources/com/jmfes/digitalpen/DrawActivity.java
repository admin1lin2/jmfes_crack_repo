package com.jmfes.digitalpen;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.ProgressDialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.util.Log;
import android.view.Display;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.jmfes.digitalpen.CanvasFrame;
import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.Locale;
import org.greenrobot.eventbus.ThreadMode;
import p077k5.C2625c;
import p077k5.InterfaceC2634l;
import p129s3.C3324b;

/* loaded from: classes.dex */
public class DrawActivity extends Activity {

    /* renamed from: B */
    public static int f9854B = 5600;

    /* renamed from: C */
    public static int f9855C = 7920;

    /* renamed from: D */
    public static float f9856D = BigDecimal.valueOf(1.4142857142857144d).setScale(3, 4).floatValue();

    /* renamed from: i */
    private TextView f9862i;

    /* renamed from: j */
    private TextView f9863j;

    /* renamed from: k */
    private TextView f9864k;

    /* renamed from: l */
    private TextView f9865l;

    /* renamed from: m */
    private String f9866m;

    /* renamed from: n */
    private ImageView f9867n;

    /* renamed from: o */
    private Context f9868o;

    /* renamed from: p */
    private ProgressDialog f9869p;

    /* renamed from: q */
    private MyProgress f9870q;

    /* renamed from: r */
    private TextView f9871r;

    /* renamed from: s */
    private LinearLayout f9872s;

    /* renamed from: t */
    private CanvasFrame.SignatureView f9873t;

    /* renamed from: u */
    private CanvasFrame f9874u;

    /* renamed from: v */
    private TextView f9875v;

    /* renamed from: w */
    private TextView f9876w;

    /* renamed from: x */
    private TextView f9877x;

    /* renamed from: y */
    private TextView f9878y;

    /* renamed from: z */
    private TextView f9879z;

    /* renamed from: c */
    private SimpleDateFormat f9858c = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss SSS", Locale.CHINA);

    /* renamed from: f */
    private int f9859f = 1920;

    /* renamed from: g */
    private int f9860g = 1080;

    /* renamed from: h */
    private Object f9861h = new Object();

    /* renamed from: A */
    private C2294t f9857A = C2294t.m12374d();

    /* renamed from: com.jmfes.digitalpen.DrawActivity$a */
    class RunnableC2033a implements Runnable {

        /* renamed from: com.jmfes.digitalpen.DrawActivity$a$a */
        class a implements ViewTreeObserver.OnGlobalLayoutListener {
            a() {
            }

            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                Log.d("DrawActivity_tag", "onGlobalLayout: ");
                DrawActivity.this.f9874u.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                DrawActivity.this.f9874u.setLayout(DrawActivity.this.f9872s.getWidth(), DrawActivity.this.f9872s.getHeight());
                DrawActivity.this.f9872s.setOnTouchListener(DrawActivity.this.f9874u.f9609k);
            }
        }

        RunnableC2033a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int i6 = DrawActivity.this.f9860g;
            int i7 = DrawActivity.this.f9859f;
            if (DrawActivity.this.f9860g > ((int) (DrawActivity.f9856D * DrawActivity.this.f9859f))) {
                i6 = (int) (DrawActivity.f9856D * DrawActivity.this.f9859f);
            } else {
                i7 = (int) (DrawActivity.this.f9860g / DrawActivity.f9856D);
            }
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(i7, i6);
            layoutParams.addRule(13);
            DrawActivity.this.f9872s.setLayoutParams(layoutParams);
            DrawActivity.this.f9874u = new CanvasFrame(DrawActivity.this.f9868o);
            DrawActivity drawActivity = DrawActivity.this;
            drawActivity.f9873t = drawActivity.f9874u.f9607i;
            DrawActivity.this.f9874u.f9607i.setSignatureBitmap(BitmapFactory.decodeResource(DrawActivity.this.f9868o.getResources(), R.drawable.a51).copy(Bitmap.Config.ARGB_4444, true));
            DrawActivity.this.f9872s.addView(DrawActivity.this.f9874u);
            DrawActivity.this.f9874u.getViewTreeObserver().addOnGlobalLayoutListener(new a());
        }
    }

    /* renamed from: com.jmfes.digitalpen.DrawActivity$b */
    class ViewOnClickListenerC2034b implements View.OnClickListener {
        ViewOnClickListenerC2034b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            DrawActivity.this.f9873t.m11593g();
        }
    }

    /* renamed from: com.jmfes.digitalpen.DrawActivity$c */
    class ViewOnClickListenerC2035c implements View.OnClickListener {
        ViewOnClickListenerC2035c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            DrawActivity.this.f9873t.m11589b();
        }
    }

    /* renamed from: com.jmfes.digitalpen.DrawActivity$d */
    class ViewOnClickListenerC2036d implements View.OnClickListener {
        ViewOnClickListenerC2036d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            DrawActivity.this.f9857A.m12386l(Long.valueOf(Long.parseLong("11111111111")));
            DrawActivity.this.f9857A.m12392r("");
            DrawActivity.this.f9873t.m11596j(0);
        }
    }

    /* renamed from: com.jmfes.digitalpen.DrawActivity$e */
    class ViewOnClickListenerC2037e implements View.OnClickListener {
        ViewOnClickListenerC2037e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C3324b.m16736a0().m16805a1();
        }
    }

    /* renamed from: com.jmfes.digitalpen.DrawActivity$f */
    class ViewOnClickListenerC2038f implements View.OnClickListener {
        ViewOnClickListenerC2038f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C3324b.m16736a0().m16807b1();
        }
    }

    /* renamed from: com.jmfes.digitalpen.DrawActivity$g */
    class ViewOnClickListenerC2039g implements View.OnClickListener {
        ViewOnClickListenerC2039g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C3324b.m16736a0().m16780M0();
        }
    }

    /* renamed from: com.jmfes.digitalpen.DrawActivity$h */
    class ViewOnClickListenerC2040h implements View.OnClickListener {
        ViewOnClickListenerC2040h() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C3324b.m16736a0().m16782N0();
        }
    }

    /* renamed from: com.jmfes.digitalpen.DrawActivity$i */
    class ViewOnClickListenerC2041i implements View.OnClickListener {
        ViewOnClickListenerC2041i() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C3324b.m16736a0().m16790R0();
        }
    }

    /* renamed from: j */
    private void m11705j() {
        WindowManager windowManager = (WindowManager) getSystemService("window");
        if (windowManager != null) {
            Display defaultDisplay = windowManager.getDefaultDisplay();
            this.f9859f = defaultDisplay.getWidth();
            this.f9860g = defaultDisplay.getHeight();
        }
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.note);
        this.f9872s = linearLayout;
        linearLayout.post(new RunnableC2033a());
        this.f9875v = (TextView) findViewById(R.id.txt_time);
        this.f9870q = (MyProgress) findViewById(R.id.pgsBar);
        this.f9871r = (TextView) findViewById(R.id.txt_progress);
        this.f9867n = (ImageView) findViewById(R.id.img_hold);
        this.f9865l = (TextView) findViewById(R.id.txt_write);
        this.f9864k = (TextView) findViewById(R.id.txt_paper_addres);
        this.f9863j = (TextView) findViewById(R.id.txt_force);
        this.f9862i = (TextView) findViewById(R.id.txt_coordinate);
        ((Button) findViewById(R.id.btn_clear_reset)).setOnClickListener(new ViewOnClickListenerC2034b());
        ((Button) findViewById(R.id.btn_clear_canvas)).setOnClickListener(new ViewOnClickListenerC2035c());
        ((Button) findViewById(R.id.btn_save_canvas)).setOnClickListener(new ViewOnClickListenerC2036d());
        ((Button) findViewById(R.id.btn_start_receive_mode)).setOnClickListener(new ViewOnClickListenerC2037e());
        ((Button) findViewById(R.id.btn_stop_receive_mode)).setOnClickListener(new ViewOnClickListenerC2038f());
        ((Button) findViewById(R.id.btn_set_realtime_mode)).setOnClickListener(new ViewOnClickListenerC2039g());
        ((Button) findViewById(R.id.btn_set_storage_mode)).setOnClickListener(new ViewOnClickListenerC2040h());
        ((Button) findViewById(R.id.btn_hover_mode)).setOnClickListener(new ViewOnClickListenerC2041i());
        this.f9876w = (TextView) findViewById(R.id.txt_totle);
        this.f9877x = (TextView) findViewById(R.id.txt_totle_error);
        this.f9878y = (TextView) findViewById(R.id.txt_down_error);
        this.f9879z = (TextView) findViewById(R.id.txt_up_error);
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_draw);
        C2625c.m13927c().m13941o(this);
        this.f9868o = this;
        m11705j();
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        C2625c.m13927c().m13942q(this);
    }

    @InterfaceC2634l(threadMode = ThreadMode.MAIN)
    public void onGetMessage(C2284o c2284o) {
        Log.d("DrawActivity_tag", "onGetMessage: " + c2284o);
        this.f9876w.setText(String.valueOf(c2284o.f11016a));
        this.f9877x.setText(String.valueOf(c2284o.f11017b));
        this.f9878y.setText(String.valueOf(c2284o.f11018c));
        this.f9879z.setText(String.valueOf(c2284o.f11019d));
    }

    /* JADX WARN: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x00f1  */
    @p077k5.InterfaceC2634l(threadMode = org.greenrobot.eventbus.ThreadMode.MAIN)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onGetMessage(p153w3.C3459b r8) {
        /*
            Method dump skipped, instructions count: 338
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.jmfes.digitalpen.DrawActivity.onGetMessage(w3.b):void");
    }

    @Override // android.app.Activity
    protected void onPause() {
        super.onPause();
        ProgressDialog progressDialog = this.f9869p;
        if (progressDialog != null && progressDialog.isShowing()) {
            this.f9869p.dismiss();
            this.f9869p = null;
        }
        if (this.f9857A.m12379e().booleanValue()) {
            ((ActivityManager) getApplicationContext().getSystemService("activity")).moveTaskToFront(getTaskId(), 0);
        }
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        if (this.f9869p != null) {
            this.f9869p = new ProgressDialog(this.f9868o);
        }
    }
}
