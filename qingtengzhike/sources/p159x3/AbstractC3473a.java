package p159x3;

import android.annotation.TargetApi;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.tstudy.blepenlib.data.BleDevice;
import com.tstudy.blepenlib.utils.C2340a;
import com.tstudy.blepenlib.utils.C2342c;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import p141u3.InterfaceC3405x;

@TargetApi(18)
/* renamed from: x3.a */
/* loaded from: classes.dex */
public abstract class AbstractC3473a implements BluetoothAdapter.LeScanCallback {

    /* renamed from: a */
    private String[] f14430a;

    /* renamed from: b */
    private String f14431b;

    /* renamed from: c */
    private boolean f14432c;

    /* renamed from: d */
    private boolean f14433d;

    /* renamed from: e */
    private long f14434e;

    /* renamed from: f */
    private InterfaceC3405x f14435f;

    /* renamed from: g */
    private List<BleDevice> f14436g = new ArrayList();

    /* renamed from: h */
    private Handler f14437h = new Handler(Looper.getMainLooper());

    /* renamed from: i */
    private HandlerThread f14438i;

    /* renamed from: j */
    private Handler f14439j;

    /* renamed from: k */
    private boolean f14440k;

    /* renamed from: x3.a$a */
    class a implements Runnable {

        /* renamed from: c */
        final /* synthetic */ BleDevice f14441c;

        a(BleDevice bleDevice) {
            this.f14441c = bleDevice;
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC3473a.this.mo17090j(this.f14441c);
        }
    }

