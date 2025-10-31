package com.tstudy.blepenlib.bluetooth;

import android.annotation.TargetApi;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCallback;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.tstudy.blepenlib.data.BleDevice;
import com.tstudy.blepenlib.exception.ConnectException;
import com.tstudy.blepenlib.exception.OtherException;
import com.tstudy.blepenlib.exception.TimeoutException;
import com.tstudy.blepenlib.utils.C2340a;
import com.tstudy.blepenlib.utils.C2342c;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import p129s3.C3323a;
import p129s3.C3324b;
import p141u3.AbstractC3386e;
import p141u3.AbstractC3387f;
import p141u3.AbstractC3388g;
import p141u3.AbstractC3389h;
import p141u3.AbstractC3401t;
import p141u3.AbstractC3402u;
import p141u3.AbstractC3407z;
import p141u3.InterfaceC3406y;
import p153w3.C3458a;

@TargetApi(18)
/* loaded from: classes.dex */
public class BleBluetooth {

    /* renamed from: a */
    private AbstractC3386e f11206a;

    /* renamed from: b */
    private AbstractC3402u f11207b;

    /* renamed from: c */
    private AbstractC3388g f11208c;

    /* renamed from: i */
    private LastState f11214i;

    /* renamed from: k */
    private BleDevice f11216k;

    /* renamed from: l */
    private BluetoothGatt f11217l;

    /* renamed from: d */
    private HashMap<String, AbstractC3389h> f11209d = new HashMap<>();

    /* renamed from: e */
    private HashMap<String, AbstractC3387f> f11210e = new HashMap<>();

    /* renamed from: f */
    private HashMap<String, AbstractC3407z> f11211f = new HashMap<>();

    /* renamed from: g */
    private HashMap<String, AbstractC3401t> f11212g = new HashMap<>();

    /* renamed from: h */
    private ConcurrentLinkedQueue<byte[]> f11213h = new ConcurrentLinkedQueue<>();

    /* renamed from: j */
    private boolean f11215j = false;

    /* renamed from: m */
    private HandlerC2337b f11218m = new HandlerC2337b(Looper.getMainLooper());

    /* renamed from: n */
    private int f11219n = 0;

    /* renamed from: o */
    private BluetoothGattCallback f11220o = new C2336a();

    enum LastState {
        CONNECT_IDLE,
        CONNECT_CONNECTING,
        CONNECT_CONNECTED,
        CONNECT_FAILURE,
        CONNECT_DISCONNECT
    }

