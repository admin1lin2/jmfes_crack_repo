package com.jmfes.digitalpen;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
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
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class PdfBoxActivity extends AppCompatActivity {

    /* renamed from: T */
    private static File f10396T;

    /* renamed from: C */
    private Context f10397C;

    /* renamed from: D */
    private String f10398D;

    /* renamed from: E */
    private Thread f10399E;

    /* renamed from: F */
    private int f10400F;

    /* renamed from: G */
    private ProgressBar f10401G;

    /* renamed from: H */
    private TextView f10402H;

    /* renamed from: M */
    AlertDialog f10407M;

    /* renamed from: N */
    PDFView f10408N;

    /* renamed from: O */
    private VideoView f10409O;

    /* renamed from: P */
    private ImageView f10410P;

    /* renamed from: I */
    private boolean f10403I = false;

    /* renamed from: J */
    private boolean f10404J = false;

    /* renamed from: K */
    private String f10405K = "https://www.jmfes.com/release/";

    /* renamed from: L */
    private String f10406L = "PDF预览";

    /* renamed from: Q */
    private boolean f10411Q = false;

    /* renamed from: R */
    private Runnable f10412R = new RunnableC2176b();

    /* renamed from: S */
    private Handler f10413S = new HandlerC2177c();

    /* renamed from: com.jmfes.digitalpen.PdfBoxActivity$a */
    class DialogInterfaceOnClickListenerC2175a implements DialogInterface.OnClickListener {
        DialogInterfaceOnClickListenerC2175a() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i6) {
            PdfBoxActivity.this.f10404J = true;
        }
    }

    /* renamed from: com.jmfes.digitalpen.PdfBoxActivity$b */
    class RunnableC2176b implements Runnable {
        RunnableC2176b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (!PdfBoxActivity.this.f10411Q && PdfBoxActivity.f10396T.exists()) {
                    PdfBoxActivity.this.f10413S.sendEmptyMessage(2);
                    return;
                }
                PdfBoxActivity.this.f10411Q = false;
                Log.d("pdfUrl:", PdfBoxActivity.this.f10405K + "");
                HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(PdfBoxActivity.this.f10405K).openConnection();
                httpURLConnection.connect();
                int contentLength = httpURLConnection.getContentLength();
                InputStream inputStream = httpURLConnection.getInputStream();
                FileOutputStream fileOutputStream = new FileOutputStream(PdfBoxActivity.f10396T);
                byte[] bArr = new byte[1024];
                int i6 = 0;
                while (true) {
                    if (PdfBoxActivity.this.f10404J) {
                        break;
                    }
                    int read = inputStream.read(bArr);
                    i6 += read;
                    PdfBoxActivity.this.f10400F = (int) ((i6 / contentLength) * 100.0f);
                    PdfBoxActivity.this.f10413S.sendEmptyMessage(1);
                    if (read <= 0) {
                        PdfBoxActivity.this.f10413S.sendEmptyMessage(2);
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

    /* renamed from: com.jmfes.digitalpen.PdfBoxActivity$c */
    class HandlerC2177c extends Handler {
        HandlerC2177c() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i6 = message.what;
            if (i6 == 1) {
                PdfBoxActivity.this.f10402H.setText(PdfBoxActivity.this.f10400F + "%");
                PdfBoxActivity.this.f10401G.setProgress(PdfBoxActivity.this.f10400F);
                return;
            }
            if (i6 != 2) {
                if (i6 != 4) {
                    return;
                }
                Toast.makeText(PdfBoxActivity.this.f10397C, "暂无可用的更新", 0).show();
                return;
            }
            Toast.makeText(PdfBoxActivity.this.f10397C, "下载完毕", 0).show();
            PdfBoxActivity.this.f10407M.dismiss();
            String substring = PdfBoxActivity.this.f10406L.substring(PdfBoxActivity.this.f10406L.indexOf(".") + 1);
            Log.d("FILETYPE:", substring + "");
            Log.d("pdfFile.getPath():", PdfBoxActivity.f10396T.getPath() + "");
            Log.d("filePath:", PdfBoxActivity.this.f10398D + "");
            try {
                if (substring.equals("mp4") || substring.equals("mp3")) {
                    PdfBoxActivity.this.f10408N.setVisibility(8);
                    PdfBoxActivity.this.f10410P.setVisibility(8);
                    PdfBoxActivity.this.f10409O.setVisibility(0);
                    PdfBoxActivity.this.f10409O.setVideoURI(Uri.parse(PdfBoxActivity.this.f10398D));
                    PdfBoxActivity.this.f10409O.setMediaController(new MediaController(PdfBoxActivity.this.f10397C));
                    PdfBoxActivity.this.f10409O.requestFocus();
                    PdfBoxActivity.this.f10409O.start();
                    C2261c0.m12264a(C2294t.m12374d().m12385k().getAccount(), C2294t.m12374d().m12383i(), "资料查阅", "查看视频");
                } else {
                    PdfBoxActivity.this.f10409O.setVisibility(8);
                    PdfBoxActivity.this.f10410P.setVisibility(8);
                    PdfBoxActivity.this.f10408N.setVisibility(0);
                    PdfBoxActivity.this.f10408N.m8261u(PdfBoxActivity.f10396T).m8271e(true).m8279m(false).m8270d(true).m8268b(0).m8273g();
                    C2261c0.m12264a(C2294t.m12374d().m12385k().getAccount(), C2294t.m12374d().m12383i(), "资料查阅", "查看pdf");
                }
            } catch (Exception e6) {
                e6.printStackTrace();
            }
        }
    }

    /* renamed from: o0 */
    private void m11924o0() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this.f10397C);
        File externalStoragePublicDirectory = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS);
        Log.e("pdfUrl:", this.f10405K + "|11111111111");
        if (this.f10405K.equals("")) {
            return;
        }
        String substring = this.f10405K.substring(this.f10405K.lastIndexOf(47) + 1);
        System.out.println("文件名: " + substring);
        Log.e("fileName:", substring + "");
        int lastIndexOf = substring.lastIndexOf(46);
        String substring2 = substring.substring(0, lastIndexOf);
        String substring3 = substring.substring(lastIndexOf + 1);
        Log.e("fileName2:", substring2 + "");
        Log.e("fileType:", substring3 + "");
        if (substring3.equals("doc") || substring3.equals("docx") || substring3.equals("ppt") || substring3.equals("pptx") || substring3.equals("png") || substring3.equals("jpg") || substring3.equals("jpeg")) {
            StringBuilder sb = new StringBuilder();
            sb.append(externalStoragePublicDirectory);
            String str = File.separator;
            sb.append(str);
            sb.append(substring2);
            sb.append(".pdf");
            this.f10398D = sb.toString();
            f10396T = new File(externalStoragePublicDirectory, str + substring2 + ".pdf");
        } else {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(externalStoragePublicDirectory);
            String str2 = File.separator;
            sb2.append(str2);
            sb2.append(substring);
            this.f10398D = sb2.toString();
            f10396T = new File(externalStoragePublicDirectory, str2 + substring);
        }
        builder.setCancelable(false);
        builder.setTitle("正在下载");
        View inflate = LayoutInflater.from(this.f10397C).inflate(R.layout.progress, (ViewGroup) null);
        this.f10401G = (ProgressBar) inflate.findViewById(R.id.progress);
        this.f10402H = (TextView) inflate.findViewById(R.id.txtStatus);
        builder.setView(inflate);
        builder.setNegativeButton("取消", new DialogInterfaceOnClickListenerC2175a());
        this.f10407M = builder.show();
        m11936n0();
    }

    /* renamed from: n0 */
    public void m11936n0() {
        Thread thread = new Thread(this.f10412R);
        this.f10399E = thread;
        thread.start();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f10397C = this;
        setContentView(R.layout.activity_pdf_view);
        this.f10408N = (PDFView) findViewById(R.id.pdf_view);
        this.f10409O = (VideoView) findViewById(R.id.video_view);
        this.f10410P = (ImageView) findViewById(R.id.imageView);
        this.f10405K = "https://www.jmfes.com/storage/file/20240801/demo.pdf";
        Bundle extras = getIntent().getExtras();
        Log.d("DOCLIST:", extras.getString("pdfUrl"));
        this.f10405K = extras.getString("pdfUrl");
        this.f10406L = extras.getString("pdfName");
        ActionBar m312d0 = m312d0();
        if (m312d0 != null) {
            m312d0.mo270w(this.f10406L);
        }
        try {
            if (Build.VERSION.SDK_INT >= 23) {
                String[] strArr = {"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.ACCESS_WIFI_STATE", "android.permission.INTERNET"};
                ArrayList arrayList = new ArrayList();
                for (int i6 = 0; i6 < 4; i6++) {
                    if (C0502a.m2896a(this.f10397C, strArr[i6]) != 0) {
                        arrayList.add(strArr[i6]);
                    }
                }
                if (arrayList.size() <= 0) {
                    m11924o0();
                } else {
                    C0475b.m2819p(this, strArr, 100);
                }
            }
        } catch (Exception e6) {
            Toast.makeText(this.f10397C, "自动更新异常：" + e6.getMessage(), 0).show();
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
        VideoView videoView = this.f10409O;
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
            this.f10411Q = true;
            m11936n0();
        }
        return true;
    }
}
