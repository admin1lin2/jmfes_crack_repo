package p063i5;

import java.util.List;
import java.util.RandomAccess;
import kotlin.collections.AbstractC2643a;
import kotlin.jvm.internal.C2704f;
import okio.ByteString;

/* renamed from: i5.o */
/* loaded from: classes.dex */
public final class C2569o extends AbstractC2643a<ByteString> implements RandomAccess {

    /* renamed from: g */
    public static final a f12166g = new a(null);

    /* renamed from: c */
    private final ByteString[] f12167c;

    /* renamed from: f */
    private final int[] f12168f;

    /* renamed from: i5.o$a */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(C2704f c2704f) {
            this();
        }

        /* renamed from: a */
        private final void m13740a(long j6, C2557c c2557c, int i6, List<? extends ByteString> list, int i7, int i8, List<Integer> list2) {
            int i9;
            int i10;
            int i11;
            int i12;
            C2557c c2557c2;
            int i13 = i6;
            if (!(i7 < i8)) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            for (int i14 = i7; i14 < i8; i14++) {
                if (!(list.get(i14).size() >= i13)) {
                    throw new IllegalArgumentException("Failed requirement.".toString());
                }
            }
            ByteString byteString = list.get(i7);
            ByteString byteString2 = list.get(i8 - 1);
            if (i13 == byteString.size()) {
                int intValue = list2.get(i7).intValue();
                int i15 = i7 + 1;
                ByteString byteString3 = list.get(i15);
                i9 = i15;
                i10 = intValue;
                byteString = byteString3;
            } else {
                i9 = i7;
                i10 = -1;
            }
            if (byteString.getByte(i13) == byteString2.getByte(i13)) {
                int min = Math.min(byteString.size(), byteString2.size());
                int i16 = 0;
                for (int i17 = i13; i17 < min && byteString.getByte(i17) == byteString2.getByte(i17); i17++) {
                    i16++;
                }
                long m13742c = j6 + m13742c(c2557c) + 2 + i16 + 1;
                c2557c.writeInt(-i16);
                c2557c.writeInt(i10);
                int i18 = i13 + i16;
                while (i13 < i18) {
                    c2557c.writeInt(byteString.getByte(i13) & 255);
                    i13++;
                }
                if (i9 + 1 == i8) {
                    if (!(i18 == list.get(i9).size())) {
                        throw new IllegalStateException("Check failed.".toString());
                    }
                    c2557c.writeInt(list2.get(i9).intValue());
                    return;
                } else {
                    C2557c c2557c3 = new C2557c();
                    c2557c.writeInt(((int) (m13742c(c2557c3) + m13742c)) * (-1));
                    m13740a(m13742c, c2557c3, i18, list, i9, i8, list2);
                    c2557c.m13672Q(c2557c3);
                    return;
                }
            }
            int i19 = 1;
            for (int i20 = i9 + 1; i20 < i8; i20++) {
                if (list.get(i20 - 1).getByte(i13) != list.get(i20).getByte(i13)) {
                    i19++;
                }
            }
            long m13742c2 = j6 + m13742c(c2557c) + 2 + (i19 * 2);
            c2557c.writeInt(i19);
            c2557c.writeInt(i10);
            for (int i21 = i9; i21 < i8; i21++) {
                byte b6 = list.get(i21).getByte(i13);
                if (i21 == i9 || b6 != list.get(i21 - 1).getByte(i13)) {
                    c2557c.writeInt(b6 & 255);
                }
            }
            C2557c c2557c4 = new C2557c();
            while (i9 < i8) {
                byte b7 = list.get(i9).getByte(i13);
                int i22 = i9 + 1;
                int i23 = i22;
                while (true) {
                    if (i23 >= i8) {
                        i11 = i8;
                        break;
                    } else {
                        if (b7 != list.get(i23).getByte(i13)) {
                            i11 = i23;
                            break;
                        }
                        i23++;
                    }
                }
                if (i22 == i11 && i13 + 1 == list.get(i9).size()) {
                    c2557c.writeInt(list2.get(i9).intValue());
                    i12 = i11;
                    c2557c2 = c2557c4;
                } else {
                    c2557c.writeInt(((int) (m13742c2 + m13742c(c2557c4))) * (-1));
                    i12 = i11;
                    c2557c2 = c2557c4;
                    m13740a(m13742c2, c2557c4, i13 + 1, list, i9, i11, list2);
                }
                c2557c4 = c2557c2;
                i9 = i12;
            }
            c2557c.m13672Q(c2557c4);
        }

        /* renamed from: b */
        static /* synthetic */ void m13741b(a aVar, long j6, C2557c c2557c, int i6, List list, int i7, int i8, List list2, int i9, Object obj) {
            aVar.m13740a((i9 & 1) != 0 ? 0L : j6, c2557c, (i9 & 4) != 0 ? 0 : i6, list, (i9 & 16) != 0 ? 0 : i7, (i9 & 32) != 0 ? list.size() : i8, list2);
        }

        /* renamed from: c */
        private final long m13742c(C2557c c2557c) {
            return c2557c.size() / 4;
        }

        /* JADX WARN: Code restructure failed: missing block: B:46:0x00e9, code lost:
        
            continue;
         */
        /* renamed from: d */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final p063i5.C2569o m13743d(okio.ByteString... r17) {
            /*
                Method dump skipped, instructions count: 320
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: p063i5.C2569o.a.m13743d(okio.ByteString[]):i5.o");
        }
    }

    private C2569o(ByteString[] byteStringArr, int[] iArr) {
        this.f12167c = byteStringArr;
        this.f12168f = iArr;
    }

    public /* synthetic */ C2569o(ByteString[] byteStringArr, int[] iArr, C2704f c2704f) {
        this(byteStringArr, iArr);
    }

    /* renamed from: a */
    public /* bridge */ boolean m13734a(ByteString byteString) {
        return super.contains(byteString);
    }

    @Override // kotlin.collections.AbstractC2643a, java.util.List
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public ByteString get(int i6) {
        return this.f12167c[i6];
    }

    /* renamed from: c */
    public final ByteString[] m13736c() {
        return this.f12167c;
    }

    @Override // kotlin.collections.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof ByteString) {
            return m13734a((ByteString) obj);
        }
        return false;
    }

    /* renamed from: d */
    public final int[] m13737d() {
        return this.f12168f;
    }

    /* renamed from: e */
    public /* bridge */ int m13738e(ByteString byteString) {
        return super.indexOf(byteString);
    }

    /* renamed from: f */
    public /* bridge */ int m13739f(ByteString byteString) {
        return super.lastIndexOf(byteString);
    }

    @Override // kotlin.collections.AbstractC2643a, kotlin.collections.AbstractCollection
    public int getSize() {
        return this.f12167c.length;
    }

    @Override // kotlin.collections.AbstractC2643a, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof ByteString) {
            return m13738e((ByteString) obj);
        }
        return -1;
    }

    @Override // kotlin.collections.AbstractC2643a, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof ByteString) {
            return m13739f((ByteString) obj);
        }
        return -1;
    }
}
