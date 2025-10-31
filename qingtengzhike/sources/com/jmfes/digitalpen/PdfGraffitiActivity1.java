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
import com.jmfes.digitalpen.PdfGraffitiActivity1;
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

/* loaded from: classes.dex */
public class PdfGraffitiActivity1 extends AppCompatActivity {

    /* renamed from: r0 */
    private static File f10473r0;

    /* renamed from: E */
    private Context f10477E;

    /* renamed from: F */
    private String f10478F;

    /* renamed from: G */
    private String f10479G;

    /* renamed from: H */
    private String f10480H;

    /* renamed from: I */
    private Thread f10481I;

    /* renamed from: J */
    private int f10482J;

    /* renamed from: K */
    private ProgressBar f10483K;

    /* renamed from: L */
    private TextView f10484L;

    /* renamed from: Q */
    AlertDialog f10489Q;

    /* renamed from: R */
    PDFView f10490R;

    /* renamed from: U */
    private String f10493U;

    /* renamed from: V */
    private VideoView f10494V;

    /* renamed from: W */
    private ImageView f10495W;

    /* renamed from: X */
    FloatingActionButton f10496X;

    /* renamed from: Z */
    int f10498Z;

    /* renamed from: a0 */
    private Button f10499a0;

    /* renamed from: b0 */
    private Button f10500b0;

    /* renamed from: c0 */
    private Boolean f10501c0;

    /* renamed from: d0 */
    private Boolean f10502d0;

    /* renamed from: e0 */
    private Runnable f10503e0;

    /* renamed from: f0 */
    private Path f10504f0;

    /* renamed from: g0 */
    private PathMeasure f10505g0;

    /* renamed from: h0 */
    private float f10506h0;

    /* renamed from: i0 */
    private List<List<Map<String, Float>>> f10507i0;

    /* renamed from: j0 */
    private Map<String, Float> f10508j0;

    /* renamed from: k0 */
    private List<Map<String, Float>> f10509k0;

    /* renamed from: l0 */
    private Paint f10510l0;

    /* renamed from: m0 */
    private SparseArray<List<List<Map<String, Float>>>> f10511m0;

    /* renamed from: n0 */
    private boolean f10512n0;

    /* renamed from: o0 */
    private float f10513o0;

    /* renamed from: p0 */
    private Handler f10514p0;

    /* renamed from: q0 */
    public static float f10472q0 = BigDecimal.valueOf(1.4142857142857144d).setScale(3, 4).floatValue();

    /* renamed from: s0 */
    public static final C3115w f10474s0 = C3115w.m15887e("application/json; charset=utf-8");

    /* renamed from: C */
    private int f10475C = 1920;

    /* renamed from: D */
    private int f10476D = 1080;

    /* renamed from: M */
    private boolean f10485M = false;

    /* renamed from: N */
    private boolean f10486N = false;

    /* renamed from: O */
    private String f10487O = "https://www.jmfes.com/release/";

    /* renamed from: P */
    private String f10488P = "PDF预览";

    /* renamed from: S */
    private C2294t f10491S = C2294t.m12374d();

    /* renamed from: T */
    final C3116x f10492T = new C3116x();

    /* renamed from: Y */
    private boolean f10497Y = false;

