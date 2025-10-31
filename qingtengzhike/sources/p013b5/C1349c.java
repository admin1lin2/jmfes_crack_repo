package p013b5;

import java.text.DateFormat;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import kotlin.jvm.internal.C2706h;
import p041f4.C2449h;
import p160x4.C3479d;

/* renamed from: b5.c */
/* loaded from: classes.dex */
public final class C1349c {

    /* renamed from: a */
    private static final a f6054a = new a();

    /* renamed from: b */
    private static final String[] f6055b;

    /* renamed from: c */
    private static final DateFormat[] f6056c;

    /* renamed from: b5.c$a */
    public static final class a extends ThreadLocal<DateFormat> {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public DateFormat initialValue() {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss 'GMT'", Locale.US);
            simpleDateFormat.setLenient(false);
            simpleDateFormat.setTimeZone(C3479d.f14478f);
            return simpleDateFormat;
        }
    }

    static {
        String[] strArr = {"EEE, dd MMM yyyy HH:mm:ss zzz", "EEEE, dd-MMM-yy HH:mm:ss zzz", "EEE MMM d HH:mm:ss yyyy", "EEE, dd-MMM-yyyy HH:mm:ss z", "EEE, dd-MMM-yyyy HH-mm-ss z", "EEE, dd MMM yy HH:mm:ss z", "EEE dd-MMM-yyyy HH:mm:ss z", "EEE dd MMM yyyy HH:mm:ss z", "EEE dd-MMM-yyyy HH-mm-ss z", "EEE dd-MMM-yy HH:mm:ss z", "EEE dd MMM yy HH:mm:ss z", "EEE,dd-MMM-yy HH:mm:ss z", "EEE,dd-MMM-yyyy HH:mm:ss z", "EEE, dd-MM-yyyy HH:mm:ss z", "EEE MMM d yyyy HH:mm:ss z"};
        f6055b = strArr;
        f6056c = new DateFormat[strArr.length];
    }

    /* renamed from: a */
    public static final Date m7476a(String str) {
        C2706h.m14205f(str, "<this>");
        if (str.length() == 0) {
            return null;
        }
        ParsePosition parsePosition = new ParsePosition(0);
        Date parse = f6054a.get().parse(str, parsePosition);
        if (parsePosition.getIndex() == str.length()) {
            return parse;
        }
        String[] strArr = f6055b;
        synchronized (strArr) {
            int length = strArr.length;
            for (int i6 = 0; i6 < length; i6++) {
                DateFormat[] dateFormatArr = f6056c;
                DateFormat dateFormat = dateFormatArr[i6];
                if (dateFormat == null) {
                    dateFormat = new SimpleDateFormat(f6055b[i6], Locale.US);
                    dateFormat.setTimeZone(C3479d.f14478f);
                    dateFormatArr[i6] = dateFormat;
                }
                parsePosition.setIndex(0);
                Date parse2 = dateFormat.parse(str, parsePosition);
                if (parsePosition.getIndex() != 0) {
                    return parse2;
                }
            }
            C2449h c2449h = C2449h.f11828a;
            return null;
        }
    }

    /* renamed from: b */
    public static final String m7477b(Date date) {
        C2706h.m14205f(date, "<this>");
        String format = f6054a.get().format(date);
        C2706h.m14204e(format, "STANDARD_DATE_FORMAT.get().format(this)");
        return format;
    }
}
