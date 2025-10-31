package p169z1;

import android.text.TextUtils;
import java.util.Collection;

/* renamed from: z1.j */
/* loaded from: classes.dex */
public final class C3505j {
    /* renamed from: a */
    public static void m17334a(boolean z5, String str) {
        if (!z5) {
            throw new IllegalArgumentException(str);
        }
    }

    /* renamed from: b */
    public static String m17335b(String str) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("Must not be null or empty");
        }
        return str;
    }

    /* renamed from: c */
    public static <T extends Collection<Y>, Y> T m17336c(T t5) {
        if (t5.isEmpty()) {
            throw new IllegalArgumentException("Must not be empty.");
        }
        return t5;
    }

    /* renamed from: d */
    public static <T> T m17337d(T t5) {
        return (T) m17338e(t5, "Argument must not be null");
    }

    /* renamed from: e */
    public static <T> T m17338e(T t5, String str) {
        if (t5 != null) {
            return t5;
        }
        throw new NullPointerException(str);
    }
}