    /* renamed from: com.jmfes.digitalpen.PdfGraffitiActivity1$a */
    class ViewOnClickListenerC2186a implements View.OnClickListener {
        ViewOnClickListenerC2186a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (!PdfGraffitiActivity1.this.f10501c0.booleanValue()) {
                PdfGraffitiActivity1.this.f10501c0 = Boolean.TRUE;
                PdfGraffitiActivity1.this.f10500b0.setVisibility(0);
            } else {
                PdfGraffitiActivity1.this.f10501c0 = Boolean.FALSE;
                PdfGraffitiActivity1.this.f10500b0.setVisibility(8);
                PdfGraffitiActivity1.this.f10490R.setOnTouchListener(null);
            }
        }
    }

    /* renamed from: com.jmfes.digitalpen.PdfGraffitiActivity1$b */
    class ViewOnClickListenerC2187b implements View.OnClickListener {
        ViewOnClickListenerC2187b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            PdfGraffitiActivity1 pdfGraffitiActivity1;
            Boolean bool;
            if (PdfGraffitiActivity1.this.f10502d0.booleanValue()) {
                pdfGraffitiActivity1 = PdfGraffitiActivity1.this;
                bool = Boolean.FALSE;
            } else {
                pdfGraffitiActivity1 = PdfGraffitiActivity1.this;
                bool = Boolean.TRUE;
            }
            pdfGraffitiActivity1.f10502d0 = bool;
        }
    }

    /* renamed from: com.jmfes.digitalpen.PdfGraffitiActivity1$c */
    class ViewOnClickListenerC2188c implements View.OnClickListener {
        ViewOnClickListenerC2188c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            PdfGraffitiActivity1.this.m12006W0();
        }
    }

    /* renamed from: com.jmfes.digitalpen.PdfGraffitiActivity1$d */
    class DialogInterfaceOnClickListenerC2189d implements DialogInterface.OnClickListener {
        DialogInterfaceOnClickListenerC2189d() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i6) {
            PdfGraffitiActivity1.this.f10486N = true;
        }
    }

    /* renamed from: com.jmfes.digitalpen.PdfGraffitiActivity1$e */
    class RunnableC2190e implements Runnable {
        RunnableC2190e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (!PdfGraffitiActivity1.this.f10497Y && PdfGraffitiActivity1.f10473r0.exists()) {
                    PdfGraffitiActivity1.this.f10514p0.sendEmptyMessage(2);
                    return;
                }
                PdfGraffitiActivity1.this.f10497Y = false;
                Log.d("pdfUrl:", PdfGraffitiActivity1.this.f10487O + "");
                HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(PdfGraffitiActivity1.this.f10487O).openConnection();
                httpURLConnection.connect();
                int contentLength = httpURLConnection.getContentLength();
                InputStream inputStream = httpURLConnection.getInputStream();
                FileOutputStream fileOutputStream = new FileOutputStream(PdfGraffitiActivity1.f10473r0);
                byte[] bArr = new byte[1024];
                int i6 = 0;
                while (true) {
                    if (PdfGraffitiActivity1.this.f10486N) {
                        break;
                    }
                    int read = inputStream.read(bArr);
                    i6 += read;
                    PdfGraffitiActivity1.this.f10482J = (int) ((i6 / contentLength) * 100.0f);
                    PdfGraffitiActivity1.this.f10514p0.sendEmptyMessage(1);
                    if (read <= 0) {
                        PdfGraffitiActivity1.this.f10514p0.sendEmptyMessage(2);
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

    /* renamed from: com.jmfes.digitalpen.PdfGraffitiActivity1$f */
    class HandlerC2191f extends Handler {

        /* renamed from: com.jmfes.digitalpen.PdfGraffitiActivity1$f$a */
        class a implements InterfaceC2498b {
            a() {
            }

            @Override // p053h2.InterfaceC2498b
            /* renamed from: a */
            public void mo11981a(Canvas canvas, float f6, float f7, int i6) {
                PdfGraffitiActivity1.this.f10510l0.setColor(-65536);
                PdfGraffitiActivity1.this.f10510l0.setAntiAlias(true);
                PdfGraffitiActivity1.this.f10510l0.setStrokeWidth(5.0f);
                PdfGraffitiActivity1.this.f10510l0.setStyle(Paint.Style.STROKE);
                PdfGraffitiActivity1.this.f10510l0.setStrokeCap(Paint.Cap.ROUND);
                for (List list : (List) PdfGraffitiActivity1.this.f10511m0.get(PdfGraffitiActivity1.this.f10490R.getCurrentPage())) {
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
                    Log.d("pathToJson", C2271h0.m12323c(new Path(PdfGraffitiActivity1.this.f10504f0)));
                    canvas.drawPath(new Path(path), PdfGraffitiActivity1.this.f10510l0);
                }
                if (PdfGraffitiActivity1.this.f10504f0 != null) {
                    Log.d("currentPath pathToJson", C2271h0.m12323c(new Path(PdfGraffitiActivity1.this.f10504f0)));
                    canvas.drawPath(PdfGraffitiActivity1.this.f10504f0, PdfGraffitiActivity1.this.f10510l0);
                }
                Log.d("pagePaths drawall", PdfGraffitiActivity1.this.f10511m0.toString());
            }
        }

        /* renamed from: com.jmfes.digitalpen.PdfGraffitiActivity1$f$b */
        class b implements InterfaceC2502f {
            b() {
            }

            @Override // p053h2.InterfaceC2502f
            /* renamed from: a */
            public void mo11982a(int i6, int i7) {
                PdfGraffitiActivity1.this.f10498Z = i6;
                Log.d("pagePaths", PdfGraffitiActivity1.this.f10511m0.size() + "");
                PdfGraffitiActivity1 pdfGraffitiActivity1 = PdfGraffitiActivity1.this;
                pdfGraffitiActivity1.f10507i0 = (List) pdfGraffitiActivity1.f10511m0.get(PdfGraffitiActivity1.this.f10490R.getCurrentPage());
                if (PdfGraffitiActivity1.this.f10507i0 == null) {
                    PdfGraffitiActivity1.this.f10507i0 = new ArrayList();
                    PdfGraffitiActivity1.this.f10511m0.put(PdfGraffitiActivity1.this.f10490R.getCurrentPage(), PdfGraffitiActivity1.this.f10507i0);
                }
                PdfGraffitiActivity1.this.f10490R.invalidate();
            }
        }

        /* renamed from: com.jmfes.digitalpen.PdfGraffitiActivity1$f$c */
        class c implements InterfaceC2500d {
            c() {
            }

            @Override // p053h2.InterfaceC2500d
            /* renamed from: a */
            public void mo11983a(int i6) {
            }
        }

        HandlerC2191f() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public /* synthetic */ boolean m12024b(View view, MotionEvent motionEvent) {
            float x5 = motionEvent.getX() - PdfGraffitiActivity1.this.f10490R.getCurrentXOffset();
            float y5 = motionEvent.getY() - PdfGraffitiActivity1.this.f10490R.getCurrentYOffset();
            float zoom = PdfGraffitiActivity1.this.f10490R.getZoom();
            float zoom2 = PdfGraffitiActivity1.this.f10490R.getZoom();
            PdfGraffitiActivity1.this.f10508j0.put("x", Float.valueOf(x5));
            PdfGraffitiActivity1.this.f10508j0.put("y", Float.valueOf(y5));
            PdfGraffitiActivity1.this.f10508j0.put("zoom_x", Float.valueOf(zoom));
            PdfGraffitiActivity1.this.f10508j0.put("zoom_y", Float.valueOf(zoom2));
            PdfGraffitiActivity1.this.f10509k0.add(PdfGraffitiActivity1.this.f10508j0);
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked != 0) {
                if (actionMasked == 1) {
                    PdfGraffitiActivity1.this.f10507i0.add(PdfGraffitiActivity1.this.f10509k0);
                    PdfGraffitiActivity1.this.f10504f0 = new Path();
                    PdfGraffitiActivity1.this.f10511m0.put(PdfGraffitiActivity1.this.f10490R.getCurrentPage(), PdfGraffitiActivity1.this.f10507i0);
                    Log.d("PagePaths ACTION_UP", PdfGraffitiActivity1.this.f10511m0.toString());
                } else if (actionMasked == 2) {
                    PdfGraffitiActivity1.this.f10504f0.lineTo(x5, y5);
                }
                PdfGraffitiActivity1.this.f10490R.invalidate();
                return false;
            }
            PdfGraffitiActivity1.this.f10506h0 = x5;
            PdfGraffitiActivity1.this.f10504f0.moveTo(x5, y5);
            PdfGraffitiActivity1.this.f10490R.invalidate();
            return true;
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i6 = message.what;
            if (i6 == 1) {
                PdfGraffitiActivity1.this.f10484L.setText(PdfGraffitiActivity1.this.f10482J + "%");
                PdfGraffitiActivity1.this.f10483K.setProgress(PdfGraffitiActivity1.this.f10482J);
                return;
            }
            if (i6 != 2) {
                if (i6 != 4) {
                    return;
                }
                Toast.makeText(PdfGraffitiActivity1.this.f10477E, "暂无可用的更新", 0).show();
                return;
            }
            Toast.makeText(PdfGraffitiActivity1.this.f10477E, "下载完毕", 0).show();
            PdfGraffitiActivity1.this.f10489Q.dismiss();
            String substring = PdfGraffitiActivity1.this.f10488P.substring(PdfGraffitiActivity1.this.f10488P.indexOf(".") + 1);
            Log.d("FILETYPE:", substring + "");
            Log.d("pdfFile.getPath():", PdfGraffitiActivity1.f10473r0.getPath() + "");
            Log.d("filePath:", PdfGraffitiActivity1.this.f10478F + "");
            try {
                if (substring.equals("mp4") || substring.equals("mp3")) {
                    PdfGraffitiActivity1.this.f10490R.setVisibility(8);
                    PdfGraffitiActivity1.this.f10495W.setVisibility(8);
                    PdfGraffitiActivity1.this.f10494V.setVisibility(0);
                    PdfGraffitiActivity1.this.f10494V.setVideoURI(Uri.parse(PdfGraffitiActivity1.this.f10478F));
                    PdfGraffitiActivity1.this.f10494V.setMediaController(new MediaController(PdfGraffitiActivity1.this.f10477E));
                    PdfGraffitiActivity1.this.f10494V.requestFocus();
                    PdfGraffitiActivity1.this.f10494V.start();
                    C2261c0.m12264a(C2294t.m12374d().m12385k().getAccount(), C2294t.m12374d().m12383i(), "资料查阅", "查看视频");
                } else {
                    PdfGraffitiActivity1.this.f10494V.setVisibility(8);
                    PdfGraffitiActivity1.this.f10495W.setVisibility(8);
                    PdfGraffitiActivity1.this.f10490R.setVisibility(0);
                    PdfGraffitiActivity1.this.f10490R.setDrawingCacheEnabled(true);
                    PdfGraffitiActivity1 pdfGraffitiActivity1 = PdfGraffitiActivity1.this;
                    pdfGraffitiActivity1.f10513o0 = pdfGraffitiActivity1.getResources().getDisplayMetrics().density * 8.0f;
                    PdfGraffitiActivity1.this.f10490R.m8261u(PdfGraffitiActivity1.f10473r0).m8271e(true).m8270d(true).m8268b(0).m8279m(false).m8278l(true).m8267a(true).m8277k(true).m8272f(true).m8269c(true).m8275i(new c()).m8276j(new b()).m8274h(new a()).m8273g();
                    PdfGraffitiActivity1.this.f10490R.setOnTouchListener(new View.OnTouchListener() { // from class: com.jmfes.digitalpen.l0
                        @Override // android.view.View.OnTouchListener
                        public final boolean onTouch(View view, MotionEvent motionEvent) {
                            boolean m12024b;
                            m12024b = PdfGraffitiActivity1.HandlerC2191f.this.m12024b(view, motionEvent);
                            return m12024b;
                        }
                    });
                    C2261c0.m12264a(C2294t.m12374d().m12385k().getAccount(), C2294t.m12374d().m12383i(), "资料查阅", "查看pdf");
                }
            } catch (Exception e6) {
                e6.printStackTrace();
            }
        }
    }

    /* renamed from: com.jmfes.digitalpen.PdfGraffitiActivity1$g */
    class C2192g implements InterfaceC3082f {

        /* renamed from: a */
        final /* synthetic */ C1906d f10524a;

        C2192g(C1906d c1906d) {
            this.f10524a = c1906d;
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
                    C1908f m11050d = new C1927l().m11120b(PdfGraffitiActivity1.this.m12021Z0(obj)).m11050d();
                    Log.d("repMarksArray", "repMarksArray: " + m11050d);
                    Log.d("repMarksArray", "repMarksArray.size(): " + m11050d.size());
                    for (int i6 = 0; i6 < m11050d.size(); i6++) {
                        C1908f m11050d2 = m11050d.m11050d();
                        Log.d("pagePaths page" + i6, m11050d2.size() + "");
                        PdfGraffitiActivity1.this.f10511m0 = new SparseArray();
                        for (int i7 = 0; i7 < m11050d2.size(); i7++) {
                            AbstractC1911i m11048n = m11050d2.m11048n(i7);
                            Log.d("PointStr" + i7, m11048n.toString());
                            List list = (List) this.f10524a.m11013h(m11048n.toString(), List.class);
                            new ArrayList();
                            Log.d("pointsList size", list.size() + "");
                        }
                    }
                }
                PdfGraffitiActivity1.this.m12022n0();
            } catch (Exception e6) {
                e6.printStackTrace();
            }
        }

        @Override // okhttp3.InterfaceC3082f
        /* renamed from: b */
        public void mo11530b(InterfaceC3081e interfaceC3081e, IOException iOException) {
        }
    }

    public PdfGraffitiActivity1() {
        Boolean bool = Boolean.FALSE;
        this.f10501c0 = bool;
        this.f10502d0 = bool;
        this.f10503e0 = new RunnableC2190e();
        this.f10504f0 = new Path();
        this.f10505g0 = new PathMeasure();
        this.f10507i0 = new ArrayList();
        this.f10508j0 = new HashMap();
        this.f10509k0 = new ArrayList();
        this.f10510l0 = new Paint();
        this.f10511m0 = new SparseArray<>();
        this.f10512n0 = false;
        this.f10514p0 = new HandlerC2191f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: W0 */
    public void m12006W0() {
        if (C0502a.m2896a(this, "android.permission.READ_EXTERNAL_STORAGE") == 0 && C0502a.m2896a(this, "android.permission.WRITE_EXTERNAL_STORAGE") == 0) {
            m12007Y0();
        } else {
            C0475b.m2819p(this, new String[]{"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"}, 1002);
        }
    }

    /* renamed from: Y0 */
    private void m12007Y0() {
    }

    /* renamed from: o0 */
    private void m12008o0() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this.f10477E);
        File externalStoragePublicDirectory = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS);
        Log.e("pdfUrl:", this.f10487O + "|11111111111");
        if (this.f10487O.equals("")) {
            return;
        }
        this.f10479G = this.f10487O.substring(this.f10487O.lastIndexOf(47) + 1);
        System.out.println("文件名: " + this.f10479G);
        Log.e("fileName:", this.f10479G + "");
        int lastIndexOf = this.f10479G.lastIndexOf(46);
        this.f10480H = this.f10479G.substring(0, lastIndexOf);
        String substring = this.f10479G.substring(lastIndexOf + 1);
        Log.e("fileName2:", this.f10480H + "");
        Log.e("fileType:", substring + "");
        if (substring.equals("doc") || substring.equals("docx") || substring.equals("ppt") || substring.equals("pptx") || substring.equals("png") || substring.equals("jpg") || substring.equals("jpeg")) {
            StringBuilder sb = new StringBuilder();
            sb.append(externalStoragePublicDirectory);
            String str = File.separator;
            sb.append(str);
            sb.append(this.f10480H);
            sb.append(".pdf");
            this.f10478F = sb.toString();
            f10473r0 = new File(externalStoragePublicDirectory, str + this.f10480H + ".pdf");
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this.f10480H);
            sb2.append(".pdf");
            this.f10479G = sb2.toString();
        } else {
            StringBuilder sb3 = new StringBuilder();
            sb3.append(externalStoragePublicDirectory);
            String str2 = File.separator;
            sb3.append(str2);
            sb3.append(this.f10479G);
            this.f10478F = sb3.toString();
            f10473r0 = new File(externalStoragePublicDirectory, str2 + this.f10479G);
        }
        builder.setCancelable(false);
        builder.setTitle("正在下载");
        View inflate = LayoutInflater.from(this.f10477E).inflate(R.layout.progress, (ViewGroup) null);
        this.f10483K = (ProgressBar) inflate.findViewById(R.id.progress);
        this.f10484L = (TextView) inflate.findViewById(R.id.txtStatus);
        builder.setView(inflate);
        builder.setNegativeButton("取消", new DialogInterfaceOnClickListenerC2189d());
        this.f10489Q = builder.show();
    }

    /* renamed from: X0 */
    public void m12020X0(Integer num) {
        if (this.f10487O.equals("")) {
            return;
        }
        String substring = this.f10487O.substring(this.f10487O.lastIndexOf(47) + 1);
        this.f10479G = substring;
        this.f10480H = this.f10479G.substring(0, substring.lastIndexOf(46));
        C2294t m12374d = C2294t.m12374d();
        this.f10491S = m12374d;
        String account = m12374d.m12385k().getAccount();
        this.f10493U = this.f10491S.m12384j();
        this.f10491S.m12382h();
        C1906d c1906d = new C1906d();
        HashMap hashMap = new HashMap();
        hashMap.put("username", account);
        hashMap.put("file_id", this.f10480H);
        String m11022r = c1906d.m11022r(hashMap);
        Log.d("GraffitiGet", "formdata: " + m11022r);
        this.f10492T.m15917u(new C3117y.a().m15971h("https://www.jmfes.com//api/getSaveBookMarks").m15964a("Authorization", "bearer " + this.f10493U).m15969f(AbstractC3118z.m15973c(m11022r, f10474s0)).m15965b()).mo15439f(new C2192g(c1906d));
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:29:0x003d
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1179)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    /* renamed from: Z0 */
    public java.lang.String m12021Z0(java.lang.String r8) {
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
        throw new UnsupportedOperationException("Method not decompiled: com.jmfes.digitalpen.PdfGraffitiActivity1.m12021Z0(java.lang.String):java.lang.String");
    }

    /* renamed from: n0 */
    public void m12022n0() {
        Thread thread = new Thread(this.f10503e0);
        this.f10481I = thread;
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
        this.f10477E = this;
        setContentView(R.layout.activity_pdf_graffiti);
        this.f10499a0 = (Button) findViewById(R.id.btn_pen);
        this.f10500b0 = (Button) findViewById(R.id.btn_eraser);
        this.f10499a0.setOnClickListener(new ViewOnClickListenerC2186a());
        this.f10500b0.setOnClickListener(new ViewOnClickListenerC2187b());
        this.f10490R = (PDFView) findViewById(R.id.pdf_view);
        this.f10494V = (VideoView) findViewById(R.id.video_view);
        this.f10495W = (ImageView) findViewById(R.id.imageView);
        FloatingActionButton floatingActionButton = (FloatingActionButton) findViewById(R.id.pdf_fab);
        this.f10496X = floatingActionButton;
        floatingActionButton.setOnClickListener(new ViewOnClickListenerC2188c());
        this.f10487O = "https://www.jmfes.com/storage/file/20240801/demo.pdf";
        Bundle extras = getIntent().getExtras();
        Log.d("DOCLIST:", extras.getString("pdfUrl"));
        this.f10487O = extras.getString("pdfUrl");
        this.f10488P = extras.getString("pdfName");
        ActionBar m312d0 = m312d0();
        if (m312d0 != null) {
            m312d0.mo270w(this.f10488P);
        }
        try {
            if (Build.VERSION.SDK_INT >= 23) {
                String[] strArr = {"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.ACCESS_WIFI_STATE", "android.permission.INTERNET"};
                ArrayList arrayList = new ArrayList();
                for (int i6 = 0; i6 < 4; i6++) {
                    if (C0502a.m2896a(this.f10477E, strArr[i6]) != 0) {
                        arrayList.add(strArr[i6]);
                    }
                }
                if (arrayList.size() <= 0) {
                    m12008o0();
                    m12020X0(0);
                } else {
                    C0475b.m2819p(this, strArr, 100);
                }
            }
        } catch (Exception e6) {
            Toast.makeText(this.f10477E, "自动更新异常：" + e6.getMessage(), 0).show();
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
        VideoView videoView = this.f10494V;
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
            this.f10497Y = true;
            m12022n0();
        }
        return true;
    }
}
