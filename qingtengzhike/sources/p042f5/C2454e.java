package p042f5;

import android.util.Log;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.collections.C2644a0;
import kotlin.jvm.internal.C2706h;
import kotlin.text.C2751u;
import kotlin.text.StringsKt__StringsKt;
import okhttp3.C3116x;
import p006a5.C0027e;
import p028d5.C2391b;

/* renamed from: f5.e */
/* loaded from: classes.dex */
public final class C2454e {

    /* renamed from: a */
    public static final C2454e f11833a = new C2454e();

    /* renamed from: b */
    private static final CopyOnWriteArraySet<Logger> f11834b = new CopyOnWriteArraySet<>();

    /* renamed from: c */
    private static final Map<String, String> f11835c;

    static {
        Map<String, String> m13986i;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Package r22 = C3116x.class.getPackage();
        String name = r22 != null ? r22.getName() : null;
        if (name != null) {
            linkedHashMap.put(name, "OkHttp");
        }
        String name2 = C3116x.class.getName();
        C2706h.m14204e(name2, "OkHttpClient::class.java.name");
        linkedHashMap.put(name2, "okhttp.OkHttpClient");
        String name3 = C2391b.class.getName();
        C2706h.m14204e(name3, "Http2::class.java.name");
        linkedHashMap.put(name3, "okhttp.Http2");
        String name4 = C0027e.class.getName();
        C2706h.m14204e(name4, "TaskRunner::class.java.name");
        linkedHashMap.put(name4, "okhttp.TaskRunner");
        linkedHashMap.put("okhttp3.mockwebserver.MockWebServer", "okhttp.MockWebServer");
        m13986i = C2644a0.m13986i(linkedHashMap);
        f11835c = m13986i;
    }

    private C2454e() {
    }

    /* renamed from: c */
    private final void m13287c(String str, String str2) {
        Logger logger = Logger.getLogger(str);
        if (f11834b.add(logger)) {
            logger.setUseParentHandlers(false);
            logger.setLevel(Log.isLoggable(str2, 3) ? Level.FINE : Log.isLoggable(str2, 4) ? Level.INFO : Level.WARNING);
            logger.addHandler(C2455f.f11836a);
        }
    }

    /* renamed from: d */
    private final String m13288d(String str) {
        String m14447D0;
        String str2 = f11835c.get(str);
        if (str2 != null) {
            return str2;
        }
        m14447D0 = C2751u.m14447D0(str, 23);
        return m14447D0;
    }

    /* renamed from: a */
    public final void m13289a(String loggerName, int i6, String message, Throwable th) {
        int min;
        C2706h.m14205f(loggerName, "loggerName");
        C2706h.m14205f(message, "message");
        String m13288d = m13288d(loggerName);
        if (Log.isLoggable(m13288d, i6)) {
            if (th != null) {
                message = message + '\n' + Log.getStackTraceString(th);
            }
            int length = message.length();
            int i7 = 0;
            while (i7 < length) {
                int m14332R = StringsKt__StringsKt.m14332R(message, '\n', i7, false, 4, null);
                if (m14332R == -1) {
                    m14332R = length;
                }
                while (true) {
                    min = Math.min(m14332R, i7 + 4000);
                    String substring = message.substring(i7, min);
                    C2706h.m14204e(substring, "this as java.lang.String…ing(startIndex, endIndex)");
                    Log.println(i6, m13288d, substring);
                    if (min >= m14332R) {
                        break;
                    } else {
                        i7 = min;
                    }
                }
                i7 = min + 1;
            }
        }
    }

    /* renamed from: b */
    public final void m13290b() {
        for (Map.Entry<String, String> entry : f11835c.entrySet()) {
            m13287c(entry.getKey(), entry.getValue());
        }
    }
}
