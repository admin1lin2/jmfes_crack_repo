package p129s3;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import com.tstudy.blepenlib.data.BleDevice;
import com.tstudy.blepenlib.data.BleScanState;
import com.tstudy.blepenlib.exception.BleException;
import com.tstudy.blepenlib.scan.UsbScanner;
import com.tstudy.blepenlib.utils.C2340a;
import com.tstudy.blepenlib.utils.C2341b;
import com.tstudy.blepenlib.utils.C2342c;
import com.tstudy.blepenlib.utils.C2343d;
import com.tstudy.blepenlib.utils.C2344e;
import com.tstudy.blepenlib.utils.C2345f;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.zip.CRC32;
import p141u3.AbstractC3386e;
import p141u3.AbstractC3389h;
import p141u3.AbstractC3404w;
import p141u3.AbstractC3407z;
import p141u3.InterfaceC3382a0;
import p141u3.InterfaceC3383b;
import p141u3.InterfaceC3384c;
import p141u3.InterfaceC3385d;
import p141u3.InterfaceC3390i;
import p141u3.InterfaceC3391j;
import p141u3.InterfaceC3392k;
import p141u3.InterfaceC3393l;
import p141u3.InterfaceC3394m;
import p141u3.InterfaceC3395n;
import p141u3.InterfaceC3396o;
import p141u3.InterfaceC3397p;
import p141u3.InterfaceC3398q;
import p141u3.InterfaceC3399r;
import p141u3.InterfaceC3400s;
import p141u3.InterfaceC3406y;
import p147v3.C3435b;
import p147v3.C3436c;
import p171z3.C3509b;

/* renamed from: s3.b */
/* loaded from: classes.dex */
public class C3324b {

    /* renamed from: j0 */
    private static C3324b f14197j0 = new C3324b();

    /* renamed from: A */
    private boolean f14198A;

    /* renamed from: B */
    private int f14199B;

    /* renamed from: C */
    private ArrayList<SparseArray<String>> f14200C;

    /* renamed from: D */
    private InterfaceC3406y f14201D;

    /* renamed from: H */
    private int f14205H;

    /* renamed from: I */
    private int f14206I;

    /* renamed from: J */
    private int f14207J;

    /* renamed from: K */
    private ConcurrentLinkedQueue<byte[]> f14208K;

    /* renamed from: L */
    private ArrayList<Integer> f14209L;

    /* renamed from: M */
    private int f14210M;

    /* renamed from: N */
    private AbstractC3386e f14211N;

    /* renamed from: O */
    private InterfaceC3397p f14212O;

    /* renamed from: P */
    private boolean f14213P;

    /* renamed from: Q */
    private int f14214Q;

    /* renamed from: R */
    private String f14215R;

    /* renamed from: S */
    private boolean f14216S;

    /* renamed from: T */
    private String f14217T;

    /* renamed from: U */
    private InterfaceC3400s f14218U;

    /* renamed from: V */
    private InterfaceC3391j f14219V;

    /* renamed from: W */
    private InterfaceC3398q f14220W;

    /* renamed from: X */
    private InterfaceC3393l f14221X;

    /* renamed from: Y */
    private int f14222Y;

    /* renamed from: Z */
    private InterfaceC3394m f14223Z;

    /* renamed from: a */
    private AbstractC3407z f14224a;

    /* renamed from: a0 */
    private InterfaceC3390i f14225a0;

    /* renamed from: b */
    private AbstractC3389h f14226b;

    /* renamed from: b0 */
    private InterfaceC3396o f14227b0;

    /* renamed from: c0 */
    private InterfaceC3395n f14229c0;

    /* renamed from: d */
    private InterfaceC3399r f14230d;

    /* renamed from: e */
    private BleDevice f14232e;

    /* renamed from: e0 */
    private Timer f14233e0;

    /* renamed from: f0 */
    private TimerTask f14235f0;

    /* renamed from: g */
    private long f14236g;

    /* renamed from: g0 */
    private LinkedHashMap<Long, Long> f14237g0;

    /* renamed from: h */
    private int f14238h;

    /* renamed from: h0 */
    private InterfaceC3392k f14239h0;

    /* renamed from: i */
    private String f14240i;

    /* renamed from: i0 */
    private InterfaceC3383b f14241i0;

    /* renamed from: l */
    private LinkedList<String> f14244l;

    /* renamed from: m */
    private LinkedList<String> f14245m;

    /* renamed from: n */
    private boolean f14246n;

    /* renamed from: o */
    private int f14247o;

    /* renamed from: p */
    private int f14248p;

    /* renamed from: q */
    private boolean f14249q;

    /* renamed from: s */
    private boolean f14251s;

    /* renamed from: u */
    private String f14253u;

    /* renamed from: v */
    private String f14254v;

    /* renamed from: w */
    private String f14255w;

    /* renamed from: x */
    private int f14256x;

    /* renamed from: y */
    private String f14257y;

    /* renamed from: z */
    private String f14258z;

    /* renamed from: f */
    private SimpleDateFormat f14234f = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss SSS", Locale.CHINA);

    /* renamed from: j */
    private boolean f14242j = false;

    /* renamed from: k */
    private int f14243k = 0;

    /* renamed from: r */
    private int f14250r = -1;

    /* renamed from: t */
    private int f14252t = -1;

    /* renamed from: E */
    private boolean f14202E = false;

    /* renamed from: F */
    private int f14203F = 0;

    /* renamed from: G */
    private boolean f14204G = false;

    /* renamed from: d0 */
    private String f14231d0 = "";

    /* renamed from: c */
    private final i f14228c = new i(Looper.getMainLooper());

    /* renamed from: s3.b$a */
    class a implements Runnable {

        /* renamed from: c */
        final /* synthetic */ AbstractC3386e f14259c;

        /* renamed from: f */
        final /* synthetic */ BleDevice f14260f;

        a(AbstractC3386e abstractC3386e, BleDevice bleDevice) {
            this.f14259c = abstractC3386e;
            this.f14260f = bleDevice;
        }

        @Override // java.lang.Runnable
        public void run() {
            C3324b.this.f14211N = this.f14259c;
            C3323a.m16681l().m16687c(this.f14260f, this.f14259c);
        }
    }

    /* renamed from: s3.b$b */
    class b implements Runnable {

        /* renamed from: c */
        final /* synthetic */ BleDevice f14262c;

        b(BleDevice bleDevice) {
            this.f14262c = bleDevice;
        }

        @Override // java.lang.Runnable
        public void run() {
            C3323a.m16681l().m16688d(this.f14262c);
        }
    }

    /* renamed from: s3.b$c */
    class c implements InterfaceC3383b {
        c() {
        }

        @Override // p141u3.InterfaceC3383b
        /* renamed from: a */
        public void mo11840a(String str) {
            C3324b.this.f14231d0 = str;
        }
    }

    /* renamed from: s3.b$d */
    class d implements InterfaceC3385d {

        /* renamed from: a */
        final /* synthetic */ InterfaceC3406y f14265a;

        d(InterfaceC3406y interfaceC3406y) {
            this.f14265a = interfaceC3406y;
        }

        @Override // p141u3.InterfaceC3385d
        /* renamed from: a */
        public void mo16822a(ArrayList arrayList) {
            if (arrayList == null || arrayList.size() <= 0) {
                this.f14265a.mo11847b(1, "1、下载解压缩失败");
                C2340a.m12545a("下载解压缩失败");
                C3324b.this.f14213P = false;
                C3324b.this.f14202E = false;
                return;
            }
            this.f14265a.mo11848c();
            this.f14265a.mo11846a(1, "1、下载解压缩", 0);
            C2340a.m12545a("开始升级 下载解压缩");
            C3324b.this.f14200C = arrayList;
            C3324b.this.m16734X();
            this.f14265a.mo11846a(2, "2、进入boot并重启", 0);
            C2340a.m12545a("进入boot并重启");
        }
    }

    /* renamed from: s3.b$e */
    class e extends AbstractC3407z {
        e() {
        }

        @Override // p141u3.AbstractC3407z
        /* renamed from: e */
        public void mo16823e(BleException bleException) {
            C2340a.m12545a("onWrite Failure because " + bleException.getDescription());
            if (C3323a.m16681l().m16694j(C3324b.this.f14232e) == 0) {
                C3324b.this.f14244l.clear();
                C3324b.this.f14245m.clear();
                C2340a.m12545a("onWrite Failure because no device clear cmdlist " + bleException.getDescription());
            }
            if (C3324b.this.f14244l == null || C3324b.this.f14244l.size() <= 0) {
                return;
            }
            String str = (String) C3324b.this.f14244l.remove();
            if (str.startsWith("0242")) {
                return;
            }
            Message obtain = Message.obtain();
            obtain.what = 2;
            obtain.obj = str;
            C3324b.this.f14228c.sendMessageDelayed(obtain, 500L);
            C2340a.m12545a("onWrite Failure because " + bleException.getDescription() + " and delaed 500ms reWrite once " + str);
        }

        @Override // p141u3.AbstractC3407z
        /* renamed from: f */
        public void mo16824f(int i6, int i7, byte[] bArr) {
            C2340a.m12545a("onWriteSuccess: " + C2342c.m12556e(bArr, true));
            if (C3324b.this.f14244l != null && C3324b.this.f14244l.size() > 0) {
                if (C2342c.m12555d(bArr).equalsIgnoreCase((String) C3324b.this.f14244l.getFirst())) {
                    C3324b.this.f14244l.remove();
                }
            }
            if ((C3324b.this.f14244l != null) && (C3324b.this.f14244l.size() > 0)) {
                String str = (String) C3324b.this.f14244l.getFirst();
                Message obtain = Message.obtain();
                obtain.what = 2;
                obtain.obj = str;
                C3324b.this.f14228c.sendMessageDelayed(obtain, 1L);
            }
        }
    }

    /* renamed from: s3.b$f */
    class f extends AbstractC3389h {

        /* renamed from: s3.b$f$a */
        class a extends TimerTask {
            a() {
            }

            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                C3324b c3324b = C3324b.this;
                if (c3324b.m16776I0(c3324b.f14232e)) {
                    C3324b.this.m16802Y0(System.currentTimeMillis());
                }
            }
        }

        f() {
        }

        @Override // p141u3.AbstractC3389h
        /* renamed from: e */
        public void mo16825e(byte[] bArr) {
            C2342c.m12556e(bArr, true);
            C3324b.this.m16775z0(bArr);
        }

        @Override // p141u3.AbstractC3389h
        /* renamed from: f */
        public void mo16826f(BleException bleException) {
            C2340a.m12545a(C3324b.this.f14257y + " onNotifyFailure " + bleException.toString());
            if (!C3324b.this.f14202E) {
                C3324b c3324b = C3324b.this;
                c3324b.m16793T(c3324b.f14232e);
                C3324b.this.f14211N.mo11849c(C3324b.this.f14232e, bleException);
                return;
            }
            C3324b.m16752o(C3324b.this);
            C3324b c3324b2 = C3324b.this;
            c3324b2.m16793T(c3324b2.f14232e);
            if (C3324b.this.f14203F > 2) {
                C3324b.this.f14201D.mo11847b(2, "进入boot并重启重连失败");
                C3324b.this.f14211N.mo11851e(false, C3324b.this.f14232e);
                C3324b.this.f14213P = false;
                C3324b.this.f14202E = false;
            }
        }

