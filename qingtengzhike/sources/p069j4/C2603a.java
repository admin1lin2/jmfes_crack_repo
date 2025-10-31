package p069j4;

import kotlin.jvm.internal.C2706h;
import p062i4.C2552a;

/* renamed from: j4.a */
/* loaded from: classes.dex */
public class C2603a extends C2552a {

    /* renamed from: j4.a$a */
    private static final class a {

        /* renamed from: a */
        public static final a f12238a = new a();

        /* renamed from: b */
        public static final Integer f12239b;

        /* JADX WARN: Removed duplicated region for block: B:7:0x0023  */
        static {
            /*
                j4.a$a r0 = new j4.a$a
                r0.<init>()
                p069j4.C2603a.a.f12238a = r0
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
                p069j4.C2603a.a.f12239b = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: p069j4.C2603a.a.<clinit>():void");
        }

        private a() {
        }
    }

    /* renamed from: c */
    private final boolean m13805c(int i6) {
        Integer num = a.f12239b;
        return num == null || num.intValue() >= i6;
    }

    @Override // p062i4.C2552a
    /* renamed from: a */
    public void mo13615a(Throwable cause, Throwable exception) {
        C2706h.m14205f(cause, "cause");
        C2706h.m14205f(exception, "exception");
        if (m13805c(19)) {
            cause.addSuppressed(exception);
        } else {
            super.mo13615a(cause, exception);
        }
    }
}
