package p008b0;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* renamed from: b0.b */
/* loaded from: classes.dex */
public final class C1332b extends C1333c {
    /* renamed from: h */
    public static C1332b m7437h(ByteBuffer byteBuffer) {
        return m7438i(byteBuffer, new C1332b());
    }

    /* renamed from: i */
    public static C1332b m7438i(ByteBuffer byteBuffer, C1332b c1332b) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return c1332b.m7439f(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }

    /* renamed from: f */
    public C1332b m7439f(int i6, ByteBuffer byteBuffer) {
        m7440g(i6, byteBuffer);
        return this;
    }

    /* renamed from: g */
    public void m7440g(int i6, ByteBuffer byteBuffer) {
        m7446c(i6, byteBuffer);
    }

    /* renamed from: j */
    public C1331a m7441j(C1331a c1331a, int i6) {
        int m7445b = m7445b(6);
        if (m7445b != 0) {
            return c1331a.m7428f(m7444a(m7447d(m7445b) + (i6 * 4)), this.f6027b);
        }
        return null;
    }

    /* renamed from: k */
    public int m7442k() {
        int m7445b = m7445b(6);
        if (m7445b != 0) {
            return m7448e(m7445b);
        }
        return 0;
    }

    /* renamed from: l */
    public int m7443l() {
        int m7445b = m7445b(4);
        if (m7445b != 0) {
            return this.f6027b.getInt(m7445b + this.f6026a);
        }
        return 0;
    }
}
