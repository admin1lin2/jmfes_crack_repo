package p008b0;

import java.nio.ByteBuffer;

/* renamed from: b0.a */
/* loaded from: classes.dex */
public final class C1331a extends C1333c {
    /* renamed from: f */
    public C1331a m7428f(int i6, ByteBuffer byteBuffer) {
        m7429g(i6, byteBuffer);
        return this;
    }

    /* renamed from: g */
    public void m7429g(int i6, ByteBuffer byteBuffer) {
        m7446c(i6, byteBuffer);
    }

    /* renamed from: h */
    public int m7430h(int i6) {
        int m7445b = m7445b(16);
        if (m7445b != 0) {
            return this.f6027b.getInt(m7447d(m7445b) + (i6 * 4));
        }
        return 0;
    }

    /* renamed from: i */
    public int m7431i() {
        int m7445b = m7445b(16);
        if (m7445b != 0) {
            return m7448e(m7445b);
        }
        return 0;
    }

    /* renamed from: j */
    public boolean m7432j() {
        int m7445b = m7445b(6);
        return (m7445b == 0 || this.f6027b.get(m7445b + this.f6026a) == 0) ? false : true;
    }

    /* renamed from: k */
    public short m7433k() {
        int m7445b = m7445b(14);
        if (m7445b != 0) {
            return this.f6027b.getShort(m7445b + this.f6026a);
        }
        return (short) 0;
    }

    /* renamed from: l */
    public int m7434l() {
        int m7445b = m7445b(4);
        if (m7445b != 0) {
            return this.f6027b.getInt(m7445b + this.f6026a);
        }
        return 0;
    }

    /* renamed from: m */
    public short m7435m() {
        int m7445b = m7445b(8);
        if (m7445b != 0) {
            return this.f6027b.getShort(m7445b + this.f6026a);
        }
        return (short) 0;
    }

    /* renamed from: n */
    public short m7436n() {
        int m7445b = m7445b(12);
        if (m7445b != 0) {
            return this.f6027b.getShort(m7445b + this.f6026a);
        }
        return (short) 0;
    }
}
