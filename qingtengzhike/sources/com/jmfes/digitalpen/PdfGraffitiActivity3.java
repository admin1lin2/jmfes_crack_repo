package com.jmfes.digitalpen;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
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
import com.google.gson.AbstractC1911i;
import com.google.gson.C1906d;
import com.google.gson.C1908f;
import com.google.gson.C1927l;
import com.jmfes.digitalpen.PdfGraffitiActivity3;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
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

/* loaded from: classes.dex */
public class PdfGraffitiActivity3 extends AppCompatActivity {

    /* renamed from: t0 */
    private static File f10527t0;

    /* renamed from: E */
    private Context f10531E;

    /* renamed from: F */
    private String f10532F;

    /* renamed from: G */
    private String f10533G;

    /* renamed from: H */
    private String f10534H;

    /* renamed from: I */
    private Thread f10535I;

    /* renamed from: J */
    private int f10536J;

    /* renamed from: K */
    private ProgressBar f10537K;

    /* renamed from: L */
    private TextView f10538L;

    /* renamed from: Q */
    AlertDialog f10543Q;

    /* renamed from: R */
    PDFView f10544R;

    /* renamed from: U */
    private String f10547U;

    /* renamed from: V */
    private VideoView f10548V;

    /* renamed from: W */
    private ImageView f10549W;

    /* renamed from: X */
    FloatingActionButton f10550X;

    /* renamed from: Z */
    int f10552Z;

    /* renamed from: a0 */
    private Button f10553a0;

    /* renamed from: b0 */
    private Button f10554b0;

    /* renamed from: c0 */
    private Boolean f10555c0;

    /* renamed from: d0 */
    private Boolean f10556d0;

    /* renamed from: e0 */
    private Runnable f10557e0;

    /* renamed from: f0 */
    private Path f10558f0;

    /* renamed from: g0 */
    private PathMeasure f10559g0;

    /* renamed from: h0 */
    private float f10560h0;

    /* renamed from: i0 */
    private List<List<Map<String, Float>>> f10561i0;

    /* renamed from: j0 */
    private Map<String, Float> f10562j0;

    /* renamed from: k0 */
    private List<Map<String, Float>> f10563k0;

    /* renamed from: l0 */
    private List<Path> f10564l0;

    /* renamed from: m0 */
    private Paint f10565m0;

    /* renamed from: n0 */
    private SparseArray<List<Path>> f10566n0;

    /* renamed from: o0 */
    private boolean f10567o0;

    /* renamed from: p0 */
    private SparseArray<List<List<Map<String, Float>>>> f10568p0;

    /* renamed from: q0 */
    private float f10569q0;

    /* renamed from: r0 */
    private Handler f10570r0;

    /* renamed from: s0 */
    public static float f10526s0 = BigDecimal.valueOf(1.4142857142857144d).setScale(3, 4).floatValue();

    /* renamed from: u0 */
    public static final C3115w f10528u0 = C3115w.m15887e("application/json; charset=utf-8");

    /* renamed from: C */
    private int f10529C = 1920;

    /* renamed from: D */
    private int f10530D = 1080;

    /* renamed from: M */
    private boolean f10539M = false;

    /* renamed from: N */
    private boolean f10540N = false;

    /* renamed from: O */
    private String f10541O = "https://www.jmfes.com/release/";

    /* renamed from: P */
    private String f10542P = "PDF预览";

    /* renamed from: S */
    private C2294t f10545S = C2294t.m12374d();

    /* renamed from: T */
    final C3116x f10546T = new C3116x();

    /* renamed from: Y */
    private boolean f10551Y = false;