    /* renamed from: com.tstudy.blepenlib.bluetooth.BleBluetooth$a */
    class C2336a extends BluetoothGattCallback {
        C2336a() {
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onCharacteristicChanged(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic) {
            Handler m16907a;
            super.onCharacteristicChanged(bluetoothGatt, bluetoothGattCharacteristic);
            byte[] value = bluetoothGattCharacteristic.getValue();
            if (value == null || value.length < 1) {
                C2340a.m12545a("ignore onCharacteristicChanged notify: " + value.length);
                return;
            }
            C2340a.m12545a("onCharacteristicChanged notify: " + C2342c.m12556e(value, true));
            BleBluetooth.this.f11213h.add(value);
            Iterator it = BleBluetooth.this.f11209d.entrySet().iterator();
            while (!BleBluetooth.this.f11213h.isEmpty()) {
                byte[] bArr = (byte[]) BleBluetooth.this.f11213h.remove();
                while (it.hasNext()) {
                    Object value2 = ((Map.Entry) it.next()).getValue();
                    if (value2 instanceof AbstractC3389h) {
                        AbstractC3389h abstractC3389h = (AbstractC3389h) value2;
                        if (bluetoothGattCharacteristic.getUuid().toString().equalsIgnoreCase(abstractC3389h.m16908b()) && (m16907a = abstractC3389h.m16907a()) != null) {
                            Message obtainMessage = m16907a.obtainMessage();
                            obtainMessage.what = 19;
                            obtainMessage.obj = abstractC3389h;
                            Bundle bundle = new Bundle();
                            bundle.putByteArray("notify_value", bArr);
                            obtainMessage.setData(bundle);
                            m16907a.sendMessage(obtainMessage);
                        }
                    }
                }
            }
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onCharacteristicRead(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, int i6) {
            Handler m16907a;
            super.onCharacteristicRead(bluetoothGatt, bluetoothGattCharacteristic, i6);
            C2340a.m12545a("onCharacteristicRead: " + C2342c.m12556e(bluetoothGattCharacteristic.getValue(), true));
            Iterator it = BleBluetooth.this.f11212g.entrySet().iterator();
            while (it.hasNext()) {
                Object value = ((Map.Entry) it.next()).getValue();
                if (value instanceof AbstractC3401t) {
                    AbstractC3401t abstractC3401t = (AbstractC3401t) value;
                    if (bluetoothGattCharacteristic.getUuid().toString().equalsIgnoreCase(abstractC3401t.m16908b()) && (m16907a = abstractC3401t.m16907a()) != null) {
                        Message obtainMessage = m16907a.obtainMessage();
                        obtainMessage.what = 66;
                        obtainMessage.obj = abstractC3401t;
                        Bundle bundle = new Bundle();
                        bundle.putInt("read_status", i6);
                        bundle.putByteArray("read_value", bluetoothGattCharacteristic.getValue());
                        obtainMessage.setData(bundle);
                        m16907a.sendMessage(obtainMessage);
                    }
                }
            }
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onCharacteristicWrite(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, int i6) {
            Handler m16907a;
            super.onCharacteristicWrite(bluetoothGatt, bluetoothGattCharacteristic, i6);
            Iterator it = BleBluetooth.this.f11211f.entrySet().iterator();
            while (it.hasNext()) {
                Object value = ((Map.Entry) it.next()).getValue();
                if (value instanceof AbstractC3407z) {
                    AbstractC3407z abstractC3407z = (AbstractC3407z) value;
                    if (bluetoothGattCharacteristic.getUuid().toString().equalsIgnoreCase(abstractC3407z.m16908b()) && (m16907a = abstractC3407z.m16907a()) != null) {
                        Message obtainMessage = m16907a.obtainMessage();
                        obtainMessage.what = 50;
                        obtainMessage.obj = abstractC3407z;
                        Bundle bundle = new Bundle();
                        bundle.putInt("write_status", i6);
                        bundle.putByteArray("write_value", bluetoothGattCharacteristic.getValue());
                        obtainMessage.setData(bundle);
                        m16907a.sendMessage(obtainMessage);
                    }
                }
            }
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onConnectionStateChange(BluetoothGatt bluetoothGatt, int i6, int i7) {
            InterfaceC3406y m16801Y;
            super.onConnectionStateChange(bluetoothGatt, i6, i7);
            C2340a.m12545a("BluetoothGattCallback：onConnectionStateChange \nstatus: " + i6 + "\nnewState: " + i7 + "\ncurrentThread: " + Thread.currentThread().getId());
            BleBluetooth.this.f11217l = bluetoothGatt;
            BleBluetooth.this.f11218m.removeMessages(7);
            if (i7 == 2) {
                Message obtainMessage = BleBluetooth.this.f11218m.obtainMessage();
                obtainMessage.what = 4;
                BleBluetooth.this.f11218m.sendMessageDelayed(obtainMessage, 500L);
                return;
            }
            if (i7 == 0) {
                if (BleBluetooth.this.f11214i == LastState.CONNECT_CONNECTING) {
                    Message obtainMessage2 = BleBluetooth.this.f11218m.obtainMessage();
                    obtainMessage2.what = 1;
                    obtainMessage2.obj = new C3458a(i6);
                    BleBluetooth.this.f11218m.sendMessage(obtainMessage2);
                    return;
                }
                if (BleBluetooth.this.f11214i == LastState.CONNECT_CONNECTED) {
                    BleBluetooth.this.m12502E(false);
                    if (!C3324b.m16736a0().m16803Z() || (m16801Y = C3324b.m16736a0().m16801Y()) == null) {
                        return;
                    }
                    m16801Y.mo11847b(4, "OTA升级失败");
                }
            }
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onDescriptorWrite(BluetoothGatt bluetoothGatt, BluetoothGattDescriptor bluetoothGattDescriptor, int i6) {
            Handler m16907a;
            Handler m16907a2;
            super.onDescriptorWrite(bluetoothGatt, bluetoothGattDescriptor, i6);
            C2342c.m12556e(bluetoothGattDescriptor.getValue(), true);
            Iterator it = BleBluetooth.this.f11209d.entrySet().iterator();
            while (it.hasNext()) {
                Object value = ((Map.Entry) it.next()).getValue();
                if (value instanceof AbstractC3389h) {
                    AbstractC3389h abstractC3389h = (AbstractC3389h) value;
                    if (bluetoothGattDescriptor.getCharacteristic().getUuid().toString().equalsIgnoreCase(abstractC3389h.m16908b()) && (m16907a2 = abstractC3389h.m16907a()) != null) {
                        Message obtainMessage = m16907a2.obtainMessage();
                        obtainMessage.what = 18;
                        obtainMessage.obj = abstractC3389h;
                        Bundle bundle = new Bundle();
                        bundle.putInt("notify_status", i6);
                        obtainMessage.setData(bundle);
                        m16907a2.sendMessage(obtainMessage);
                    }
                }
            }
            Iterator it2 = BleBluetooth.this.f11210e.entrySet().iterator();
            while (it2.hasNext()) {
                Object value2 = ((Map.Entry) it2.next()).getValue();
                if (value2 instanceof AbstractC3387f) {
                    AbstractC3387f abstractC3387f = (AbstractC3387f) value2;
                    if (bluetoothGattDescriptor.getCharacteristic().getUuid().toString().equalsIgnoreCase(abstractC3387f.m16908b()) && (m16907a = abstractC3387f.m16907a()) != null) {
                        Message obtainMessage2 = m16907a.obtainMessage();
                        obtainMessage2.what = 34;
                        obtainMessage2.obj = abstractC3387f;
                        Bundle bundle2 = new Bundle();
                        bundle2.putInt("indicate_status", i6);
                        obtainMessage2.setData(bundle2);
                        m16907a.sendMessage(obtainMessage2);
                    }
                }
            }
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onMtuChanged(BluetoothGatt bluetoothGatt, int i6, int i7) {
            Handler m16907a;
            super.onMtuChanged(bluetoothGatt, i6, i7);
            Log.d("TstudyBle__tag", "onMtuChanged: " + i6);
            if (BleBluetooth.this.f11208c != null && (m16907a = BleBluetooth.this.f11208c.m16907a()) != null) {
                Message obtainMessage = m16907a.obtainMessage();
                obtainMessage.what = 98;
                obtainMessage.obj = BleBluetooth.this.f11208c;
                Bundle bundle = new Bundle();
                bundle.putInt("mtu_status", i7);
                bundle.putInt("mtu_value", i6);
                obtainMessage.setData(bundle);
                m16907a.sendMessage(obtainMessage);
            }
            C2340a.m12545a("requestConnectionPriority CONNECTION_PRIORITY_HIGH :" + bluetoothGatt.requestConnectionPriority(1));
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onReadRemoteRssi(BluetoothGatt bluetoothGatt, int i6, int i7) {
            Handler m16907a;
            super.onReadRemoteRssi(bluetoothGatt, i6, i7);
            if (BleBluetooth.this.f11207b == null || (m16907a = BleBluetooth.this.f11207b.m16907a()) == null) {
                return;
            }
            Message obtainMessage = m16907a.obtainMessage();
            obtainMessage.what = 82;
            obtainMessage.obj = BleBluetooth.this.f11207b;
            Bundle bundle = new Bundle();
            bundle.putInt("rssi_status", i7);
            bundle.putInt("rssi_value", i6);
            obtainMessage.setData(bundle);
            m16907a.sendMessage(obtainMessage);
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onServicesDiscovered(BluetoothGatt bluetoothGatt, int i6) {
            super.onServicesDiscovered(bluetoothGatt, i6);
            C2340a.m12545a("BluetoothGattCallback：onServicesDiscovered \nstatus: " + i6 + "\ncurrentThread: " + Thread.currentThread().getId());
            BleBluetooth.this.f11217l = bluetoothGatt;
            BleBluetooth.this.f11218m.removeMessages(7);
            Message obtainMessage = BleBluetooth.this.f11218m.obtainMessage();
            if (i6 == 0) {
                obtainMessage.what = 6;
                obtainMessage.obj = new C3458a(i6);
            } else {
                obtainMessage.what = 5;
            }
            BleBluetooth.this.f11218m.sendMessage(obtainMessage);
        }
    }

    /* renamed from: com.tstudy.blepenlib.bluetooth.BleBluetooth$b */
    private final class HandlerC2337b extends Handler {
        HandlerC2337b(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            switch (message.what) {
                case 1:
                    BleBluetooth.this.m12476F();
                    BleBluetooth.this.m12477K();
                    BleBluetooth.this.m12475A();
                    if (BleBluetooth.this.f11219n >= C3323a.m16681l().m16700q()) {
                        BleBluetooth.this.f11219n = 0;
                        BleBluetooth.this.f11214i = LastState.CONNECT_FAILURE;
                        C3323a.m16681l().m16698o().m16880l(BleBluetooth.this);
                        int m17064a = ((C3458a) message.obj).m17064a();
                        if (BleBluetooth.this.f11206a != null) {
                            BleBluetooth.this.f11206a.mo11849c(BleBluetooth.this.f11216k, new ConnectException(BleBluetooth.this.f11217l, m17064a));
                            break;
                        }
                    } else {
                        C2340a.m12546b("Connect fail, try reconnect " + C3323a.m16681l().m16701r() + " Millisecond later");
                        BleBluetooth.m12490m(BleBluetooth.this);
                        Message obtainMessage = BleBluetooth.this.f11218m.obtainMessage();
                        obtainMessage.what = 3;
                        BleBluetooth.this.f11218m.sendMessageDelayed(obtainMessage, C3323a.m16681l().m16701r());
                        break;
                    }
                    break;
                case 2:
                    BleBluetooth.this.f11214i = LastState.CONNECT_DISCONNECT;
                    BleBluetooth.this.f11218m.removeMessages(2);
                    C3458a c3458a = (C3458a) message.obj;
                    boolean m17065b = c3458a.m17065b();
                    c3458a.m17064a();
                    if (BleBluetooth.this.f11206a != null) {
                        BleBluetooth.this.f11206a.mo11851e(m17065b, BleBluetooth.this.f11216k);
                    }
                    C3323a.m16681l().m16698o().m16879k(BleBluetooth.this);
                    BleBluetooth.this.m12477K();
                    BleBluetooth.this.m12475A();
                    BleBluetooth.this.m12509N();
                    BleBluetooth.this.m12508M();
                    BleBluetooth.this.m12514z();
                    BleBluetooth.this.f11218m.removeCallbacksAndMessages(null);
                    break;
                case 3:
                    BleBluetooth bleBluetooth = BleBluetooth.this;
                    bleBluetooth.m12499B(bleBluetooth.f11216k, false, BleBluetooth.this.f11206a);
                    break;
                case 4:
                    BleBluetooth.this.f11219n = 0;
                    if (BleBluetooth.this.f11217l == null || !BleBluetooth.this.f11217l.discoverServices()) {
                        Message obtainMessage2 = BleBluetooth.this.f11218m.obtainMessage();
                        obtainMessage2.what = 5;
                        BleBluetooth.this.f11218m.sendMessage(obtainMessage2);
                        break;
                    }
                    break;
                case 5:
                    BleBluetooth.this.m12476F();
                    BleBluetooth.this.m12477K();
                    BleBluetooth.this.m12475A();
                    BleBluetooth.this.f11214i = LastState.CONNECT_FAILURE;
                    C3323a.m16681l().m16698o().m16880l(BleBluetooth.this);
                    if (BleBluetooth.this.f11206a != null) {
                        BleBluetooth.this.f11206a.mo11849c(BleBluetooth.this.f11216k, new OtherException("GATT discover services exception occurred!"));
                        break;
                    }
                    break;
                case 6:
                    BleBluetooth.this.f11214i = LastState.CONNECT_CONNECTED;
                    BleBluetooth.this.f11215j = false;
                    C3323a.m16681l().m16698o().m16880l(BleBluetooth.this);
                    C3323a.m16681l().m16698o().m16869a(BleBluetooth.this);
                    ((C3458a) message.obj).m17064a();
                    if (BleBluetooth.this.f11206a != null) {
                        C3323a.m16681l().m16683A(BleBluetooth.this.f11216k);
                        C3324b.m16736a0().m16779L0(BleBluetooth.this.f11216k);
                        break;
                    }
                    break;
                case 7:
                    BleBluetooth.this.m12476F();
                    BleBluetooth.this.m12477K();
                    BleBluetooth.this.m12475A();
                    BleBluetooth.this.f11214i = LastState.CONNECT_FAILURE;
                    C3323a.m16681l().m16698o().m16880l(BleBluetooth.this);
                    if (BleBluetooth.this.f11206a != null) {
                        BleBluetooth.this.f11206a.mo11849c(BleBluetooth.this.f11216k, new TimeoutException());
                        Log.d("_tag", "handleMessage: MSG_CONNECT_OVER_TIME");
                        break;
                    }
                    break;
                default:
                    super.handleMessage(message);
                    break;
            }
        }
    }

    public BleBluetooth(BleDevice bleDevice) {
        this.f11216k = bleDevice;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: A */
    public synchronized void m12475A() {
        BluetoothGatt bluetoothGatt = this.f11217l;
        if (bluetoothGatt != null) {
            bluetoothGatt.close();
        }
        this.f11217l = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: F */
    public synchronized void m12476F() {
        BluetoothGatt bluetoothGatt = this.f11217l;
        if (bluetoothGatt != null) {
            bluetoothGatt.disconnect();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: K */
    public synchronized void m12477K() {
        BluetoothGatt bluetoothGatt;
        try {
            Method method = BluetoothGatt.class.getMethod("refresh", new Class[0]);
            if (method != null && (bluetoothGatt = this.f11217l) != null) {
                C2340a.m12547c("refreshDeviceCache, is success:  " + ((Boolean) method.invoke(bluetoothGatt, new Object[0])).booleanValue());
            }
        } catch (Exception e6) {
            C2340a.m12547c("exception occur while refreshing device: " + e6.getMessage());
            e6.printStackTrace();
        }
    }

    /* renamed from: m */
    static /* synthetic */ int m12490m(BleBluetooth bleBluetooth) {
        int i6 = bleBluetooth.f11219n;
        bleBluetooth.f11219n = i6 + 1;
        return i6;
    }

    /* renamed from: B */
    public synchronized void m12499B(BleDevice bleDevice, boolean z5, AbstractC3386e abstractC3386e) {
        C2340a.m12547c("connect device: " + bleDevice.m12535p() + "\nmac: " + bleDevice.m12534o() + "\nautoConnect: " + z5 + "\ncurrentThread: " + Thread.currentThread().getId());
        m12510v(abstractC3386e);
        this.f11214i = LastState.CONNECT_CONNECTING;
        this.f11217l = Build.VERSION.SDK_INT >= 23 ? bleDevice.m12532m().connectGatt(C3323a.m16681l().m16695k(), z5, this.f11220o, 2) : bleDevice.m12532m().connectGatt(C3323a.m16681l().m16695k(), z5, this.f11220o);
        if (this.f11217l != null) {
            AbstractC3386e abstractC3386e2 = this.f11206a;
            if (abstractC3386e2 != null) {
                abstractC3386e2.mo11852f();
            }
            Message obtainMessage = this.f11218m.obtainMessage();
            obtainMessage.what = 7;
            this.f11218m.sendMessageDelayed(obtainMessage, C3323a.m16681l().m16693i());
        } else {
            m12476F();
            m12477K();
            m12475A();
            this.f11214i = LastState.CONNECT_FAILURE;
            C3323a.m16681l().m16698o().m16880l(this);
            AbstractC3386e abstractC3386e3 = this.f11206a;
            if (abstractC3386e3 != null) {
                abstractC3386e3.mo11849c(bleDevice, new OtherException("GATT connect exception occurred!"));
            }
        }
    }

    /* renamed from: C */
    public synchronized void m12500C() {
        this.f11214i = LastState.CONNECT_IDLE;
        m12476F();
        m12477K();
        m12475A();
        m12507L();
        m12509N();
        m12508M();
        m12514z();
        this.f11218m.removeCallbacksAndMessages(null);
    }

    /* renamed from: D */
    public synchronized void m12501D() {
        this.f11215j = true;
        m12476F();
    }

    /* renamed from: E */
    public synchronized void m12502E(boolean z5) {
        Message obtainMessage = this.f11218m.obtainMessage();
        obtainMessage.what = 2;
        C3458a c3458a = new C3458a(0);
        c3458a.m17066c(this.f11215j);
        obtainMessage.obj = c3458a;
        this.f11218m.removeMessages(obtainMessage.what);
        this.f11218m.sendMessageDelayed(obtainMessage, 160L);
    }

    /* renamed from: G */
    public BluetoothGatt m12503G() {
        return this.f11217l;
    }

    /* renamed from: H */
    public BleDevice m12504H() {
        return this.f11216k;
    }

    /* renamed from: I */
    public String m12505I() {
        return this.f11216k.m12533n();
    }

    /* renamed from: J */
    public C2338a m12506J() {
        return new C2338a(this);
    }

    /* renamed from: L */
    public synchronized void m12507L() {
        this.f11206a = null;
    }

    /* renamed from: M */
    public synchronized void m12508M() {
        this.f11208c = null;
    }

    /* renamed from: N */
    public synchronized void m12509N() {
        this.f11207b = null;
    }

    /* renamed from: v */
    public synchronized void m12510v(AbstractC3386e abstractC3386e) {
        this.f11206a = abstractC3386e;
    }

    /* renamed from: w */
    public synchronized void m12511w(AbstractC3388g abstractC3388g) {
        this.f11208c = abstractC3388g;
    }

    /* renamed from: x */
    public synchronized void m12512x(String str, AbstractC3389h abstractC3389h) {
        this.f11209d.put(str, abstractC3389h);
    }

    /* renamed from: y */
    public synchronized void m12513y(String str, AbstractC3407z abstractC3407z) {
        this.f11211f.put(str, abstractC3407z);
    }

    /* renamed from: z */
    public synchronized void m12514z() {
        HashMap<String, AbstractC3389h> hashMap = this.f11209d;
        if (hashMap != null) {
            hashMap.clear();
        }
        HashMap<String, AbstractC3387f> hashMap2 = this.f11210e;
        if (hashMap2 != null) {
            hashMap2.clear();
        }
        HashMap<String, AbstractC3407z> hashMap3 = this.f11211f;
        if (hashMap3 != null) {
            hashMap3.clear();
        }
        HashMap<String, AbstractC3401t> hashMap4 = this.f11212g;
        if (hashMap4 != null) {
            hashMap4.clear();
        }
    }
}