        @Override // p141u3.AbstractC3389h
        /* renamed from: g */
        public void mo16827g() {
            C2340a.m12545a("bleNotifyCallback onNotifySuccess reBootConnect：" + C3324b.this.f14202E);
            C3324b.this.f14246n = true;
            C3324b.this.f14248p = 0;
            C3324b.this.f14249q = false;
            C3324b.this.f14216S = true;
            C3324b.this.m16734X();
            C3324b.this.m16815g0();
            C3324b.this.f14233e0 = new Timer();
            C3324b.this.f14235f0 = new a();
            C3324b.this.f14233e0.schedule(C3324b.this.f14235f0, 0L, 7200000L);
            C3324b.this.f14211N.mo11850d(C3324b.this.f14232e);
        }
    }

    /* renamed from: s3.b$g */
    class g implements Runnable {
        g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C3324b c3324b = C3324b.this;
            c3324b.m16793T(c3324b.f14232e);
        }
    }

    /* renamed from: s3.b$h */
    class h extends TimerTask {
        h() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            C3324b.this.f14199B = 0;
            C3324b c3324b = C3324b.this;
            c3324b.m16742f1(c3324b.f14199B);
            C3324b.this.f14203F = 100;
        }
    }

    /* renamed from: s3.b$i */
    class i extends Handler {

        /* renamed from: s3.b$i$a */
        class a extends AbstractC3404w {
            a() {
            }

            @Override // p141u3.InterfaceC3405x
            /* renamed from: a */
            public void mo11841a(BleDevice bleDevice) {
                if (bleDevice.m12534o().equals(C3324b.this.f14258z)) {
                    C3323a.m16681l().m16686b();
                    Message obtain = Message.obtain();
                    obtain.what = 5;
                    obtain.obj = bleDevice.m12534o();
                    C3324b.this.f14228c.sendMessageDelayed(obtain, 2000L);
                    Log.d("BlePenStreamManager_tag", "onScanned" + bleDevice.m12534o());
                }
            }

            @Override // p141u3.InterfaceC3405x
            /* renamed from: b */
            public void mo11842b(boolean z5) {
                Log.d("BlePenStreamManager_tag", "onScanStarted: ");
            }

            @Override // p141u3.AbstractC3404w
            /* renamed from: d */
            public void mo11844d(List<BleDevice> list) {
                int size = list.size();
                boolean z5 = false;
                for (int i6 = 0; i6 < size; i6++) {
                    if (list.get(i6).m12534o().equals(C3324b.this.f14258z)) {
                        z5 = true;
                    }
                }
                if (z5) {
                    return;
                }
                C3324b.m16752o(C3324b.this);
                if (C3324b.this.f14203F <= 2) {
                    C3324b.this.f14228c.sendEmptyMessageDelayed(4, 1000L);
                    return;
                }
                C3324b.this.f14201D.mo11847b(2, "进入boot并重启重连失败");
                C3324b.this.f14213P = false;
                C3324b.this.f14202E = false;
                C3324b.this.f14211N.mo11851e(false, C3324b.this.f14232e);
            }
        }

        /* renamed from: s3.b$i$b */
        class b extends AbstractC3386e {
            b() {
            }

            @Override // p141u3.AbstractC3386e
            /* renamed from: c */
            public void mo11849c(BleDevice bleDevice, BleException bleException) {
                if (bleDevice.m12534o().equals(C3324b.this.f14258z) && C3324b.this.f14202E) {
                    Log.d("BlePenStreamManager_tag", "onConnectFail: " + bleDevice.m12534o());
                    C3324b.m16752o(C3324b.this);
                    if (C3324b.this.f14203F <= 2) {
                        C3324b.this.f14228c.removeMessages(4);
                        C3324b.this.f14228c.sendEmptyMessageDelayed(4, 3000L);
                    } else {
                        C3324b.this.f14201D.mo11847b(2, "进入boot并重启重连失败");
                        C3324b.this.f14213P = false;
                        C3324b.this.f14202E = false;
                        C3324b.this.f14211N.mo11851e(false, C3324b.this.f14232e);
                    }
                }
            }

            @Override // p141u3.AbstractC3386e
            /* renamed from: d */
            public void mo11850d(BleDevice bleDevice) {
                Log.d("BlePenStreamManager_tag", "onConnectSuccess: " + bleDevice.m12534o() + "   --->" + System.currentTimeMillis());
                if (C3324b.this.f14230d != null) {
                    i.this.sendEmptyMessageDelayed(3, 1000L);
                    C3324b.this.f14202E = true;
                }
            }

            @Override // p141u3.AbstractC3386e
            /* renamed from: e */
            public void mo11851e(boolean z5, BleDevice bleDevice) {
                Log.d("BlePenStreamManager_tag", "onDisConnected: " + bleDevice.m12534o());
                if (bleDevice.m12534o().equals(C3324b.this.f14258z) && C3324b.this.f14202E) {
                    C3324b.m16752o(C3324b.this);
                    if (C3324b.this.f14203F <= 2) {
                        C3324b.this.f14228c.sendEmptyMessageDelayed(4, 3000L);
                        return;
                    }
                    C3324b.this.f14201D.mo11847b(2, "进入boot并重启重连失败");
                    C3324b.this.f14213P = false;
                    C3324b.this.f14211N.mo11851e(false, C3324b.this.f14232e);
                    C3324b.this.f14202E = false;
                }
            }

            @Override // p141u3.AbstractC3386e
            /* renamed from: f */
            public void mo11852f() {
                Log.d("BlePenStreamManager_tag", "onStartConnect: ");
            }
        }

        i(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            String str;
            Message obtain;
            String str2;
            StringBuilder sb;
            String str3;
            super.handleMessage(message);
            switch (message.what) {
                case 0:
                    if (C3324b.this.f14198A || C3324b.this.f14245m == null || C3324b.this.f14245m.size() <= 0) {
                    }
                    String str4 = (String) C3324b.this.f14245m.removeFirst();
                    Message obtain2 = Message.obtain();
                    obtain2.what = 7;
                    obtain2.obj = str4;
                    C3324b.this.f14228c.sendMessageDelayed(obtain2, 100L);
                    break;
                case 1:
                    String str5 = (String) message.obj;
                    C2340a.m12545a("onWrite add :" + str5);
                    if (C3324b.this.f14244l != null) {
                        C3324b.this.f14244l.add(str5);
                        if (C3324b.this.f14244l.size() == 1) {
                            Message obtain3 = Message.obtain();
                            obtain3.what = 2;
                            obtain3.obj = str5;
                            sendMessageDelayed(obtain3, 1L);
                        }
                        if (str5.startsWith("0242")) {
                            C3324b.this.f14214Q = 0;
                            break;
                        }
                    }
                    break;
                case 2:
                    str = (String) message.obj;
                    C3323a.m16681l().m16684C(C3324b.this.f14232e, "0000fff0-0000-1000-8000-00805f9b34fb", "0000fff3-0000-1000-8000-00805f9b34fb", C2342c.m12558g(str), C3324b.this.f14224a);
                    if (str.startsWith("0242")) {
                        C3324b.this.f14198A = false;
                        obtain = Message.obtain();
                        obtain.what = 8;
                        obtain.obj = str;
                        sendMessageDelayed(obtain, 2000L);
                        break;
                    }
                    break;
                case 3:
                    Log.d("BlePenStreamManager_tag", "opening notify : ");
                    C3323a.m16681l().m16707y(C3324b.this.f14232e, "0000fff0-0000-1000-8000-00805f9b34fb", "0000fff2-0000-1000-8000-00805f9b34fb", C3324b.this.f14226b);
                    break;
                case 4:
                    C3324b.this.f14202E = true;
                    if (C3323a.m16681l().m16702s() == BleScanState.STATE_SCANNING) {
                        C3323a.m16681l().m16686b();
                    }
                    C3323a.m16681l().m16708z(new a());
                    break;
                case 5:
                    String str6 = (String) message.obj;
                    Log.d("BlePenStreamManager_tag", "connecting : " + str6);
                    if (str6 != null) {
                        C3323a.m16681l().m16687c(new BleDevice(C3323a.m16681l().m16692h().getRemoteDevice(str6), 0, null, 0L), new b());
                        break;
                    }
                    break;
                case 6:
                    str2 = (String) message.obj;
                    if (C3324b.this.f14245m != null && !C3324b.this.f14245m.contains(str2)) {
                        C3324b.this.f14245m.add(str2);
                        if (C3324b.this.f14245m.size() == 1) {
                            Message obtain4 = Message.obtain();
                            obtain4.what = 7;
                            obtain4.obj = str2;
                            sendMessageDelayed(obtain4, 1L);
                            break;
                        }
                    } else {
                        sb = new StringBuilder();
                        str3 = "onWrite add with response but repeat so ignore :";
                        sb.append(str3);
                        sb.append(str2);
                        C2340a.m12545a(sb.toString());
                        break;
                    }
                    break;
                case 7:
                    str = (String) message.obj;
                    int parseInt = Integer.parseInt(str.substring(2, 4), 16);
                    boolean z5 = parseInt >= 16 && parseInt != 24;
                    boolean z6 = parseInt >= 16;
                    if (C3324b.this.f14204G && z5) {
                        C2340a.m12545a("boot mode not support remove:" + str);
                        if (C3324b.this.f14245m != null && C3324b.this.f14245m.size() > 0) {
                            C3324b.this.f14245m.remove();
                        }
                        if (C3324b.this.f14245m == null || C3324b.this.f14245m.size() <= 0) {
                        }
                    } else if (!C3324b.this.f14204G || C3324b.this.f14203F <= 2 || !z6) {
                        C3323a.m16681l().m16684C(C3324b.this.f14232e, "0000fff0-0000-1000-8000-00805f9b34fb", "0000fff3-0000-1000-8000-00805f9b34fb", C2342c.m12558g(str), C3324b.this.f14224a);
                        C3324b.this.f14198A = false;
                        obtain = Message.obtain();
                        obtain.what = 0;
                        obtain.obj = str;
                        sendMessageDelayed(obtain, 2000L);
                        break;
                    } else {
                        C2340a.m12545a("boot write not support remove:" + str);
                        if (C3324b.this.f14245m != null && C3324b.this.f14245m.size() > 0) {
                            C3324b.this.f14245m.remove();
                        }
                        if (C3324b.this.f14245m == null || C3324b.this.f14245m.size() <= 0) {
                        }
                    }
                    String str42 = (String) C3324b.this.f14245m.removeFirst();
                    Message obtain22 = Message.obtain();
                    obtain22.what = 7;
                    obtain22.obj = str42;
                    C3324b.this.f14228c.sendMessageDelayed(obtain22, 100L);
                    break;
                case 8:
                    C3324b.m16770x(C3324b.this);
                    if (C3324b.this.f14214Q < 5) {
                        str2 = (String) message.obj;
                        Message obtain5 = Message.obtain();
                        obtain5.what = 2;
                        obtain5.obj = str2;
                        sendMessageDelayed(obtain5, 0L);
                        sb = new StringBuilder();
                        str3 = "onWrite reexecute 0242 :";
                        sb.append(str3);
                        sb.append(str2);
                        C2340a.m12545a(sb.toString());
                        break;
                    } else {
                        C2340a.m12545a("onWrite reexecute 0242 五次无效返回失败:");
                        C3324b.this.f14201D.mo11847b(4, "进入boot并重启重连失败");
                        C3324b.this.f14213P = false;
                        C3324b.this.f14211N.mo11851e(false, C3324b.this.f14232e);
                        C3324b.this.f14202E = false;
                        break;
                    }
            }
        }
    }

    private C3324b() {
    }

    /* renamed from: A0 */
    private synchronized void m16713A0(byte[] bArr) {
        C2340a.m12545a("handleCoordDataV2: " + C2342c.m12556e(bArr, true));
        if (this.f14234f == null) {
            this.f14234f = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss SSS", Locale.CHINA);
        }
        if (bArr.length < (bArr[2] & 255) + 4) {
            C2340a.m12545a("ignore handleCoordDataV2 payloadDataLength<payloadLength+4");
            return;
        }
        int i6 = (bArr[3] & 255) >> 3;
        int i7 = this.f14252t;
        if (i7 == i6) {
            C2340a.m12545a("ignore handleCoordDataV2 mPackageNum == packageNum  重复询问" + i6);
            if ((bArr[1] & 255) == 223) {
                m16727H0();
            }
            return;
        }
        if (i7 == -1) {
            if (i6 == 0) {
                this.f14252t = 31;
            } else {
                this.f14252t = (i6 - 1) % 32;
            }
            this.f14210M = i6;
        }
        int i8 = this.f14243k;
        if (i8 != 1 && i8 != 2) {
            this.f14252t = i6;
            if ((bArr[1] & 255) == 223) {
                m16727H0();
            }
            m16715B0(bArr);
            this.f14210M = (this.f14210M + 1) % 32;
            return;
        }
        int i9 = this.f14210M;
        if (i9 != i6) {
            if (i9 > i6) {
                while (i9 < 32 && this.f14209L.get(i9).intValue() == -1) {
                    this.f14209L.set(i9, Integer.valueOf(i9));
                    i9++;
                }
                for (int i10 = 0; i10 < i6 && this.f14209L.get(i10).intValue() == -1; i10++) {
                    this.f14209L.set(i10, Integer.valueOf(i10));
                }
            } else {
                while (i9 < i6 && this.f14209L.get(i9).intValue() == -1) {
                    this.f14209L.set(i9, Integer.valueOf(i9));
                    i9++;
                }
            }
        } else if (this.f14209L.get(i6).intValue() != -1) {
            this.f14209L.set(i6, -1);
        }
        this.f14252t = i6;
        if ((bArr[1] & 255) == 223) {
            m16727H0();
        }
        if (this.f14210M != i6) {
            this.f14208K.offer(bArr);
            Log.d("BlePenStreamManager_tag", "handleCoordDataV2: concurrentDataLinkedQueue.offer 存储mPackageNum  " + this.f14252t);
            Log.d("BlePenStreamManager_tag", "handleCoordDataV2: concurrentDataLinkedQueue.offer 存储mExpertAnalyzeNum  " + this.f14210M);
        } else {
            Log.d("BlePenStreamManager_tag", "handleCoordDataV2: packageNum-->" + i6 + "      mExpertAnalyzeNum-->" + this.f14210M);
            m16715B0(bArr);
            this.f14210M = (this.f14210M + 1) % 32;
            byte[] peek = this.f14208K.peek();
            if (peek != null) {
                byte b6 = peek[3];
                loop2: while (true) {
                    int i11 = (b6 & 255) >> 3;
                    while (this.f14210M == i11) {
                        if (peek != null) {
                            m16715B0(peek);
                        }
                        this.f14208K.poll();
                        Log.d("BlePenStreamManager_tag", "handleCoordDataV2: concurrentLostNumLinkedQueue.poll() mExpertAnalyzeNum:" + this.f14210M);
                        this.f14210M = (this.f14210M + 1) % 32;
                        peek = this.f14208K.peek();
                        if (peek != null) {
                            break;
                        }
                    }
                    b6 = peek[3];
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x050f A[Catch: all -> 0x0520, TryCatch #0 {, blocks: (B:5:0x0004, B:7:0x0024, B:9:0x002e, B:11:0x0032, B:14:0x0038, B:16:0x003c, B:17:0x0041, B:20:0x006f, B:22:0x0073, B:24:0x0077, B:27:0x0083, B:29:0x050b, B:31:0x050f, B:33:0x0513, B:38:0x0105, B:44:0x0111, B:45:0x0135, B:47:0x0152, B:49:0x01b3, B:51:0x01b7, B:53:0x01be, B:56:0x0114, B:58:0x011a, B:60:0x011e, B:64:0x0125, B:67:0x012f, B:69:0x0133, B:72:0x0205, B:78:0x0214, B:79:0x023c, B:87:0x0254, B:94:0x0217, B:96:0x021d, B:98:0x0221, B:102:0x0229, B:105:0x0235, B:107:0x0239, B:111:0x029b, B:117:0x02a8, B:118:0x02d2, B:120:0x0377, B:122:0x037b, B:124:0x0383, B:127:0x02ab, B:129:0x02b1, B:131:0x02b5, B:135:0x02bd, B:138:0x02c9, B:140:0x02cd, B:143:0x03c9, B:144:0x0428, B:145:0x042c, B:146:0x045b, B:148:0x04a2, B:149:0x04e3, B:152:0x04e0), top: B:4:0x0004, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0518 A[ADDED_TO_REGION, SYNTHETIC] */
    /* renamed from: B0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private synchronized void m16715B0(byte[] r41) {
        /*
            Method dump skipped, instructions count: 1334
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p129s3.C3324b.m16715B0(byte[]):void");
    }

    /* renamed from: C0 */
    private synchronized void m16717C0(byte[] bArr) {
        this.f14228c.removeMessages(8);
        if (bArr.length < 5) {
            C2340a.m12545a("ignore handlePenExpert payloadDataLength<5");
            return;
        }
        this.f14256x = bArr[3] & 255;
        int i6 = 0;
        if (this.f14199B < this.f14200C.size() - 1) {
            SparseArray<String> sparseArray = this.f14200C.get(this.f14199B);
            int size = sparseArray.size();
            int i7 = this.f14256x;
            if (5 != i7 && i7 != 133) {
                while (true) {
                    if (i6 >= size) {
                        i6 = -1;
                        break;
                    } else if (this.f14256x == (Integer.parseInt(sparseArray.get(i6).substring(6, 8), 16) & 255)) {
                        break;
                    } else {
                        i6++;
                    }
                }
                if (i6 != -1) {
                    while (i6 < size) {
                        String str = sparseArray.get(i6);
                        Message obtain = Message.obtain();
                        Log.d("BlePenStreamManager_tag", "handlePenExpert:reAdd message" + obtain);
                        obtain.what = 1;
                        obtain.obj = str;
                        this.f14228c.sendMessageDelayed(obtain, 1L);
                        i6++;
                    }
                }
            }
        } else if (this.f14199B == this.f14200C.size() - 1) {
            SparseArray<String> sparseArray2 = this.f14200C.get(this.f14199B);
            int size2 = sparseArray2.size();
            if (this.f14256x != size2 + 5) {
                while (true) {
                    if (i6 >= size2) {
                        i6 = -1;
                        break;
                    } else if (this.f14256x == (Integer.parseInt(sparseArray2.get(i6).substring(6, 8), 16) & 255)) {
                        break;
                    } else {
                        i6++;
                    }
                }
                if (i6 != -1) {
                    while (i6 < size2) {
                        String str2 = sparseArray2.get(i6);
                        Message obtain2 = Message.obtain();
                        Log.d("BlePenStreamManager_tag", "handlePenExpert:reAdd message" + str2);
                        obtain2.what = 1;
                        obtain2.obj = str2;
                        this.f14228c.sendMessageDelayed(obtain2, 1L);
                        i6++;
                    }
                }
            }
        }
    }

    /* renamed from: D0 */
    private void m16719D0(byte[] bArr) {
        if (bArr.length < 4) {
            C2340a.m12545a("ignore handlePenIAP payloadDataLength<4");
            return;
        }
        this.f14228c.postDelayed(new g(), 1000L);
        this.f14257y = C2345f.m12570a(C3323a.m16681l().m16695k()).m12571b("bleDeviceKey");
        this.f14258z = C2345f.m12570a(C3323a.m16681l().m16695k()).m12571b("bleDeviceMac");
        this.f14228c.removeMessages(4);
        this.f14228c.sendEmptyMessageDelayed(4, 3000L);
    }

    /* renamed from: E0 */
    private void m16721E0(byte[] bArr) {
        if (bArr.length < 4) {
            C2340a.m12545a("ignore handlePenIAP payloadDataLength<4");
            return;
        }
        int i6 = (bArr[2] & 255) - 1;
        byte[] bArr2 = new byte[i6];
        System.arraycopy(bArr, 4, bArr2, 0, i6);
        String m12555d = C2342c.m12555d(bArr2);
        Log.d("BlePenStreamManager_tag", "handPasswordData default 0x16 name: " + m12555d);
        try {
            m12555d = new String(bArr2, "utf-8");
        } catch (UnsupportedEncodingException e6) {
            e6.printStackTrace();
        }
        this.f14231d0 = m12555d;
        InterfaceC3383b interfaceC3383b = this.f14241i0;
        if (interfaceC3383b != null) {
            interfaceC3383b.mo11840a(m12555d);
        }
    }

    /* renamed from: F0 */
    private void m16723F0(byte[] bArr) {
        if (bArr.length < 5) {
            C2340a.m12545a("ignore handlePenReStart payloadDataLength<5");
            return;
        }
        int i6 = bArr[3] & 255;
        this.f14202E = false;
        m16793T(this.f14232e);
        if (i6 != 6) {
            C2340a.m12545a("OTA升级失败");
            this.f14201D.mo11847b(4, "OTA升级失败");
            this.f14213P = false;
            this.f14202E = false;
            this.f14211N.mo11851e(false, this.f14232e);
            return;
        }
        C2340a.m12545a("OTA升级成功");
        this.f14201D.mo11847b(0, "OTA升级成功");
        this.f14213P = false;
        this.f14202E = false;
        this.f14211N.mo11851e(false, this.f14232e);
        if (TextUtils.isEmpty(this.f14253u) || TextUtils.isEmpty(this.f14255w)) {
            return;
        }
        C3509b.m17374k(this.f14253u, this.f14255w);
    }

    /* renamed from: G0 */
    private void m16725G0(byte[] bArr) {
        if (bArr.length < 5) {
            C2340a.m12545a("ignore handlePenWriteResult payloadDataLength<5");
            this.f14202E = false;
            m16793T(this.f14232e);
            this.f14201D.mo11847b(4, "OTA升级失败");
            this.f14213P = false;
            this.f14211N.mo11851e(false, this.f14232e);
            return;
        }
        int i6 = bArr[3] & 255;
        if (i6 != 6) {
            if (i6 == 15) {
                this.f14202E = false;
                m16793T(this.f14232e);
                this.f14201D.mo11847b(4, "OTA升级失败");
                this.f14213P = false;
                this.f14211N.mo11851e(false, this.f14232e);
                return;
            }
            return;
        }
        int size = this.f14200C.size();
        int i7 = this.f14199B;
        int i8 = size - 1;
        if (i7 == i8) {
            C2340a.m12545a("updata last package restart application size:" + size + "   packageCurrentItem:" + this.f14199B);
            this.f14199B = this.f14199B + 1;
            this.f14201D.mo11846a(4, "4、笔端重启", 100);
            m16786P0();
            return;
        }
        if (i7 < i8) {
            this.f14199B = i7 + 1;
            C2340a.m12545a("updating  size:" + size + "   packageCurrentItem:" + this.f14199B);
            m16742f1(this.f14199B);
        }
    }

    /* renamed from: H0 */
    private void m16727H0() {
        Message obtain = Message.obtain();
        obtain.what = 1;
        StringBuilder sb = new StringBuilder();
        String hexString = Integer.toHexString((this.f14252t + 1) & 31);
        if (hexString.length() == 1) {
            hexString = 0 + hexString;
        }
        C3436c c3436c = new C3436c(C3435b.f14376g);
        StringBuilder sb2 = new StringBuilder();
        byte b6 = 1;
        for (int i6 = 0; i6 < 32; i6++) {
            Integer num = this.f14209L.get(i6);
            if (num.intValue() != -1) {
                b6 = (byte) (b6 + 1);
                String hexString2 = Integer.toHexString(num.intValue() & 31);
                if (hexString2.length() == 1) {
                    hexString2 = 0 + hexString2;
                }
                sb2.append(hexString2);
            }
        }
        String hexString3 = Integer.toHexString(b6 & 31);
        if (hexString3.length() == 1) {
            hexString3 = 0 + hexString3;
        }
        sb.append("021F");
        sb.append(hexString3);
        sb.append(hexString);
        if (sb2.length() > 0) {
            sb.append((CharSequence) sb2);
        }
        byte[] m12558g = C2342c.m12558g(sb.toString());
        String hexString4 = Long.toHexString(c3436c.m17008a(m12558g, 0, m12558g.length));
        if (hexString4.length() == 1) {
            hexString4 = 0 + hexString4;
        }
        sb.append(hexString4);
        obtain.obj = sb.toString();
        i iVar = this.f14228c;
        if (iVar != null) {
            iVar.sendMessageDelayed(obtain, 1L);
        }
    }

    /* renamed from: U0 */
    private void m16733U0() {
        Message obtain = Message.obtain();
        obtain.what = 6;
        obtain.obj = "02000083";
        i iVar = this.f14228c;
        if (iVar != null) {
            iVar.sendMessageDelayed(obtain, 10L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: X */
    public void m16734X() {
        Message obtain = Message.obtain();
        obtain.what = 6;
        obtain.obj = "0208002B";
        i iVar = this.f14228c;
        if (iVar != null) {
            iVar.sendMessageDelayed(obtain, 10L);
        }
    }

    /* renamed from: a0 */
    public static C3324b m16736a0() {
        synchronized (C3324b.class) {
            if (f14197j0 == null) {
                f14197j0 = new C3324b();
            }
        }
        return f14197j0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f1 */
    public void m16742f1(int i6) {
        ArrayList<SparseArray<String>> arrayList = this.f14200C;
        if (arrayList == null || arrayList.size() <= 0) {
            return;
        }
        int size = this.f14200C.size();
        this.f14201D.mo11846a(3, "3、写入固件信息:" + i6 + "/" + size, (i6 * 100) / size);
        C2340a.m12545a("3、写入固件信息:" + i6 + "/" + size);
        SparseArray<String> sparseArray = this.f14200C.get(i6);
        if (sparseArray != null) {
            int size2 = sparseArray.size();
            for (int i7 = 0; i7 < size2; i7++) {
                String str = sparseArray.get(i7);
                Message obtain = Message.obtain();
                obtain.what = 1;
                obtain.obj = str;
                i iVar = this.f14228c;
                if (iVar != null) {
                    iVar.sendMessageDelayed(obtain, 1L);
                }
            }
        }
    }

    /* renamed from: n0 */
    private void m16751n0(byte[] bArr) {
        if (bArr.length < bArr[2] + 4) {
            C2340a.m12545a("ignore handDelectMemoryResult payloadDataLength<payloadLength+4");
            return;
        }
        this.f14247o = 0;
        this.f14248p = 0;
        this.f14249q = false;
    }

    /* renamed from: o */
    static /* synthetic */ int m16752o(C3324b c3324b) {
        int i6 = c3324b.f14203F;
        c3324b.f14203F = i6 + 1;
        return i6;
    }

    /* renamed from: o0 */
    private void m16753o0(byte[] bArr) {
        if (bArr.length < 6) {
            C2340a.m12545a("ignore handGetPenOfftimeData payDataLength<6");
            return;
        }
        long j6 = (bArr[3] & 255) + ((bArr[4] & 255) << 8);
        Log.d("BlePenStreamManager_tag", "handGetPenOfftimeData: " + j6);
        InterfaceC3399r interfaceC3399r = this.f14230d;
        if (interfaceC3399r != null) {
            interfaceC3399r.mo11858d(2, j6);
        }
    }

    /* renamed from: p0 */
    private void m16755p0(byte[] bArr) {
        if (bArr.length < bArr[2] + 4) {
            C2340a.m12545a("ignore handGetPenRTC payloadDataLength<payloadLength+4");
            return;
        }
        this.f14236g = (((bArr[6] & 255) << 24) + ((bArr[5] & 255) << 16) + ((bArr[4] & 255) << 8) + (bArr[3] & 255)) * 1000;
        try {
            long time = this.f14234f.parse("2018-01-01 00:00:00 000").getTime() + this.f14236g;
            this.f14236g = time;
            this.f14230d.mo11858d(1, time);
            C2340a.m12545a("handleCoordDataV1: get formatTime" + this.f14234f.format(new Date(this.f14236g)));
        } catch (ParseException e6) {
            e6.printStackTrace();
        }
    }

    /* renamed from: q0 */
    private void m16757q0(byte[] bArr) {
    }

    /* JADX WARN: Type inference failed for: r1v46 */
    /* JADX WARN: Type inference failed for: r1v47 */
    /* JADX WARN: Type inference failed for: r1v48 */
    /* renamed from: r0 */
    private void m16759r0(byte[] bArr) {
        InterfaceC3400s interfaceC3400s;
        String str;
        InterfaceC3391j interfaceC3391j;
        String str2;
        InterfaceC3398q interfaceC3398q;
        String str3;
        InterfaceC3393l interfaceC3393l;
        String str4;
        InterfaceC3396o interfaceC3396o;
        String str5;
        int i6;
        InterfaceC3395n interfaceC3395n;
        InterfaceC3392k interfaceC3392k;
        int i7 = bArr[3] & 255;
        if (i7 == 5) {
            this.f14225a0.mo11868a(bArr[4]);
            return;
        }
        int i8 = 11;
        if (i7 == 24) {
            int i9 = (bArr[4] & 255) + ((bArr[5] & 255) << 8) + ((bArr[6] & 255) << 16) + ((bArr[7] & 255) << 24);
            int i10 = (bArr[8] & 255) + ((bArr[9] & 255) << 8) + ((bArr[10] & 255) << 16) + ((bArr[11] & 255) << 24);
            InterfaceC3399r interfaceC3399r = this.f14230d;
            if (interfaceC3399r != null) {
                interfaceC3399r.mo11862h(i9, i10);
                return;
            }
            return;
        }
        int i11 = 0;
        switch (i7 == true ? 1 : 0) {
            case 7:
                this.f14225a0.mo11869b(bArr[4] == 1);
                break;
            case 8:
                int i12 = bArr[4] & 255;
                if (i12 == 0) {
                    String m12555d = C2342c.m12555d(C2342c.m12559h(bArr, 5, 8));
                    Log.d("BlePenStreamManager_tag", "handPasswordData: formatHexString:" + m12555d);
                    byte[] m12549a = C2341b.m12549a(C2342c.m12558g(m12555d), C2342c.m12558g(C2344e.m12567e(this.f14217T, this.f14255w)));
                    Log.d("BlePenStreamManager_tag", "handPasswordData: randomNum:" + C2342c.m12555d(m12549a));
                    m16813e1(m12549a);
                    break;
                } else if (i12 == 1) {
                    int i13 = bArr[5] & 255;
                    if (i13 == 0) {
                        interfaceC3400s = this.f14218U;
                        str = "验证密码成功";
                    } else if (i13 == 1) {
                        interfaceC3400s = this.f14218U;
                        str = "验证密码失败";
                    }
                    interfaceC3400s.mo11864a(i13, str);
                    break;
                }
                break;
            case 9:
                int i14 = bArr[4] & 255;
                if (i14 == 0) {
                    interfaceC3391j = this.f14219V;
                    str2 = "修改密码成功";
                } else if (i14 == 1) {
                    interfaceC3391j = this.f14219V;
                    str2 = "修改密码失败";
                }
                interfaceC3391j.mo11867a(i14, str2);
                break;
            case 10:
                int i15 = bArr[4] & 255;
                if (i15 == 0) {
                    interfaceC3398q = this.f14220W;
                    str3 = "重置密码成功";
                } else if (i15 == 1) {
                    interfaceC3398q = this.f14220W;
                    str3 = "重置密码失败";
                }
                interfaceC3398q.mo11865a(i15, str3);
                break;
            default:
                switch (i7 == true ? 1 : 0) {
                    case 17:
                        this.f14223Z.mo11873a(bArr[4] & 255);
                        break;
                    case 18:
                        this.f14223Z.mo11874b(bArr[4] & 255);
                        break;
                    case 19:
                        int i16 = bArr[4] & 255;
                        if (i16 == 0) {
                            interfaceC3393l = this.f14221X;
                            str4 = "存储模式（停止接收坐标）";
                        } else if (i16 == 1) {
                            interfaceC3393l = this.f14221X;
                            str4 = "输出模式（开始接收坐标）";
                        } else if (i16 == 2) {
                            interfaceC3393l = this.f14221X;
                            str4 = "只读取存储模式";
                        } else if (i16 == 3) {
                            interfaceC3393l = this.f14221X;
                            str4 = "只读取实时模式";
                        } else if (i16 == 4) {
                            interfaceC3393l = this.f14221X;
                            str4 = "悬浮模式";
                        }
                        interfaceC3393l.mo11866a(i16, str4);
                        break;
                    default:
                        switch (i7 == true ? 1 : 0) {
                            case 32:
                                int i17 = bArr[4] & 255;
                                if (i17 == 0) {
                                    int i18 = (bArr[2] & 255) - 2;
                                    byte[] bArr2 = new byte[i18];
                                    System.arraycopy(bArr, 5, bArr2, 0, i18);
                                    str5 = C2342c.m12555d(bArr2);
                                    Log.d("BlePenStreamManager_tag", "handPasswordData default 0x16 name: " + str5);
                                    try {
                                        str5 = new String(bArr2, "utf-8");
                                    } catch (UnsupportedEncodingException e6) {
                                        e6.printStackTrace();
                                    }
                                    interfaceC3396o = this.f14227b0;
                                    if (interfaceC3396o == null) {
                                    }
                                } else if (i17 == 1) {
                                    int i19 = bArr[5] & 255;
                                    interfaceC3396o = this.f14227b0;
                                    if (interfaceC3396o != null) {
                                        str5 = i19 == 0 ? "设置成功" : "设置失败";
                                    }
                                }
                                interfaceC3396o.mo11870a(i17, str5);
                                break;
                            case 33:
                                int i20 = bArr[4] & 255;
                                if (i20 == 0) {
                                    int i21 = (bArr[2] & 255) - 2;
                                    byte[] bArr3 = new byte[i21];
                                    System.arraycopy(bArr, 5, bArr3, 0, i21);
                                    Log.d("BlePenStreamManager_tag", "handPasswordData: " + C2342c.m12555d(bArr3));
                                    LinkedHashMap<Integer, Integer> linkedHashMap = new LinkedHashMap<>();
                                    for (int i22 = 0; i22 < i21; i22 += 2) {
                                        linkedHashMap.put(Integer.valueOf(bArr3[i22] & 255), Integer.valueOf(bArr3[i22 + 1] & 255));
                                    }
                                    InterfaceC3395n interfaceC3395n2 = this.f14229c0;
                                    if (interfaceC3395n2 != null) {
                                        interfaceC3395n2.mo11872b(linkedHashMap);
                                        break;
                                    }
                                } else {
                                    String str6 = "切换失败，当前状态非期望状态";
                                    if (i20 == 1) {
                                        i6 = bArr[5] & 255;
                                        if (i6 == 0) {
                                            str6 = "配置成功";
                                        } else if (i6 == 1) {
                                            str6 = "配置内容包含不支持的指示类型";
                                        } else if (i6 == 2) {
                                            str6 = "配置内容包含不支持的指示灯状态";
                                        } else if (i6 == 3) {
                                            str6 = "配置错误(如参数写入出错等)";
                                        } else if (i6 != 4) {
                                            str6 = "";
                                        }
                                        interfaceC3395n = this.f14229c0;
                                        if (interfaceC3395n == null) {
                                        }
                                    } else if (i20 == 2) {
                                        i6 = bArr[5] & 255;
                                        if (i6 == 0) {
                                            str6 = "配置成功";
                                        } else if (i6 == 1) {
                                            str6 = "配置内容包含不支持的指示类型";
                                        } else if (i6 == 2) {
                                            str6 = "配置内容包含不支持的指示灯状态";
                                        } else if (i6 == 3) {
                                            str6 = "配置错误(如参数写入出错等)";
                                        } else if (i6 != 4) {
                                            str6 = "";
                                        }
                                        interfaceC3395n = this.f14229c0;
                                        if (interfaceC3395n == null) {
                                        }
                                    }
                                    interfaceC3395n.mo11871a(i6, str6);
                                    break;
                                }
                                break;
                            case 34:
                                int i23 = bArr[2] & 255;
                                int i24 = (bArr[7] & 255) + ((bArr[8] & 255) << 8) + ((bArr[9] & 255) << 16) + ((bArr[10] & 255) << 24);
                                if (this.f14237g0 == null) {
                                    this.f14237g0 = new LinkedHashMap<>();
                                }
                                if (i23 == 8 && this.f14239h0 != null) {
                                    this.f14237g0.clear();
                                    this.f14239h0.mo11875a(this.f14237g0);
                                    break;
                                } else {
                                    int i25 = (i23 - 8) / 8;
                                    while (i11 < i25) {
                                        int i26 = bArr[i8] & 255;
                                        int i27 = i8 + 1 + 1 + 1 + 1;
                                        long j6 = i26 + ((bArr[r2] & 255) << 8) + ((bArr[r4] & 255) << 16) + ((bArr[r5] & 255) << 24) + 1514736000;
                                        int i28 = bArr[i27] & 255;
                                        this.f14237g0.put(Long.valueOf(j6), Long.valueOf(i28 + ((bArr[r4] & 255) << 8) + ((bArr[r6] & 255) << 16) + ((bArr[r7] & 255) << 24)));
                                        i11++;
                                        i8 = i27 + 1 + 1 + 1 + 1;
                                    }
                                    if (i24 == 0 && (interfaceC3392k = this.f14239h0) != null) {
                                        interfaceC3392k.mo11875a(this.f14237g0);
                                        this.f14237g0.clear();
                                        break;
                                    }
                                }
                                break;
                        }
                }
        }
    }

    /* renamed from: s0 */
    private synchronized void m16761s0(byte[] bArr) {
        int length = bArr.length;
        byte b6 = bArr[2];
        if (length < b6 + 4) {
            C2340a.m12545a("ignore handleActiveReport payloadDataLength<payloadLength+4");
            return;
        }
        int i6 = b6 == 10 ? 3 : b6 == 12 ? 5 : 0;
        C2340a.m12545a("handPenInfoData: " + C2342c.m12556e(bArr, true));
        int i7 = i6 + 1;
        int i8 = bArr[i6] & 255;
        if (i8 > 100 || i8 < 0) {
            i8 = 0;
        }
        int i9 = i7 + 1;
        int i10 = bArr[i7] & 255;
        int i11 = i9 + 1;
        int i12 = i11 + 1;
        int i13 = i12 + 1;
        int i14 = i13 + 1;
        this.f14222Y = (bArr[i9] & 255) + ((bArr[i11] & 255) << 8) + ((bArr[i12] & 255) << 16) + ((bArr[i13] & 255) << 24);
        byte b7 = bArr[i14];
        int i15 = (b7 & 240) >> 4;
        int i16 = i14 + 1;
        int i17 = b7 & 15;
        int i18 = i16 + 1;
        int i19 = bArr[i16] & 255;
        this.f14253u = i19 + "." + i15 + "." + i17;
        StringBuilder sb = new StringBuilder();
        sb.append(i19);
        sb.append(i15);
        sb.append(i17);
        String sb2 = sb.toString();
        byte b8 = bArr[i18];
        int i20 = bArr[i18 + 1] & 255;
        this.f14254v = i20 + "." + ((b8 & 240) >> 4) + "." + (b8 & 15);
        if (this.f14202E) {
            i10 = -1;
            this.f14222Y = -1;
            this.f14253u = "boot-" + this.f14253u;
        } else if (this.f14216S && this.f14231d0.contains("TD-603")) {
            if (Integer.parseInt(sb2) >= 286) {
                this.f14230d.mo11855a(0, 3);
            } else {
                this.f14230d.mo11855a(0, 4);
            }
        }
        this.f14230d.mo11857c(this.f14254v, this.f14253u, this.f14255w);
        this.f14230d.mo11860f(i8, i10, this.f14222Y);
        C2340a.m12545a("handPenInfoData: mHardVersion-->" + this.f14254v + "   mSoftVersion：" + this.f14253u + "    mPenSyncNum：" + this.f14255w);
        C2340a.m12545a("handPenInfoData: batteryNum-->" + i8 + "   memoryNum" + i10 + "    offLineDataLength" + this.f14222Y);
        this.f14216S = false;
    }

    /* renamed from: t0 */
    private void m16763t0(byte[] bArr) {
        String str;
        int length = bArr.length;
        if (length < 18) {
            str = "ignore handDelectMemoryResult payDataLength<18";
        } else {
            StringBuilder sb = new StringBuilder();
            for (int i6 = 3; i6 < length - 1; i6++) {
                sb.append((char) (bArr[i6] & 255));
            }
            this.f14255w = sb.toString();
            str = "handPenSyncNumData: " + this.f14255w;
        }
        C2340a.m12545a(str);
    }

    /* renamed from: u0 */
    private void m16765u0(byte[] bArr) {
        if (bArr.length < 5) {
            C2340a.m12545a("ignore handPenOfftimeData payDataLength<6");
            return;
        }
        int i6 = bArr[3] & 255;
        C2340a.m12545a("handSetPenOfftimeData: resultCode" + i6);
        InterfaceC3397p interfaceC3397p = this.f14212O;
        if (interfaceC3397p != null) {
            interfaceC3397p.mo11853a(i6);
        }
    }

    /* renamed from: v0 */
    private void m16767v0(byte[] bArr) {
        if (bArr.length < bArr[2] + 4) {
            C2340a.m12545a("ignore handSetPenRTCResult payloadDataLength<payloadLength+4");
        } else {
            C2340a.m12545a((bArr[3] & 255) == 0 ? "handSetPenRTCResult: 设置时间成功" : "handSetPenRTCResult: 设置时间失败");
        }
    }

    /* renamed from: w0 */
    private void m16769w0(byte[] bArr) {
        this.f14251s = false;
        this.f14249q = false;
        this.f14248p = 0;
        this.f14242j = false;
        this.f14252t = -1;
        this.f14202E = false;
        this.f14208K = new ConcurrentLinkedQueue<>();
        this.f14209L = new ArrayList<>(32);
        for (int i6 = 0; i6 < 32; i6++) {
            this.f14209L.add(i6, -1);
        }
        this.f14199B = 0;
    }

    /* renamed from: x */
    static /* synthetic */ int m16770x(C3324b c3324b) {
        int i6 = c3324b.f14214Q;
        c3324b.f14214Q = i6 + 1;
        return i6;
    }

    /* renamed from: x0 */
    private synchronized void m16771x0(byte[] bArr) {
        InterfaceC3399r interfaceC3399r;
        if (bArr.length < bArr[2] + 4) {
            C2340a.m12545a("ignore handleActiveReport payloadDataLength<payloadLength+4");
            return;
        }
        byte b6 = bArr[3];
        if (b6 == 1) {
            C2340a.m12545a("handleActiveReport: 设备启动");
            this.f14230d.mo11855a(1, 0);
        } else if (b6 == 2) {
            byte b7 = bArr[4];
            Log.d("BlePenStreamManager_tag", "handleActiveReport battery: " + (b7 & Byte.MAX_VALUE));
            Log.d("BlePenStreamManager_tag", "handleActiveReport charged: " + ((b7 & 128) >> 7));
            this.f14230d.mo11855a(2, b7);
        } else if (b6 == 3) {
            C2340a.m12545a("handleActiveReport: 充电事件");
            this.f14230d.mo11855a(3, 0);
        } else if (b6 != 4) {
            int i6 = 5;
            if (b6 != 5) {
                i6 = 8;
                if (b6 != 8) {
                    i6 = 9;
                    if (b6 == 9) {
                        interfaceC3399r = this.f14230d;
                    }
                } else {
                    interfaceC3399r = this.f14230d;
                }
            } else {
                interfaceC3399r = this.f14230d;
            }
            interfaceC3399r.mo11855a(i6, 0);
        } else {
            C2340a.m12545a("handleActiveReport: 断开蓝牙连接");
            this.f14230d.mo11855a(4, bArr[4]);
            m16793T(this.f14232e);
        }
    }

    /* renamed from: y0 */
    private void m16773y0(byte[] bArr) {
        if (bArr.length < 5) {
            C2340a.m12545a("ignore handleAppLocation payloadDataLength<5");
            return;
        }
        int i6 = bArr[3] & 255;
        if (i6 == 1) {
            this.f14204G = true;
            if (this.f14202E) {
                this.f14230d.mo11855a(0, i6);
                new Timer().schedule(new h(), 100L);
            } else {
                this.f14202E = true;
                if (!this.f14246n) {
                    this.f14199B = 0;
                    m16742f1(0);
                    this.f14203F = 100;
                }
                this.f14230d.mo11855a(0, i6);
            }
        } else if (i6 == 2) {
            this.f14204G = false;
            this.f14202E = false;
            if (!this.f14246n) {
                if (this.f14213P) {
                    m16733U0();
                }
            }
            this.f14230d.mo11855a(0, i6);
        }
        this.f14246n = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: z0 */
    public synchronized void m16775z0(byte[] bArr) {
        int i6;
        if (bArr != null) {
            if (bArr.length >= 2) {
                long m17008a = new C3436c(C3435b.f14376g).m17008a(bArr, 0, bArr.length - 1);
                int i7 = bArr[bArr.length - 1] & 255;
                if (i7 != m17008a) {
                    C2340a.m12545a("ignore handleBLEData: crc-->" + m17008a + "         srcCrc-->" + i7);
                    return;
                }
                int i8 = bArr[1] & 255;
                LinkedList<String> linkedList = this.f14245m;
                if (linkedList != null && linkedList.size() > 0) {
                    String first = this.f14245m.getFirst();
                    this.f14215R = first;
                    if (i8 - 128 == Integer.parseInt(first.substring(2, 4), 16)) {
                        this.f14198A = true;
                        this.f14228c.removeMessages(0);
                        this.f14245m.remove();
                        LinkedList<String> linkedList2 = this.f14245m;
                        if (linkedList2 != null && linkedList2.size() > 0) {
                            String first2 = this.f14245m.getFirst();
                            Message obtain = Message.obtain();
                            obtain.what = 7;
                            obtain.obj = first2;
                            this.f14228c.sendMessageDelayed(obtain, 1L);
                        }
                    } else {
                        this.f14198A = false;
                    }
                }
                if (i8 == 128) {
                    m16719D0(bArr);
                } else if (i8 != 136) {
                    if (i8 != 159) {
                        if (i8 == 194) {
                            m16717C0(bArr);
                        } else if (i8 != 223) {
                            if (i8 == 130) {
                                m16725G0(bArr);
                            } else if (i8 != 131) {
                                switch (i8) {
                                    case 143:
                                        m16721E0(bArr);
                                        break;
                                    case 144:
                                        m16757q0(bArr);
                                        if (this.f14215R.equalsIgnoreCase("021000D4")) {
                                            this.f14243k = 4;
                                            break;
                                        }
                                        break;
                                    case 145:
                                        m16759r0(bArr);
                                        break;
                                    case 146:
                                        Log.d("BlePenStreamManager_tag", "handleBLEData: 92:" + this.f14215R);
                                        String str = this.f14215R;
                                        if (str != null) {
                                            if (str.equalsIgnoreCase("0212010018")) {
                                                this.f14243k = 0;
                                                this.f14248p = 0;
                                            } else {
                                                if (this.f14215R.equalsIgnoreCase("021201011F")) {
                                                    this.f14243k = 1;
                                                    this.f14248p = 0;
                                                    i6 = this.f14222Y;
                                                } else if (this.f14215R.equalsIgnoreCase("0212010216")) {
                                                    this.f14243k = 2;
                                                    this.f14248p = 0;
                                                    i6 = this.f14222Y;
                                                } else if (this.f14215R.equalsIgnoreCase("0212010311")) {
                                                    this.f14243k = 3;
                                                    this.f14248p = 0;
                                                }
                                                this.f14247o = i6;
                                            }
                                            this.f14247o = 0;
                                        }
                                        m16769w0(bArr);
                                        break;
                                    default:
                                        switch (i8) {
                                            case 148:
                                                m16763t0(bArr);
                                                break;
                                            case 149:
                                                m16755p0(bArr);
                                                break;
                                            case 150:
                                                m16767v0(bArr);
                                                break;
                                            case 151:
                                                m16751n0(bArr);
                                                break;
                                            case 152:
                                                m16761s0(bArr);
                                                break;
                                            case 153:
                                                Log.d("BlePenStreamManager_tag", "handleBLEData: 修改名字成功请重启笔");
                                                break;
                                            case 154:
                                                m16765u0(bArr);
                                                break;
                                            case 155:
                                                m16753o0(bArr);
                                                break;
                                            case 156:
                                                m16771x0(bArr);
                                                break;
                                        }
                                }
                            } else {
                                m16723F0(bArr);
                            }
                        }
                    }
                    m16713A0(bArr);
                } else {
                    m16773y0(bArr);
                }
                return;
            }
        }
        C2340a.m12545a("ignore handleBLEData penData.length < 2");
    }

    /* renamed from: I0 */
    public boolean m16776I0(BleDevice bleDevice) {
        return C3323a.m16681l().m16706w(bleDevice);
    }

    /* renamed from: J0 */
    public boolean m16777J0(Context context, byte[] bArr) {
        return C3323a.m16681l().m16703t(context, bArr);
    }

    /* renamed from: K0 */
    public void m16778K0() {
        Message obtain = Message.obtain();
        obtain.what = 6;
        obtain.obj = "02100101C9";
        i iVar = this.f14228c;
        if (iVar != null) {
            iVar.sendMessageDelayed(obtain, 10L);
        }
        this.f14251s = true;
    }

    /* renamed from: L0 */
    public void m16779L0(BleDevice bleDevice) {
        this.f14232e = bleDevice;
        String m12533n = bleDevice.m12533n();
        Log.d("BlePenStreamManager_tag", "openPenStream: bleDeviceKey: " + m12533n);
        String m12534o = bleDevice.m12534o();
        C2345f.m12570a(C3323a.m16681l().m16695k()).m12572c("bleDeviceKey", m12533n);
        C2345f.m12570a(C3323a.m16681l().m16695k()).m12572c("bleDeviceMac", m12534o);
        this.f14242j = false;
        this.f14252t = -1;
        this.f14208K = new ConcurrentLinkedQueue<>();
        this.f14209L = new ArrayList<>(32);
        for (int i6 = 0; i6 < 32; i6++) {
            this.f14209L.add(i6, -1);
        }
        this.f14199B = 0;
        this.f14203F = 0;
        this.f14244l = null;
        this.f14245m = null;
        this.f14255w = null;
        this.f14231d0 = "";
        this.f14244l = new LinkedList<>();
        this.f14245m = new LinkedList<>();
        this.f14224a = new e();
        this.f14226b = new f();
        this.f14228c.sendEmptyMessageDelayed(3, 1000L);
    }

    /* renamed from: M0 */
    public void m16780M0() {
        Message obtain = Message.obtain();
        obtain.what = 6;
        Log.d("BlePenStreamManager_tag", "receiveRealtimeMode: 0212010311");
        obtain.obj = "0212010311";
        i iVar = this.f14228c;
        if (iVar != null) {
            iVar.sendMessageDelayed(obtain, 10L);
        }
    }

    /* renamed from: N */
    public void m16781N(InterfaceC3382a0 interfaceC3382a0) {
        UsbScanner.m12544e(interfaceC3382a0);
        UsbScanner.m12543d();
    }

    /* renamed from: N0 */
    public void m16782N0() {
        m16815g0();
        Message obtain = Message.obtain();
        obtain.what = 6;
        Log.d("BlePenStreamManager_tag", "receiveStorageMode: 0212010216");
        obtain.obj = "0212010216";
        i iVar = this.f14228c;
        if (iVar != null) {
            iVar.sendMessageDelayed(obtain, 100L);
        }
    }

    /* renamed from: O */
    public void m16783O() {
        C3323a.m16681l().m16686b();
    }

    /* renamed from: O0 */
    public void m16784O0(InterfaceC3398q interfaceC3398q) {
        if (interfaceC3398q == null) {
            throw new IllegalArgumentException("blePenResetPasswordCallback can not be Null!");
        }
        this.f14220W = interfaceC3398q;
        byte[] m12568f = C2344e.m12568f();
        byte[] m12569g = C2344e.m12569g(m12568f);
        String m12555d = C2342c.m12555d(m12569g);
        CRC32 crc32 = new CRC32();
        crc32.update(m12569g);
        long value = crc32.getValue();
        byte[] bArr = new byte[4];
        for (int i6 = 0; i6 < 4; i6++) {
            bArr[i6] = new Long(255 & value).byteValue();
            value >>= 8;
        }
        Log.d("BlePenStreamManager_tag", "resetPassword: crcString   " + C2342c.m12556e(bArr, false));
        byte[] bArr2 = new byte[8];
        int i7 = 0;
        int i8 = 0;
        while (i7 < m12569g.length) {
            bArr2[i8] = m12569g[i7];
            i7++;
            i8++;
        }
        int i9 = 0;
        while (i9 < 4) {
            bArr2[i8] = bArr[i9];
            i9++;
            i8++;
        }
        String m12565c = C2344e.m12565c(this.f14255w);
        byte[] m12558g = C2342c.m12558g(m12565c);
        int length = m12558g.length;
        Log.d("BlePenStreamManager_tag", "resetPassword: sha256Bytes lenth  " + length);
        Log.d("BlePenStreamManager_tag", "resetPassword: randomBinary lenth  " + m12568f.length);
        byte[] bArr3 = new byte[24];
        int i10 = 0;
        for (int i11 = 0; i11 < length; i11++) {
            if (m12568f[(length - i11) - 1] == 1) {
                bArr3[i10] = m12558g[i11];
                i10++;
            }
        }
        int i12 = 0;
        while (i12 < 8) {
            bArr3[i10] = bArr3[i12];
            i12++;
            i10++;
        }
        Log.d("BlePenStreamManager_tag", "resetPassword: encryptData  " + C2342c.m12555d(bArr2));
        Log.d("BlePenStreamManager_tag", "resetPassword: sha256StrJava  " + m12565c);
        Log.d("BlePenStreamManager_tag", "resetPassword: key  " + C2342c.m12555d(bArr3));
        byte[] m12550b = C2341b.m12550b(bArr2, bArr3);
        Log.d("BlePenStreamManager_tag", "resetPassword: encrypt  " + m12550b.length);
        String m12555d2 = C2342c.m12555d(m12550b);
        Log.d("BlePenStreamManager_tag", "resetPassword: " + m12555d2);
        C3436c c3436c = new C3436c(C3435b.f14376g);
        byte[] m12558g2 = C2342c.m12558g("02110D0A" + m12555d + m12555d2);
        String hexString = Long.toHexString(c3436c.m17008a(m12558g2, 0, m12558g2.length));
        if (hexString.length() == 1) {
            hexString = 0 + hexString;
        }
        Message obtain = Message.obtain();
        obtain.what = 6;
        obtain.obj = "02110D0A" + m12555d + m12555d2 + hexString;
        i iVar = this.f14228c;
        if (iVar != null) {
            iVar.sendMessageDelayed(obtain, 10L);
        }
    }

    /* renamed from: P */
    public void m16785P(String str, InterfaceC3391j interfaceC3391j) {
        if (str == null) {
            throw new IllegalArgumentException("newPassword can not be Null!");
        }
        if (interfaceC3391j == null) {
            throw new IllegalArgumentException("blePenChangePasswordCallback can not be Null!");
        }
        this.f14219V = interfaceC3391j;
        Message obtain = Message.obtain();
        obtain.what = 6;
        String m12564b = C2344e.m12564b();
        Log.d("BlePenStreamManager_tag", "changePassword: newPassword encrypt data:" + str);
        Log.d("BlePenStreamManager_tag", "changePassword: getDefaultTDESKey encrypt key:" + m12564b);
        byte[] m12558g = C2342c.m12558g(str);
        String m12555d = C2342c.m12555d(C2341b.m12550b(m12558g, C2342c.m12558g(m12564b)));
        Log.d("BlePenStreamManager_tag", "changePassword: randomNum:" + m12555d);
        CRC32 crc32 = new CRC32();
        crc32.update(m12558g);
        long value = crc32.getValue();
        byte[] bArr = new byte[4];
        for (int i6 = 0; i6 < 4; i6++) {
            bArr[i6] = new Long(255 & value).byteValue();
            value >>= 8;
        }
        String m12556e = C2342c.m12556e(bArr, false);
        Log.d("BlePenStreamManager_tag", "changePassword: crc32String   " + m12556e);
        C3436c c3436c = new C3436c(C3435b.f14376g);
        byte[] m12558g2 = C2342c.m12558g("02110D09" + m12555d + m12556e);
        String hexString = Long.toHexString(c3436c.m17008a(m12558g2, 0, m12558g2.length));
        if (hexString.length() == 1) {
            hexString = 0 + hexString;
        }
        obtain.obj = "02110D09" + m12555d + m12556e + hexString;
        i iVar = this.f14228c;
        if (iVar != null) {
            iVar.sendMessageDelayed(obtain, 10L);
        }
    }

    /* renamed from: P0 */
    public void m16786P0() {
        Message obtain = Message.obtain();
        obtain.what = 6;
        obtain.obj = "020300BC";
        i iVar = this.f14228c;
        if (iVar != null) {
            iVar.sendMessageDelayed(obtain, 10L);
        }
    }

    /* renamed from: Q */
    public void m16787Q(boolean z5, InterfaceC3384c interfaceC3384c) {
        String str = this.f14253u;
        if (str == null || this.f14254v == null) {
            return;
        }
        String str2 = this.f14231d0;
        if (str.startsWith("boot-")) {
            this.f14253u = this.f14253u.replace("boot-", "");
        }
        String str3 = "https://update.ebijing.xyz/Main/Down?pentype=" + str2 + "&prrv=Official&version=" + this.f14253u + "&hversion=" + this.f14254v;
        if (z5) {
            str3 = "https://update.ebijing.xyz/Main/TestDown?pentype=" + str2 + "&prrv=OfficialTest&version=" + this.f14253u + "&hversion=" + this.f14254v;
        }
        if (interfaceC3384c != null) {
            C3509b.m17369f(str3, interfaceC3384c);
        }
    }

    /* renamed from: Q0 */
    public void m16788Q0(AbstractC3404w abstractC3404w) {
        C3323a.m16681l().m16708z(abstractC3404w);
    }

    /* renamed from: R */
    public void m16789R() {
        Message obtain = Message.obtain();
        obtain.what = 6;
        obtain.obj = "021700BF";
        i iVar = this.f14228c;
        if (iVar != null) {
            iVar.sendMessageDelayed(obtain, 10L);
        }
    }

    /* renamed from: R0 */
    public void m16790R0() {
        Message obtain = Message.obtain();
        obtain.what = 6;
        obtain.obj = "021000D4";
        i iVar = this.f14228c;
        if (iVar != null) {
            iVar.sendMessageDelayed(obtain, 10L);
        }
    }

    /* renamed from: S */
    public void m16791S(BleDevice bleDevice, AbstractC3386e abstractC3386e, InterfaceC3399r interfaceC3399r) {
        if (bleDevice != null) {
            this.f14232e = bleDevice;
        }
        if (abstractC3386e == null) {
            throw new IllegalArgumentException("BleGattCallback can not be Null!");
        }
        this.f14228c.postDelayed(new a(abstractC3386e, bleDevice), 400L);
        if (interfaceC3399r == null) {
            throw new IllegalArgumentException("BlePenStreamCallback can not be Null!");
        }
        this.f14230d = interfaceC3399r;
    }

    /* renamed from: S0 */
    public void m16792S0(int i6, InterfaceC3390i interfaceC3390i) {
        String str;
        if (interfaceC3390i == null) {
            throw new IllegalArgumentException("blePenBuzzerCallback can not be Null!");
        }
        if (i6 < -1 || i6 > 8) {
            throw new IllegalArgumentException("buzzerState can not be buzzerState < -1 || buzzerState > 8!");
        }
        this.f14225a0 = interfaceC3390i;
        Message obtain = Message.obtain();
        obtain.what = 6;
        if (i6 == -1) {
            str = "021102050077";
        } else if (i6 == 0) {
            str = "021102050170";
        } else {
            String hexString = Long.toHexString(((i6 - 1) * 4) + 3);
            if (hexString.length() == 1) {
                hexString = 0 + hexString;
            }
            C3436c c3436c = new C3436c(C3435b.f14376g);
            byte[] m12558g = C2342c.m12558g("02110205" + hexString);
            String hexString2 = Long.toHexString(c3436c.m17008a(m12558g, 0, m12558g.length));
            if (hexString2.length() == 1) {
                hexString2 = 0 + hexString2;
            }
            str = "02110205" + hexString + hexString2;
        }
        obtain.obj = str;
        i iVar = this.f14228c;
        if (iVar != null) {
            iVar.sendMessageDelayed(obtain, 10L);
        }
    }

    /* renamed from: T */
    public void m16793T(BleDevice bleDevice) {
        if (bleDevice == null) {
            throw new IllegalArgumentException("bleDevice can not be Null!");
        }
        this.f14228c.postDelayed(new b(bleDevice), 0L);
    }

    /* renamed from: T0 */
    public void m16794T0(boolean z5, InterfaceC3394m interfaceC3394m) {
        if (interfaceC3394m == null) {
            throw new IllegalArgumentException("BlePenFrequencyCallback can not be Null!");
        }
        this.f14223Z = interfaceC3394m;
        Message obtain = Message.obtain();
        obtain.what = 6;
        obtain.obj = z5 ? "02110211644F" : "0211021132EA";
        i iVar = this.f14228c;
        if (iVar != null) {
            iVar.sendMessageDelayed(obtain, 10L);
        }
    }

    /* renamed from: U */
    public void m16795U(boolean z5) {
        C3323a.m16681l().m16690f(z5);
    }

    /* renamed from: V */
    public String m16796V(String str) {
        String m12566d = C2344e.m12566d(str);
        Log.d("BlePenStreamManager_tag", "encrypt: " + m12566d);
        return m12566d;
    }

    /* renamed from: V0 */
    public void m16797V0(HashMap<Integer, Integer> hashMap, InterfaceC3395n interfaceC3395n) {
        if (interfaceC3395n == null) {
            throw new IllegalArgumentException("blePenLampCallback can not be Null!");
        }
        this.f14229c0 = interfaceC3395n;
        if (hashMap == null || hashMap.isEmpty()) {
            return;
        }
        Message obtain = Message.obtain();
        obtain.what = 6;
        int size = hashMap.size() * 2;
        int i6 = size + 2;
        int i7 = 3;
        byte[] bArr = new byte[size + 3];
        bArr[0] = (byte) i6;
        bArr[1] = 33;
        bArr[2] = 1;
        for (Map.Entry<Integer, Integer> entry : hashMap.entrySet()) {
            int i8 = i7 + 1;
            bArr[i7] = entry.getKey().byteValue();
            i7 = i8 + 1;
            bArr[i8] = (byte) C2343d.m12560a(entry.getValue().byteValue());
        }
        C3436c c3436c = new C3436c(C3435b.f14376g);
        String str = "0211" + C2342c.m12555d(bArr);
        byte[] m12558g = C2342c.m12558g(str);
        String hexString = Long.toHexString(c3436c.m17008a(m12558g, 0, m12558g.length));
        if (hexString.length() == 1) {
            hexString = 0 + hexString;
        }
        obtain.obj = str + hexString;
        i iVar = this.f14228c;
        if (iVar != null) {
            iVar.sendMessageDelayed(obtain, 10L);
        }
    }

    /* renamed from: W */
    public void m16798W(InterfaceC3392k interfaceC3392k) {
        if (interfaceC3392k == null) {
            throw new IllegalArgumentException("blePenCoordDistributionCallback can not be Null!");
        }
        this.f14239h0 = interfaceC3392k;
        Message obtain = Message.obtain();
        obtain.what = 6;
        obtain.obj = "0211022200B2";
        i iVar = this.f14228c;
        if (iVar != null) {
            iVar.sendMessageDelayed(obtain, 10L);
        }
    }

    /* renamed from: W0 */
    public void m16799W0(List<List<Integer>> list, InterfaceC3395n interfaceC3395n) {
        if (interfaceC3395n == null) {
            throw new IllegalArgumentException("blePenLampCallback can not be Null!");
        }
        this.f14229c0 = interfaceC3395n;
        if (list == null) {
            return;
        }
        Message obtain = Message.obtain();
        obtain.what = 6;
        int size = list.size();
        int i6 = size * 3;
        int i7 = i6 + 2;
        int i8 = 3;
        byte[] bArr = new byte[i6 + 3];
        bArr[0] = (byte) i7;
        bArr[1] = 33;
        bArr[2] = 2;
        int i9 = 0;
        while (i9 < size) {
            int i10 = i8 + 1;
            bArr[i8] = list.get(i9).get(0).byteValue();
            int i11 = i10 + 1;
            bArr[i10] = (byte) C2343d.m12560a(list.get(i9).get(1).intValue());
            bArr[i11] = list.get(i9).get(2).byteValue();
            i9++;
            i8 = i11 + 1;
        }
        C3436c c3436c = new C3436c(C3435b.f14376g);
        String str = "0211" + C2342c.m12555d(bArr);
        byte[] m12558g = C2342c.m12558g(str);
        String hexString = Long.toHexString(c3436c.m17008a(m12558g, 0, m12558g.length));
        if (hexString.length() == 1) {
            hexString = 0 + hexString;
        }
        obtain.obj = str + hexString;
        i iVar = this.f14228c;
        if (iVar != null) {
            iVar.sendMessageDelayed(obtain, 10L);
        }
    }

    /* renamed from: X0 */
    public void m16800X0(String str, InterfaceC3396o interfaceC3396o) {
        if (interfaceC3396o == null) {
            throw new IllegalArgumentException("blePenNameCallback can not be Null!");
        }
        this.f14227b0 = interfaceC3396o;
        Charset forName = Charset.forName("UTF-8");
        if (TextUtils.isEmpty(str) || str.getBytes(forName).length > 24) {
            interfaceC3396o.mo11870a(1, "设置失败,笔名长度为空或者大于24");
            return;
        }
        Message obtain = Message.obtain();
        obtain.what = 6;
        String hexString = Integer.toHexString(str.getBytes(forName).length + 2);
        if (hexString.length() == 1) {
            hexString = 0 + hexString;
        }
        C3436c c3436c = new C3436c(C3435b.f14376g);
        Log.d("BlePenStreamManager_tag", "setPenName: " + str);
        String str2 = "0211" + hexString + "2001" + C2342c.m12555d(str.getBytes(forName));
        Log.d("BlePenStreamManager_tag", "setPenName: " + str2);
        byte[] m12558g = C2342c.m12558g(str2);
        String hexString2 = Long.toHexString(c3436c.m17008a(m12558g, 0, m12558g.length));
        if (hexString2.length() == 1) {
            hexString2 = 0 + hexString2;
        }
        obtain.obj = str2 + hexString2;
        i iVar = this.f14228c;
        if (iVar != null) {
            iVar.sendMessageDelayed(obtain, 10L);
        }
    }

    /* renamed from: Y */
    public InterfaceC3406y m16801Y() {
        this.f14213P = false;
        this.f14202E = false;
        this.f14228c.removeMessages(8);
        return this.f14201D;
    }

    /* renamed from: Y0 */
    public void m16802Y0(long j6) {
        Message obtain = Message.obtain();
        obtain.what = 6;
        try {
            long time = ((j6 - this.f14234f.parse("2018-01-01 00:00:00 000").getTime()) / 1000) + 1;
            byte[] bArr = new byte[4];
            for (int i6 = 0; i6 < 4; i6++) {
                bArr[i6] = Long.valueOf(255 & time).byteValue();
                time >>= 8;
            }
            String m12556e = C2342c.m12556e(bArr, false);
            C3436c c3436c = new C3436c(C3435b.f14376g);
            byte[] m12558g = C2342c.m12558g("021604" + m12556e);
            String hexString = Long.toHexString(c3436c.m17008a(m12558g, 0, m12558g.length));
            if (hexString.length() == 1) {
                hexString = 0 + hexString;
            }
            obtain.obj = "021604" + m12556e + hexString;
            i iVar = this.f14228c;
            if (iVar != null) {
                iVar.sendMessageDelayed(obtain, 10L);
            }
        } catch (ParseException e6) {
            e6.printStackTrace();
        }
    }

    /* renamed from: Z */
    public boolean m16803Z() {
        return this.f14202E;
    }

    /* renamed from: Z0 */
    public void m16804Z0(int i6, InterfaceC3397p interfaceC3397p) {
        this.f14212O = interfaceC3397p;
        Message obtain = Message.obtain();
        obtain.what = 6;
        byte[] bArr = new byte[2];
        for (int i7 = 0; i7 < 2; i7++) {
            bArr[i7] = new Integer(i6 & 255).byteValue();
            i6 >>= 8;
        }
        String m12556e = C2342c.m12556e(bArr, false);
        C3436c c3436c = new C3436c(C3435b.f14376g);
        byte[] m12558g = C2342c.m12558g("021A02" + m12556e);
        String hexString = Long.toHexString(c3436c.m17008a(m12558g, 0, m12558g.length));
        if (hexString.length() == 1) {
            hexString = 0 + hexString;
        }
        obtain.obj = "021A02" + m12556e + hexString;
        i iVar = this.f14228c;
        if (iVar != null) {
            iVar.sendMessageDelayed(obtain, 30L);
        }
    }

    /* renamed from: a1 */
    public void m16805a1() {
        m16815g0();
        Message obtain = Message.obtain();
        obtain.what = 6;
        Log.d("BlePenStreamManager_tag", "startReceiveMode: 021201011F");
        obtain.obj = "021201011F";
        i iVar = this.f14228c;
        if (iVar != null) {
            iVar.sendMessageDelayed(obtain, 100L);
        }
    }

    /* renamed from: b0 */
    public void m16806b0(InterfaceC3390i interfaceC3390i) {
        if (interfaceC3390i == null) {
            throw new IllegalArgumentException("blePenBuzzerCallback can not be Null!");
        }
        this.f14225a0 = interfaceC3390i;
        Message obtain = Message.obtain();
        obtain.what = 6;
        obtain.obj = "02110107B0";
        i iVar = this.f14228c;
        if (iVar != null) {
            iVar.sendMessageDelayed(obtain, 10L);
        }
    }

    /* renamed from: b1 */
    public void m16807b1() {
        Message obtain = Message.obtain();
        obtain.what = 6;
        Log.d("BlePenStreamManager_tag", "stopReceiveMode: 0212010018");
        obtain.obj = "0212010018";
        i iVar = this.f14228c;
        if (iVar != null) {
            iVar.sendMessageDelayed(obtain, 10L);
        }
    }

    /* renamed from: c0 */
    public void m16808c0(InterfaceC3383b interfaceC3383b) {
        if (interfaceC3383b == null) {
            throw new IllegalArgumentException("bleChannelNameCallback can not be Null!");
        }
        this.f14241i0 = interfaceC3383b;
        Message obtain = Message.obtain();
        obtain.what = 6;
        obtain.obj = "020F01012C";
        i iVar = this.f14228c;
        if (iVar != null) {
            iVar.sendMessageDelayed(obtain, 10L);
        }
    }

    /* renamed from: c1 */
    public void m16809c1(String str, InterfaceC3406y interfaceC3406y) {
        if (TextUtils.isEmpty(str) || interfaceC3406y == null) {
            Log.d("BlePenStreamManager_tag", "updata: url/callback为null");
            return;
        }
        if (this.f14213P) {
            Log.d("BlePenStreamManager_tag", "now is updating,please wait delay!");
            return;
        }
        this.f14213P = true;
        C2340a.m12545a("updating.. isUpdate:" + this.f14213P);
        this.f14201D = interfaceC3406y;
        C3509b.m17370g(str, new d(interfaceC3406y));
    }

    /* renamed from: d0 */
    public void m16810d0(InterfaceC3393l interfaceC3393l) {
        if (interfaceC3393l == null) {
            throw new IllegalArgumentException("blePenCoordModeCallback can not be Null!");
        }
        this.f14221X = interfaceC3393l;
        Message obtain = Message.obtain();
        obtain.what = 6;
        obtain.obj = "02110113DC";
        i iVar = this.f14228c;
        if (iVar != null) {
            iVar.sendMessageDelayed(obtain, 10L);
        }
    }

    /* renamed from: d1 */
    public void m16811d1(String str, InterfaceC3400s interfaceC3400s) {
        if (str == null) {
            throw new IllegalArgumentException("decrypt can not be Null!");
        }
        if (interfaceC3400s == null) {
            throw new IllegalArgumentException("blePenVerifyPasswordCallback can not be Null!");
        }
        this.f14218U = interfaceC3400s;
        this.f14217T = str;
        Log.d("BlePenStreamManager_tag", "verifyPassword: mDecrypt " + this.f14217T);
        Message obtain = Message.obtain();
        obtain.what = 6;
        obtain.obj = "02110208009E";
        i iVar = this.f14228c;
        if (iVar != null) {
            iVar.sendMessageDelayed(obtain, 10L);
        }
    }

    /* renamed from: e0 */
    public void m16812e0() {
        Message obtain = Message.obtain();
        obtain.what = 6;
        obtain.obj = "02110118ED";
        i iVar = this.f14228c;
        if (iVar != null) {
            iVar.sendMessageDelayed(obtain, 10L);
        }
    }

    /* renamed from: e1 */
    public void m16813e1(byte[] bArr) {
        Message obtain = Message.obtain();
        obtain.what = 6;
        String m12556e = C2342c.m12556e(bArr, false);
        C3436c c3436c = new C3436c(C3435b.f14376g);
        byte[] m12558g = C2342c.m12558g("02110A0801" + m12556e);
        String hexString = Long.toHexString(c3436c.m17008a(m12558g, 0, m12558g.length));
        if (hexString.length() == 1) {
            hexString = 0 + hexString;
        }
        obtain.obj = "02110A0801" + m12556e + hexString;
        i iVar = this.f14228c;
        if (iVar != null) {
            iVar.sendMessageDelayed(obtain, 10L);
        }
    }

    /* renamed from: f0 */
    public void m16814f0(InterfaceC3394m interfaceC3394m) {
        if (interfaceC3394m == null) {
            throw new IllegalArgumentException("BlePenFrequencyCallback can not be Null!");
        }
        this.f14223Z = interfaceC3394m;
        Message obtain = Message.obtain();
        obtain.what = 6;
        obtain.obj = "02110112DB";
        i iVar = this.f14228c;
        if (iVar != null) {
            iVar.sendMessageDelayed(obtain, 10L);
        }
    }

    /* renamed from: g0 */
    public void m16815g0() {
        if (TextUtils.isEmpty(this.f14255w) && !this.f14202E) {
            m16819k0();
        }
        if (TextUtils.isEmpty(this.f14231d0) && !this.f14202E) {
            m16808c0(new c());
        }
        Message obtain = Message.obtain();
        obtain.what = 6;
        obtain.obj = "0218007C";
        i iVar = this.f14228c;
        if (iVar != null) {
            iVar.sendMessageDelayed(obtain, 10L);
        }
    }

    /* renamed from: h0 */
    public void m16816h0(InterfaceC3395n interfaceC3395n) {
        if (interfaceC3395n == null) {
            throw new IllegalArgumentException("blePenLampCallback can not be Null!");
        }
        this.f14229c0 = interfaceC3395n;
        Message obtain = Message.obtain();
        obtain.what = 6;
        obtain.obj = "02110221008D";
        i iVar = this.f14228c;
        if (iVar != null) {
            iVar.sendMessageDelayed(obtain, 10L);
        }
    }

    /* renamed from: i0 */
    public void m16817i0(InterfaceC3396o interfaceC3396o) {
        if (interfaceC3396o == null) {
            throw new IllegalArgumentException("blePenNameCallback can not be Null!");
        }
        this.f14227b0 = interfaceC3396o;
        Message obtain = Message.obtain();
        obtain.what = 6;
        obtain.obj = "021102200098";
        i iVar = this.f14228c;
        if (iVar != null) {
            iVar.sendMessageDelayed(obtain, 10L);
        }
    }

    /* renamed from: j0 */
    public void m16818j0() {
        Message obtain = Message.obtain();
        obtain.what = 6;
        obtain.obj = "02150095";
        i iVar = this.f14228c;
        if (iVar != null) {
            iVar.sendMessageDelayed(obtain, 10L);
        }
    }

    /* renamed from: k0 */
    public void m16819k0() {
        Message obtain = Message.obtain();
        obtain.what = 6;
        obtain.obj = "02140080";
        i iVar = this.f14228c;
        if (iVar != null) {
            iVar.sendMessageDelayed(obtain, 10L);
        }
    }

    /* renamed from: l0 */
    public void m16820l0() {
        Message obtain = Message.obtain();
        obtain.what = 6;
        obtain.obj = "021B0043";
        i iVar = this.f14228c;
        if (iVar != null) {
            iVar.sendMessageDelayed(obtain, 10L);
        }
    }

    /* renamed from: m0 */
    public void m16821m0(long j6, int i6, InterfaceC3392k interfaceC3392k) {
        if (interfaceC3392k == null) {
            throw new IllegalArgumentException("blePenCoordDistributionCallback can not be Null!");
        }
        this.f14239h0 = interfaceC3392k;
        try {
            long time = (j6 - this.f14234f.parse("2018-01-01 00:00:00 000").getTime()) / 1000;
            byte[] bArr = new byte[4];
            for (int i7 = 0; i7 < 4; i7++) {
                bArr[i7] = Long.valueOf(255 & time).byteValue();
                time >>= 8;
            }
            String m12556e = C2342c.m12556e(bArr, false);
            C3436c c3436c = new C3436c(C3435b.f14376g);
            String hexString = Integer.toHexString(i6);
            if (hexString.length() == 1) {
                hexString = 0 + hexString;
            }
            byte[] m12558g = C2342c.m12558g("0211072201" + m12556e + hexString);
            String hexString2 = Long.toHexString(c3436c.m17008a(m12558g, 0, m12558g.length));
            if (hexString2.length() == 1) {
                hexString2 = 0 + hexString2;
            }
            Message obtain = Message.obtain();
            obtain.what = 6;
            obtain.obj = "0211072201" + m12556e + hexString + hexString2;
            i iVar = this.f14228c;
            if (iVar != null) {
                iVar.sendMessageDelayed(obtain, 10L);
            }
        } catch (ParseException e6) {
            e6.printStackTrace();
        }
    }
}
