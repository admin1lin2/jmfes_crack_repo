package p084l5;

import android.util.Log;
import java.util.logging.Level;
import p077k5.InterfaceC2628f;

/* renamed from: l5.a */
/* loaded from: classes.dex */
public class C2942a implements InterfaceC2628f {

    /* renamed from: b */
    private static final boolean f12904b;

    /* renamed from: a */
    private final String f12905a;

    static {
        boolean z5;
        try {
            Class.forName("android.util.Log");
            z5 = true;
        } catch (ClassNotFoundException unused) {
            z5 = false;
        }
        f12904b = z5;
    }

    public C2942a(String str) {
        this.f12905a = str;
    }

    /* renamed from: c */
    public static boolean m15102c() {
        return f12904b;
    }

    /* renamed from: d */
    private int m15103d(Level level) {
        int intValue = level.intValue();
        if (intValue < 800) {
            return intValue < 500 ? 2 : 3;
        }
        if (intValue < 900) {
            return 4;
        }
        return intValue < 1000 ? 5 : 6;
    }

    @Override // p077k5.InterfaceC2628f
    /* renamed from: a */
    public void mo13947a(Level level, String str) {
        if (level != Level.OFF) {
            Log.println(m15103d(level), this.f12905a, str);
        }
    }

    @Override // p077k5.InterfaceC2628f
    /* renamed from: b */
    public void mo13948b(Level level, String str, Throwable th) {
        if (level != Level.OFF) {
            Log.println(m15103d(level), this.f12905a, str + "\n" + Log.getStackTraceString(th));
        }
    }
}
