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

/* renamed from: com.jmfes.digitalpen.d */
/* loaded from: classes.dex */
public class C2262d {

    /* renamed from: l */
    private static File f10916l;

    /* renamed from: c */
    private Thread f10919c;

    /* renamed from: d */
    private int f10920d;

    /* renamed from: e */
    private Context f10921e;

    /* renamed from: h */
    private ProgressBar f10924h;

    /* renamed from: i */
    private TextView f10925i;

    /* renamed from: a */
    private String f10917a = "https://www.jmfes.com/release/arivoc/";

    /* renamed from: b */
    protected String f10918b = this.f10917a + "output-metadata.json";

    /* renamed from: f */
    private boolean f10922f = false;

    /* renamed from: g */
    private boolean f10923g = false;

    /* renamed from: j */
    private Runnable f10926j = new e();

    /* renamed from: k */
    private Handler f10927k = new f();

    /* renamed from: com.jmfes.digitalpen.d$a */
    class a implements DialogInterface.OnClickListener {
        a() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i6) {
            C2262d.this.m12265c();
        }
    }

    /* renamed from: com.jmfes.digitalpen.d$b */
    class b implements DialogInterface.OnClickListener {
        b() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i6) {
            dialogInterface.dismiss();
        }
    }

    /* renamed from: com.jmfes.digitalpen.d$c */
    class c implements DialogInterface.OnClickListener {
        c() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i6) {
            C2262d.this.f10923g = true;
        }
    }

    /* renamed from: com.jmfes.digitalpen.d$d */
    class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            String str;
            String group;
            String group2;
            String str2 = "0";
            try {
                str2 = C2262d.this.f10921e.getPackageManager().getPackageInfo("com.arivoc.kouyu", 0).versionName;
                if (str2.indexOf("-") > 0) {
                    str2 = str2.substring(0, str2.indexOf("-"));
                }
                Log.d("AutoUpdaterArivoc", str2.toString());
            } catch (PackageManager.NameNotFoundException e6) {
                e6.printStackTrace();
            }
            Log.d("AutoUpdaterArivoc", str2.toString());
            String m12278q = C2262d.m12278q(C2262d.this.f10918b);
            StringBuilder sb = new StringBuilder();
            sb.append(m12278q);
            String str3 = "";
            sb.append("");
            Log.d("AutoUpdaterArivoc", sb.toString());
            String str4 = "1";
            if (m12278q != null && m12278q.length() > 0 && Build.VERSION.SDK_INT >= 26) {
                Matcher matcher = Pattern.compile("\"outputFile\":\\s*\"(?<m>[^\"]*?)\"").matcher(m12278q);
                if (matcher.find()) {
                    str = matcher.group("m");
                    Log.d("AutoUpdaterIfly", str);
                } else {
                    str = "";
                }
                Matcher matcher2 = Pattern.compile("\"versionName\":\\s*\"(?<m>[^\"]*?)\"").matcher(m12278q);
                if (matcher2.find()) {
                    matcher2.group("m");
                    group = matcher2.group("m");
                    group.replace("v1.0.", "");
                    group2 = matcher2.group("m");
                    String replace = group2.replace("v1.0.", "");
                    str4 = replace.indexOf("-") > 0 ? replace.substring(0, replace.indexOf("-")) : replace;
                    Log.d("AutoUpdaterArivoc", str4);
                }
                str3 = str;
            }
            Log.d("AutoUpdaterArivoc", str2);
            Log.d("AutoUpdaterArivoc", str4);
            if (str4.compareTo(str2) <= 0) {
                C2262d.this.f10927k.sendEmptyMessage(4);
                return;
            }
            C2262d.this.f10917a = C2262d.this.f10917a + str3;
            C2262d.this.f10927k.sendEmptyMessage(3);
        }
    }

    /* renamed from: com.jmfes.digitalpen.d$e */
    class e implements Runnable {
        e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(C2262d.this.f10917a).openConnection();
                httpURLConnection.connect();
                int contentLength = httpURLConnection.getContentLength();
                InputStream inputStream = httpURLConnection.getInputStream();
                FileOutputStream fileOutputStream = new FileOutputStream(C2262d.f10916l);
                byte[] bArr = new byte[1024];
                int i6 = 0;
                while (true) {
                    if (C2262d.this.f10923g) {
                        break;
                    }
                    int read = inputStream.read(bArr);
                    i6 += read;
                    C2262d.this.f10920d = (int) ((i6 / contentLength) * 100.0f);
                    C2262d.this.f10927k.sendEmptyMessage(1);
                    if (read <= 0) {
                        C2262d.this.f10927k.sendEmptyMessage(2);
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

    /* renamed from: com.jmfes.digitalpen.d$f */
    class f extends Handler {
        f() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Intent launchIntentForPackage;
            int i6 = message.what;
            if (i6 == 1) {
                C2262d.this.f10925i.setText(C2262d.this.f10920d + "%");
                C2262d.this.f10924h.setProgress(C2262d.this.f10920d);
                return;
            }
            if (i6 == 2) {
                Toast.makeText(C2262d.this.f10921e, "下载完毕", 0).show();
                C2262d.this.m12282r();
            } else if (i6 == 3) {
                C2262d.this.m12281d();
            } else if (i6 == 4 && (launchIntentForPackage = C2262d.this.f10921e.getPackageManager().getLaunchIntentForPackage("com.arivoc.kouyu")) != null) {
                launchIntentForPackage.setFlags(268435456);
                C2294t.m12374d().m12389o(Boolean.FALSE);
                C2262d.this.f10921e.startActivity(launchIntentForPackage);
            }
        }
    }

    public C2262d(Context context) {
        this.f10921e = context;
        f10916l = new File(this.f10921e.getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS), "arivoc.apk");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m12265c() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this.f10921e);
        builder.setCancelable(false);
        builder.setTitle("口语100版本更新");
        View inflate = LayoutInflater.from(this.f10921e).inflate(R.layout.progress, (ViewGroup) null);
        this.f10924h = (ProgressBar) inflate.findViewById(R.id.progress);
        this.f10925i = (TextView) inflate.findViewById(R.id.txtStatus);
        builder.setView(inflate);
        builder.setNegativeButton("取消", new c());
        builder.show();
        m12280b();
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
    public static java.lang.String m12278q(java.lang.String r6) {
        /*
            Method dump skipped, instructions count: 227
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.jmfes.digitalpen.C2262d.m12278q(java.lang.String):java.lang.String");
    }

    /* renamed from: a */
    public void m12279a() {
        new Thread(new d()).start();
    }

    /* renamed from: b */
    public void m12280b() {
        Thread thread = new Thread(this.f10926j);
        this.f10919c = thread;
        thread.start();
    }

    /* renamed from: d */
    public void m12281d() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this.f10921e);
        builder.setCancelable(false);
        builder.setTitle("口语100版本更新");
        builder.setMessage("有最新的口语100软件包，请下载并安装!");
        builder.setPositiveButton("立即下载", new a());
        builder.setNegativeButton("以后再说", new b());
        builder.create().show();
    }

    /* renamed from: r */
    public void m12282r() {
        Uri fromFile;
        try {
            if (f10916l.exists()) {
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.addFlags(268435456);
                intent.addFlags(1);
                if (Build.VERSION.SDK_INT >= 24) {
                    fromFile = FileProvider.m2887f(this.f10921e, this.f10921e.getApplicationContext().getPackageName() + ".fileprovider", f10916l);
                } else {
                    fromFile = Uri.fromFile(f10916l);
                }
                intent.setDataAndType(fromFile, "application/vnd.android.package-archive");
                C2294t.m12374d().m12389o(Boolean.FALSE);
                this.f10921e.startActivity(intent);
            }
        } catch (Exception unused) {
        }
    }
}
