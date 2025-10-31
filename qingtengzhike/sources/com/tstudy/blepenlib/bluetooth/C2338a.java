package com.tstudy.blepenlib.bluetooth;

import android.annotation.TargetApi;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import android.bluetooth.BluetoothGattService;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.tstudy.blepenlib.exception.GattException;
import com.tstudy.blepenlib.exception.OtherException;
import com.tstudy.blepenlib.exception.TimeoutException;
import com.tstudy.blepenlib.utils.C2342c;
import java.util.UUID;
import p129s3.C3323a;
import p141u3.AbstractC3387f;
import p141u3.AbstractC3388g;
import p141u3.AbstractC3389h;
import p141u3.AbstractC3401t;
import p141u3.AbstractC3402u;
import p141u3.AbstractC3407z;

@TargetApi(18)
/* renamed from: com.tstudy.blepenlib.bluetooth.a */
/* loaded from: classes.dex */
public class C2338a {

    /* renamed from: a */
    private BluetoothGatt f11224a;

    /* renamed from: b */
    private BluetoothGattService f11225b;

    /* renamed from: c */
    private BluetoothGattCharacteristic f11226c;

    /* renamed from: d */
    private BleBluetooth f11227d;

    /* renamed from: e */
    private Handler f11228e = new a(Looper.getMainLooper());

