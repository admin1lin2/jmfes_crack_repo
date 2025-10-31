package p129s3;

import android.annotation.TargetApi;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothManager;
import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.tstudy.blepenlib.bluetooth.BleBluetooth;
import com.tstudy.blepenlib.data.BleDevice;
import com.tstudy.blepenlib.data.BleScanState;
import com.tstudy.blepenlib.exception.BleException;
import com.tstudy.blepenlib.exception.OtherException;
import com.tstudy.blepenlib.utils.C2340a;
import java.util.List;
import java.util.UUID;
import p135t3.C3365b;
import p141u3.AbstractC3386e;
import p141u3.AbstractC3388g;
import p141u3.AbstractC3389h;
import p141u3.AbstractC3404w;
import p141u3.AbstractC3407z;
import p159x3.C3474b;
import p159x3.C3475c;
import p165y3.C3489a;

@TargetApi(18)
/* renamed from: s3.a */
/* loaded from: classes.dex */
public class C3323a {

    /* renamed from: l */
    private static int f14183l = 23;

    /* renamed from: a */
    private Context f14184a;

    /* renamed from: b */
    private C3474b f14185b;

    /* renamed from: c */
    private BluetoothAdapter f14186c;

    /* renamed from: d */
    private C3365b f14187d;

    /* renamed from: e */
    private BluetoothManager f14188e;

    /* renamed from: f */
    private int f14189f = 7;

    /* renamed from: g */
    private int f14190g = 10000;

    /* renamed from: h */
    private int f14191h = 0;

    /* renamed from: i */
    private long f14192i = 10000;

    /* renamed from: j */
    private int f14193j = 20;

    /* renamed from: k */
    private long f14194k = 10000;

    /* renamed from: s3.a$a */
    class a extends AbstractC3388g {
        a() {
        }

        @Override // p141u3.AbstractC3388g
        /* renamed from: e */
        public void mo16709e(int i6) {
            int unused = C3323a.f14183l = i6;
        }

        @Override // p141u3.AbstractC3388g
        /* renamed from: f */
        public void mo16710f(BleException bleException) {
            Log.d("BlePenManager_tag", "onSetMTUFailure: " + bleException.getDescription());
        }
    }

    /* renamed from: s3.a$b */
    private static class b {

        /* renamed from: a */
        private static final C3323a f14196a = new C3323a();
    }

    /* renamed from: B */
    private void m16679B(BleDevice bleDevice, int i6, AbstractC3388g abstractC3388g) {
        OtherException otherException;
        if (abstractC3388g == null) {
            throw new IllegalArgumentException("BleMtuChangedCallback can not be Null!");
        }
        if (i6 > 512) {
            C2340a.m12546b("requiredMtu should lower than 512 !");
            otherException = new OtherException("requiredMtu should lower than 512 !");
        } else {
            if (i6 >= 23) {
                BleBluetooth m16874f = this.f14187d.m16874f(bleDevice);
                if (m16874f == null) {
                    abstractC3388g.mo16710f(new OtherException("This device is not connected!"));
                    return;
                } else {
                    m16874f.m12506J().m12527l(i6, abstractC3388g);
                    return;
                }
            }
            C2340a.m12546b("requiredMtu should higher than 23 !");
            otherException = new OtherException("requiredMtu should higher than 23 !");
        }
        abstractC3388g.mo16710f(otherException);
    }

    /* renamed from: l */
    public static C3323a m16681l() {
        return b.f14196a;
    }

    /* renamed from: x */
    private boolean m16682x() {
        Context context = this.f14184a;
        return context != null && context.getPackageManager().hasSystemFeature("android.hardware.bluetooth_le");
    }

    /* renamed from: A */
    public void m16683A(BleDevice bleDevice) {
        m16679B(bleDevice, 511, new a());
    }

    /* renamed from: C */
    protected void m16684C(BleDevice bleDevice, String str, String str2, byte[] bArr, AbstractC3407z abstractC3407z) {
        m16685D(bleDevice, str, str2, bArr, true, abstractC3407z);
    }

    /* renamed from: D */
    protected void m16685D(BleDevice bleDevice, String str, String str2, byte[] bArr, boolean z5, AbstractC3407z abstractC3407z) {
        if (abstractC3407z == null) {
            throw new IllegalArgumentException("BleWriteCallback can not be Null!");
        }
        if (bArr == null) {
            C2340a.m12546b("data is Null!");
            abstractC3407z.mo16823e(new OtherException("data is Null!"));
            return;
        }
        if (bArr.length > 20 && !z5) {
            C2340a.m12548d("Be careful: data's length beyond 20! Ensure MTU higher than 23, or use spilt write!");
        }
        C3365b c3365b = this.f14187d;
        if (c3365b != null) {
            BleBluetooth m16874f = c3365b.m16874f(bleDevice);
            if (m16874f == null) {
                abstractC3407z.mo16823e(new OtherException("This device not connect!"));
            } else {
                m16874f.m12506J().m12528n(str, str2).m12529o(bArr, abstractC3407z, str2);
            }
        }
    }

    /* renamed from: b */
    public void m16686b() {
        C3475c.m17114b().m17118f();
    }