    /* renamed from: x3.a$b */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C3475c.m17114b().m17118f();
        }
    }

    /* renamed from: x3.a$c */
    class c implements Runnable {

        /* renamed from: c */
        final /* synthetic */ BleDevice f14444c;

        c(BleDevice bleDevice) {
            this.f14444c = bleDevice;
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC3473a.this.mo17093m(this.f14444c);
        }
    }

    /* renamed from: x3.a$d */
    class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C3475c.m17114b().m17118f();
        }
    }

    /* renamed from: x3.a$e */
    class e implements Runnable {

        /* renamed from: c */
        final /* synthetic */ boolean f14447c;

        e(boolean z5) {
            this.f14447c = z5;
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC3473a.this.mo17092l(this.f14447c);
        }
    }

    /* renamed from: x3.a$f */
    class f implements Runnable {
        f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC3473a abstractC3473a = AbstractC3473a.this;
            abstractC3473a.mo17091k(abstractC3473a.f14436g);
        }
    }

    /* renamed from: x3.a$g */
    private static final class g extends Handler {

        /* renamed from: a */
        private final WeakReference<AbstractC3473a> f14450a;

        g(Looper looper, AbstractC3473a abstractC3473a) {
            super(looper);
            this.f14450a = new WeakReference<>(abstractC3473a);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            BleDevice bleDevice;
            AbstractC3473a abstractC3473a = this.f14450a.get();
            if (abstractC3473a == null || message.what != 0 || (bleDevice = (BleDevice) message.obj) == null || bleDevice.m12535p() == null || bleDevice.m12534o() == null) {
                return;
            }
            abstractC3473a.m17085f(bleDevice);
        }
    }

    /* renamed from: c */
    private void m17083c(BleDevice bleDevice) {
        String[] strArr;
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        if (TextUtils.isEmpty(this.f14431b) && ((strArr = this.f14430a) == null || strArr.length < 1)) {
            m17084d(bleDevice);
            return;
        }
        if (!TextUtils.isEmpty(this.f14431b)) {
            if (!bleDevice.m12534o().contains(this.f14431b)) {
                return;
            } else {
                atomicBoolean.set(true);
            }
        }
        String[] strArr2 = this.f14430a;
        if (strArr2 != null && strArr2.length > 0) {
            String m12535p = bleDevice.m12535p();
            if (TextUtils.isEmpty(m12535p)) {
                return;
            }
            for (String str : this.f14430a) {
                if (this.f14432c) {
                    if (m12535p.contains(str)) {
                        atomicBoolean.set(true);
                        break;
                    }
                    atomicBoolean.set(false);
                } else {
                    if (m12535p.equals(str)) {
                        atomicBoolean.set(true);
                        break;
                    }
                    atomicBoolean.set(false);
                }
            }
        }
        if (atomicBoolean.get()) {
            m17084d(bleDevice);
        }
    }

    /* renamed from: d */
    private void m17084d(BleDevice bleDevice) {
        if (this.f14433d) {
            C2340a.m12547c("devices detected  ------  name:" + bleDevice.m12535p() + "  mac:" + bleDevice.m12534o() + "  Rssi:" + bleDevice.m12536q() + "  scanRecord:" + C2342c.m12555d(bleDevice.m12537r()));
            this.f14436g.add(bleDevice);
            this.f14437h.post(new b());
            return;
        }
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        Iterator<BleDevice> it = this.f14436g.iterator();
        while (it.hasNext()) {
            if (it.next().m12532m().equals(bleDevice.m12532m())) {
                atomicBoolean.set(true);
            }
        }
        if (atomicBoolean.get()) {
            return;
        }
        C2340a.m12547c("device detected  ------  name: " + bleDevice.m12535p() + "  mac: " + bleDevice.m12534o() + "  Rssi: " + bleDevice.m12536q() + "  scanRecord: " + C2342c.m12556e(bleDevice.m12537r(), true));
        this.f14436g.add(bleDevice);
        this.f14437h.post(new c(bleDevice));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public void m17085f(BleDevice bleDevice) {
        this.f14437h.post(new a(bleDevice));
        m17083c(bleDevice);
    }

    /* renamed from: e */
    public InterfaceC3405x m17086e() {
        return this.f14435f;
    }

    /* renamed from: g */
    public boolean m17087g() {
        return this.f14433d;
    }

    /* renamed from: h */
    public final void m17088h(boolean z5) {
        this.f14436g.clear();
        m17095o();
        if (z5 && this.f14434e > 0) {
            this.f14437h.postDelayed(new d(), this.f14434e);
        }
        this.f14437h.post(new e(z5));
    }

    /* renamed from: i */
    public final void m17089i() {
        this.f14440k = false;
        this.f14438i.quit();
        m17095o();
        this.f14437h.post(new f());
    }

    /* renamed from: j */
    public abstract void mo17090j(BleDevice bleDevice);

    /* renamed from: k */
    public abstract void mo17091k(List<BleDevice> list);

    /* renamed from: l */
    public abstract void mo17092l(boolean z5);

    /* renamed from: m */
    public abstract void mo17093m(BleDevice bleDevice);

    /* renamed from: n */
    public void m17094n(String[] strArr, String str, boolean z5, boolean z6, long j6, InterfaceC3405x interfaceC3405x) {
        this.f14430a = strArr;
        this.f14431b = str;
        this.f14432c = z5;
        this.f14433d = z6;
        this.f14434e = j6;
        this.f14435f = interfaceC3405x;
        HandlerThread handlerThread = new HandlerThread(AbstractC3473a.class.getSimpleName());
        this.f14438i = handlerThread;
        handlerThread.start();
        this.f14439j = new g(this.f14438i.getLooper(), this);
        this.f14440k = true;
    }

    /* renamed from: o */
    public final void m17095o() {
        this.f14437h.removeCallbacksAndMessages(null);
        this.f14439j.removeCallbacksAndMessages(null);
    }

    @Override // android.bluetooth.BluetoothAdapter.LeScanCallback
    public void onLeScan(BluetoothDevice bluetoothDevice, int i6, byte[] bArr) {
        if (bluetoothDevice == null || bluetoothDevice.getName() == null || bluetoothDevice.getAddress() == null || !this.f14440k) {
            return;
        }
        Message obtainMessage = this.f14439j.obtainMessage();
        obtainMessage.what = 0;
        obtainMessage.obj = new BleDevice(bluetoothDevice, i6, bArr, System.currentTimeMillis());
        this.f14439j.sendMessage(obtainMessage);
    }

    /* renamed from: p */
    public void m17096p(InterfaceC3405x interfaceC3405x) {
        this.f14435f = interfaceC3405x;
    }
}
