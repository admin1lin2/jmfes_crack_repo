package p161y;

import android.graphics.Rect;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/* renamed from: y.b */
/* loaded from: classes.dex */
class C3481b {

    /* renamed from: y.b$a */
    public interface a<T> {
        /* renamed from: a */
        void mo17207a(T t5, Rect rect);
    }

    /* renamed from: y.b$b */
    public interface b<T, V> {
        /* renamed from: a */
        V mo17209a(T t5, int i6);

        /* renamed from: b */
        int mo17210b(T t5);
    }

    /* renamed from: y.b$c */
    private static class c<T> implements Comparator<T> {

        /* renamed from: a */
        private final Rect f14496a = new Rect();

        /* renamed from: b */
        private final Rect f14497b = new Rect();

        /* renamed from: c */
        private final boolean f14498c;

        /* renamed from: d */
        private final a<T> f14499d;

        c(boolean z5, a<T> aVar) {
            this.f14498c = z5;
            this.f14499d = aVar;
        }

        @Override // java.util.Comparator
        public int compare(T t5, T t6) {
            Rect rect = this.f14496a;
            Rect rect2 = this.f14497b;
            this.f14499d.mo17207a(t5, rect);
            this.f14499d.mo17207a(t6, rect2);
            int i6 = rect.top;
            int i7 = rect2.top;
            if (i6 < i7) {
                return -1;
            }
            if (i6 > i7) {
                return 1;
            }
            int i8 = rect.left;
            int i9 = rect2.left;
            if (i8 < i9) {
                return this.f14498c ? 1 : -1;
            }
            if (i8 > i9) {
                return this.f14498c ? -1 : 1;
            }
            int i10 = rect.bottom;
            int i11 = rect2.bottom;
            if (i10 < i11) {
                return -1;
            }
            if (i10 > i11) {
                return 1;
            }
            int i12 = rect.right;
            int i13 = rect2.right;
            if (i12 < i13) {
                return this.f14498c ? 1 : -1;
            }
            if (i12 > i13) {
                return this.f14498c ? -1 : 1;
            }
            return 0;
        }
    }

    /* renamed from: a */
    private static boolean m17213a(int i6, Rect rect, Rect rect2, Rect rect3) {
        boolean m17214b = m17214b(i6, rect, rect2);
        if (m17214b(i6, rect, rect3) || !m17214b) {
            return false;
        }
        return !m17222j(i6, rect, rect3) || i6 == 17 || i6 == 66 || m17223k(i6, rect, rect2) < m17225m(i6, rect, rect3);
    }

