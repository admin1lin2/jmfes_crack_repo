package androidx.emoji2.text;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import p008b0.C1332b;

/* renamed from: androidx.emoji2.text.l */
/* loaded from: classes.dex */
class C0859l {

    /* renamed from: androidx.emoji2.text.l$a */
    private static class a implements c {

        /* renamed from: a */
        private final ByteBuffer f3732a;

        a(ByteBuffer byteBuffer) {
            this.f3732a = byteBuffer;
            byteBuffer.order(ByteOrder.BIG_ENDIAN);
        }

        @Override // androidx.emoji2.text.C0859l.c
        /* renamed from: a */
        public void mo4500a(int i6) {
            ByteBuffer byteBuffer = this.f3732a;
            byteBuffer.position(byteBuffer.position() + i6);
        }

        @Override // androidx.emoji2.text.C0859l.c
        /* renamed from: b */
        public long mo4501b() {
            return C0859l.m4498c(this.f3732a.getInt());
        }

        @Override // androidx.emoji2.text.C0859l.c
        /* renamed from: c */
        public int mo4502c() {
            return this.f3732a.getInt();
        }

        @Override // androidx.emoji2.text.C0859l.c
        public long getPosition() {
            return this.f3732a.position();
        }

        @Override // androidx.emoji2.text.C0859l.c
        public int readUnsignedShort() {
            return C0859l.m4499d(this.f3732a.getShort());
        }
    }

    /* renamed from: androidx.emoji2.text.l$b */
    private static class b {

        /* renamed from: a */
        private final long f3733a;

        /* renamed from: b */
        private final long f3734b;

        b(long j6, long j7) {
            this.f3733a = j6;
            this.f3734b = j7;
        }

        /* renamed from: a */
        long m4503a() {
            return this.f3733a;
        }
    }

    /* renamed from: androidx.emoji2.text.l$c */
    private interface c {
        /* renamed from: a */
        void mo4500a(int i6);

        /* renamed from: b */
        long mo4501b();

        /* renamed from: c */
        int mo4502c();

        long getPosition();

        int readUnsignedShort();
    }

    /* renamed from: a */
    private static b m4496a(c cVar) {
        long j6;
        cVar.mo4500a(4);
        int readUnsignedShort = cVar.readUnsignedShort();
        if (readUnsignedShort > 100) {
            throw new IOException("Cannot read metadata.");
        }
        cVar.mo4500a(6);
        int i6 = 0;
        while (true) {
            if (i6 >= readUnsignedShort) {
                j6 = -1;
                break;
            }
            int mo4502c = cVar.mo4502c();
            cVar.mo4500a(4);
            j6 = cVar.mo4501b();
            cVar.mo4500a(4);
            if (1835365473 == mo4502c) {
                break;
            }
            i6++;
        }
        if (j6 != -1) {
            cVar.mo4500a((int) (j6 - cVar.getPosition()));
            cVar.mo4500a(12);
            long mo4501b = cVar.mo4501b();
            for (int i7 = 0; i7 < mo4501b; i7++) {
                int mo4502c2 = cVar.mo4502c();
                long mo4501b2 = cVar.mo4501b();
                long mo4501b3 = cVar.mo4501b();
                if (1164798569 == mo4502c2 || 1701669481 == mo4502c2) {
                    return new b(mo4501b2 + j6, mo4501b3);
                }
            }
        }
        throw new IOException("Cannot read metadata.");
    }

    /* renamed from: b */
    static C1332b m4497b(ByteBuffer byteBuffer) {
        ByteBuffer duplicate = byteBuffer.duplicate();
        duplicate.position((int) m4496a(new a(duplicate)).m4503a());
        return C1332b.m7437h(duplicate);
    }

    /* renamed from: c */
    static long m4498c(int i6) {
        return i6 & 4294967295L;
    }

    /* renamed from: d */
    static int m4499d(short s5) {
        return s5 & 65535;
    }
}
