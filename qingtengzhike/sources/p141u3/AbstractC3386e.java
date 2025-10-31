package p141u3;

import android.annotation.TargetApi;
import android.bluetooth.BluetoothGattCallback;
import com.tstudy.blepenlib.data.BleDevice;
import com.tstudy.blepenlib.exception.BleException;

@TargetApi(18)
/* renamed from: u3.e */
/* loaded from: classes.dex */
public abstract class AbstractC3386e extends BluetoothGattCallback {
    /* renamed from: c */
    public abstract void mo11849c(BleDevice bleDevice, BleException bleException);

    /* renamed from: d */
    public abstract void mo11850d(BleDevice bleDevice);

    /* renamed from: e */
    public abstract void mo11851e(boolean z5, BleDevice bleDevice);

    /* renamed from: f */
    public abstract void mo11852f();
}