    /* renamed from: c */
    public void m16687c(BleDevice bleDevice, AbstractC3386e abstractC3386e) {
        if (abstractC3386e == null) {
            throw new IllegalArgumentException("BleGattCallback can not be Null!");
        }
        if (!m16705v()) {
            C2340a.m12546b("Bluetooth not enable!");
            abstractC3386e.mo11849c(bleDevice, new OtherException("Bluetooth not enable!"));
            return;
        }
        if (Looper.myLooper() == null || Looper.myLooper() != Looper.getMainLooper()) {
            C2340a.m12548d("Be careful: currentThread is not MainThread!");
        }
        if (bleDevice == null || bleDevice.m12532m() == null) {
            abstractC3386e.mo11849c(bleDevice, new OtherException("Not Found Device Exception Occurred!"));
            return;
        }
        C3365b c3365b = this.f14187d;
        if (c3365b == null || this.f14185b == null) {
            return;
        }
        c3365b.m16870b(bleDevice).m12499B(bleDevice, this.f14185b.m17107k(), abstractC3386e);
    }

    /* renamed from: d */
    void m16688d(BleDevice bleDevice) {
        C3365b c3365b = this.f14187d;
        if (c3365b != null) {
            if (bleDevice != null) {
                c3365b.m16872d(bleDevice);
            }
            this.f14187d.m16870b(bleDevice).m12502E(true);
            m16689e();
        }
    }

    /* renamed from: e */
    public void m16689e() {
        C3365b c3365b = this.f14187d;
        if (c3365b != null) {
            c3365b.m16873e();
            this.f14187d.m16871c();
        }
    }

    /* renamed from: f */
    public C3323a m16690f(boolean z5) {
        C2340a.f11238a = z5;
        return this;
    }

    /* renamed from: g */
    public List<BleDevice> m16691g() {
        C3365b c3365b = this.f14187d;
        if (c3365b == null) {
            return null;
        }
        return c3365b.m16876h();
    }

    /* renamed from: h */
    public BluetoothAdapter m16692h() {
        return this.f14186c;
    }

    /* renamed from: i */
    public long m16693i() {
        return this.f14194k;
    }

    /* renamed from: j */
    public int m16694j(BleDevice bleDevice) {
        BluetoothManager bluetoothManager;
        if (bleDevice == null || (bluetoothManager = this.f14188e) == null) {
            return 0;
        }
        return bluetoothManager.getConnectionState(bleDevice.m12532m(), 7);
    }

    /* renamed from: k */
    public Context m16695k() {
        return this.f14184a;
    }

    /* renamed from: m */
    public int m16696m() {
        return this.f14189f;
    }

    /* renamed from: n */
    public int m16697n() {
        return f14183l;
    }

    /* renamed from: o */
    public C3365b m16698o() {
        return this.f14187d;
    }

    /* renamed from: p */
    public int m16699p() {
        return this.f14190g;
    }

    /* renamed from: q */
    public int m16700q() {
        return this.f14191h;
    }

    /* renamed from: r */
    public long m16701r() {
        return this.f14192i;
    }

    /* renamed from: s */
    public BleScanState m16702s() {
        return C3475c.m17114b().m17116c();
    }

    /* renamed from: t */
    public boolean m16703t(Context context, byte[] bArr) {
        if (this.f14184a != null || context == null) {
            return true;
        }
        this.f14184a = context.getApplicationContext();
        if (C3489a.m17282a(context, bArr)) {
            this.f14186c = BluetoothAdapter.getDefaultAdapter();
            this.f14187d = new C3365b();
            this.f14185b = new C3474b();
            if (m16682x()) {
                this.f14188e = (BluetoothManager) context.getSystemService("bluetooth");
                Log.d("BlePenManager_tag", "SDK_VERSION:1.3.9 初始化成功！");
                return true;
            }
        }
        return false;
    }

    /* renamed from: u */
    public void m16704u(C3474b c3474b) {
        this.f14185b = c3474b;
    }

    /* renamed from: v */
    public boolean m16705v() {
        BluetoothAdapter bluetoothAdapter = this.f14186c;
        return bluetoothAdapter != null && bluetoothAdapter.isEnabled();
    }

    /* renamed from: w */
    public boolean m16706w(BleDevice bleDevice) {
        return m16694j(bleDevice) == 2;
    }

    /* renamed from: y */
    protected void m16707y(BleDevice bleDevice, String str, String str2, AbstractC3389h abstractC3389h) {
        if (abstractC3389h == null) {
            throw new IllegalArgumentException("BleNotifyCallback can not be Null!");
        }
        C3365b c3365b = this.f14187d;
        if (c3365b != null) {
            BleBluetooth m16874f = c3365b.m16874f(bleDevice);
            if (m16874f == null) {
                abstractC3389h.mo16826f(new OtherException("This device not connect!"));
            } else {
                m16874f.m12506J().m12528n(str, str2).m12521a(abstractC3389h, str2);
            }
        }
    }

    /* renamed from: z */
    public void m16708z(AbstractC3404w abstractC3404w) {
        m16681l().m16704u(new C3474b.a().m17112d(true, TextUtils.isEmpty("") ? null : "".split(",")).m17111c("A8:90:42").m17110b());
        if (abstractC3404w == null) {
            throw new IllegalArgumentException("BleScanCallback can not be Null!");
        }
        if (!m16705v()) {
            C2340a.m12546b("Bluetooth not enable!");
            abstractC3404w.mo11842b(false);
            return;
        }
        UUID[] m17106j = this.f14185b.m17106j();
        String[] m17104h = this.f14185b.m17104h();
        String m17103g = this.f14185b.m17103g();
        boolean m17108l = this.f14185b.m17108l();
        long m17105i = this.f14185b.m17105i();
        this.f14185b.m17107k();
        C3475c.m17114b().m17117d(m17106j, m17104h, m17103g, m17108l, m17105i, abstractC3404w);
    }
}
