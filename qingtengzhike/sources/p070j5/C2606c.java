package p070j5;

import kotlin.jvm.internal.C2706h;
import okio.SegmentedByteString;

/* renamed from: j5.c */
/* loaded from: classes.dex */
public final class C2606c {
    /* renamed from: a */
    public static final int m13816a(int[] iArr, int i6, int i7, int i8) {
        C2706h.m14205f(iArr, "<this>");
        int i9 = i8 - 1;
        while (i7 <= i9) {
            int i10 = (i7 + i9) >>> 1;
            int i11 = iArr[i10];
            if (i11 < i6) {
                i7 = i10 + 1;
            } else {
                if (i11 <= i6) {
                    return i10;
                }
                i9 = i10 - 1;
            }
        }
        return (-i7) - 1;
    }

    /* renamed from: b */
    public static final int m13817b(SegmentedByteString segmentedByteString, int i6) {
        C2706h.m14205f(segmentedByteString, "<this>");
        int m13816a = m13816a(segmentedByteString.getDirectory$okio(), i6 + 1, 0, segmentedByteString.getSegments$okio().length);
        return m13816a >= 0 ? m13816a : ~m13816a;
    }
}
