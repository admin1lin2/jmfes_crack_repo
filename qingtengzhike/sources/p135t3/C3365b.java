package p135t3;

import com.tstudy.blepenlib.bluetooth.BleBluetooth;
import com.tstudy.blepenlib.data.BleDevice;
import com.tstudy.blepenlib.utils.BleLruHashMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p129s3.C3323a;

/* renamed from: t3.b */
/* loaded from: classes.dex */
public class C3365b {

    /* renamed from: a */
    private final BleLruHashMap<String, BleBluetooth> f14295a = new BleLruHashMap<>(C3323a.m16681l().m16696m());

    /* renamed from: b */
    private final HashMap<String, BleBluetooth> f14296b = new HashMap<>();

    /* renamed from: t3.b$a */
    class a implements Comparator<BleBluetooth> {
        a() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(BleBluetooth bleBluetooth, BleBluetooth bleBluetooth2) {
            return bleBluetooth.m12505I().compareToIgnoreCase(bleBluetooth2.m12505I());
        }
    }

    /* renamed from: a */
    public synchronized void m16869a(BleBluetooth bleBluetooth) {
        if (bleBluetooth == null) {
            return;
        }
        if (!this.f14295a.containsKey(bleBluetooth.m12505I())) {
            this.f14295a.put(bleBluetooth.m12505I(), bleBluetooth);
        }
    }

    /* renamed from: b */
    public synchronized BleBluetooth m16870b(BleDevice bleDevice) {
        BleBluetooth bleBluetooth;
        bleBluetooth = new BleBluetooth(bleDevice);
        if (!this.f14296b.containsKey(bleBluetooth.m12505I())) {
            this.f14296b.put(bleBluetooth.m12505I(), bleBluetooth);
        }
        return bleBluetooth;
    }

    /* renamed from: c */
    public synchronized void m16871c() {
        Iterator<Map.Entry<String, BleBluetooth>> it = this.f14295a.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().m12500C();
        }
        this.f14295a.clear();
        Iterator<Map.Entry<String, BleBluetooth>> it2 = this.f14296b.entrySet().iterator();
        while (it2.hasNext()) {
            it2.next().getValue().m12500C();
        }
        this.f14296b.clear();
    }

    /* renamed from: d */
    public synchronized void m16872d(BleDevice bleDevice) {
        if (m16877i(bleDevice)) {
            m16874f(bleDevice).m12501D();
        }
    }

    /* renamed from: e */
    public synchronized void m16873e() {
        Iterator<Map.Entry<String, BleBluetooth>> it = this.f14295a.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().m12501D();
        }
        this.f14295a.clear();
    }

    /* renamed from: f */
    public synchronized BleBluetooth m16874f(BleDevice bleDevice) {
        if (bleDevice != null) {
            if (this.f14295a.containsKey(bleDevice.m12533n())) {
                return this.f14295a.get(bleDevice.m12533n());
            }
        }
        return null;
    }

    /* renamed from: g */
    public synchronized List<BleBluetooth> m16875g() {
        ArrayList arrayList;
        arrayList = new ArrayList(this.f14295a.values());
        Collections.sort(arrayList, new a());
        return arrayList;
    }

    /* renamed from: h */
    public synchronized List<BleDevice> m16876h() {
        ArrayList arrayList;
        m16878j();
        arrayList = new ArrayList();
        for (BleBluetooth bleBluetooth : m16875g()) {
            if (bleBluetooth != null) {
                arrayList.add(bleBluetooth.m12504H());
            }
        }
        return arrayList;
    }

    /* renamed from: i */
    public synchronized boolean m16877i(BleDevice bleDevice) {
        boolean z5;
        if (bleDevice != null) {
            z5 = this.f14295a.containsKey(bleDevice.m12533n());
        }
        return z5;
    }

    /* renamed from: j */
    public void m16878j() {
        List<BleBluetooth> m16875g = m16875g();
        for (int i6 = 0; m16875g != null && i6 < m16875g.size(); i6++) {
            BleBluetooth bleBluetooth = m16875g.get(i6);
            if (!C3323a.m16681l().m16706w(bleBluetooth.m12504H())) {
                m16879k(bleBluetooth);
            }
        }
    }

    /* renamed from: k */
    public synchronized void m16879k(BleBluetooth bleBluetooth) {
        if (bleBluetooth == null) {
            return;
        }
        if (this.f14295a.containsKey(bleBluetooth.m12505I())) {
            this.f14295a.remove(bleBluetooth.m12505I());
        }
    }

    /* renamed from: l */
    public synchronized void m16880l(BleBluetooth bleBluetooth) {
        if (bleBluetooth == null) {
            return;
        }
        if (this.f14296b.containsKey(bleBluetooth.m12505I())) {
            this.f14296b.remove(bleBluetooth.m12505I());
        }
    }
}
