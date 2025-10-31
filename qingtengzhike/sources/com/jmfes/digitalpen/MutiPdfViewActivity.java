package com.jmfes.digitalpen;

import android.app.AlertDialog;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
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
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class MutiPdfViewActivity extends AppCompatActivity {

    /* renamed from: U */
    private static File f10343U;

    /* renamed from: C */
    private Context f10344C;

    /* renamed from: D */
    private String f10345D;

    /* renamed from: E */
    private Thread f10346E;

    /* renamed from: F */
    private int f10347F;

    /* renamed from: G */
    private ProgressBar f10348G;

    /* renamed from: H */
    private TextView f10349H;

    /* renamed from: M */
    AlertDialog f10354M;

    /* renamed from: N */
    PDFView f10355N;

    /* renamed from: O */
    private VideoView f10356O;

    /* renamed from: P */
    private ImageView f10357P;

    /* renamed from: R */
    List<PdfFileBean> f10359R;

    /* renamed from: I */
    private boolean f10350I = false;

    /* renamed from: J */
    private boolean f10351J = false;

    /* renamed from: K */
    private String f10352K = "https://www.jmfes.com/release/";

    /* renamed from: L */
    private String f10353L = "PDF预览";

    /* renamed from: Q */
    private boolean f10358Q = false;

    /* renamed from: S */
    private Runnable f10360S = new RunnableC2172a();

    /* renamed from: T */
    private Handler f10361T = new HandlerC2173b();

    /* renamed from: com.jmfes.digitalpen.MutiPdfViewActivity$a */
    class RunnableC2172a implements Runnable {
        RunnableC2172a() {
        }

        /* JADX WARN: Removed duplicated region for block: B:30:0x01d1 A[Catch: Exception -> 0x020a, TryCatch #0 {Exception -> 0x020a, blocks: (B:3:0x0008, B:4:0x0010, B:6:0x001a, B:8:0x0063, B:10:0x00e5, B:12:0x00ed, B:14:0x00f5, B:17:0x00fe, B:18:0x0165, B:20:0x016e, B:23:0x0178, B:27:0x0182, B:28:0x01c9, B:30:0x01d1, B:34:0x01ee, B:32:0x01fa, B:35:0x0200, B:38:0x012f), top: B:2:0x0008 }] */
        /* JADX WARN: Removed duplicated region for block: B:37:0x0200 A[EDGE_INSN: B:37:0x0200->B:35:0x0200 BREAK  A[LOOP:1: B:28:0x01c9->B:32:0x01fa], SYNTHETIC] */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void run() {
            /*
                Method dump skipped, instructions count: 527
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.jmfes.digitalpen.MutiPdfViewActivity.RunnableC2172a.run():void");
        }
    }

    /* renamed from: com.jmfes.digitalpen.MutiPdfViewActivity$b */
    class HandlerC2173b extends Handler {
        HandlerC2173b() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i6 = message.what;
            if (i6 == 1) {
                MutiPdfViewActivity.this.f10349H.setText(MutiPdfViewActivity.this.f10347F + "%");
                MutiPdfViewActivity.this.f10348G.setProgress(MutiPdfViewActivity.this.f10347F);
                return;
            }
            if (i6 != 2) {
                if (i6 != 4) {
                    return;
                }
                Toast.makeText(MutiPdfViewActivity.this.f10344C, "暂无可用的更新", 0).show();
                return;
            }
            Toast.makeText(MutiPdfViewActivity.this.f10344C, "下载完毕", 0).show();
            MutiPdfViewActivity.this.f10354M.dismiss();
            String substring = MutiPdfViewActivity.this.f10353L.substring(MutiPdfViewActivity.this.f10353L.indexOf(".") + 1);
            Log.d("pdfFile:", MutiPdfViewActivity.f10343U.toString() + "");
            Log.d("FILETYPE:", substring + "");
            Log.d("pdfFile.getPath():", MutiPdfViewActivity.f10343U.getPath() + "");
            Log.d("filePath:", MutiPdfViewActivity.this.f10345D + "");
            try {
                if (substring.equals("mp4") || substring.equals("mp3")) {
                    MutiPdfViewActivity.this.f10356O.setVisibility(0);
                    MutiPdfViewActivity.this.f10356O.setVideoURI(Uri.parse(MutiPdfViewActivity.this.f10345D));
                    MutiPdfViewActivity.this.f10356O.setMediaController(new MediaController(MutiPdfViewActivity.this.f10344C));
                    MutiPdfViewActivity.this.f10356O.requestFocus();
                    MutiPdfViewActivity.this.f10356O.start();
                    C2261c0.m12264a(C2294t.m12374d().m12385k().getAccount(), C2294t.m12374d().m12383i(), "资料查阅", "查看图片");
                } else if (substring.equals("png") || substring.equals("jpg") || substring.equals("jpeg")) {
                    MutiPdfViewActivity.this.f10357P.setVisibility(0);
                    MutiPdfViewActivity.this.f10357P.setImageURI(Uri.parse(MutiPdfViewActivity.this.f10345D));
                    C2261c0.m12264a(C2294t.m12374d().m12385k().getAccount(), C2294t.m12374d().m12383i(), "资料查阅", "查看视频");
                } else {
                    MutiPdfViewActivity.this.f10355N.setVisibility(0);
                    MutiPdfViewActivity.this.f10355N.m8261u(MutiPdfViewActivity.f10343U).m8279m(false).m8270d(true).m8268b(0).m8273g();
                    C2261c0.m12264a(C2294t.m12374d().m12385k().getAccount(), C2294t.m12374d().m12383i(), "资料查阅", "查看pdf");
                }
            } catch (Exception e6) {
                e6.printStackTrace();
            }
        }
    }

    /* renamed from: o0 */
    private void m11900o0() {
        m11912n0();
    }

    /* renamed from: n0 */
    public void m11912n0() {
        Thread thread = new Thread(this.f10360S);
        this.f10346E = thread;
        thread.start();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f10344C = this;
        setContentView(R.layout.activity_pdf_view);
        this.f10355N = (PDFView) findViewById(R.id.pdf_view);
        this.f10356O = (VideoView) findViewById(R.id.video_view);
        this.f10357P = (ImageView) findViewById(R.id.imageView);
        this.f10352K = "https://www.jmfes.com/storage/file/20240801/demo.pdf";
        Log.d("DOCLIST:", getIntent().getExtras().getString("pdfUrl"));
        this.f10359R = C2294t.m12374d().m12380f();
        for (int i6 = 0; i6 < this.f10359R.size(); i6++) {
            this.f10353L += this.f10359R.get(i6).getName();
        }
        ActionBar m312d0 = m312d0();
        if (m312d0 != null) {
            m312d0.mo270w(this.f10353L);
        }
        try {
            if (Build.VERSION.SDK_INT >= 23) {
                String[] strArr = {"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.ACCESS_WIFI_STATE", "android.permission.INTERNET"};
                ArrayList arrayList = new ArrayList();
                for (int i7 = 0; i7 < 4; i7++) {
                    if (C0502a.m2896a(this.f10344C, strArr[i7]) != 0) {
                        arrayList.add(strArr[i7]);
                    }
                }
                if (arrayList.size() <= 0) {
                    m11900o0();
                } else {
                    C0475b.m2819p(this, strArr, 100);
                }
            }
        } catch (Exception e6) {
            Toast.makeText(this.f10344C, "自动更新异常：" + e6.getMessage(), 0).show();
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
        VideoView videoView = this.f10356O;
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
            this.f10358Q = true;
            m11912n0();
        }
        return true;
    }
}
