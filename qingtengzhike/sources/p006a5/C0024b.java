package p006a5;

import java.util.Arrays;
import java.util.logging.Logger;
import kotlin.jvm.internal.C2706h;
import kotlin.jvm.internal.C2710l;

/* renamed from: a5.b */
/* loaded from: classes.dex */
public final class C0024b {
    /* renamed from: b */
    public static final String m145b(long j6) {
        StringBuilder sb;
        long j7;
        long j8;
        long j9;
        if (j6 > -999500000) {
            if (j6 > -999500) {
                if (j6 <= 0) {
                    sb = new StringBuilder();
                    j9 = j6 - 500;
                } else if (j6 < 999500) {
                    sb = new StringBuilder();
                    j9 = j6 + 500;
                } else if (j6 < 999500000) {
                    sb = new StringBuilder();
                    j8 = j6 + 500000;
                } else {
                    sb = new StringBuilder();
                    j7 = j6 + 500000000;
                }
                sb.append(j9 / 1000);
                sb.append(" µs");
                String sb2 = sb.toString();
                C2710l c2710l = C2710l.f12456a;
                String format = String.format("%6s", Arrays.copyOf(new Object[]{sb2}, 1));
                C2706h.m14204e(format, "format(format, *args)");
                return format;
            }
            sb = new StringBuilder();
            j8 = j6 - 500000;
            sb.append(j8 / 1000000);
            sb.append(" ms");
            String sb22 = sb.toString();
            C2710l c2710l2 = C2710l.f12456a;
            String format2 = String.format("%6s", Arrays.copyOf(new Object[]{sb22}, 1));
            C2706h.m14204e(format2, "format(format, *args)");
            return format2;
        }
        sb = new StringBuilder();
        j7 = j6 - 500000000;
        sb.append(j7 / 1000000000);
        sb.append(" s ");
        String sb222 = sb.toString();
        C2710l c2710l22 = C2710l.f12456a;
        String format22 = String.format("%6s", Arrays.copyOf(new Object[]{sb222}, 1));
        C2706h.m14204e(format22, "format(format, *args)");
        return format22;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static final void m146c(AbstractC0023a abstractC0023a, C0026d c0026d, String str) {
        Logger m174a = C0027e.f164h.m174a();
        StringBuilder sb = new StringBuilder();
        sb.append(c0026d.m153f());
        sb.append(' ');
        C2710l c2710l = C2710l.f12456a;
        String format = String.format("%-22s", Arrays.copyOf(new Object[]{str}, 1));
        C2706h.m14204e(format, "format(format, *args)");
        sb.append(format);
        sb.append(": ");
        sb.append(abstractC0023a.m138b());
        m174a.fine(sb.toString());
    }
}
