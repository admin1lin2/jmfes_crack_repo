package p076k4;

import kotlin.random.Random;
import p069j4.C2603a;
import p118q4.C3285a;

/* renamed from: k4.a */
/* loaded from: classes.dex */
public class C2622a extends C2603a {

    /* renamed from: k4.a$a */
    private static final class a {

        /* renamed from: a */
        public static final a f12322a = new a();

        /* renamed from: b */
        public static final Integer f12323b;

        /* JADX WARN: Removed duplicated region for block: B:7:0x0023  */
        static {
            /*
                k4.a$a r0 = new k4.a$a
                r0.<init>()
                p076k4.C2622a.a.f12322a = r0
                r0 = 0
                java.lang.String r1 = "android.os.Build$VERSION"
                java.lang.Class r1 = java.lang.Class.forName(r1)     // Catch: java.lang.Throwable -> L1f
                java.lang.String r2 = "SDK_INT"
                java.lang.reflect.Field r1 = r1.getField(r2)     // Catch: java.lang.Throwable -> L1f
                java.lang.Object r1 = r1.get(r0)     // Catch: java.lang.Throwable -> L1f
                boolean r2 = r1 instanceof java.lang.Integer     // Catch: java.lang.Throwable -> L1f
                if (r2 == 0) goto L20
                java.lang.Integer r1 = (java.lang.Integer) r1     // Catch: java.lang.Throwable -> L1f
                goto L21
            L1f:
            L20:
                r1 = r0
            L21:
                if (r1 == 0) goto L2f
                int r2 = r1.intValue()
                if (r2 <= 0) goto L2b
                r2 = 1
                goto L2c
            L2b:
                r2 = 0
            L2c:
                if (r2 == 0) goto L2f
                r0 = r1
            L2f:
                p076k4.C2622a.a.f12323b = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: p076k4.C2622a.a.<clinit>():void");
        }

        private a() {
        }
    }

    /* renamed from: c */
    private final boolean m13923c(int i6) {
        Integer num = a.f12323b;
        return num == null || num.intValue() >= i6;
    }

    @Override // p062i4.C2552a
    /* renamed from: b */
    public Random mo13616b() {
        return m13923c(34) ? new C3285a() : super.mo13616b();
    }
}
