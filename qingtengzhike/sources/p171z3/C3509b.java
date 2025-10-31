package p171z3;

import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import com.tstudy.blepenlib.utils.C2340a;
import com.tstudy.blepenlib.utils.C2342c;
import com.tstudy.blepenlib.utils.C2346g;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;
import p129s3.C3323a;
import p141u3.InterfaceC3384c;
import p141u3.InterfaceC3385d;
import p147v3.C3435b;
import p147v3.C3436c;

/* renamed from: z3.b */
/* loaded from: classes.dex */
public class C3509b {

    /* renamed from: a */
    private static String f14571a = null;

    /* renamed from: b */
    private static ArrayList<SparseArray<String>> f14572b = null;

    /* renamed from: c */
    private static byte f14573c = 0;

    /* renamed from: d */
    private static int f14574d = 1912;

    /* renamed from: e */
    private static int f14575e = 250;

    /* renamed from: f */
    private static int f14576f = 15;

    /* renamed from: z3.b$a */
    class a implements Runnable {

        /* renamed from: c */
        final /* synthetic */ String f14577c;

        /* renamed from: f */
        final /* synthetic */ InterfaceC3384c f14578f;

        a(String str, InterfaceC3384c interfaceC3384c) {
            this.f14577c = str;
            this.f14578f = interfaceC3384c;
        }

        @Override // java.lang.Runnable
        public void run() {
            String str;
            String m17363b = C3508a.m17363b(this.f14577c);
            if (m17363b == null) {
                this.f14578f.mo11845a(400, null, "请检查手机网络状态");
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject(m17363b);
                String optString = jSONObject.optString("State");
                String optString2 = jSONObject.optString("NewFir");
                if (!TextUtils.equals(optString, "0")) {
                    this.f14578f.mo11845a(400, null, "请检查手机网络状态");
                    C2340a.m12545a("checked update: 请检查手机网络状态");
                    return;
                }
                if (TextUtils.equals(optString2, "0")) {
                    JSONObject jSONObject2 = new JSONObject(jSONObject.optString("Data"));
                    String unused = C3509b.f14571a = jSONObject2.optString("Site");
                    String optString3 = jSONObject2.optString("Version");
                    if (TextUtils.isEmpty(C3509b.f14571a)) {
                        return;
                    }
                    this.f14578f.mo11845a(1, C3509b.f14571a, "有最新版本发布，版本号:" + optString3);
                    str = "checked update: URL--->" + C3509b.f14571a;
                } else {
                    this.f14578f.mo11845a(0, null, "当前已经是最新版本");
                    str = "checked update: 当前已经是最新版本";
                }
                C2340a.m12545a(str);
            } catch (JSONException unused2) {
                this.f14578f.mo11845a(400, null, "请检查手机网络状态");
                C2340a.m12545a("checked update: 请检查手机网络状态");
            }
        }
    }

    /* renamed from: z3.b$b */
    class b implements Runnable {

        /* renamed from: c */
        final /* synthetic */ String f14579c;

        /* renamed from: f */
        final /* synthetic */ InterfaceC3385d f14580f;

        b(String str, InterfaceC3385d interfaceC3385d) {
            this.f14579c = str;
            this.f14580f = interfaceC3385d;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (TextUtils.isEmpty(this.f14579c)) {
                return;
            }
            byte[] m17362a = C3508a.m17362a(this.f14579c);
            if (m17362a != null && m17362a.length > 0) {
                byte unused = C3509b.f14573c = (byte) 0;
                C3509b.m17371h(m17362a);
                Log.d("Updater_tag", "download: bytes.length: " + m17362a.length);
            }
            this.f14580f.mo16822a(C3509b.f14572b);
        }
    }

    /* renamed from: f */
    public static void m17369f(String str, InterfaceC3384c interfaceC3384c) {
        C2340a.m12545a("check update: URL--->" + str);
        C2346g.m12573a().m12574a(new a(str, interfaceC3384c));
    }

    /* renamed from: g */
    public static void m17370g(String str, InterfaceC3385d interfaceC3385d) {
        Log.d("Updater_tag", "downloadAndUnzip: mDownloadUrl--->" + str);
        f14572b = new ArrayList<>();
        int m16697n = C3323a.m16681l().m16697n();
        if (m16697n > 23) {
            int i6 = f14575e;
            if (m16697n >= i6 + 8) {
                f14576f = i6;
            }
        }
        C2346g.m12573a().m12574a(new b(str, interfaceC3385d));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public static void m17371h(byte[] bArr) {
        byte[] m12559h = C2342c.m12559h(bArr, 0, 352);
        C2342c.m12556e(m12559h, true);
        byte[] m12559h2 = C2342c.m12559h(bArr, 351, (bArr.length - 352) + 1);
        byte[] m12559h3 = C2342c.m12559h(m12559h, 279, 73);
        m12559h3[0] = 5;
        m17373j(m12559h3);
        m17372i(m12559h2);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00eb A[SYNTHETIC] */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void m17372i(byte[] r16) {
        /*
            Method dump skipped, instructions count: 478
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p171z3.C3509b.m17372i(byte[]):void");
    }

    /* renamed from: j */
    private static void m17373j(byte[] bArr) {
        StringBuilder sb;
        String m12555d;
        int length = bArr.length;
        int i6 = f14576f;
        int i7 = length % i6;
        int i8 = length / i6;
        if (i7 != 0) {
            i8++;
        }
        SparseArray<String> sparseArray = new SparseArray<>();
        for (int i9 = 0; i9 < i8; i9++) {
            if (i9 == i8 - 1) {
                byte[] m12559h = C2342c.m12559h(bArr, f14576f * i9, i7);
                sb = new StringBuilder();
                sb.append("0242");
                sb.append(C2342c.m12554c(i7 + 1));
                byte b6 = f14573c;
                f14573c = (byte) (b6 + 1);
                sb.append(C2342c.m12554c(b6));
                m12555d = C2342c.m12555d(m12559h);
            } else {
                int i10 = f14576f;
                byte[] m12559h2 = C2342c.m12559h(bArr, i10 * i9, i10);
                sb = new StringBuilder();
                sb.append("0202");
                sb.append(Integer.toHexString(f14576f + 1));
                byte b7 = f14573c;
                f14573c = (byte) (b7 + 1);
                sb.append(C2342c.m12554c(b7));
                m12555d = C2342c.m12555d(m12559h2);
            }
            sb.append(m12555d);
            String sb2 = sb.toString();
            byte[] m12558g = C2342c.m12558g(sb2);
            String hexString = Long.toHexString(new C3436c(C3435b.f14376g).m17008a(m12558g, 0, m12558g.length));
            if (hexString.length() == 1) {
                hexString = 0 + hexString;
            }
            sparseArray.put(i9, sb2 + hexString);
        }
        f14572b.add(sparseArray);
    }

    /* renamed from: k */
    public static void m17374k(String str, String str2) {
    }
}