    /* renamed from: com.tstudy.blepenlib.bluetooth.a$a */
    class a extends Handler {
        a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            int i6 = message.what;
            if (i6 == 49) {
                AbstractC3407z abstractC3407z = (AbstractC3407z) message.obj;
                if (abstractC3407z != null) {
                    abstractC3407z.mo16823e(new TimeoutException());
                }
                return;
            }
            if (i6 == 50) {
                C2338a.this.m12530p();
                AbstractC3407z abstractC3407z2 = (AbstractC3407z) message.obj;
                Bundle data = message.getData();
                int i7 = data.getInt("write_status");
                byte[] byteArray = data.getByteArray("write_value");
                if (abstractC3407z2 != null) {
                    if (i7 == 0) {
                        abstractC3407z2.mo16824f(1, 1, byteArray);
                        return;
                    } else {
                        abstractC3407z2.mo16823e(new GattException(i7));
                        return;
                    }
                }
                return;
            }
            if (i6 == 65) {
                AbstractC3401t abstractC3401t = (AbstractC3401t) message.obj;
                if (abstractC3401t != null) {
                    abstractC3401t.m16914e(new TimeoutException());
                    return;
                }
                return;
            }
            if (i6 == 66) {
                C2338a.this.m12525i();
                AbstractC3401t abstractC3401t2 = (AbstractC3401t) message.obj;
                Bundle data2 = message.getData();
                int i8 = data2.getInt("read_status");
                byte[] byteArray2 = data2.getByteArray("read_value");
                if (abstractC3401t2 != null) {
                    if (i8 == 0) {
                        abstractC3401t2.m16915f(byteArray2);
                        return;
                    } else {
                        abstractC3401t2.m16914e(new GattException(i8));
                        return;
                    }
                }
                return;
            }
            if (i6 == 81) {
                AbstractC3402u abstractC3402u = (AbstractC3402u) message.obj;
                if (abstractC3402u != null) {
                    abstractC3402u.m16916e(new TimeoutException());
                    return;
                }
                return;
            }
            if (i6 == 82) {
                C2338a.this.m12526j();
                AbstractC3402u abstractC3402u2 = (AbstractC3402u) message.obj;
                Bundle data3 = message.getData();
                int i9 = data3.getInt("rssi_status");
                int i10 = data3.getInt("rssi_value");
                if (abstractC3402u2 != null) {
                    if (i9 == 0) {
                        abstractC3402u2.m16917f(i10);
                        return;
                    } else {
                        abstractC3402u2.m16916e(new GattException(i9));
                        return;
                    }
                }
                return;
            }
            if (i6 == 97) {
                AbstractC3388g abstractC3388g = (AbstractC3388g) message.obj;
                if (abstractC3388g != null) {
                    abstractC3388g.mo16710f(new TimeoutException());
                    return;
                }
                return;
            }
            if (i6 == 98) {
                C2338a.this.m12523g();
                AbstractC3388g abstractC3388g2 = (AbstractC3388g) message.obj;
                Bundle data4 = message.getData();
                int i11 = data4.getInt("mtu_status");
                int i12 = data4.getInt("mtu_value");
                if (abstractC3388g2 != null) {
                    if (i11 == 0) {
                        abstractC3388g2.mo16709e(i12);
                        return;
                    } else {
                        abstractC3388g2.mo16710f(new GattException(i11));
                        return;
                    }
                }
                return;
            }
            switch (i6) {
                case 17:
                    AbstractC3389h abstractC3389h = (AbstractC3389h) message.obj;
                    if (abstractC3389h != null) {
                        abstractC3389h.mo16826f(new TimeoutException());
                        break;
                    }
                    break;
                case 18:
                    C2338a.this.m12524h();
                    AbstractC3389h abstractC3389h2 = (AbstractC3389h) message.obj;
                    int i13 = message.getData().getInt("notify_status");
                    if (abstractC3389h2 != null) {
                        if (i13 != 0) {
                            abstractC3389h2.mo16826f(new GattException(i13));
                            break;
                        } else {
                            abstractC3389h2.mo16827g();
                            break;
                        }
                    }
                    break;
                case 19:
                    AbstractC3389h abstractC3389h3 = (AbstractC3389h) message.obj;
                    byte[] byteArray3 = message.getData().getByteArray("notify_value");
                    if (abstractC3389h3 != null) {
                        C2342c.m12556e(byteArray3, true);
                        abstractC3389h3.mo16825e(byteArray3);
                        break;
                    }
                    break;
                default:
                    switch (i6) {
                        case 33:
                            AbstractC3387f abstractC3387f = (AbstractC3387f) message.obj;
                            if (abstractC3387f != null) {
                                abstractC3387f.m16912f(new TimeoutException());
                                break;
                            }
                            break;
                        case 34:
                            C2338a.this.m12522f();
                            AbstractC3387f abstractC3387f2 = (AbstractC3387f) message.obj;
                            int i14 = message.getData().getInt("indicate_status");
                            if (abstractC3387f2 != null) {
                                if (i14 != 0) {
                                    abstractC3387f2.m16912f(new GattException(i14));
                                    break;
                                } else {
                                    abstractC3387f2.m16913g();
                                    break;
                                }
                            }
                            break;
                        case 35:
                            AbstractC3387f abstractC3387f3 = (AbstractC3387f) message.obj;
                            byte[] byteArray4 = message.getData().getByteArray("indicate_value");
                            if (abstractC3387f3 != null) {
                                abstractC3387f3.m16911e(byteArray4);
                                break;
                            }
                            break;
                    }
            }
        }
    }

    C2338a(BleBluetooth bleBluetooth) {
        this.f11227d = bleBluetooth;
        this.f11224a = bleBluetooth.m12503G();
    }

    /* renamed from: b */
    private UUID m12515b(String str) {
        if (str == null) {
            return null;
        }
        return UUID.fromString(str);
    }

    /* renamed from: c */
    private void m12516c(AbstractC3389h abstractC3389h, String str) {
        if (abstractC3389h != null) {
            m12524h();
            abstractC3389h.m16910d(str);
            abstractC3389h.m16909c(this.f11228e);
            this.f11227d.m12512x(str, abstractC3389h);
            Handler handler = this.f11228e;
            handler.sendMessageDelayed(handler.obtainMessage(17, abstractC3389h), C3323a.m16681l().m16699p());
        }
    }

    /* renamed from: d */
    private void m12517d(AbstractC3407z abstractC3407z, String str) {
        if (abstractC3407z != null) {
            m12530p();
            abstractC3407z.m16910d(str);
            abstractC3407z.m16909c(this.f11228e);
            this.f11227d.m12513y(str, abstractC3407z);
            Handler handler = this.f11228e;
            handler.sendMessageDelayed(handler.obtainMessage(49, abstractC3407z), 3000L);
        }
    }

    /* renamed from: e */
    private void m12518e(AbstractC3388g abstractC3388g) {
        if (abstractC3388g != null) {
            m12523g();
            abstractC3388g.m16909c(this.f11228e);
            this.f11227d.m12511w(abstractC3388g);
            Handler handler = this.f11228e;
            handler.sendMessageDelayed(handler.obtainMessage(97, abstractC3388g), C3323a.m16681l().m16699p());
        }
    }

    /* renamed from: k */
    private boolean m12519k(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, boolean z5, AbstractC3389h abstractC3389h) {
        if (bluetoothGatt == null || bluetoothGattCharacteristic == null) {
            m12524h();
            if (abstractC3389h != null) {
                abstractC3389h.mo16826f(new OtherException("gatt or characteristic equal null"));
            }
            return false;
        }
        if (!bluetoothGatt.setCharacteristicNotification(bluetoothGattCharacteristic, z5)) {
            m12524h();
            if (abstractC3389h != null) {
                abstractC3389h.mo16826f(new OtherException("gatt setCharacteristicNotification fail"));
            }
            return false;
        }
        BluetoothGattDescriptor descriptor = bluetoothGattCharacteristic.getDescriptor(m12515b("00002902-0000-1000-8000-00805f9b34fb"));
        if (descriptor == null) {
            m12524h();
            if (abstractC3389h != null) {
                abstractC3389h.mo16826f(new OtherException("descriptor equals null"));
            }
            return false;
        }
        descriptor.setValue(z5 ? BluetoothGattDescriptor.ENABLE_NOTIFICATION_VALUE : BluetoothGattDescriptor.DISABLE_NOTIFICATION_VALUE);
        boolean writeDescriptor = bluetoothGatt.writeDescriptor(descriptor);
        if (!writeDescriptor) {
            m12524h();
            if (abstractC3389h != null) {
                abstractC3389h.mo16826f(new OtherException("gatt writeDescriptor fail"));
            }
        }
        return writeDescriptor;
    }

    /* renamed from: m */
    private C2338a m12520m(UUID uuid, UUID uuid2) {
        BluetoothGatt bluetoothGatt;
        if (uuid != null && (bluetoothGatt = this.f11224a) != null) {
            this.f11225b = bluetoothGatt.getService(uuid);
        }
        BluetoothGattService bluetoothGattService = this.f11225b;
        if (bluetoothGattService != null && uuid2 != null) {
            this.f11226c = bluetoothGattService.getCharacteristic(uuid2);
        }
        return this;
    }

    /* renamed from: a */
    public void m12521a(AbstractC3389h abstractC3389h, String str) {
        BluetoothGattCharacteristic bluetoothGattCharacteristic = this.f11226c;
        if (bluetoothGattCharacteristic != null && (bluetoothGattCharacteristic.getProperties() | 16) > 0) {
            m12516c(abstractC3389h, str);
            m12519k(this.f11224a, this.f11226c, true, abstractC3389h);
        } else if (abstractC3389h != null) {
            abstractC3389h.mo16826f(new OtherException("this characteristic not support notify!"));
        }
    }

    /* renamed from: f */
    public void m12522f() {
        this.f11228e.removeMessages(33);
    }

    /* renamed from: g */
    public void m12523g() {
        this.f11228e.removeMessages(97);
    }

    /* renamed from: h */
    public void m12524h() {
        this.f11228e.removeMessages(17);
    }

    /* renamed from: i */
    public void m12525i() {
        this.f11228e.removeMessages(65);
    }

    /* renamed from: j */
    public void m12526j() {
        this.f11228e.removeMessages(81);
    }

    /* renamed from: l */
    public void m12527l(int i6, AbstractC3388g abstractC3388g) {
        m12518e(abstractC3388g);
        if (this.f11224a.requestMtu(i6)) {
            return;
        }
        m12523g();
        if (abstractC3388g != null) {
            abstractC3388g.mo16710f(new OtherException("gatt requestMtu fail"));
        }
    }

    /* renamed from: n */
    public C2338a m12528n(String str, String str2) {
        return m12520m(m12515b(str), m12515b(str2));
    }

    /* renamed from: o */
    public void m12529o(byte[] bArr, AbstractC3407z abstractC3407z, String str) {
        OtherException otherException;
        if (bArr == null || bArr.length <= 0) {
            if (abstractC3407z != null) {
                abstractC3407z.mo16823e(new OtherException("the data to be written is empty"));
                return;
            }
            return;
        }
        BluetoothGattCharacteristic bluetoothGattCharacteristic = this.f11226c;
        if (bluetoothGattCharacteristic == null || (bluetoothGattCharacteristic.getProperties() & 12) == 0) {
            if (abstractC3407z != null) {
                abstractC3407z.mo16823e(new OtherException("this characteristic not support write!"));
                return;
            }
            return;
        }
        if (this.f11226c.setValue(bArr)) {
            m12517d(abstractC3407z, str);
            this.f11226c.setWriteType(1);
            if (this.f11224a.writeCharacteristic(this.f11226c)) {
                return;
            }
            m12530p();
            if (abstractC3407z == null) {
                return;
            } else {
                otherException = new OtherException("gatt writeCharacteristic fail");
            }
        } else if (abstractC3407z == null) {
            return;
        } else {
            otherException = new OtherException("Updates the locally stored value of this characteristic fail");
        }
        abstractC3407z.mo16823e(otherException);
    }

    /* renamed from: p */
    public void m12530p() {
        this.f11228e.removeMessages(49);
    }
}
