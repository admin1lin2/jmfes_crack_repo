package com.jmfes.digitalpen;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.content.FileProvider;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: com.jmfes.digitalpen.e */
/* loaded from: classes.dex */
public class C2264e {

    /* renamed from: l */
    private static File f10948l;

    /* renamed from: c */
    private Thread f10951c;

    /* renamed from: d */
    private int f10952d;

    /* renamed from: e */
    private Context f10953e;

    /* renamed from: h */
    private ProgressBar f10956h;

    /* renamed from: i */
    private TextView f10957i;

    /* renamed from: a */
    private String f10949a = "https://www.jmfes.com/release/fcitx/";

    /* renamed from: b */
    protected String f10950b = this.f10949a + "output-metadata.json";

    /* renamed from: f */
    private boolean f10954f = false;

    /* renamed from: g */
    private boolean f10955g = false;

    /* renamed from: j */
    private Runnable f10958j = new e();

    /* renamed from: k */
    private Handler f10959k = new f();

    /* renamed from: com.jmfes.digitalpen.e$a */
    class a implements DialogInterface.OnClickListener {
        a() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i6) {
            C2264e.this.m12289c();
        }
    }

    /* renamed from: com.jmfes.digitalpen.e$b */
    class b implements DialogInterface.OnClickListener {
        b() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i6) {
            dialogInterface.dismiss();
        }
    }

    /* renamed from: com.jmfes.digitalpen.e$c */
    class c implements DialogInterface.OnClickListener {
        c() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i6) {
            C2264e.this.f10955g = true;
        }
    }

    /* renamed from: com.jmfes.digitalpen.e$d */
    class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            String str;
            String group;
            String str2 = "0";
            try {
                str2 = C2264e.this.f10953e.getPackageManager().getPackageInfo("org.fcitx.fcitx5.android", 0).versionName;
                if (str2.indexOf("-") > 0) {
                    str2 = str2.substring(0, str2.indexOf("-"));
                }
                Log.d("AutoUpdaterInput", str2.toString());
            } catch (PackageManager.NameNotFoundException e6) {
                e6.printStackTrace();
            }
            Log.d("AutoUpdaterInput", str2.toString());
            String m12302q = C2264e.m12302q(C2264e.this.f10950b);
            StringBuilder sb = new StringBuilder();
            sb.append(m12302q);
            String str3 = "";
            sb.append("");
            Log.d("AutoUpdaterInput", sb.toString());
            String str4 = "0.1.1";
            if (m12302q != null && m12302q.length() > 0 && Build.VERSION.SDK_INT >= 26) {
                Matcher matcher = Pattern.compile("\"outputFile\":\\s*\"(?<m>[^\"]*?)\"").matcher(m12302q);
                if (matcher.find()) {
                    str = matcher.group("m");
                    Log.d("AutoUpdaterIfly", str);
                } else {
                    str = "";
                }
                Matcher matcher2 = Pattern.compile("\"versionName\":\\s*\"(?<m>[^\"]*?)\"").matcher(m12302q);
                if (matcher2.find()) {
                    matcher2.group("m");
                    group = matcher2.group("m");
                    String replace = group.replace("v1.0.", "");
                    str4 = replace.indexOf("-") > 0 ? replace.substring(0, replace.indexOf("-")) : replace;
                    Log.d("AutoUpdaterInput", str4);
                }
                str3 = str;
            }
            Log.d("AutoUpdaterInput", str2);
            Log.d("AutoUpdaterInput", str4);
            if (str4.compareTo(str2) <= 0) {
                C2264e.this.f10959k.sendEmptyMessage(4);
                return;
            }
            C2264e.this.f10949a = C2264e.this.f10949a + str3;
            C2264e.this.f10959k.sendEmptyMessage(3);
        }
    }

    /* renamed from: com.jmfes.digitalpen.e$e */
    class e implements Runnable {
        e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(C2264e.this.f10949a).openConnection();
                httpURLConnection.connect();
                int contentLength = httpURLConnection.getContentLength();
                InputStream inputStream = httpURLConnection.getInputStream();
                FileOutputStream fileOutputStream = new FileOutputStream(C2264e.f10948l);
                byte[] bArr = new byte[1024];
                int i6 = 0;
                while (true) {
                    if (C2264e.this.f10955g) {
                        break;
                    }
                    int read = inputStream.read(bArr);
                    i6 += read;
                    C2264e.this.f10952d = (int) ((i6 / contentLength) * 100.0f);
                    C2264e.this.f10959k.sendEmptyMessage(1);
                    if (read <= 0) {
                        C2264e.this.f10959k.sendEmptyMessage(2);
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

    /* renamed from: com.jmfes.digitalpen.e$f */
    class f extends Handler {
        f() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Intent launchIntentForPackage;
            int i6 = message.what;
            if (i6 == 1) {
                C2264e.this.f10957i.setText(C2264e.this.f10952d + "%");
                C2264e.this.f10956h.setProgress(C2264e.this.f10952d);
                return;
            }
            if (i6 == 2) {
                Toast.makeText(C2264e.this.f10953e, "下载完毕", 0).show();
                C2264e.this.m12306r();
            } else if (i6 == 3) {
                C2264e.this.m12305d();
            } else if (i6 == 4 && (launchIntentForPackage = C2264e.this.f10953e.getPackageManager().getLaunchIntentForPackage("org.fcitx.fcitx5.android")) != null) {
                launchIntentForPackage.setFlags(268435456);
                C2294t.m12374d().m12389o(Boolean.FALSE);
                C2264e.this.f10953e.startActivity(launchIntentForPackage);
            }
        }
    }

    public C2264e(Context context) {
        this.f10953e = context;
        f10948l = new File(this.f10953e.getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS), "org.fcitx.fcitx5.android.apk");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m12289c() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this.f10953e);
        builder.setCancelable(false);
        builder.setTitle("输入法软件版本更新");
        View inflate = LayoutInflater.from(this.f10953e).inflate(R.layout.progress, (ViewGroup) null);
        this.f10956h = (ProgressBar) inflate.findViewById(R.id.progress);
        this.f10957i = (TextView) inflate.findViewById(R.id.txtStatus);
        builder.setView(inflate);
        builder.setNegativeButton("取消", new c());
        builder.show();
        m12304b();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00be A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00b4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v23, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v10, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v13, types: [java.net.HttpURLConnection, java.net.URLConnection] */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String m12302q(java.lang.String r6) {
        /*
            Method dump skipped, instructions count: 227
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.jmfes.digitalpen.C2264e.m12302q(java.lang.String):java.lang.String");
    }

    /* renamed from: a */
    public void m12303a() {
        new Thread(new d()).start();
    }

    /* renamed from: b */
    public void m12304b() {
        Thread thread = new Thread(this.f10958j);
        this.f10951c = thread;
        thread.start();
    }

    /* renamed from: d */
    public void m12305d() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this.f10953e);
        builder.setCancelable(false);
        builder.setTitle("输入法软件版本更新");
        builder.setMessage("有最新的输入法软件包，请下载并安装!");
        builder.setPositiveButton("立即下载", new a());
        builder.setNegativeButton("以后再说", new b());
        builder.create().show();
    }

    /* renamed from: r */
    public void m12306r() {
        Uri fromFile;
        try {
            if (f10948l.exists()) {
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.addFlags(268435456);
                intent.addFlags(1);
                if (Build.VERSION.SDK_INT >= 24) {
                    fromFile = FileProvider.m2887f(this.f10953e, this.f10953e.getApplicationContext().getPackageName() + ".fileprovider", f10948l);
                } else {
                    fromFile = Uri.fromFile(f10948l);
                }
                intent.setDataAndType(fromFile, "application/vnd.android.package-archive");
                C2294t.m12374d().m12389o(Boolean.FALSE);
                this.f10953e.startActivity(intent);
            }
        } catch (Exception unused) {
        }
    }
}
