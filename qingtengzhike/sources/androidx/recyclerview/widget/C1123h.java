package androidx.recyclerview.widget;

import androidx.recyclerview.widget.C1116a;
import java.util.List;

/* renamed from: androidx.recyclerview.widget.h */
/* loaded from: classes.dex */
class C1123h {

    /* renamed from: a */
    final a f5170a;

    /* renamed from: androidx.recyclerview.widget.h$a */
    interface a {
        /* renamed from: a */
        void mo6479a(C1116a.b bVar);

        /* renamed from: b */
        C1116a.b mo6480b(int i6, int i7, int i8, Object obj);
    }

    C1123h(a aVar) {
        this.f5170a = aVar;
    }

    /* renamed from: a */
    private int m6588a(List<C1116a.b> list) {
        boolean z5 = false;
        for (int size = list.size() - 1; size >= 0; size--) {
            if (list.get(size).f5042a != 8) {
                z5 = true;
            } else if (z5) {
                return size;
            }
        }
        return -1;
    }

    /* renamed from: c */
    private void m6589c(List<C1116a.b> list, int i6, C1116a.b bVar, int i7, C1116a.b bVar2) {
        int i8 = bVar.f5045d;
        int i9 = bVar2.f5043b;
        int i10 = i8 < i9 ? -1 : 0;
        int i11 = bVar.f5043b;
        if (i11 < i9) {
            i10++;
        }
        if (i9 <= i11) {
            bVar.f5043b = i11 + bVar2.f5045d;
        }
        int i12 = bVar2.f5043b;
        if (i12 <= i8) {
            bVar.f5045d = i8 + bVar2.f5045d;
        }
        bVar2.f5043b = i12 + i10;
        list.set(i6, bVar2);
        list.set(i7, bVar);
    }

    /* renamed from: d */
    private void m6590d(List<C1116a.b> list, int i6, int i7) {
        C1116a.b bVar = list.get(i6);
        C1116a.b bVar2 = list.get(i7);
        int i8 = bVar2.f5042a;
        if (i8 == 1) {
            m6589c(list, i6, bVar, i7, bVar2);
        } else if (i8 == 2) {
            m6592e(list, i6, bVar, i7, bVar2);
        } else {
            if (i8 != 4) {
                return;
            }
            m6593f(list, i6, bVar, i7, bVar2);
        }
    }

    /* renamed from: b */
    void m6591b(List<C1116a.b> list) {
        while (true) {
            int m6588a = m6588a(list);
            if (m6588a == -1) {
                return;
            } else {
                m6590d(list, m6588a, m6588a + 1);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x009d, code lost:
    
        if (r0 > r14.f5043b) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00c9, code lost:
    
        r12.f5045d = r0 - r14.f5045d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00c7, code lost:
    
        if (r0 >= r14.f5043b) goto L60;
     */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    void m6592e(java.util.List<androidx.recyclerview.widget.C1116a.b> r10, int r11, androidx.recyclerview.widget.C1116a.b r12, int r13, androidx.recyclerview.widget.C1116a.b r14) {
        /*
            Method dump skipped, instructions count: 228
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.C1123h.m6592e(java.util.List, int, androidx.recyclerview.widget.a$b, int, androidx.recyclerview.widget.a$b):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0027  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    void m6593f(java.util.List<androidx.recyclerview.widget.C1116a.b> r9, int r10, androidx.recyclerview.widget.C1116a.b r11, int r12, androidx.recyclerview.widget.C1116a.b r13) {
        /*
            r8 = this;
            int r0 = r11.f5045d
            int r1 = r13.f5043b
            r2 = 4
            r3 = 1
            r4 = 0
            if (r0 >= r1) goto Ld
            int r1 = r1 - r3
            r13.f5043b = r1
            goto L20
        Ld:
            int r5 = r13.f5045d
            int r1 = r1 + r5
            if (r0 >= r1) goto L20
            int r5 = r5 - r3
            r13.f5045d = r5
            androidx.recyclerview.widget.h$a r0 = r8.f5170a
            int r1 = r11.f5043b
            java.lang.Object r5 = r13.f5044c
            androidx.recyclerview.widget.a$b r0 = r0.mo6480b(r2, r1, r3, r5)
            goto L21
        L20:
            r0 = r4
        L21:
            int r1 = r11.f5043b
            int r5 = r13.f5043b
            if (r1 > r5) goto L2b
            int r5 = r5 + r3
            r13.f5043b = r5
            goto L41
        L2b:
            int r6 = r13.f5045d
            int r7 = r5 + r6
            if (r1 >= r7) goto L41
            int r5 = r5 + r6
            int r5 = r5 - r1
            androidx.recyclerview.widget.h$a r4 = r8.f5170a
            int r1 = r1 + r3
            java.lang.Object r3 = r13.f5044c
            androidx.recyclerview.widget.a$b r4 = r4.mo6480b(r2, r1, r5, r3)
            int r1 = r13.f5045d
            int r1 = r1 - r5
            r13.f5045d = r1
        L41:
            r9.set(r12, r11)
            int r11 = r13.f5045d
            if (r11 <= 0) goto L4c
            r9.set(r10, r13)
            goto L54
        L4c:
            r9.remove(r10)
            androidx.recyclerview.widget.h$a r11 = r8.f5170a
            r11.mo6479a(r13)
        L54:
            if (r0 == 0) goto L59
            r9.add(r10, r0)
        L59:
            if (r4 == 0) goto L5e
            r9.add(r10, r4)
        L5e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.C1123h.m6593f(java.util.List, int, androidx.recyclerview.widget.a$b, int, androidx.recyclerview.widget.a$b):void");
    }
}
