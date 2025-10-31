package com.jmfes.digitalpen;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.Handler;
import android.os.Message;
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

/* renamed from: com.jmfes.digitalpen.b */
/* loaded from: classes.dex */
public class C2258b {

    /* renamed from: m */
    private static File f10895m;

    /* renamed from: c */
    private Thread f10898c;

    /* renamed from: d */
    private int f10899d;

    /* renamed from: e */
    private Context f10900e;

    /* renamed from: h */
    private ProgressBar f10903h;

    /* renamed from: i */
    private TextView f10904i;

    /* renamed from: a */
    private String f10896a = "http://www.jmfes.com/release/T811/";

    /* renamed from: b */
    protected String f10897b = this.f10896a + "output-metadata.json";

    /* renamed from: f */
    private boolean f10901f = false;

    /* renamed from: g */
    private boolean f10902g = false;

    /* renamed from: j */
    private volatile boolean f10905j = true;

    /* renamed from: k */
    private Runnable f10906k = new e();

    /* renamed from: l */
    private Handler f10907l = new f();

    /* renamed from: com.jmfes.digitalpen.b$a */
    class a implements DialogInterface.OnClickListener {
        a() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i6) {
            C2258b.this.m12244c();
        }
    }

    /* renamed from: com.jmfes.digitalpen.b$b */
    class b implements DialogInterface.OnClickListener {
        b() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i6) {
            dialogInterface.dismiss();
        }
    }

    /* renamed from: com.jmfes.digitalpen.b$c */
    class c implements DialogInterface.OnClickListener {
        c() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i6) {
            C2258b.this.f10902g = true;
        }
    }

    /* renamed from: com.jmfes.digitalpen.b$d */
    class d implements Runnable {
        d() {
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x0058  */
        /* JADX WARN: Removed duplicated region for block: B:18:0x006e  */
        /* JADX WARN: Removed duplicated region for block: B:20:0x005d  */
        /* JADX WARN: Removed duplicated region for block: B:23:0x0088  */
        /* JADX WARN: Removed duplicated region for block: B:26:0x00ad  */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void run() {
            /*
                r7 = this;
                java.lang.String r0 = "1"
                com.jmfes.digitalpen.b r1 = com.jmfes.digitalpen.C2258b.this     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L29
                android.content.Context r1 = com.jmfes.digitalpen.C2258b.m12248h(r1)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L29
                android.content.pm.PackageManager r1 = r1.getPackageManager()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L29
                com.jmfes.digitalpen.b r2 = com.jmfes.digitalpen.C2258b.this     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L29
                android.content.Context r2 = com.jmfes.digitalpen.C2258b.m12248h(r2)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L29
                java.lang.String r2 = r2.getPackageName()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L29
                r3 = 0
                android.content.pm.PackageInfo r1 = r1.getPackageInfo(r2, r3)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L29
                java.lang.String r1 = r1.versionName     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L29
                java.lang.String r2 = "AutoUpdater"
                java.lang.String r3 = r1.toString()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L27
                android.util.Log.d(r2, r3)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L27
                goto L2e
            L27:
                r2 = move-exception
                goto L2b
            L29:
                r2 = move-exception
                r1 = r0
            L2b:
                r2.printStackTrace()
            L2e:
                com.jmfes.digitalpen.b r2 = com.jmfes.digitalpen.C2258b.this
                java.lang.String r2 = r2.f10897b
                java.lang.String r2 = com.jmfes.digitalpen.C2258b.m12257q(r2)
                java.lang.String r3 = ""
                if (r2 == 0) goto L7c
                int r4 = r2.length()
                if (r4 <= 0) goto L7c
                int r4 = android.os.Build.VERSION.SDK_INT
                r5 = 26
                if (r4 < r5) goto L7c
                java.lang.String r4 = "\"outputFile\":\\s*\"(?<m>[^\"]*?)\""
                java.util.regex.Pattern r4 = java.util.regex.Pattern.compile(r4)
                java.util.regex.Matcher r4 = r4.matcher(r2)
                boolean r5 = r4.find()
                java.lang.String r6 = "m"
                if (r5 == 0) goto L5d
                java.lang.String r4 = com.jmfes.digitalpen.C2260c.m12263a(r4, r6)
                goto L5e
            L5d:
                r4 = r3
            L5e:
                java.lang.String r5 = "\"versionName\":\\s*\"(?<m>[^\"]*?)\""
                java.util.regex.Pattern r5 = java.util.regex.Pattern.compile(r5)
                java.util.regex.Matcher r2 = r5.matcher(r2)
                boolean r5 = r2.find()
                if (r5 == 0) goto L7b
                com.jmfes.digitalpen.C2260c.m12263a(r2, r6)
                java.lang.String r0 = com.jmfes.digitalpen.C2260c.m12263a(r2, r6)
                java.lang.String r2 = "v1.0."
                java.lang.String r0 = r0.replace(r2, r3)
            L7b:
                r3 = r4
            L7c:
                long r1 = java.lang.Long.parseLong(r1)
                long r4 = java.lang.Long.parseLong(r0)
                int r0 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
                if (r0 >= 0) goto Lad
                com.jmfes.digitalpen.b r0 = com.jmfes.digitalpen.C2258b.this
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                r1.<init>()
                com.jmfes.digitalpen.b r2 = com.jmfes.digitalpen.C2258b.this
                java.lang.String r2 = com.jmfes.digitalpen.C2258b.m12249i(r2)
                r1.append(r2)
                r1.append(r3)
                java.lang.String r1 = r1.toString()
                com.jmfes.digitalpen.C2258b.m12250j(r0, r1)
                com.jmfes.digitalpen.b r0 = com.jmfes.digitalpen.C2258b.this
                android.os.Handler r0 = com.jmfes.digitalpen.C2258b.m12251k(r0)
                r1 = 3
                r0.sendEmptyMessage(r1)
                return
            Lad:
                com.jmfes.digitalpen.b r0 = com.jmfes.digitalpen.C2258b.this
                android.os.Handler r0 = com.jmfes.digitalpen.C2258b.m12251k(r0)
                r1 = 4
                r0.sendEmptyMessage(r1)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.jmfes.digitalpen.C2258b.d.run():void");
        }
    }

    /* renamed from: com.jmfes.digitalpen.b$e */
    class e implements Runnable {
        e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(C2258b.this.f10896a).openConnection();
                httpURLConnection.connect();
                int contentLength = httpURLConnection.getContentLength();
                InputStream inputStream = httpURLConnection.getInputStream();
                FileOutputStream fileOutputStream = new FileOutputStream(C2258b.f10895m);
                byte[] bArr = new byte[1024];
                int i6 = 0;
                while (true) {
                    if (C2258b.this.f10902g) {
                        break;
                    }
                    int read = inputStream.read(bArr);
                    i6 += read;
                    C2258b.this.f10899d = (int) ((i6 / contentLength) * 100.0f);
                    C2258b.this.f10907l.sendEmptyMessage(1);
                    if (read <= 0) {
                        C2258b.this.f10907l.sendEmptyMessage(2);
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

    /* renamed from: com.jmfes.digitalpen.b$f */
    class f extends Handler {
        f() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i6 = message.what;
            if (i6 == 1) {
                C2258b.this.f10904i.setText(C2258b.this.f10899d + "%");
                C2258b.this.f10903h.setProgress(C2258b.this.f10899d);
                return;
            }
            if (i6 == 2) {
                Toast.makeText(C2258b.this.f10900e, "下载完毕", 0).show();
                C2258b.this.m12261r();
            } else if (i6 == 3) {
                C2258b.this.m12260d();
            } else {
                if (i6 != 4) {
                    return;
                }
                Toast.makeText(C2258b.this.f10900e, "暂无可用的更新", 0).show();
            }
        }
    }

    public C2258b(Context context) {
        this.f10900e = context;
        f10895m = new File(this.f10900e.getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS), "my.apk");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m12244c() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this.f10900e);
        builder.setCancelable(false);
        builder.setTitle("软件下载");
        View inflate = LayoutInflater.from(this.f10900e).inflate(R.layout.progress, (ViewGroup) null);
        this.f10903h = (ProgressBar) inflate.findViewById(R.id.progress);
        this.f10904i = (TextView) inflate.findViewById(R.id.txtStatus);
        builder.setView(inflate);
        builder.setNegativeButton("取消", new c());
        builder.show();
        m12259b();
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
    public static java.lang.String m12257q(java.lang.String r6) {
        /*
            Method dump skipped, instructions count: 227
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.jmfes.digitalpen.C2258b.m12257q(java.lang.String):java.lang.String");
    }

    /* renamed from: a */
    public void m12258a() {
        new Thread(new d()).start();
    }

    /* renamed from: b */
    public void m12259b() {
        Thread thread = new Thread(this.f10906k);
        this.f10898c = thread;
        thread.start();
    }

    /* renamed from: d */
    public void m12260d() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this.f10900e);
        builder.setCancelable(false);
        builder.setTitle("软件版本更新");
        builder.setMessage("有最新的软件包，请下载并安装!");
        builder.setPositiveButton("立即下载", new a());
        builder.setNegativeButton("以后再说", new b());
        builder.create().show();
    }

    /* renamed from: r */
    public void m12261r() {
        Uri fromFile;
        try {
            if (f10895m.exists()) {
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.addFlags(268435456);
                intent.addFlags(1);
                if (Build.VERSION.SDK_INT >= 24) {
                    fromFile = FileProvider.m2887f(this.f10900e, this.f10900e.getApplicationContext().getPackageName() + ".fileprovider", f10895m);
                } else {
                    fromFile = Uri.fromFile(f10895m);
                }
                intent.setDataAndType(fromFile, "application/vnd.android.package-archive");
                C2294t.m12374d().m12389o(Boolean.FALSE);
                this.f10900e.startActivity(intent);
            }
        } catch (Exception unused) {
        }
    }
}