    /* renamed from: com.jmfes.digitalpen.PdfGraffitiActivity3$a */
    class ViewOnClickListenerC2193a implements View.OnClickListener {
        ViewOnClickListenerC2193a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (!PdfGraffitiActivity3.this.f10555c0.booleanValue()) {
                PdfGraffitiActivity3.this.f10555c0 = Boolean.TRUE;
                PdfGraffitiActivity3.this.f10554b0.setVisibility(0);
            } else {
                PdfGraffitiActivity3.this.f10555c0 = Boolean.FALSE;
                PdfGraffitiActivity3.this.f10554b0.setVisibility(8);
                PdfGraffitiActivity3.this.f10544R.setOnTouchListener(null);
            }
        }
    }

    /* renamed from: com.jmfes.digitalpen.PdfGraffitiActivity3$b */
    class ViewOnClickListenerC2194b implements View.OnClickListener {
        ViewOnClickListenerC2194b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            PdfGraffitiActivity3 pdfGraffitiActivity3;
            Boolean bool;
            if (PdfGraffitiActivity3.this.f10556d0.booleanValue()) {
                pdfGraffitiActivity3 = PdfGraffitiActivity3.this;
                bool = Boolean.FALSE;
            } else {
                pdfGraffitiActivity3 = PdfGraffitiActivity3.this;
                bool = Boolean.TRUE;
            }
            pdfGraffitiActivity3.f10556d0 = bool;
        }
    }

    /* renamed from: com.jmfes.digitalpen.PdfGraffitiActivity3$c */
    class ViewOnClickListenerC2195c implements View.OnClickListener {
        ViewOnClickListenerC2195c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            PdfGraffitiActivity3.this.m12054d1();
        }
    }

    /* renamed from: com.jmfes.digitalpen.PdfGraffitiActivity3$d */
    class DialogInterfaceOnClickListenerC2196d implements DialogInterface.OnClickListener {
        DialogInterfaceOnClickListenerC2196d() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i6) {
            PdfGraffitiActivity3.this.f10540N = true;
        }
    }

    /* renamed from: com.jmfes.digitalpen.PdfGraffitiActivity3$e */
    class RunnableC2197e implements Runnable {
        RunnableC2197e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (!PdfGraffitiActivity3.this.f10551Y && PdfGraffitiActivity3.f10527t0.exists()) {
                    PdfGraffitiActivity3.this.f10570r0.sendEmptyMessage(2);
                    return;
                }
                PdfGraffitiActivity3.this.f10551Y = false;
                Log.d("pdfUrl:", PdfGraffitiActivity3.this.f10541O + "");
                HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(PdfGraffitiActivity3.this.f10541O).openConnection();
                httpURLConnection.connect();
                int contentLength = httpURLConnection.getContentLength();
                InputStream inputStream = httpURLConnection.getInputStream();
                FileOutputStream fileOutputStream = new FileOutputStream(PdfGraffitiActivity3.f10527t0);
                byte[] bArr = new byte[1024];
                int i6 = 0;
                while (true) {
                    if (PdfGraffitiActivity3.this.f10540N) {
                        break;
                    }
                    int read = inputStream.read(bArr);
                    i6 += read;
                    PdfGraffitiActivity3.this.f10536J = (int) ((i6 / contentLength) * 100.0f);
                    PdfGraffitiActivity3.this.f10570r0.sendEmptyMessage(1);
                    if (read <= 0) {
                        PdfGraffitiActivity3.this.f10570r0.sendEmptyMessage(2);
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

    /* renamed from: com.jmfes.digitalpen.PdfGraffitiActivity3$f */
    class HandlerC2198f extends Handler {

        /* renamed from: com.jmfes.digitalpen.PdfGraffitiActivity3$f$a */
        class a implements InterfaceC2498b {
            a() {
            }

            @Override // p053h2.InterfaceC2498b
            /* renamed from: a */
            public void mo11981a(Canvas canvas, float f6, float f7, int i6) {
                PdfGraffitiActivity3.this.f10565m0.setColor(-65536);
                PdfGraffitiActivity3.this.f10565m0.setAntiAlias(true);
                PdfGraffitiActivity3.this.f10565m0.setStrokeWidth(5.0f);
                PdfGraffitiActivity3.this.f10565m0.setStyle(Paint.Style.STROKE);
                PdfGraffitiActivity3.this.f10565m0.setStrokeCap(Paint.Cap.ROUND);
                for (List list : (List) PdfGraffitiActivity3.this.f10568p0.get(PdfGraffitiActivity3.this.f10544R.getCurrentPage())) {
                    Log.d("line", list.toString());
                    Path path = new Path();
                    for (int i7 = 0; i7 < list.size(); i7++) {
                        Map map = (Map) list.get(i7);
                        float floatValue = ((Float) map.get("x")).floatValue() / ((Float) map.get("zoom_x")).floatValue();
                        float floatValue2 = ((Float) map.get("y")).floatValue() / ((Float) map.get("zoom_y")).floatValue();
                        Log.d("temp_dot" + i7, map.toString());
                        if (i7 == 0) {
                            path.moveTo(floatValue, floatValue2);
                        } else {
                            path.lineTo(floatValue, floatValue2);
                        }
                    }
                }
                PdfGraffitiActivity3 pdfGraffitiActivity3 = PdfGraffitiActivity3.this;
                pdfGraffitiActivity3.f10564l0 = (List) pdfGraffitiActivity3.f10566n0.get(PdfGraffitiActivity3.this.f10544R.getCurrentPage());
                Iterator it = PdfGraffitiActivity3.this.f10564l0.iterator();
                while (it.hasNext()) {
                    canvas.drawPath((Path) it.next(), PdfGraffitiActivity3.this.f10565m0);
                }
                if (PdfGraffitiActivity3.this.f10558f0 != null) {
                    canvas.drawPath(PdfGraffitiActivity3.this.f10558f0, PdfGraffitiActivity3.this.f10565m0);
                }
            }
        }

        /* renamed from: com.jmfes.digitalpen.PdfGraffitiActivity3$f$b */
        class b implements InterfaceC2502f {
            b() {
            }

            @Override // p053h2.InterfaceC2502f
            /* renamed from: a */
            public void mo11982a(int i6, int i7) {
                PdfGraffitiActivity3 pdfGraffitiActivity3 = PdfGraffitiActivity3.this;
                pdfGraffitiActivity3.f10552Z = i6;
                pdfGraffitiActivity3.f10564l0 = (List) pdfGraffitiActivity3.f10566n0.get(PdfGraffitiActivity3.this.f10544R.getCurrentPage());
                if (PdfGraffitiActivity3.this.f10564l0 == null) {
                    PdfGraffitiActivity3.this.f10564l0 = new ArrayList();
                    PdfGraffitiActivity3.this.f10566n0.put(PdfGraffitiActivity3.this.f10544R.getCurrentPage(), PdfGraffitiActivity3.this.f10564l0);
                }
                Log.d("pagePaths", PdfGraffitiActivity3.this.f10566n0.size() + "");
                PdfGraffitiActivity3 pdfGraffitiActivity32 = PdfGraffitiActivity3.this;
                pdfGraffitiActivity32.f10561i0 = (List) pdfGraffitiActivity32.f10568p0.get(PdfGraffitiActivity3.this.f10544R.getCurrentPage());
                if (PdfGraffitiActivity3.this.f10561i0 == null) {
                    PdfGraffitiActivity3.this.f10561i0 = new ArrayList();
                    PdfGraffitiActivity3.this.f10568p0.put(PdfGraffitiActivity3.this.f10544R.getCurrentPage(), PdfGraffitiActivity3.this.f10561i0);
                }
                PdfGraffitiActivity3.this.f10544R.invalidate();
            }
        }

        /* renamed from: com.jmfes.digitalpen.PdfGraffitiActivity3$f$c */
        class c implements InterfaceC2500d {
            c() {
            }

            @Override // p053h2.InterfaceC2500d
            /* renamed from: a */
            public void mo11983a(int i6) {
            }
        }

        HandlerC2198f() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public /* synthetic */ boolean m12074b(View view, MotionEvent motionEvent) {
            String str;
            if (motionEvent.getPointerCount() >= 2) {
                PdfGraffitiActivity3.this.f10567o0 = false;
                return false;
            }
            PdfGraffitiActivity3.this.f10567o0 = true;
            if (!PdfGraffitiActivity3.this.f10567o0) {
                return false;
            }
            float x5 = motionEvent.getX() - PdfGraffitiActivity3.this.f10544R.getCurrentXOffset();
            float y5 = motionEvent.getY() - PdfGraffitiActivity3.this.f10544R.getCurrentYOffset();
            float zoom = PdfGraffitiActivity3.this.f10544R.getZoom();
            float zoom2 = PdfGraffitiActivity3.this.f10544R.getZoom();
            HashMap hashMap = new HashMap();
            hashMap.put("x", Float.valueOf(x5));
            hashMap.put("y", Float.valueOf(y5));
            hashMap.put("zoom_x", Float.valueOf(zoom));
            hashMap.put("zoom_y", Float.valueOf(zoom2));
            PdfGraffitiActivity3.this.f10563k0.add(hashMap);
            int action = motionEvent.getAction();
            if (action != 0) {
                if (action == 1) {
                    Log.d("pathToJson1", C2271h0.m12323c(new Path(PdfGraffitiActivity3.this.f10558f0)));
                    Log.d("line", PdfGraffitiActivity3.this.f10563k0.toString());
                    PdfGraffitiActivity3.this.f10564l0.add(new Path(PdfGraffitiActivity3.this.f10558f0));
                    PdfGraffitiActivity3.this.f10561i0.add(PdfGraffitiActivity3.this.f10563k0);
                    PdfGraffitiActivity3.this.f10558f0 = new Path();
                    PdfGraffitiActivity3.this.f10563k0 = new ArrayList();
                    PdfGraffitiActivity3.this.f10566n0.put(PdfGraffitiActivity3.this.f10544R.getCurrentPage(), PdfGraffitiActivity3.this.f10564l0);
                    PdfGraffitiActivity3.this.f10568p0.put(PdfGraffitiActivity3.this.f10544R.getCurrentPage(), PdfGraffitiActivity3.this.f10561i0);
                    PdfGraffitiActivity3 pdfGraffitiActivity3 = PdfGraffitiActivity3.this;
                    pdfGraffitiActivity3.m12070g1(Integer.valueOf(pdfGraffitiActivity3.f10544R.getCurrentPage()));
                } else if (action == 2) {
                    PdfGraffitiActivity3.this.f10558f0.lineTo(x5, y5);
                    str = "point lineTo";
                }
                PdfGraffitiActivity3.this.f10544R.invalidate();
                return motionEvent.getAction() != 2 || Math.abs(motionEvent.getX() - PdfGraffitiActivity3.this.f10560h0) < PdfGraffitiActivity3.this.f10569q0;
            }
            PdfGraffitiActivity3.this.f10560h0 = x5;
            PdfGraffitiActivity3.this.f10558f0.moveTo(x5, y5);
            str = "point moveTo";
            Log.d(str, hashMap.toString());
            PdfGraffitiActivity3.this.f10544R.invalidate();
            return true;
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i6 = message.what;
            if (i6 == 1) {
                PdfGraffitiActivity3.this.f10538L.setText(PdfGraffitiActivity3.this.f10536J + "%");
                PdfGraffitiActivity3.this.f10537K.setProgress(PdfGraffitiActivity3.this.f10536J);
                return;
            }
            if (i6 != 2) {
                if (i6 != 4) {
                    return;
                }
                Toast.makeText(PdfGraffitiActivity3.this.f10531E, "暂无可用的更新", 0).show();
                return;
            }
            Toast.makeText(PdfGraffitiActivity3.this.f10531E, "下载完毕", 0).show();
            PdfGraffitiActivity3.this.f10543Q.dismiss();
            String substring = PdfGraffitiActivity3.this.f10542P.substring(PdfGraffitiActivity3.this.f10542P.indexOf(".") + 1);
            Log.d("FILETYPE:", substring + "");
            Log.d("pdfFile.getPath():", PdfGraffitiActivity3.f10527t0.getPath() + "");
            Log.d("filePath:", PdfGraffitiActivity3.this.f10532F + "");
            try {
                if (substring.equals("mp4") || substring.equals("mp3")) {
                    PdfGraffitiActivity3.this.f10544R.setVisibility(8);
                    PdfGraffitiActivity3.this.f10549W.setVisibility(8);
                    PdfGraffitiActivity3.this.f10548V.setVisibility(0);
                    PdfGraffitiActivity3.this.f10548V.setVideoURI(Uri.parse(PdfGraffitiActivity3.this.f10532F));
                    PdfGraffitiActivity3.this.f10548V.setMediaController(new MediaController(PdfGraffitiActivity3.this.f10531E));
                    PdfGraffitiActivity3.this.f10548V.requestFocus();
                    PdfGraffitiActivity3.this.f10548V.start();
                    C2261c0.m12264a(C2294t.m12374d().m12385k().getAccount(), C2294t.m12374d().m12383i(), "资料查阅", "查看视频");
                } else {
                    PdfGraffitiActivity3.this.f10548V.setVisibility(8);
                    PdfGraffitiActivity3.this.f10549W.setVisibility(8);
                    PdfGraffitiActivity3.this.f10544R.setVisibility(0);
                    PdfGraffitiActivity3.this.f10544R.setDrawingCacheEnabled(true);
                    PdfGraffitiActivity3 pdfGraffitiActivity3 = PdfGraffitiActivity3.this;
                    pdfGraffitiActivity3.f10569q0 = pdfGraffitiActivity3.getResources().getDisplayMetrics().density * 8.0f;
                    PdfGraffitiActivity3.this.f10544R.m8261u(PdfGraffitiActivity3.f10527t0).m8271e(true).m8270d(true).m8268b(0).m8279m(false).m8278l(true).m8267a(true).m8277k(true).m8272f(true).m8269c(true).m8275i(new c()).m8276j(new b()).m8279m(false).m8269c(true).m8270d(true).m8274h(new a()).m8273g();
                    PdfGraffitiActivity3.this.f10544R.setOnTouchListener(new View.OnTouchListener() { // from class: com.jmfes.digitalpen.m0
                        @Override // android.view.View.OnTouchListener
                        public final boolean onTouch(View view, MotionEvent motionEvent) {
                            boolean m12074b;
                            m12074b = PdfGraffitiActivity3.HandlerC2198f.this.m12074b(view, motionEvent);
                            return m12074b;
                        }
                    });
                    C2261c0.m12264a(C2294t.m12374d().m12385k().getAccount(), C2294t.m12374d().m12383i(), "资料查阅", "查看pdf");
                }
            } catch (Exception e6) {
                e6.printStackTrace();
            }
        }
    }

    /* renamed from: com.jmfes.digitalpen.PdfGraffitiActivity3$g */
    class C2199g implements InterfaceC3082f {

        /* renamed from: a */
        final /* synthetic */ C1906d f10580a;

        C2199g(C1906d c1906d) {
            this.f10580a = c1906d;
        }

        @Override // okhttp3.InterfaceC3082f
        /* renamed from: a */
        public void mo11529a(InterfaceC3081e interfaceC3081e, C3075a0 c3075a0) {
            try {
                String m15415l = c3075a0.m15383c().m15415l();
                Log.d("GraffitiGetStr", "respGetStr: " + m15415l);
                JSONObject jSONObject = new JSONObject(m15415l);
                String obj = new JSONObject(jSONObject.get("data").toString()).get("save_page_paths").toString();
                if (!obj.equals("-1")) {
                    C1908f m11050d = new C1927l().m11120b(PdfGraffitiActivity3.this.m12071i1(obj)).m11050d();
                    Log.d("repMarksArray", "repMarksArray: " + m11050d);
                    Log.d("repMarksArray", "repMarksArray.size(): " + m11050d.size());
                    for (int i6 = 0; i6 < m11050d.size(); i6++) {
                        C1908f m11050d2 = m11050d.m11050d();
                        Log.d("pagePaths page" + i6, m11050d2.size() + "");
                        PdfGraffitiActivity3.this.f10566n0 = new SparseArray();
                        for (int i7 = 0; i7 < m11050d2.size(); i7++) {
                            AbstractC1911i m11048n = m11050d2.m11048n(i7);
                            Log.d("PointStr" + i7, m11048n.toString());
                            List list = (List) this.f10580a.m11013h(m11048n.toString(), List.class);
                            PdfGraffitiActivity3.this.f10564l0 = new ArrayList();
                            Log.d("pointsList size", list.size() + "");
                            for (int i8 = 0; i8 < list.size(); i8++) {
                                Path m12322b = C2271h0.m12322b((String) list.get(i8));
                                Log.d("paths listDots" + i7, m12322b.toString());
                                PdfGraffitiActivity3.this.f10564l0.add(m12322b);
                            }
                            PdfGraffitiActivity3.this.f10566n0.put(i7, PdfGraffitiActivity3.this.f10564l0);
                            PdfGraffitiActivity3.this.f10564l0 = new ArrayList();
                        }
                        Log.d("", PdfGraffitiActivity3.this.f10564l0.size() + "");
                    }
                }
                PdfGraffitiActivity3.this.m12072n0();
            } catch (Exception e6) {
                e6.printStackTrace();
            }
        }

        @Override // okhttp3.InterfaceC3082f
        /* renamed from: b */
        public void mo11530b(InterfaceC3081e interfaceC3081e, IOException iOException) {
        }
    }

    /* renamed from: com.jmfes.digitalpen.PdfGraffitiActivity3$h */
    class C2200h implements InterfaceC3082f {
        C2200h() {
        }

        @Override // okhttp3.InterfaceC3082f
        /* renamed from: a */
        public void mo11529a(InterfaceC3081e interfaceC3081e, C3075a0 c3075a0) {
            Log.d("GraffitiRespStr", "respStr: " + c3075a0.m15383c().m15415l());
        }

        @Override // okhttp3.InterfaceC3082f
        /* renamed from: b */
        public void mo11530b(InterfaceC3081e interfaceC3081e, IOException iOException) {
        }
    }

    public PdfGraffitiActivity3() {
        Boolean bool = Boolean.FALSE;
        this.f10555c0 = bool;
        this.f10556d0 = bool;
        this.f10557e0 = new RunnableC2197e();
        this.f10558f0 = new Path();
        this.f10559g0 = new PathMeasure();
        this.f10561i0 = new ArrayList();
        this.f10562j0 = new HashMap();
        this.f10563k0 = new ArrayList();
        this.f10564l0 = new ArrayList();
        this.f10565m0 = new Paint();
        this.f10566n0 = new SparseArray<>();
        this.f10567o0 = false;
        this.f10568p0 = new SparseArray<>();
        this.f10570r0 = new HandlerC2198f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d1 */
    public void m12054d1() {
        if (C0502a.m2896a(this, "android.permission.READ_EXTERNAL_STORAGE") == 0 && C0502a.m2896a(this, "android.permission.WRITE_EXTERNAL_STORAGE") == 0) {
            m12055h1();
        } else {
            C0475b.m2819p(this, new String[]{"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"}, 1002);
        }
    }

    /* renamed from: h1 */
    private void m12055h1() {
    }

    /* renamed from: o0 */
    private void m12056o0() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this.f10531E);
        File externalStoragePublicDirectory = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS);
        Log.e("pdfUrl:", this.f10541O + "|11111111111");
        if (this.f10541O.equals("")) {
            return;
        }
        this.f10533G = this.f10541O.substring(this.f10541O.lastIndexOf(47) + 1);
        System.out.println("文件名: " + this.f10533G);
        Log.e("fileName:", this.f10533G + "");
        int lastIndexOf = this.f10533G.lastIndexOf(46);
        this.f10534H = this.f10533G.substring(0, lastIndexOf);
        String substring = this.f10533G.substring(lastIndexOf + 1);
        Log.e("fileName2:", this.f10534H + "");
        Log.e("fileType:", substring + "");
        if (substring.equals("doc") || substring.equals("docx") || substring.equals("ppt") || substring.equals("pptx") || substring.equals("png") || substring.equals("jpg") || substring.equals("jpeg")) {
            StringBuilder sb = new StringBuilder();
            sb.append(externalStoragePublicDirectory);
            String str = File.separator;
            sb.append(str);
            sb.append(this.f10534H);
            sb.append(".pdf");
            this.f10532F = sb.toString();
            f10527t0 = new File(externalStoragePublicDirectory, str + this.f10534H + ".pdf");
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this.f10534H);
            sb2.append(".pdf");
            this.f10533G = sb2.toString();
        } else {
            StringBuilder sb3 = new StringBuilder();
            sb3.append(externalStoragePublicDirectory);
            String str2 = File.separator;
            sb3.append(str2);
            sb3.append(this.f10533G);
            this.f10532F = sb3.toString();
            f10527t0 = new File(externalStoragePublicDirectory, str2 + this.f10533G);
        }
        builder.setCancelable(false);
        builder.setTitle("正在下载");
        View inflate = LayoutInflater.from(this.f10531E).inflate(R.layout.progress, (ViewGroup) null);
        this.f10537K = (ProgressBar) inflate.findViewById(R.id.progress);
        this.f10538L = (TextView) inflate.findViewById(R.id.txtStatus);
        builder.setView(inflate);
        builder.setNegativeButton("取消", new DialogInterfaceOnClickListenerC2196d());
        this.f10543Q = builder.show();
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x004b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: e1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String m12068e1(java.lang.String r5) {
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
        throw new UnsupportedOperationException("Method not decompiled: com.jmfes.digitalpen.PdfGraffitiActivity3.m12068e1(java.lang.String):java.lang.String");
    }

    /* renamed from: f1 */
    public void m12069f1(Integer num) {
        if (this.f10541O.equals("")) {
            return;
        }
        String substring = this.f10541O.substring(this.f10541O.lastIndexOf(47) + 1);
        this.f10533G = substring;
        this.f10534H = this.f10533G.substring(0, substring.lastIndexOf(46));
        C2294t m12374d = C2294t.m12374d();
        this.f10545S = m12374d;
        String account = m12374d.m12385k().getAccount();
        this.f10547U = this.f10545S.m12384j();
        this.f10545S.m12382h();
        C1906d c1906d = new C1906d();
        HashMap hashMap = new HashMap();
        hashMap.put("username", account);
        hashMap.put("file_id", this.f10534H);
        String m11022r = c1906d.m11022r(hashMap);
        Log.d("GraffitiGet", "formdata: " + m11022r);
        this.f10546T.m15917u(new C3117y.a().m15971h("https://www.jmfes.com//api/getSaveBookMarks").m15964a("Authorization", "bearer " + this.f10547U).m15969f(AbstractC3118z.m15973c(m11022r, f10528u0)).m15965b()).mo15439f(new C2199g(c1906d));
    }

    /* renamed from: g1 */
    public String m12070g1(Integer num) {
        C2294t m12374d = C2294t.m12374d();
        this.f10545S = m12374d;
        String account = m12374d.m12385k().getAccount();
        this.f10547U = this.f10545S.m12384j();
        this.f10545S.m12382h();
        Log.d("pagePaths save", this.f10566n0.toString());
        ArrayList arrayList = new ArrayList();
        Log.d("pages size", this.f10566n0.size() + "");
        for (int i6 = 0; i6 < this.f10566n0.size(); i6++) {
            new ArrayList();
            List<Path> list = this.f10566n0.get(i6);
            ArrayList arrayList2 = new ArrayList();
            Log.d("paths size", list.size() + "");
            for (int i7 = 0; i7 < list.size(); i7++) {
                arrayList2.add(C2271h0.m12323c(list.get(i7)));
            }
            arrayList.add(arrayList2);
        }
        C1906d c1906d = new C1906d();
        String m11022r = c1906d.m11022r(arrayList);
        Log.d("toJson", m11022r);
        Log.d("pagePathsStr", "pagePathsStr: " + m11022r);
        String m12068e1 = m12068e1(m11022r);
        Log.d("compressedPagePaths", "compressedPagePaths: " + m12068e1);
        String m12071i1 = m12071i1(m12068e1);
        Log.d("uncompressedBookMarks", "uncompressedBookMarks: " + m12071i1);
        try {
            C1927l c1927l = new C1927l();
            Log.d("repMarksArray", "parser.parse(uncompressedBookMarks): " + c1927l.m11120b(m12071i1).toString());
            Log.d("repMarksArray", "repMarksArray: " + c1927l.m11120b(m12071i1).m11050d().toString());
        } catch (Exception e6) {
            e6.printStackTrace();
        }
        if (account != "" && account != null) {
            HashMap hashMap = new HashMap();
            hashMap.put("username", account);
            hashMap.put("file_id", this.f10534H);
            hashMap.put("save_page_paths", m12068e1);
            String m11022r2 = c1906d.m11022r(hashMap);
            Log.d("GraffitiSave", "formdata: " + m11022r2);
            this.f10546T.m15917u(new C3117y.a().m15971h("https://www.jmfes.com//api/setSaveBookMarks").m15964a("Authorization", "bearer " + this.f10547U).m15969f(AbstractC3118z.m15973c(m11022r2, f10528u0)).m15965b()).mo15439f(new C2200h());
        }
        return m12068e1;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:29:0x003d
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1179)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    /* renamed from: i1 */
    public java.lang.String m12071i1(java.lang.String r8) {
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
        throw new UnsupportedOperationException("Method not decompiled: com.jmfes.digitalpen.PdfGraffitiActivity3.m12071i1(java.lang.String):java.lang.String");
    }

    /* renamed from: n0 */
    public void m12072n0() {
        Thread thread = new Thread(this.f10557e0);
        this.f10535I = thread;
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
        this.f10531E = this;
        setContentView(R.layout.activity_pdf_graffiti);
        this.f10553a0 = (Button) findViewById(R.id.btn_pen);
        this.f10554b0 = (Button) findViewById(R.id.btn_eraser);
        this.f10553a0.setOnClickListener(new ViewOnClickListenerC2193a());
        this.f10554b0.setOnClickListener(new ViewOnClickListenerC2194b());
        this.f10544R = (PDFView) findViewById(R.id.pdf_view);
        this.f10548V = (VideoView) findViewById(R.id.video_view);
        this.f10549W = (ImageView) findViewById(R.id.imageView);
        FloatingActionButton floatingActionButton = (FloatingActionButton) findViewById(R.id.pdf_fab);
        this.f10550X = floatingActionButton;
        floatingActionButton.setOnClickListener(new ViewOnClickListenerC2195c());
        this.f10541O = "https://www.jmfes.com/storage/file/20240801/demo.pdf";
        Bundle extras = getIntent().getExtras();
        Log.d("DOCLIST:", extras.getString("pdfUrl"));
        this.f10541O = extras.getString("pdfUrl");
        this.f10542P = extras.getString("pdfName");
        ActionBar m312d0 = m312d0();
        if (m312d0 != null) {
            m312d0.mo270w(this.f10542P);
        }
        try {
            if (Build.VERSION.SDK_INT >= 23) {
                String[] strArr = {"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.ACCESS_WIFI_STATE", "android.permission.INTERNET"};
                ArrayList arrayList = new ArrayList();
                for (int i6 = 0; i6 < 4; i6++) {
                    if (C0502a.m2896a(this.f10531E, strArr[i6]) != 0) {
                        arrayList.add(strArr[i6]);
                    }
                }
                if (arrayList.size() <= 0) {
                    m12056o0();
                    m12069f1(0);
                } else {
                    C0475b.m2819p(this, strArr, 100);
                }
            }
        } catch (Exception e6) {
            Toast.makeText(this.f10531E, "自动更新异常：" + e6.getMessage(), 0).show();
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
        VideoView videoView = this.f10548V;
        if (videoView != null) {
            videoView.suspend();
        }
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        int itemId = menuItem.getItemId();
        if (itemId == 16908332) {
            onBackPressed();
        } else if (itemId == R.id.refresh_pdf) {
            this.f10551Y = true;
            m12072n0();
        }
        return true;
    }
}
