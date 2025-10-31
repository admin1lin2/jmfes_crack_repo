package com.jmfes.digitalpen;

import android.annotation.SuppressLint;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.MediaController;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.VideoView;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.C0475b;
import androidx.core.content.C0502a;
import com.github.barteksc.pdfviewer.PDFView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.gson.C1906d;
import com.google.gson.C1908f;
import com.google.gson.C1927l;
import com.jmfes.digitalpen.PdfGraffitiActivity;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import okhttp3.AbstractC3118z;
import okhttp3.C3075a0;
import okhttp3.C3115w;
import okhttp3.C3116x;
import okhttp3.C3117y;
import okhttp3.InterfaceC3081e;
import okhttp3.InterfaceC3082f;
import org.json.JSONObject;
import p053h2.InterfaceC2498b;
import p053h2.InterfaceC2500d;
import p053h2.InterfaceC2502f;
import p123r3.C3302a;

/* loaded from: classes.dex */
public class PdfGraffitiActivity extends AppCompatActivity {

    /* renamed from: r0 */
    private static File f10418r0;

    /* renamed from: E */
    private Context f10422E;

    /* renamed from: F */
    private String f10423F;

    /* renamed from: G */
    private String f10424G;

    /* renamed from: H */
    private String f10425H;

    /* renamed from: I */
    private Thread f10426I;

    /* renamed from: J */
    private int f10427J;

    /* renamed from: K */
    private ProgressBar f10428K;

    /* renamed from: L */
    private TextView f10429L;

    /* renamed from: Q */
    AlertDialog f10434Q;

    /* renamed from: R */
    PDFView f10435R;

    /* renamed from: U */
    private String f10438U;

    /* renamed from: V */
    private VideoView f10439V;

    /* renamed from: W */
    private ImageView f10440W;

    /* renamed from: X */
    FloatingActionButton f10441X;

    /* renamed from: Z */
    int f10443Z;

    /* renamed from: a0 */
    private Button f10444a0;

    /* renamed from: b0 */
    private Button f10445b0;

    /* renamed from: c0 */
    private Boolean f10446c0;

    /* renamed from: d0 */
    private Boolean f10447d0;

    /* renamed from: e0 */
    private Runnable f10448e0;

    /* renamed from: f0 */
    private Path f10449f0;

    /* renamed from: g0 */
    private PathMeasure f10450g0;

    /* renamed from: h0 */
    private float f10451h0;

    /* renamed from: i0 */
    private List<List<Map<String, String>>> f10452i0;

    /* renamed from: j0 */
    private Map<String, String> f10453j0;

    /* renamed from: k0 */
    private List<Map<String, String>> f10454k0;

    /* renamed from: l0 */
    private Paint f10455l0;

    /* renamed from: m0 */
    private SparseArray<List<List<Map<String, String>>>> f10456m0;

    /* renamed from: n0 */
    private boolean f10457n0;

    /* renamed from: o0 */
    private float f10458o0;

    /* renamed from: p0 */
    private Handler f10459p0;

    /* renamed from: q0 */
    public static float f10417q0 = BigDecimal.valueOf(1.4142857142857144d).setScale(3, 4).floatValue();

    /* renamed from: s0 */
    public static final C3115w f10419s0 = C3115w.m15887e("application/json; charset=utf-8");

    /* renamed from: C */
    private int f10420C = 1920;

    /* renamed from: D */
    private int f10421D = 1080;

    /* renamed from: M */
    private boolean f10430M = false;

    /* renamed from: N */
    private boolean f10431N = false;

    /* renamed from: O */
    private String f10432O = "https://www.jmfes.com/release/";

    /* renamed from: P */
    private String f10433P = "PDF预览";

    /* renamed from: S */
    private C2294t f10436S = C2294t.m12374d();

    /* renamed from: T */
    final C3116x f10437T = new C3116x();

    /* renamed from: Y */
    private boolean f10442Y = false;

