package com.jmfes.digitalpen;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.wifi.WifiConfiguration;
import android.net.wifi.WifiManager;
import android.net.wifi.WifiNetworkSuggestion;
import android.os.Build;
import android.util.Log;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class ConnectWifiUtils {

    /* renamed from: d */
    private static final String f9663d = "ConnectWifiUtils";

    /* renamed from: a */
    private final ConnectivityManager f9664a;

    /* renamed from: b */
    private final WifiManager f9665b;

    /* renamed from: c */
    private final Context f9666c;

    public enum WifiCapability {
        WIFI_CIPHER_WEP,
        WIFI_CIPHER_WPA,
        WIFI_CIPHER_NO_PASS
    }

    /* renamed from: com.jmfes.digitalpen.ConnectWifiUtils$a */
    class C2005a extends BroadcastReceiver {
        C2005a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Log.d(ConnectWifiUtils.f9663d, "======onReceive: ==网络连接状态====");
            intent.getAction().equals("android.net.wifi.action.WIFI_NETWORK_SUGGESTION_POST_CONNECTION");
        }
    }

    public ConnectWifiUtils(Context context) {
        this.f9666c = context;
        this.f9665b = (WifiManager) context.getSystemService("wifi");
        this.f9664a = (ConnectivityManager) context.getSystemService("connectivity");
    }

    /* renamed from: b */
    private void m11614b(String str, String str2) {
        WifiConfiguration m11617g = m11617g(str);
        boolean enableNetwork = m11617g != null ? this.f9665b.enableNetwork(m11617g.networkId, true) : this.f9665b.enableNetwork(this.f9665b.addNetwork(m11616e(str, str2, WifiCapability.WIFI_CIPHER_WPA)), true);
        String str3 = f9663d;
        StringBuilder sb = new StringBuilder();
        sb.append("connectWifi: ");
        sb.append(enableNetwork ? "成功" : "失败");
        Log.d(str3, sb.toString());
    }

    @SuppressLint({"NewApi"})
    /* renamed from: c */
    private void m11615c(String str, String str2) {
        WifiNetworkSuggestion.Builder ssid;
        WifiNetworkSuggestion.Builder wpa2Passphrase;
        WifiNetworkSuggestion.Builder isAppInteractionRequired;
        WifiNetworkSuggestion build;
        int addNetworkSuggestions;
        ssid = new WifiNetworkSuggestion.Builder().setSsid(str);
        wpa2Passphrase = ssid.setWpa2Passphrase(str2);
        isAppInteractionRequired = wpa2Passphrase.setIsAppInteractionRequired(true);
        build = isAppInteractionRequired.build();
        ArrayList arrayList = new ArrayList();
        arrayList.add(build);
        addNetworkSuggestions = this.f9665b.addNetworkSuggestions(arrayList);
        if (addNetworkSuggestions != 0) {
            return;
        }
        Log.d(f9663d, "======onReceive: ==网络连接状态=111111111===");
        IntentFilter intentFilter = new IntentFilter("android.net.wifi.action.WIFI_NETWORK_SUGGESTION_POST_CONNECTION");
        this.f9666c.registerReceiver(new C2005a(), intentFilter);
    }

    /* renamed from: e */
    private WifiConfiguration m11616e(String str, String str2, WifiCapability wifiCapability) {
        WifiConfiguration wifiConfiguration = new WifiConfiguration();
        wifiConfiguration.allowedAuthAlgorithms.clear();
        wifiConfiguration.allowedGroupCiphers.clear();
        wifiConfiguration.allowedKeyManagement.clear();
        wifiConfiguration.allowedPairwiseCiphers.clear();
        wifiConfiguration.allowedProtocols.clear();
        wifiConfiguration.SSID = "\"" + str + "\"";
        WifiConfiguration m11617g = m11617g(str);
        if (m11617g != null) {
            this.f9665b.removeNetwork(m11617g.networkId);
            this.f9665b.saveConfiguration();
        }
        if (wifiCapability == WifiCapability.WIFI_CIPHER_NO_PASS) {
            wifiConfiguration.allowedKeyManagement.set(0);
        } else if (wifiCapability == WifiCapability.WIFI_CIPHER_WEP) {
            wifiConfiguration.hiddenSSID = true;
            wifiConfiguration.wepKeys[0] = "\"" + str2 + "\"";
            wifiConfiguration.allowedAuthAlgorithms.set(0);
            wifiConfiguration.allowedAuthAlgorithms.set(1);
            wifiConfiguration.allowedKeyManagement.set(0);
            wifiConfiguration.wepTxKeyIndex = 0;
        } else if (wifiCapability == WifiCapability.WIFI_CIPHER_WPA) {
            wifiConfiguration.preSharedKey = "\"" + str2 + "\"";
            wifiConfiguration.hiddenSSID = true;
            wifiConfiguration.allowedAuthAlgorithms.set(0);
            wifiConfiguration.allowedGroupCiphers.set(2);
            wifiConfiguration.allowedKeyManagement.set(1);
            wifiConfiguration.allowedPairwiseCiphers.set(1);
            wifiConfiguration.allowedGroupCiphers.set(3);
            wifiConfiguration.allowedPairwiseCiphers.set(2);
            wifiConfiguration.status = 2;
        }
        return wifiConfiguration;
    }

    @SuppressLint({"MissingPermission"})
    /* renamed from: g */
    private WifiConfiguration m11617g(String str) {
        for (WifiConfiguration wifiConfiguration : this.f9665b.getConfiguredNetworks()) {
            if (wifiConfiguration.SSID.equals("\"" + str + "\"")) {
                return wifiConfiguration;
            }
        }
        return null;
    }

    /* renamed from: d */
    public void m11618d(String str, String str2) {
        if (Build.VERSION.SDK_INT >= 29) {
            m11615c(str, str2);
        } else {
            m11614b(str, str2);
        }
    }

    /* renamed from: f */
    public String m11619f() {
        return this.f9665b.getConnectionInfo().getSSID().replace("\"", "");
    }

    /* renamed from: h */
    public void m11620h() {
        this.f9665b.setWifiEnabled(false);
        this.f9665b.setWifiEnabled(true);
    }
}
