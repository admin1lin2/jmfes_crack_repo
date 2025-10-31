package p008b0;

import java.nio.ByteBuffer;

/* renamed from: b0.c */
/* loaded from: classes.dex */
public class C1333c {

    /* renamed from: a */
    protected int f6026a;

    /* renamed from: b */
    protected ByteBuffer f6027b;

    /* renamed from: c */
    private int f6028c;

    /* renamed from: d */
    private int f6029d;

    /* renamed from: e */
    AbstractC1334d f6030e = AbstractC1334d.m7449a();

    /* renamed from: a */
    protected int m7444a(int i6) {
        return i6 + this.f6027b.getInt(i6);
    }

    /* renamed from: b */
    protected int m7445b(int i6) {
        if (i6 < this.f6029d) {
            return this.f6027b.getShort(this.f6028c + i6);
        }
        return 0;
    }

    /* renamed from: c */
    protected void m7446c(int i6, ByteBuffer byteBuffer) {
        short s5;
        this.f6027b = byteBuffer;
        if (byteBuffer != null) {
            this.f6026a = i6;
            int i7 = i6 - byteBuffer.getInt(i6);
            this.f6028c = i7;
            s5 = this.f6027b.getShort(i7);
        } else {
            s5 = 0;
            this.f6026a = 0;
            this.f6028c = 0;
        }
        this.f6029d = s5;
    }

    /* renamed from: d */
    protected int m7447d(int i6) {
        int i7 = i6 + this.f6026a;
        return i7 + this.f6027b.getInt(i7) + 4;
    }

    /* renamed from: e */
    protected int m7448e(int i6) {
        int i7 = i6 + this.f6026a;
        return this.f6027b.getInt(i7 + this.f6027b.getInt(i7));
    }
}