    /* renamed from: com.jmfes.digitalpen.PdfGraffitiActivity$a */
    class ViewOnClickListenerC2178a implements View.OnClickListener {
        ViewOnClickListenerC2178a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public /* synthetic */ boolean m11980b(View view, MotionEvent motionEvent) {
            int i6 = PdfGraffitiActivity.this.getResources().getConfiguration().orientation;
            PDFView pDFView = PdfGraffitiActivity.this.f10435R;
            C3302a m8262v = pDFView.m8262v(pDFView.getCurrentPage());
            Log.d("event.getY()" + PdfGraffitiActivity.this.f10435R.getCurrentPage(), motionEvent.getY() + "");
            Log.d("getCurrentYOffset()" + PdfGraffitiActivity.this.f10435R.getCurrentPage(), PdfGraffitiActivity.this.f10435R.getCurrentYOffset() + "");
            Log.d("pageRect" + PdfGraffitiActivity.this.f10435R.getCurrentPage(), m8262v.toString());
            Log.d("pdfView.getHeight();" + PdfGraffitiActivity.this.f10435R.getCurrentPage(), PdfGraffitiActivity.this.f10435R.getHeight() + "");
            float m16622a = m8262v.m16622a();
            float height = (float) PdfGraffitiActivity.this.f10435R.getHeight();
            float x5 = motionEvent.getX() - PdfGraffitiActivity.this.f10435R.getCurrentXOffset();
            float y5 = motionEvent.getY() - PdfGraffitiActivity.this.f10435R.getCurrentYOffset();
            float zoom = PdfGraffitiActivity.this.f10435R.getZoom();
            float zoom2 = PdfGraffitiActivity.this.f10435R.getZoom();
            if (height > m16622a) {
                y5 -= ((height - m16622a) * zoom2) / 2.0f;
            }
            HashMap hashMap = new HashMap();
            hashMap.put("x", Float.toString(x5));
            hashMap.put("y", Float.toString(y5));
            hashMap.put("zoom_x", Float.toString(zoom));
            hashMap.put("zoom_y", Float.toString(zoom2));
            hashMap.put("mode", PdfGraffitiActivity.this.f10447d0.booleanValue() ? "1" : "0");
            hashMap.put("orientation", String.valueOf(i6));
            StringBuilder sb = new StringBuilder();
            sb.append(PdfGraffitiActivity.this.f10447d0.booleanValue());
            sb.append("");
            Log.d("mode ifEraser", sb.toString());
            Log.d("mode ifEraser mode", (String) hashMap.get("mode"));
            PdfGraffitiActivity.this.f10454k0.add(hashMap);
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked != 0) {
                if (actionMasked == 1) {
                    Log.d("ACTION_UP", PdfGraffitiActivity.this.f10447d0 + "");
                    Log.d("ACTION_UP", PdfGraffitiActivity.this.f10452i0.toString() + "");
                    if (PdfGraffitiActivity.this.f10447d0.booleanValue()) {
                        List<List> list = (List) PdfGraffitiActivity.this.f10456m0.get(PdfGraffitiActivity.this.f10435R.getCurrentPage());
                        ArrayList arrayList = new ArrayList();
                        for (List list2 : list) {
                            Path path = new Path();
                            for (int i7 = 0; i7 < list2.size(); i7++) {
                                Map map = (Map) list2.get(i7);
                                float parseFloat = Float.parseFloat((String) map.get("x"));
                                float parseFloat2 = Float.parseFloat((String) map.get("y"));
                                float parseFloat3 = Float.parseFloat((String) map.get("zoom_x"));
                                float parseFloat4 = Float.parseFloat((String) map.get("zoom_y"));
                                float zoom3 = (parseFloat / parseFloat3) * PdfGraffitiActivity.this.f10435R.getZoom();
                                float zoom4 = (parseFloat2 / parseFloat4) * PdfGraffitiActivity.this.f10435R.getZoom();
                                if (map.get("mode") != null) {
                                }
                                if (i7 == 0) {
                                    path.moveTo(zoom3, zoom4);
                                } else {
                                    path.lineTo(zoom3, zoom4);
                                }
                            }
                            boolean m12342a = C2285o0.m12342a(path, PdfGraffitiActivity.this.f10449f0);
                            Log.d("isIntersect", m12342a + "123");
                            if (!m12342a) {
                                arrayList.add(list2);
                            }
                        }
                        PdfGraffitiActivity.this.f10454k0 = new ArrayList();
                        PdfGraffitiActivity.this.f10452i0 = arrayList;
                        PdfGraffitiActivity.this.f10449f0 = new Path();
                        PdfGraffitiActivity.this.f10456m0.put(PdfGraffitiActivity.this.f10435R.getCurrentPage(), arrayList);
                    } else {
                        PdfGraffitiActivity.this.f10452i0.add(PdfGraffitiActivity.this.f10454k0);
                        PdfGraffitiActivity.this.f10454k0 = new ArrayList();
                        PdfGraffitiActivity.this.f10449f0 = new Path();
                        PdfGraffitiActivity.this.f10456m0.put(PdfGraffitiActivity.this.f10435R.getCurrentPage(), PdfGraffitiActivity.this.f10452i0);
                    }
                    PdfGraffitiActivity pdfGraffitiActivity = PdfGraffitiActivity.this;
                    pdfGraffitiActivity.m11976a1(Integer.valueOf(pdfGraffitiActivity.f10435R.getCurrentPage()));
                } else if (actionMasked == 2) {
                    if (PdfGraffitiActivity.this.f10447d0.booleanValue()) {
                        PdfGraffitiActivity.this.f10455l0.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        PdfGraffitiActivity.this.f10455l0.setColor(0);
                    } else {
                        PdfGraffitiActivity.this.f10455l0.setXfermode(null);
                        PdfGraffitiActivity.this.f10455l0.setColor(-65536);
                    }
                    PdfGraffitiActivity.this.f10449f0.lineTo(x5, y5);
                }
                PdfGraffitiActivity.this.f10435R.invalidate();
                return false;
            }
            PdfGraffitiActivity.this.f10451h0 = x5;
            PdfGraffitiActivity.this.f10449f0.moveTo(x5, y5);
            PdfGraffitiActivity.this.f10435R.invalidate();
            return true;
        }

