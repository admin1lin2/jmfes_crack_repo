package p159x3;

import android.annotation.TargetApi;
import android.bluetooth.BluetoothAdapter;
import android.os.Handler;
import android.os.Looper;
import com.tstudy.blepenlib.data.BleDevice;
import com.tstudy.blepenlib.data.BleScanState;
import com.tstudy.blepenlib.utils.C2340a;
import java.util.List;
import java.util.UUID;
import p129s3.C3323a;
import p141u3.AbstractC3403v;
import p141u3.AbstractC3404w;
import p141u3.InterfaceC3405x;

@TargetApi(18)
/* renamed from: x3.c */
/* loaded from: classes.dex */
public class C3475c {

    /* renamed from: a */
    private BleScanState f14463a = BleScanState.STATE_IDLE;

    /* renamed from: b */
    private AbstractC3473a f14464b = new a();

    /* renamed from: x3.c$a */
    class a extends AbstractC3473a {

        /* renamed from: x3.c$a$a, reason: collision with other inner class name */
        class RunnableC3545a implements Runnable {

            /* renamed from: c */
            final /* synthetic */ List f14466c;

            /* renamed from: f */
            final /* synthetic */ AbstractC3403v f14467f;

            RunnableC3545a(List list, AbstractC3403v abstractC3403v) {
                this.f14466c = list;
                this.f14467f = abstractC3403v;
            }

            @Override // java.lang.Runnable
            public void run() {
                C3323a.m16681l().m16687c((BleDevice) this.f14466c.get(0), this.f14467f);
            }
        }

        a() {
        }

        @Override // p159x3.AbstractC3473a
        /* renamed from: j */
        public void mo17090j(BleDevice bleDevice) {
            if (C3475c.this.f14464b.m17087g()) {
                AbstractC3403v abstractC3403v = (AbstractC3403v) C3475c.this.f14464b.m17086e();
                if (abstractC3403v != null) {
                    abstractC3403v.m16918g(bleDevice);
                    return;
                }
                return;
            }
            AbstractC3404w abstractC3404w = (AbstractC3404w) C3475c.this.f14464b.m17086e();
            if (abstractC3404w != null) {
                abstractC3404w.mo11843c(bleDevice);
            }
        }

        @Override // p159x3.AbstractC3473a
        /* renamed from: k */
        public void mo17091k(List<BleDevice> list) {
            if (!C3475c.this.f14464b.m17087g()) {
                AbstractC3404w abstractC3404w = (AbstractC3404w) C3475c.this.f14464b.m17086e();
                if (abstractC3404w != null) {
                    abstractC3404w.mo11844d(list);
                    C3475c.this.f14464b.m17096p(null);
                    return;
                }
                return;
            }
            AbstractC3403v abstractC3403v = (AbstractC3403v) C3475c.this.f14464b.m17086e();
            if (list == null || list.size() < 1) {
                if (abstractC3403v != null) {
                    abstractC3403v.m16919h(null);
                }
            } else {
                if (abstractC3403v != null) {
                    abstractC3403v.m16919h(list.get(0));
                }
                new Handler(Looper.getMainLooper()).postDelayed(new RunnableC3545a(list, abstractC3403v), 100L);
            }
        }

        @Override // p159x3.AbstractC3473a
        /* renamed from: l */
        public void mo17092l(boolean z5) {
            InterfaceC3405x m17086e = C3475c.this.f14464b.m17086e();
            if (m17086e != null) {
                m17086e.mo11842b(z5);
            }
        }

        @Override // p159x3.AbstractC3473a
        /* renamed from: m */
        public void mo17093m(BleDevice bleDevice) {
            InterfaceC3405x m17086e = C3475c.this.f14464b.m17086e();
            if (m17086e != null) {
                m17086e.mo11841a(bleDevice);
            }
        }
    }

    /* renamed from: x3.c$b */
    private static class b {

        /* renamed from: a */
        private static final C3475c f14469a = new C3475c();
    }

    /* renamed from: b */
    public static C3475c m17114b() {
        return b.f14469a;
    }

    /* renamed from: e */
    private synchronized void m17115e(UUID[] uuidArr, String[] strArr, String str, boolean z5, boolean z6, long j6, InterfaceC3405x interfaceC3405x) {
        BleScanState bleScanState = this.f14463a;
        BleScanState bleScanState2 = BleScanState.STATE_IDLE;
        if (bleScanState != bleScanState2) {
            C2340a.m12548d("scan action already exists, complete the previous scan action first");
            if (interfaceC3405x != null) {
                interfaceC3405x.mo11842b(false);
            }
        } else {
            this.f14464b.m17094n(strArr, str, z5, z6, j6, interfaceC3405x);
            boolean startLeScan = C3323a.m16681l().m16692h().startLeScan(uuidArr, this.f14464b);
            if (startLeScan) {
                bleScanState2 = BleScanState.STATE_SCANNING;
            }
            this.f14463a = bleScanState2;
            this.f14464b.m17088h(startLeScan);
        }
    }

    /* renamed from: c */
    public BleScanState m17116c() {
        return this.f14463a;
    }

    /* renamed from: d */
    public void m17117d(UUID[] uuidArr, String[] strArr, String str, boolean z5, long j6, AbstractC3404w abstractC3404w) {
        m17115e(uuidArr, strArr, str, z5, false, j6, abstractC3404w);
    }

    /* renamed from: f */
    public synchronized void m17118f() {
        BluetoothAdapter m16692h = C3323a.m16681l().m16692h();
        if (m16692h != null) {
            m16692h.stopLeScan(this.f14464b);
        }
        this.f14463a = BleScanState.STATE_IDLE;
        this.f14464b.m17089i();
    }
}
