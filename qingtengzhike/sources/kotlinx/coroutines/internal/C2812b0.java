package kotlinx.coroutines.internal;

/* renamed from: kotlinx.coroutines.internal.b0 */
/* loaded from: classes.dex */
final /* synthetic */ class C2812b0 {

    /* renamed from: a */
    private static final int f12609a = Runtime.getRuntime().availableProcessors();

    /* renamed from: a */
    public static final int m14629a() {
        return f12609a;
    }

    /* renamed from: b */
    public static final String m14630b(String str) {
        try {
            return System.getProperty(str);
        } catch (SecurityException unused) {
            return null;
        }
    }
}