    /* renamed from: b */
    private static boolean m17214b(int i6, Rect rect, Rect rect2) {
        if (i6 != 17) {
            if (i6 != 33) {
                if (i6 != 66) {
                    if (i6 != 130) {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                }
            }
            return rect2.right >= rect.left && rect2.left <= rect.right;
        }
        return rect2.bottom >= rect.top && rect2.top <= rect.bottom;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004d  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static <L, T> T m17215c(L r7, p161y.C3481b.b<L, T> r8, p161y.C3481b.a<T> r9, T r10, android.graphics.Rect r11, int r12) {
        /*
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>(r11)
            r1 = 17
            r2 = 0
            if (r12 == r1) goto L38
            r1 = 33
            if (r12 == r1) goto L2e
            r1 = 66
            if (r12 == r1) goto L26
            r1 = 130(0x82, float:1.82E-43)
            if (r12 != r1) goto L1e
            int r1 = r11.height()
            int r1 = r1 + 1
            int r1 = -r1
            goto L34
        L1e:
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.String r8 = "direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}."
            r7.<init>(r8)
            throw r7
        L26:
            int r1 = r11.width()
            int r1 = r1 + 1
            int r1 = -r1
            goto L3e
        L2e:
            int r1 = r11.height()
            int r1 = r1 + 1
        L34:
            r0.offset(r2, r1)
            goto L41
        L38:
            int r1 = r11.width()
            int r1 = r1 + 1
        L3e:
            r0.offset(r1, r2)
        L41:
            int r1 = r8.mo17210b(r7)
            android.graphics.Rect r3 = new android.graphics.Rect
            r3.<init>()
            r4 = 0
        L4b:
            if (r2 >= r1) goto L64
            java.lang.Object r5 = r8.mo17209a(r7, r2)
            if (r5 != r10) goto L54
            goto L61
        L54:
            r9.mo17207a(r5, r3)
            boolean r6 = m17220h(r12, r11, r3, r0)
            if (r6 == 0) goto L61
            r0.set(r3)
            r4 = r5
        L61:
            int r2 = r2 + 1
            goto L4b
        L64:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: p161y.C3481b.m17215c(java.lang.Object, y.b$b, y.b$a, java.lang.Object, android.graphics.Rect, int):java.lang.Object");
    }

    /* renamed from: d */
    public static <L, T> T m17216d(L l6, b<L, T> bVar, a<T> aVar, T t5, int i6, boolean z5, boolean z6) {
        int mo17210b = bVar.mo17210b(l6);
        ArrayList arrayList = new ArrayList(mo17210b);
        for (int i7 = 0; i7 < mo17210b; i7++) {
            arrayList.add(bVar.mo17209a(l6, i7));
        }
        Collections.sort(arrayList, new c(z5, aVar));
        if (i6 == 1) {
            return (T) m17218f(t5, arrayList, z6);
        }
        if (i6 == 2) {
            return (T) m17217e(t5, arrayList, z6);
        }
        throw new IllegalArgumentException("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD}.");
    }

    /* renamed from: e */
    private static <T> T m17217e(T t5, ArrayList<T> arrayList, boolean z5) {
        int size = arrayList.size();
        int lastIndexOf = (t5 == null ? -1 : arrayList.lastIndexOf(t5)) + 1;
        if (lastIndexOf < size) {
            return arrayList.get(lastIndexOf);
        }
        if (!z5 || size <= 0) {
            return null;
        }
        return arrayList.get(0);
    }

    /* renamed from: f */
    private static <T> T m17218f(T t5, ArrayList<T> arrayList, boolean z5) {
        int size = arrayList.size();
        int indexOf = (t5 == null ? size : arrayList.indexOf(t5)) - 1;
        if (indexOf >= 0) {
            return arrayList.get(indexOf);
        }
        if (!z5 || size <= 0) {
            return null;
        }
        return arrayList.get(size - 1);
    }

    /* renamed from: g */
    private static int m17219g(int i6, int i7) {
        return (i6 * 13 * i6) + (i7 * i7);
    }

    /* renamed from: h */
    private static boolean m17220h(int i6, Rect rect, Rect rect2, Rect rect3) {
        if (!m17221i(rect, rect2, i6)) {
            return false;
        }
        if (m17221i(rect, rect3, i6) && !m17213a(i6, rect, rect2, rect3)) {
            return !m17213a(i6, rect, rect3, rect2) && m17219g(m17223k(i6, rect, rect2), m17227o(i6, rect, rect2)) < m17219g(m17223k(i6, rect, rect3), m17227o(i6, rect, rect3));
        }
        return true;
    }

    /* renamed from: i */
    private static boolean m17221i(Rect rect, Rect rect2, int i6) {
        if (i6 == 17) {
            int i7 = rect.right;
            int i8 = rect2.right;
            return (i7 > i8 || rect.left >= i8) && rect.left > rect2.left;
        }
        if (i6 == 33) {
            int i9 = rect.bottom;
            int i10 = rect2.bottom;
            return (i9 > i10 || rect.top >= i10) && rect.top > rect2.top;
        }
        if (i6 == 66) {
            int i11 = rect.left;
            int i12 = rect2.left;
            return (i11 < i12 || rect.right <= i12) && rect.right < rect2.right;
        }
        if (i6 != 130) {
            throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
        }
        int i13 = rect.top;
        int i14 = rect2.top;
        return (i13 < i14 || rect.bottom <= i14) && rect.bottom < rect2.bottom;
    }

    /* renamed from: j */
    private static boolean m17222j(int i6, Rect rect, Rect rect2) {
        if (i6 == 17) {
            return rect.left >= rect2.right;
        }
        if (i6 == 33) {
            return rect.top >= rect2.bottom;
        }
        if (i6 == 66) {
            return rect.right <= rect2.left;
        }
        if (i6 == 130) {
            return rect.bottom <= rect2.top;
        }
        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
    }

    /* renamed from: k */
    private static int m17223k(int i6, Rect rect, Rect rect2) {
        return Math.max(0, m17224l(i6, rect, rect2));
    }

    /* renamed from: l */
    private static int m17224l(int i6, Rect rect, Rect rect2) {
        int i7;
        int i8;
        if (i6 == 17) {
            i7 = rect.left;
            i8 = rect2.right;
        } else if (i6 == 33) {
            i7 = rect.top;
            i8 = rect2.bottom;
        } else if (i6 == 66) {
            i7 = rect2.left;
            i8 = rect.right;
        } else {
            if (i6 != 130) {
                throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            }
            i7 = rect2.top;
            i8 = rect.bottom;
        }
        return i7 - i8;
    }

    /* renamed from: m */
    private static int m17225m(int i6, Rect rect, Rect rect2) {
        return Math.max(1, m17226n(i6, rect, rect2));
    }

    /* renamed from: n */
    private static int m17226n(int i6, Rect rect, Rect rect2) {
        int i7;
        int i8;
        if (i6 == 17) {
            i7 = rect.left;
            i8 = rect2.left;
        } else if (i6 == 33) {
            i7 = rect.top;
            i8 = rect2.top;
        } else if (i6 == 66) {
            i7 = rect2.right;
            i8 = rect.right;
        } else {
            if (i6 != 130) {
                throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            }
            i7 = rect2.bottom;
            i8 = rect.bottom;
        }
        return i7 - i8;
    }

    /* renamed from: o */
    private static int m17227o(int i6, Rect rect, Rect rect2) {
        int height;
        int i7;
        int height2;
        if (i6 != 17) {
            if (i6 != 33) {
                if (i6 != 66) {
                    if (i6 != 130) {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                }
            }
            height = rect.left + (rect.width() / 2);
            i7 = rect2.left;
            height2 = rect2.width();
            return Math.abs(height - (i7 + (height2 / 2)));
        }
        height = rect.top + (rect.height() / 2);
        i7 = rect2.top;
        height2 = rect2.height();
        return Math.abs(height - (i7 + (height2 / 2)));
    }
}
