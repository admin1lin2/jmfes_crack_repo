package com.jmfes.digitalpen;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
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
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class PdfViewActivity extends AppCompatActivity {

    /* renamed from: V */
    private static File f10587V;

    /* renamed from: C */
    private Context f10588C;

    /* renamed from: D */
    private String f10589D;

    /* renamed from: E */
    private String f10590E;

    /* renamed from: F */
    private Thread f10591F;

    /* renamed from: G */
    private int f10592G;

    /* renamed from: H */
    private ProgressBar f10593H;

    /* renamed from: I */
    private TextView f10594I;

    /* renamed from: N */
    AlertDialog f10599N;

    /* renamed from: O */
    PDFView f10600O;

    /* renamed from: P */
    private VideoView f10601P;

    /* renamed from: Q */
    private ImageView f10602Q;

    /* renamed from: R */
    FloatingActionButton f10603R;

    /* renamed from: J */
    private boolean f10595J = false;

    /* renamed from: K */
    private boolean f10596K = false;

    /* renamed from: L */
    private String f10597L = "https://www.jmfes.com/release/";

    /* renamed from: M */
    private String f10598M = "PDF预览";

    /* renamed from: S */
    private boolean f10604S = false;

    /* renamed from: T */
    private Runnable f10605T = new RunnableC2203c();

    /* renamed from: U */
    private Handler f10606U = new HandlerC2204d();

    /* renamed from: com.jmfes.digitalpen.PdfViewActivity$a */
    class ViewOnClickListenerC2201a implements View.OnClickListener {
        ViewOnClickListenerC2201a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            PdfViewActivity.this.m12081G0();
        }
    }

    /* renamed from: com.jmfes.digitalpen.PdfViewActivity$b */
    class DialogInterfaceOnClickListenerC2202b implements DialogInterface.OnClickListener {
        DialogInterfaceOnClickListenerC2202b() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i6) {
            PdfViewActivity.this.f10596K = true;
        }
    }

    /* renamed from: com.jmfes.digitalpen.PdfViewActivity$c */
    class RunnableC2203c implements Runnable {
        RunnableC2203c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (!PdfViewActivity.this.f10604S && PdfViewActivity.f10587V.exists()) {
                    PdfViewActivity.this.f10606U.sendEmptyMessage(2);
                    return;
                }
                PdfViewActivity.this.f10604S = false;
                Log.d("pdfUrl:", PdfViewActivity.this.f10597L + "");
                HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(PdfViewActivity.this.f10597L).openConnection();
                httpURLConnection.connect();
                int contentLength = httpURLConnection.getContentLength();
                InputStream inputStream = httpURLConnection.getInputStream();
                FileOutputStream fileOutputStream = new FileOutputStream(PdfViewActivity.f10587V);
                byte[] bArr = new byte[1024];
                int i6 = 0;
                while (true) {
                    if (PdfViewActivity.this.f10596K) {
                        break;
                    }
                    int read = inputStream.read(bArr);
                    i6 += read;
                    PdfViewActivity.this.f10592G = (int) ((i6 / contentLength) * 100.0f);
                    PdfViewActivity.this.f10606U.sendEmptyMessage(1);
                    if (read <= 0) {
                        PdfViewActivity.this.f10606U.sendEmptyMessage(2);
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

    /* renamed from: com.jmfes.digitalpen.PdfViewActivity$d */
    class HandlerC2204d extends Handler {
        HandlerC2204d() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i6 = message.what;
            if (i6 == 1) {
                PdfViewActivity.this.f10594I.setText(PdfViewActivity.this.f10592G + "%");
                PdfViewActivity.this.f10593H.setProgress(PdfViewActivity.this.f10592G);
                return;
            }
            if (i6 != 2) {
                if (i6 != 4) {
                    return;
                }
                Toast.makeText(PdfViewActivity.this.f10588C, "暂无可用的更新", 0).show();
                return;
            }
            Toast.makeText(PdfViewActivity.this.f10588C, "下载完毕", 0).show();
            PdfViewActivity.this.f10599N.dismiss();
            String substring = PdfViewActivity.this.f10598M.substring(PdfViewActivity.this.f10598M.indexOf(".") + 1);
            Log.d("FILETYPE:", substring + "");
            Log.d("pdfFile.getPath():", PdfViewActivity.f10587V.getPath() + "");
            Log.d("filePath:", PdfViewActivity.this.f10589D + "");
            try {
                if (substring.equals("mp4") || substring.equals("mp3")) {
                    PdfViewActivity.this.f10600O.setVisibility(8);
                    PdfViewActivity.this.f10602Q.setVisibility(8);
                    PdfViewActivity.this.f10601P.setVisibility(0);
                    PdfViewActivity.this.f10601P.setVideoURI(Uri.parse(PdfViewActivity.this.f10589D));
                    PdfViewActivity.this.f10601P.setMediaController(new MediaController(PdfViewActivity.this.f10588C));
                    PdfViewActivity.this.f10601P.requestFocus();
                    PdfViewActivity.this.f10601P.start();
                    C2261c0.m12264a(C2294t.m12374d().m12385k().getAccount(), C2294t.m12374d().m12383i(), "资料查阅", "查看视频");
                } else {
                    PdfViewActivity.this.f10601P.setVisibility(8);
                    PdfViewActivity.this.f10602Q.setVisibility(8);
                    PdfViewActivity.this.f10600O.setVisibility(0);
                    PdfViewActivity.this.f10600O.m8261u(PdfViewActivity.f10587V).m8271e(true).m8279m(false).m8270d(true).m8268b(0).m8273g();
                    C2261c0.m12264a(C2294t.m12374d().m12385k().getAccount(), C2294t.m12374d().m12383i(), "资料查阅", "查看pdf");
                }
            } catch (Exception e6) {
                e6.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: G0 */
    public void m12081G0() {
        if (C0502a.m2896a(this, "android.permission.READ_EXTERNAL_STORAGE") == 0 && C0502a.m2896a(this, "android.permission.WRITE_EXTERNAL_STORAGE") == 0) {
            m12082H0();
        } else {
            C0475b.m2819p(this, new String[]{"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"}, 1002);
        }
    }

    /* renamed from: H0 */
    private void m12082H0() {
    }

    /* renamed from: o0 */
    private void m12083o0() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this.f10588C);
        File externalStoragePublicDirectory = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS);
        Log.e("pdfUrl:", this.f10597L + "|11111111111");
        if (this.f10597L.equals("")) {
            return;
        }
        this.f10590E = this.f10597L.substring(this.f10597L.lastIndexOf(47) + 1);
        System.out.println("文件名: " + this.f10590E);
        Log.e("fileName:", this.f10590E + "");
        int lastIndexOf = this.f10590E.lastIndexOf(46);
        String substring = this.f10590E.substring(0, lastIndexOf);
        String substring2 = this.f10590E.substring(lastIndexOf + 1);
        Log.e("fileName2:", substring + "");
        Log.e("fileType:", substring2 + "");
        if (substring2.equals("doc") || substring2.equals("docx") || substring2.equals("ppt") || substring2.equals("pptx") || substring2.equals("png") || substring2.equals("jpg") || substring2.equals("jpeg")) {
            StringBuilder sb = new StringBuilder();
            sb.append(externalStoragePublicDirectory);
            String str = File.separator;
            sb.append(str);
            sb.append(substring);
            sb.append(".pdf");
            this.f10589D = sb.toString();
            f10587V = new File(externalStoragePublicDirectory, str + substring + ".pdf");
            StringBuilder sb2 = new StringBuilder();
            sb2.append(substring);
            sb2.append(".pdf");
            this.f10590E = sb2.toString();
        } else {
            StringBuilder sb3 = new StringBuilder();
            sb3.append(externalStoragePublicDirectory);
            String str2 = File.separator;
            sb3.append(str2);
            sb3.append(this.f10590E);
            this.f10589D = sb3.toString();
            f10587V = new File(externalStoragePublicDirectory, str2 + this.f10590E);
        }
        builder.setCancelable(false);
        builder.setTitle("正在下载");
        View inflate = LayoutInflater.from(this.f10588C).inflate(R.layout.progress, (ViewGroup) null);
        this.f10593H = (ProgressBar) inflate.findViewById(R.id.progress);
        this.f10594I = (TextView) inflate.findViewById(R.id.txtStatus);
        builder.setView(inflate);
        builder.setNegativeButton("取消", new DialogInterfaceOnClickListenerC2202b());
        this.f10599N = builder.show();
        m12095n0();
    }

    /* renamed from: n0 */
    public void m12095n0() {
        Thread thread = new Thread(this.f10605T);
        this.f10591F = thread;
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
        this.f10588C = this;
        setContentView(R.layout.activity_pdf_view);
        this.f10600O = (PDFView) findViewById(R.id.pdf_view);
        this.f10601P = (VideoView) findViewById(R.id.video_view);
        this.f10602Q = (ImageView) findViewById(R.id.imageView);
        FloatingActionButton floatingActionButton = (FloatingActionButton) findViewById(R.id.pdf_fab);
        this.f10603R = floatingActionButton;
        floatingActionButton.setOnClickListener(new ViewOnClickListenerC2201a());
        this.f10597L = "https://www.jmfes.com/storage/file/20240801/demo.pdf";
        Bundle extras = getIntent().getExtras();
        Log.d("DOCLIST:", extras.getString("pdfUrl"));
        this.f10597L = extras.getString("pdfUrl");
        this.f10598M = extras.getString("pdfName");
        ActionBar m312d0 = m312d0();
        if (m312d0 != null) {
            m312d0.mo270w(this.f10598M);
        }
        try {
            if (Build.VERSION.SDK_INT >= 23) {
                String[] strArr = {"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.ACCESS_WIFI_STATE", "android.permission.INTERNET"};
                ArrayList arrayList = new ArrayList();
                for (int i6 = 0; i6 < 4; i6++) {
                    if (C0502a.m2896a(this.f10588C, strArr[i6]) != 0) {
                        arrayList.add(strArr[i6]);
                    }
                }
                if (arrayList.size() <= 0) {
                    m12083o0();
                } else {
                    C0475b.m2819p(this, strArr, 100);
                }
            }
        } catch (Exception e6) {
            Toast.makeText(this.f10588C, "自动更新异常：" + e6.getMessage(), 0).show();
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
        VideoView videoView = this.f10601P;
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
            this.f10604S = true;
            m12095n0();
        }
        return true;
    }
}