        @Override // android.view.View.OnClickListener
        @SuppressLint({"ClickableViewAccessibility"})
        public void onClick(View view) {
            if (!PdfGraffitiActivity.this.f10446c0.booleanValue()) {
                PdfGraffitiActivity.this.f10446c0 = Boolean.TRUE;
                PdfGraffitiActivity.this.f10444a0.setText("停止批注");
                PdfGraffitiActivity.this.f10445b0.setVisibility(0);
                PdfGraffitiActivity.this.f10447d0 = Boolean.FALSE;
                PdfGraffitiActivity.this.f10435R.setOnTouchListener(new View.OnTouchListener() { // from class: com.jmfes.digitalpen.k0
                    @Override // android.view.View.OnTouchListener
                    public final boolean onTouch(View view2, MotionEvent motionEvent) {
                        boolean m11980b;
                        m11980b = PdfGraffitiActivity.ViewOnClickListenerC2178a.this.m11980b(view2, motionEvent);
                        return m11980b;
                    }
                });
                return;
            }
            PdfGraffitiActivity pdfGraffitiActivity = PdfGraffitiActivity.this;
            Boolean bool = Boolean.FALSE;
            pdfGraffitiActivity.f10446c0 = bool;
            PdfGraffitiActivity.this.f10444a0.setText("批注");
            PdfGraffitiActivity.this.f10445b0.setVisibility(8);
            PdfGraffitiActivity.this.f10447d0 = bool;
            new GestureDetectorOnGestureListenerC2275j0(PdfGraffitiActivity.this.f10435R, new C2273i0(PdfGraffitiActivity.this.f10435R)).m12331b();
        }
    }

    /* renamed from: com.jmfes.digitalpen.PdfGraffitiActivity$b */
    class ViewOnClickListenerC2179b implements View.OnClickListener {
        ViewOnClickListenerC2179b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Button button;
            String str;
            if (PdfGraffitiActivity.this.f10447d0.booleanValue()) {
                PdfGraffitiActivity.this.f10447d0 = Boolean.FALSE;
                button = PdfGraffitiActivity.this.f10445b0;
                str = "擦除关";
            } else {
                PdfGraffitiActivity.this.f10447d0 = Boolean.TRUE;
                button = PdfGraffitiActivity.this.f10445b0;
                str = "擦除开";
            }
            button.setText(str);
        }
    }

    /* renamed from: com.jmfes.digitalpen.PdfGraffitiActivity$c */
    class ViewOnClickListenerC2180c implements View.OnClickListener {
        ViewOnClickListenerC2180c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            PdfGraffitiActivity.this.m11960X0();
        }
    }

    /* renamed from: com.jmfes.digitalpen.PdfGraffitiActivity$d */
    class DialogInterfaceOnClickListenerC2181d implements DialogInterface.OnClickListener {
        DialogInterfaceOnClickListenerC2181d() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i6) {
            PdfGraffitiActivity.this.f10431N = true;
        }
    }

    /* renamed from: com.jmfes.digitalpen.PdfGraffitiActivity$e */
    class RunnableC2182e implements Runnable {
        RunnableC2182e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (!PdfGraffitiActivity.this.f10442Y && PdfGraffitiActivity.f10418r0.exists()) {
                    PdfGraffitiActivity.this.f10459p0.sendEmptyMessage(2);
                    return;
                }
                PdfGraffitiActivity.this.f10442Y = false;
                HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(PdfGraffitiActivity.this.f10432O).openConnection();
                httpURLConnection.connect();
                int contentLength = httpURLConnection.getContentLength();
                InputStream inputStream = httpURLConnection.getInputStream();
                FileOutputStream fileOutputStream = new FileOutputStream(PdfGraffitiActivity.f10418r0);
                byte[] bArr = new byte[1024];
                int i6 = 0;
                while (true) {
                    if (PdfGraffitiActivity.this.f10431N) {
                        break;
                    }
                    int read = inputStream.read(bArr);
                    i6 += read;
                    PdfGraffitiActivity.this.f10427J = (int) ((i6 / contentLength) * 100.0f);
                    PdfGraffitiActivity.this.f10459p0.sendEmptyMessage(1);
                    if (read <= 0) {
                        PdfGraffitiActivity.this.f10459p0.sendEmptyMessage(2);
                        break;
                    }
                    fileOutputStream.write(bArr, 0, read);
                }
                fileOutputStream.close();
                inputStream.close();
            } catch (Exception e6) {
                e6.printStackTrace();
            }
        }
    }

    /* renamed from: com.jmfes.digitalpen.PdfGraffitiActivity$f */
    class HandlerC2183f extends Handler {

        /* renamed from: com.jmfes.digitalpen.PdfGraffitiActivity$f$a */
        class a implements InterfaceC2498b {
            a() {
            }

            @Override // p053h2.InterfaceC2498b
            /* renamed from: a */
            public void mo11981a(Canvas canvas, float f6, float f7, int i6) {
                PdfGraffitiActivity.this.f10455l0.setAntiAlias(true);
                PdfGraffitiActivity.this.f10455l0.setStrokeWidth(5.0f);
                PdfGraffitiActivity.this.f10455l0.setStyle(Paint.Style.STROKE);
                PdfGraffitiActivity.this.f10455l0.setStrokeCap(Paint.Cap.ROUND);
                PdfGraffitiActivity.this.f10455l0.setXfermode(null);
                PdfGraffitiActivity.this.f10455l0.setColor(-65536);
                if (PdfGraffitiActivity.this.f10447d0.booleanValue()) {
                    PdfGraffitiActivity.this.f10455l0.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                    PdfGraffitiActivity.this.f10455l0.setColor(0);
                } else {
                    PdfGraffitiActivity.this.f10455l0.setXfermode(null);
                    PdfGraffitiActivity.this.f10455l0.setColor(-65536);
                }
                for (List list : (List) PdfGraffitiActivity.this.f10456m0.get(PdfGraffitiActivity.this.f10435R.getCurrentPage())) {
                    Path path = new Path();
                    for (int i7 = 0; i7 < list.size(); i7++) {
                        Map map = (Map) list.get(i7);
                        float parseFloat = Float.parseFloat((String) map.get("x"));
                        float parseFloat2 = Float.parseFloat((String) map.get("y"));
                        float parseFloat3 = Float.parseFloat((String) map.get("zoom_x"));
                        float parseFloat4 = Float.parseFloat((String) map.get("zoom_y"));
                        float zoom = (parseFloat / parseFloat3) * PdfGraffitiActivity.this.f10435R.getZoom();
                        float zoom2 = (parseFloat2 / parseFloat4) * PdfGraffitiActivity.this.f10435R.getZoom();
                        if ((map.get("mode") == null ? "0" : (String) map.get("mode")).equals("0")) {
                            PdfGraffitiActivity.this.f10455l0.setXfermode(null);
                            PdfGraffitiActivity.this.f10455l0.setColor(-65536);
                        } else {
                            PdfGraffitiActivity.this.f10455l0.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                            PdfGraffitiActivity.this.f10455l0.setColor(0);
                        }
                        if (i7 == 0) {
                            path.moveTo(zoom, zoom2);
                        } else {
                            path.lineTo(zoom, zoom2);
                        }
                    }
                    canvas.drawPath(new Path(path), PdfGraffitiActivity.this.f10455l0);
                }
                if (PdfGraffitiActivity.this.f10449f0 != null) {
                    if (PdfGraffitiActivity.this.f10447d0.booleanValue()) {
                        PdfGraffitiActivity.this.f10455l0.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        PdfGraffitiActivity.this.f10455l0.setColor(0);
                    } else {
                        PdfGraffitiActivity.this.f10455l0.setXfermode(null);
                        PdfGraffitiActivity.this.f10455l0.setColor(-65536);
                    }
                    canvas.drawPath(PdfGraffitiActivity.this.f10449f0, PdfGraffitiActivity.this.f10455l0);
                }
            }
        }

        /* renamed from: com.jmfes.digitalpen.PdfGraffitiActivity$f$b */
        class b implements InterfaceC2502f {
            b() {
            }

            @Override // p053h2.InterfaceC2502f
            /* renamed from: a */
            public void mo11982a(int i6, int i7) {
                PdfGraffitiActivity pdfGraffitiActivity = PdfGraffitiActivity.this;
                pdfGraffitiActivity.f10443Z = i6;
                pdfGraffitiActivity.f10452i0 = (List) pdfGraffitiActivity.f10456m0.get(PdfGraffitiActivity.this.f10435R.getCurrentPage());
                if (PdfGraffitiActivity.this.f10452i0 == null) {
                    PdfGraffitiActivity.this.f10452i0 = new ArrayList();
                    PdfGraffitiActivity.this.f10456m0.put(PdfGraffitiActivity.this.f10435R.getCurrentPage(), PdfGraffitiActivity.this.f10452i0);
                }
                PdfGraffitiActivity.this.f10435R.invalidate();
            }
        }

        /* renamed from: com.jmfes.digitalpen.PdfGraffitiActivity$f$c */
        class c implements InterfaceC2500d {
            c() {
            }

            @Override // p053h2.InterfaceC2500d
            /* renamed from: a */
            public void mo11983a(int i6) {
            }
        }

        HandlerC2183f() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i6 = message.what;
            if (i6 == 1) {
                PdfGraffitiActivity.this.f10429L.setText(PdfGraffitiActivity.this.f10427J + "%");
                PdfGraffitiActivity.this.f10428K.setProgress(PdfGraffitiActivity.this.f10427J);
                return;
            }
            if (i6 != 2) {
                if (i6 != 4) {
                    return;
                }
                Toast.makeText(PdfGraffitiActivity.this.f10422E, "暂无可用的更新", 0).show();
                return;
            }
            Toast.makeText(PdfGraffitiActivity.this.f10422E, "下载完毕", 0).show();
            PdfGraffitiActivity.this.f10434Q.dismiss();
            String substring = PdfGraffitiActivity.this.f10433P.substring(PdfGraffitiActivity.this.f10433P.indexOf(".") + 1);
            try {
                if (substring.equals("mp4") || substring.equals("mp3")) {
                    PdfGraffitiActivity.this.f10435R.setVisibility(8);
                    PdfGraffitiActivity.this.f10440W.setVisibility(8);
                    PdfGraffitiActivity.this.f10439V.setVisibility(0);
                    PdfGraffitiActivity.this.f10439V.setVideoURI(Uri.parse(PdfGraffitiActivity.this.f10423F));
                    PdfGraffitiActivity.this.f10439V.setMediaController(new MediaController(PdfGraffitiActivity.this.f10422E));
                    PdfGraffitiActivity.this.f10439V.requestFocus();
                    PdfGraffitiActivity.this.f10439V.start();
                    C2261c0.m12264a(C2294t.m12374d().m12385k().getAccount(), C2294t.m12374d().m12383i(), "资料查阅", "查看视频");
                } else {
                    PdfGraffitiActivity.this.f10439V.setVisibility(8);
                    PdfGraffitiActivity.this.f10440W.setVisibility(8);
                    PdfGraffitiActivity.this.f10435R.setVisibility(0);
                    PdfGraffitiActivity.this.f10435R.setDrawingCacheEnabled(true);
                    PdfGraffitiActivity pdfGraffitiActivity = PdfGraffitiActivity.this;
                    pdfGraffitiActivity.f10458o0 = pdfGraffitiActivity.getResources().getDisplayMetrics().density * 8.0f;
                    PdfGraffitiActivity.this.f10435R.m8261u(PdfGraffitiActivity.f10418r0).m8271e(true).m8270d(true).m8268b(0).m8279m(false).m8278l(true).m8267a(true).m8277k(true).m8272f(true).m8269c(true).m8275i(new c()).m8276j(new b()).m8274h(new a()).m8273g();
                    C2261c0.m12264a(C2294t.m12374d().m12385k().getAccount(), C2294t.m12374d().m12383i(), "资料查阅", "查看pdf");
                }
            } catch (Exception e6) {
                e6.printStackTrace();
            }
        }
    }

    /* renamed from: com.jmfes.digitalpen.PdfGraffitiActivity$g */
    class C2184g implements InterfaceC3082f {

        /* renamed from: a */
        final /* synthetic */ C1906d f10469a;

        C2184g(C1906d c1906d) {
            this.f10469a = c1906d;
        }

        @Override // okhttp3.InterfaceC3082f
        /* renamed from: a */
        public void mo11529a(InterfaceC3081e interfaceC3081e, C3075a0 c3075a0) {
            try {
                JSONObject jSONObject = new JSONObject(c3075a0.m15383c().m15415l());
                String obj = new JSONObject(jSONObject.get("data").toString()).get("save_page_paths").toString();
                if (!obj.equals("-1")) {
                    C1908f m11050d = new C1927l().m11120b(PdfGraffitiActivity.this.m11977c1(obj)).m11050d();
                    for (int i6 = 0; i6 < m11050d.size(); i6++) {
                        C1908f m11050d2 = m11050d.m11050d();
                        PdfGraffitiActivity.this.f10456m0 = new SparseArray();
                        for (int i7 = 0; i7 < m11050d2.size(); i7++) {
                            PdfGraffitiActivity.this.f10456m0.put(i7, (List) this.f10469a.m11013h(m11050d2.m11048n(i7).toString(), List.class));
                        }
                    }
                }
                PdfGraffitiActivity.this.m11978n0();
            } catch (Exception e6) {
                e6.printStackTrace();
            }
        }

        @Override // okhttp3.InterfaceC3082f
        /* renamed from: b */
        public void mo11530b(InterfaceC3081e interfaceC3081e, IOException iOException) {
        }
    }

    /* renamed from: com.jmfes.digitalpen.PdfGraffitiActivity$h */
    class C2185h implements InterfaceC3082f {
        C2185h() {
        }

        @Override // okhttp3.InterfaceC3082f
        /* renamed from: a */
        public void mo11529a(InterfaceC3081e interfaceC3081e, C3075a0 c3075a0) {
            c3075a0.m15383c().m15415l();
        }

        @Override // okhttp3.InterfaceC3082f
        /* renamed from: b */
        public void mo11530b(InterfaceC3081e interfaceC3081e, IOException iOException) {
        }
    }

    public PdfGraffitiActivity() {
        Boolean bool = Boolean.FALSE;
        this.f10446c0 = bool;
        this.f10447d0 = bool;
        this.f10448e0 = new RunnableC2182e();
        this.f10449f0 = new Path();
        this.f10450g0 = new PathMeasure();
        this.f10452i0 = new ArrayList();
        this.f10453j0 = new HashMap();
        this.f10454k0 = new ArrayList();
        this.f10455l0 = new Paint();
        this.f10456m0 = new SparseArray<>();
        this.f10457n0 = false;
        this.f10459p0 = new HandlerC2183f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: X0 */
    public void m11960X0() {
        if (C0502a.m2896a(this, "android.permission.READ_EXTERNAL_STORAGE") == 0 && C0502a.m2896a(this, "android.permission.WRITE_EXTERNAL_STORAGE") == 0) {
            m11961b1();
        } else {
            C0475b.m2819p(this, new String[]{"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"}, 1002);
        }
    }

    /* renamed from: b1 */
    private void m11961b1() {
    }

    /* renamed from: o0 */
    private void m11962o0() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this.f10422E);
        File externalStoragePublicDirectory = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS);
        Log.e("pdfUrl:", this.f10432O + "|11111111111");
        if (this.f10432O.equals("")) {
            return;
        }
        this.f10424G = this.f10432O.substring(this.f10432O.lastIndexOf(47) + 1);
        System.out.println("文件名: " + this.f10424G);
        Log.e("fileName:", this.f10424G + "");
        int lastIndexOf = this.f10424G.lastIndexOf(46);
        this.f10425H = this.f10424G.substring(0, lastIndexOf);
        String substring = this.f10424G.substring(lastIndexOf + 1);
        Log.e("fileName2:", this.f10425H + "");
        Log.e("fileType:", substring + "");
        if (substring.equals("doc") || substring.equals("docx") || substring.equals("ppt") || substring.equals("pptx") || substring.equals("png") || substring.equals("jpg") || substring.equals("jpeg")) {
            StringBuilder sb = new StringBuilder();
            sb.append(externalStoragePublicDirectory);
            String str = File.separator;
            sb.append(str);
            sb.append(this.f10425H);
            sb.append(".pdf");
            this.f10423F = sb.toString();
            f10418r0 = new File(externalStoragePublicDirectory, str + this.f10425H + ".pdf");
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this.f10425H);
            sb2.append(".pdf");
            this.f10424G = sb2.toString();
        } else {
            StringBuilder sb3 = new StringBuilder();
            sb3.append(externalStoragePublicDirectory);
            String str2 = File.separator;
            sb3.append(str2);
            sb3.append(this.f10424G);
            this.f10423F = sb3.toString();
            f10418r0 = new File(externalStoragePublicDirectory, str2 + this.f10424G);
        }
        builder.setCancelable(false);
        builder.setTitle("正在下载");
        View inflate = LayoutInflater.from(this.f10422E).inflate(R.layout.progress, (ViewGroup) null);
        this.f10428K = (ProgressBar) inflate.findViewById(R.id.progress);
        this.f10429L = (TextView) inflate.findViewById(R.id.txtStatus);
        builder.setView(inflate);
        builder.setNegativeButton("取消", new DialogInterfaceOnClickListenerC2181d());
        this.f10434Q = builder.show();
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x004b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: Y0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String m11974Y0(java.lang.String r5) {
        /*
            r4 = this;
            if (r5 == 0) goto L54
            int r0 = r5.length()
            if (r0 != 0) goto L9
            goto L54
        L9:
            java.io.ByteArrayOutputStream r0 = new java.io.ByteArrayOutputStream
            r0.<init>()
            r1 = 0
            java.util.zip.GZIPOutputStream r2 = new java.util.zip.GZIPOutputStream     // Catch: java.lang.Throwable -> L21 java.io.IOException -> L23
            r2.<init>(r0)     // Catch: java.lang.Throwable -> L21 java.io.IOException -> L23
            byte[] r1 = r5.getBytes()     // Catch: java.io.IOException -> L1f java.lang.Throwable -> L47
            r2.write(r1)     // Catch: java.io.IOException -> L1f java.lang.Throwable -> L47
            r2.close()     // Catch: java.io.IOException -> L30
            goto L34
        L1f:
            r1 = move-exception
            goto L27
        L21:
            r5 = move-exception
            goto L49
        L23:
            r2 = move-exception
            r3 = r2
            r2 = r1
            r1 = r3
        L27:
            r1.printStackTrace()     // Catch: java.lang.Throwable -> L47
            if (r2 == 0) goto L34
            r2.close()     // Catch: java.io.IOException -> L30
            goto L34
        L30:
            r1 = move-exception
            r1.printStackTrace()
        L34:
            int r1 = android.os.Build.VERSION.SDK_INT
            r2 = 26
            if (r1 < r2) goto L46
            java.util.Base64$Encoder r5 = com.jmfes.digitalpen.C2270h.m12320a()
            byte[] r0 = r0.toByteArray()
            java.lang.String r5 = com.jmfes.digitalpen.C2272i.m12324a(r5, r0)
        L46:
            return r5
        L47:
            r5 = move-exception
            r1 = r2
        L49:
            if (r1 == 0) goto L53
            r1.close()     // Catch: java.io.IOException -> L4f
            goto L53
        L4f:
            r0 = move-exception
            r0.printStackTrace()
        L53:
            throw r5
        L54:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.jmfes.digitalpen.PdfGraffitiActivity.m11974Y0(java.lang.String):java.lang.String");
    }

    /* renamed from: Z0 */
    public void m11975Z0(Integer num) {
        if (this.f10432O.equals("")) {
            return;
        }
        String substring = this.f10432O.substring(this.f10432O.lastIndexOf(47) + 1);
        this.f10424G = substring;
        this.f10425H = this.f10424G.substring(0, substring.lastIndexOf(46));
        C2294t m12374d = C2294t.m12374d();
        this.f10436S = m12374d;
        String account = m12374d.m12385k().getAccount();
        this.f10438U = this.f10436S.m12384j();
        this.f10436S.m12382h();
        C1906d c1906d = new C1906d();
        HashMap hashMap = new HashMap();
        hashMap.put("username", account);
        hashMap.put("file_id", this.f10425H);
        this.f10437T.m15917u(new C3117y.a().m15971h("https://www.jmfes.com//api/getSaveBookMarks").m15964a("Authorization", "bearer " + this.f10438U).m15969f(AbstractC3118z.m15973c(c1906d.m11022r(hashMap), f10419s0)).m15965b()).mo15439f(new C2184g(c1906d));
    }

    /* renamed from: a1 */
    public String m11976a1(Integer num) {
        C2294t m12374d = C2294t.m12374d();
        this.f10436S = m12374d;
        String account = m12374d.m12385k().getAccount();
        this.f10438U = this.f10436S.m12384j();
        this.f10436S.m12382h();
        ArrayList arrayList = new ArrayList();
        for (int i6 = 0; i6 < this.f10456m0.size(); i6++) {
            new ArrayList();
            arrayList.add(this.f10456m0.get(i6));
        }
        C1906d c1906d = new C1906d();
        String m11974Y0 = m11974Y0(c1906d.m11022r(arrayList));
        try {
            new C1927l().m11120b(m11977c1(m11974Y0)).m11050d();
        } catch (Exception e6) {
            e6.printStackTrace();
        }
        if (account != "" && account != null) {
            HashMap hashMap = new HashMap();
            hashMap.put("username", account);
            hashMap.put("file_id", this.f10425H);
            hashMap.put("save_page_paths", m11974Y0);
            this.f10437T.m15917u(new C3117y.a().m15971h("https://www.jmfes.com//api/setSaveBookMarks").m15964a("Authorization", "bearer " + this.f10438U).m15969f(AbstractC3118z.m15973c(c1906d.m11022r(hashMap), f10419s0)).m15965b()).mo15439f(new C2185h());
        }
        return m11974Y0;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:29:0x003d
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1179)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    /* renamed from: c1 */
    public java.lang.String m11977c1(java.lang.String r8) {
        /*
            r7 = this;
            r0 = 0
            if (r8 != 0) goto L4
            return r0
        L4:
            java.io.ByteArrayOutputStream r1 = new java.io.ByteArrayOutputStream
            r1.<init>()
            int r2 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Throwable -> L52 java.io.IOException -> L55
            r3 = 26
            if (r2 < r3) goto L18
            java.util.Base64$Decoder r2 = com.jmfes.digitalpen.C2266f.m12308a()     // Catch: java.lang.Throwable -> L52 java.io.IOException -> L55
            byte[] r8 = com.jmfes.digitalpen.C2268g.m12310a(r2, r8)     // Catch: java.lang.Throwable -> L52 java.io.IOException -> L55
            goto L19
        L18:
            r8 = r0
        L19:
            java.io.ByteArrayInputStream r2 = new java.io.ByteArrayInputStream     // Catch: java.lang.Throwable -> L52 java.io.IOException -> L55
            r2.<init>(r8)     // Catch: java.lang.Throwable -> L52 java.io.IOException -> L55
            java.util.zip.GZIPInputStream r8 = new java.util.zip.GZIPInputStream     // Catch: java.lang.Throwable -> L4c java.io.IOException -> L4e
            r8.<init>(r2)     // Catch: java.lang.Throwable -> L4c java.io.IOException -> L4e
            r3 = 1024(0x400, float:1.435E-42)
            byte[] r3 = new byte[r3]     // Catch: java.lang.Throwable -> L41 java.io.IOException -> L46
        L27:
            int r4 = r8.read(r3)     // Catch: java.lang.Throwable -> L41 java.io.IOException -> L46
            r5 = -1
            if (r4 == r5) goto L33
            r5 = 0
            r1.write(r3, r5, r4)     // Catch: java.lang.Throwable -> L41 java.io.IOException -> L46
            goto L27
        L33:
            java.lang.String r0 = r1.toString()     // Catch: java.lang.Throwable -> L41 java.io.IOException -> L46
            r8.close()     // Catch: java.io.IOException -> L3a
        L3a:
            r2.close()     // Catch: java.io.IOException -> L3d
        L3d:
            r1.close()     // Catch: java.io.IOException -> L68
            goto L68
        L41:
            r0 = move-exception
            r6 = r0
            r0 = r8
            r8 = r6
            goto L6c
        L46:
            r3 = move-exception
            r6 = r2
            r2 = r8
            r8 = r3
            r3 = r6
            goto L58
        L4c:
            r8 = move-exception
            goto L6c
        L4e:
            r8 = move-exception
            r3 = r2
            r2 = r0
            goto L58
        L52:
            r8 = move-exception
            r2 = r0
            goto L6c
        L55:
            r8 = move-exception
            r2 = r0
            r3 = r2
        L58:
            r8.printStackTrace()     // Catch: java.lang.Throwable -> L69
            if (r2 == 0) goto L62
            r2.close()     // Catch: java.io.IOException -> L61
            goto L62
        L61:
        L62:
            if (r3 == 0) goto L3d
            r3.close()     // Catch: java.io.IOException -> L3d
            goto L3d
        L68:
            return r0
        L69:
            r8 = move-exception
            r0 = r2
            r2 = r3
        L6c:
            if (r0 == 0) goto L73
            r0.close()     // Catch: java.io.IOException -> L72
            goto L73
        L72:
        L73:
            if (r2 == 0) goto L78
            r2.close()     // Catch: java.io.IOException -> L78
        L78:
            r1.close()     // Catch: java.io.IOException -> L7b
        L7b:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.jmfes.digitalpen.PdfGraffitiActivity.m11977c1(java.lang.String):java.lang.String");
    }

    /* renamed from: n0 */
    public void m11978n0() {
        Thread thread = new Thread(this.f10448e0);
        this.f10426I = thread;
        thread.start();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i6, int i7, Intent intent) {
        super.onActivityResult(i6, i7, intent);
        if (i6 == 1001 && i7 == -1) {
            Toast.makeText(this, "签名并保存成功！", 0).show();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f10422E = this;
        setContentView(R.layout.activity_pdf_graffiti);
        this.f10444a0 = (Button) findViewById(R.id.btn_pen);
        this.f10445b0 = (Button) findViewById(R.id.btn_eraser);
        this.f10444a0.setOnClickListener(new ViewOnClickListenerC2178a());
        this.f10445b0.setOnClickListener(new ViewOnClickListenerC2179b());
        this.f10435R = (PDFView) findViewById(R.id.pdf_view);
        this.f10439V = (VideoView) findViewById(R.id.video_view);
        this.f10440W = (ImageView) findViewById(R.id.imageView);
        FloatingActionButton floatingActionButton = (FloatingActionButton) findViewById(R.id.pdf_fab);
        this.f10441X = floatingActionButton;
        floatingActionButton.setOnClickListener(new ViewOnClickListenerC2180c());
        this.f10432O = "https://www.jmfes.com/storage/file/20240801/demo.pdf";
        Bundle extras = getIntent().getExtras();
        this.f10432O = extras.getString("pdfUrl");
        this.f10433P = extras.getString("pdfName");
        ActionBar m312d0 = m312d0();
        if (m312d0 != null) {
            m312d0.mo270w(this.f10433P);
        }
        try {
            if (Build.VERSION.SDK_INT >= 23) {
                String[] strArr = {"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.ACCESS_WIFI_STATE", "android.permission.INTERNET"};
                ArrayList arrayList = new ArrayList();
                for (int i6 = 0; i6 < 4; i6++) {
                    if (C0502a.m2896a(this.f10422E, strArr[i6]) != 0) {
                        arrayList.add(strArr[i6]);
                    }
                }
                if (arrayList.size() <= 0) {
                    m11962o0();
                    m11975Z0(0);
                } else {
                    C0475b.m2819p(this, strArr, 100);
                }
            }
        } catch (Exception e6) {
            Toast.makeText(this.f10422E, "自动更新异常：" + e6.getMessage(), 0).show();
        }
        try {
            C2261c0.m12264a(C2294t.m12374d().m12385k().getAccount(), C2294t.m12374d().m12383i(), "资料查阅", "进入页面");
        } catch (Exception e7) {
            e7.printStackTrace();
        }
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.toolbarrefresh, menu);
        return true;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        VideoView videoView = this.f10439V;
        if (videoView != null) {
            videoView.suspend();
        }
        this.f10435R.m8242U();
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        int itemId = menuItem.getItemId();
        if (itemId == 16908332) {
            onBackPressed();
        } else if (itemId == R.id.refresh_pdf) {
            this.f10442Y = true;
            m11978n0();
        }
        return true;
    }
}
