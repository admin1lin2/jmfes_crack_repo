package com.tstudy.blepenlib.scan;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.hardware.usb.UsbDevice;
import android.hardware.usb.UsbManager;
import android.util.Log;
import java.util.HashMap;
import p129s3.C3323a;
import p141u3.InterfaceC3382a0;

/* loaded from: classes.dex */
public class UsbScanner {

    /* renamed from: a */
    private static Context f11235a = null;

    /* renamed from: b */
    private static InterfaceC3382a0 f11236b = null;

    /* renamed from: c */
    private static boolean f11237c = false;

    public static class USBReceiver extends BroadcastReceiver {
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent.getAction() == null) {
                return;
            }
            if (intent.getAction().equals("android.hardware.usb.action.USB_DEVICE_ATTACHED")) {
                UsbScanner.m12543d();
            }
            if (intent.getAction().equals("android.hardware.usb.action.USB_DEVICE_DETACHED") && !UsbScanner.m12543d() && UsbScanner.f11236b != null && UsbScanner.f11237c) {
                boolean unused = UsbScanner.f11237c = false;
                UsbScanner.f11236b.mo11854a(UsbScanner.f11237c);
            }
            if (intent.getAction().equals("ACTION_USB_PERMISSION")) {
                intent.getBooleanExtra("permission", false);
            }
        }
    }

    /* renamed from: d */
    public static boolean m12543d() {
        InterfaceC3382a0 interfaceC3382a0;
        Context context = f11235a;
        boolean z5 = false;
        if (context == null) {
            return false;
        }
        UsbManager usbManager = (UsbManager) context.getSystemService("usb");
        if (usbManager == null && f11236b != null && !f11237c) {
            return false;
        }
        HashMap<String, UsbDevice> deviceList = usbManager.getDeviceList();
        if ((deviceList == null || deviceList.size() == 0) && f11236b != null && !f11237c) {
            return false;
        }
        for (UsbDevice usbDevice : deviceList.values()) {
            Log.d("_TAG", "找到设备 getVendorId:  " + usbDevice.getVendorId() + "getProductId: " + usbDevice.getProductId());
            if (usbDevice.getVendorId() == 259 && (usbDevice.getProductId() == 24594 || usbDevice.getProductId() == 24673)) {
                z5 = true;
            }
        }
        if (z5 && (interfaceC3382a0 = f11236b) != null && !f11237c) {
            f11237c = true;
            interfaceC3382a0.mo11854a(true);
        }
        USBReceiver uSBReceiver = new USBReceiver();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.hardware.usb.action.USB_DEVICE_ATTACHED");
        intentFilter.addAction("android.hardware.usb.action.USB_DEVICE_DETACHED");
        intentFilter.addAction("ACTION_USB_PERMISSION");
        f11235a.registerReceiver(uSBReceiver, intentFilter);
        return z5;
    }

    /* renamed from: e */
    public static void m12544e(InterfaceC3382a0 interfaceC3382a0) {
        f11235a = C3323a.m16681l().m16695k();
        f11236b = interfaceC3382a0;
    }
}
