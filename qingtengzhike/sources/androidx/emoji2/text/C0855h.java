package androidx.emoji2.text;

import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.text.method.MetaKeyKeyListener;
import android.view.KeyEvent;
import android.view.inputmethod.InputConnection;
import androidx.emoji2.text.C0852e;
import androidx.emoji2.text.C0860m;
import java.util.Arrays;

/* renamed from: androidx.emoji2.text.h */
/* loaded from: classes.dex */
final class C0855h {

    /* renamed from: a */
    private final C0852e.i f3702a;

    /* renamed from: b */
    private final C0860m f3703b;

    /* renamed from: c */
    private C0852e.d f3704c;

    /* renamed from: d */
    private final boolean f3705d;

    /* renamed from: e */
    private final int[] f3706e;

    /* renamed from: androidx.emoji2.text.h$a */
    private static final class a {
        /* renamed from: a */
        static int m4475a(CharSequence charSequence, int i6, int i7) {
            int length = charSequence.length();
            if (i6 < 0 || length < i6 || i7 < 0) {
                return -1;
            }
            while (true) {
                boolean z5 = false;
                while (i7 != 0) {
                    i6--;
                    if (i6 < 0) {
                        return z5 ? -1 : 0;
                    }
                    char charAt = charSequence.charAt(i6);
                    if (z5) {
                        if (!Character.isHighSurrogate(charAt)) {
                            return -1;
                        }
                        i7--;
                    } else if (!Character.isSurrogate(charAt)) {
                        i7--;
                    } else {
                        if (Character.isHighSurrogate(charAt)) {
                            return -1;
                        }
                        z5 = true;
                    }
                }
                return i6;
            }
        }

        /* renamed from: b */
        static int m4476b(CharSequence charSequence, int i6, int i7) {
            int length = charSequence.length();
            if (i6 < 0 || length < i6 || i7 < 0) {
                return -1;
            }
            while (true) {
                boolean z5 = false;
                while (i7 != 0) {
                    if (i6 >= length) {
                        if (z5) {
                            return -1;
                        }
                        return length;
                    }
                    char charAt = charSequence.charAt(i6);
                    if (z5) {
                        if (!Character.isLowSurrogate(charAt)) {
                            return -1;
                        }
                        i7--;
                        i6++;
                    } else if (!Character.isSurrogate(charAt)) {
                        i7--;
                        i6++;
                    } else {
                        if (Character.isLowSurrogate(charAt)) {
                            return -1;
                        }
                        i6++;
                        z5 = true;
                    }
                }
                return i6;
            }
        }
    }

    /* renamed from: androidx.emoji2.text.h$b */
    static final class b {

        /* renamed from: a */
        private int f3707a = 1;

        /* renamed from: b */
        private final C0860m.a f3708b;

        /* renamed from: c */
        private C0860m.a f3709c;

        /* renamed from: d */
        private C0860m.a f3710d;

        /* renamed from: e */
        private int f3711e;

        /* renamed from: f */
        private int f3712f;

        /* renamed from: g */
        private final boolean f3713g;

        /* renamed from: h */
        private final int[] f3714h;

        b(C0860m.a aVar, boolean z5, int[] iArr) {
            this.f3708b = aVar;
            this.f3709c = aVar;
            this.f3713g = z5;
            this.f3714h = iArr;
        }

        /* renamed from: d */
        private static boolean m4477d(int i6) {
            return i6 == 65039;
        }

        /* renamed from: f */
        private static boolean m4478f(int i6) {
            return i6 == 65038;
        }

        /* renamed from: g */
        private int m4479g() {
            this.f3707a = 1;
            this.f3709c = this.f3708b;
            this.f3712f = 0;
            return 1;
        }

        /* renamed from: h */
        private boolean m4480h() {
            if (this.f3709c.m4513b().m4465j() || m4477d(this.f3711e)) {
                return true;
            }
            if (this.f3713g) {
                if (this.f3714h == null) {
                    return true;
                }
                if (Arrays.binarySearch(this.f3714h, this.f3709c.m4513b().m4458b(0)) < 0) {
                    return true;
                }
            }
            return false;
        }

        /* renamed from: a */
        int m4481a(int i6) {
            C0860m.a m4512a = this.f3709c.m4512a(i6);
            int i7 = 2;
            if (this.f3707a != 2) {
                if (m4512a != null) {
                    this.f3707a = 2;
                    this.f3709c = m4512a;
                    this.f3712f = 1;
                }
                i7 = m4479g();
            } else if (m4512a != null) {
                this.f3709c = m4512a;
                this.f3712f++;
            } else {
                if (!m4478f(i6)) {
                    if (!m4477d(i6)) {
                        if (this.f3709c.m4513b() != null) {
                            i7 = 3;
                            if (this.f3712f != 1 || m4480h()) {
                                this.f3710d = this.f3709c;
                                m4479g();
                            }
                        }
                    }
                }
                i7 = m4479g();
            }
            this.f3711e = i6;
            return i7;
        }

        /* renamed from: b */
        C0854g m4482b() {
            return this.f3709c.m4513b();
        }

        /* renamed from: c */
        C0854g m4483c() {
            return this.f3710d.m4513b();
        }

        /* renamed from: e */
        boolean m4484e() {
            return this.f3707a == 2 && this.f3709c.m4513b() != null && (this.f3712f > 1 || m4480h());
        }
    }

    C0855h(C0860m c0860m, C0852e.i iVar, C0852e.d dVar, boolean z5, int[] iArr) {
        this.f3702a = iVar;
        this.f3703b = c0860m;
        this.f3704c = dVar;
        this.f3705d = z5;
        this.f3706e = iArr;
    }

    /* renamed from: a */
    private void m4467a(Spannable spannable, C0854g c0854g, int i6, int i7) {
        spannable.setSpan(this.f3702a.m4455a(c0854g), i6, i7, 33);
    }

    /* renamed from: b */
    private static boolean m4468b(Editable editable, KeyEvent keyEvent, boolean z5) {
        AbstractC0856i[] abstractC0856iArr;
        if (m4473g(keyEvent)) {
            return false;
        }
        int selectionStart = Selection.getSelectionStart(editable);
        int selectionEnd = Selection.getSelectionEnd(editable);
        if (!m4472f(selectionStart, selectionEnd) && (abstractC0856iArr = (AbstractC0856i[]) editable.getSpans(selectionStart, selectionEnd, AbstractC0856i.class)) != null && abstractC0856iArr.length > 0) {
            for (AbstractC0856i abstractC0856i : abstractC0856iArr) {
                int spanStart = editable.getSpanStart(abstractC0856i);
                int spanEnd = editable.getSpanEnd(abstractC0856i);
                if ((z5 && spanStart == selectionStart) || ((!z5 && spanEnd == selectionStart) || (selectionStart > spanStart && selectionStart < spanEnd))) {
                    editable.delete(spanStart, spanEnd);
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: c */
    static boolean m4469c(InputConnection inputConnection, Editable editable, int i6, int i7, boolean z5) {
        int max;
        int min;
        if (editable != null && inputConnection != null && i6 >= 0 && i7 >= 0) {
            int selectionStart = Selection.getSelectionStart(editable);
            int selectionEnd = Selection.getSelectionEnd(editable);
            if (m4472f(selectionStart, selectionEnd)) {
                return false;
            }
            if (z5) {
                max = a.m4475a(editable, selectionStart, Math.max(i6, 0));
                min = a.m4476b(editable, selectionEnd, Math.max(i7, 0));
                if (max == -1 || min == -1) {
                    return false;
                }
            } else {
                max = Math.max(selectionStart - i6, 0);
                min = Math.min(selectionEnd + i7, editable.length());
            }
            AbstractC0856i[] abstractC0856iArr = (AbstractC0856i[]) editable.getSpans(max, min, AbstractC0856i.class);
            if (abstractC0856iArr != null && abstractC0856iArr.length > 0) {
                for (AbstractC0856i abstractC0856i : abstractC0856iArr) {
                    int spanStart = editable.getSpanStart(abstractC0856i);
                    int spanEnd = editable.getSpanEnd(abstractC0856i);
                    max = Math.min(spanStart, max);
                    min = Math.max(spanEnd, min);
                }
                int max2 = Math.max(max, 0);
                int min2 = Math.min(min, editable.length());
                inputConnection.beginBatchEdit();
                editable.delete(max2, min2);
                inputConnection.endBatchEdit();
                return true;
            }
        }
        return false;
    }

    /* renamed from: d */
    static boolean m4470d(Editable editable, int i6, KeyEvent keyEvent) {
        if (!(i6 != 67 ? i6 != 112 ? false : m4468b(editable, keyEvent, true) : m4468b(editable, keyEvent, false))) {
            return false;
        }
        MetaKeyKeyListener.adjustMetaAfterKeypress(editable);
        return true;
    }

    /* renamed from: e */
    private boolean m4471e(CharSequence charSequence, int i6, int i7, C0854g c0854g) {
        if (c0854g.m4460d() == 0) {
            c0854g.m4466k(this.f3704c.mo4427a(charSequence, i6, i7, c0854g.m4463h()));
        }
        return c0854g.m4460d() == 2;
    }

    /* renamed from: f */
    private static boolean m4472f(int i6, int i7) {
        return i6 == -1 || i7 == -1 || i6 != i7;
    }

    /* renamed from: g */
    private static boolean m4473g(KeyEvent keyEvent) {
        return !KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState());
    }

    /* JADX WARN: Code restructure failed: missing block: B:96:0x0122, code lost:
    
        ((androidx.emoji2.text.C0861n) r11).m4523d();
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0046 A[Catch: all -> 0x0129, TryCatch #0 {all -> 0x0129, blocks: (B:99:0x000e, B:102:0x0013, B:104:0x0017, B:106:0x0024, B:9:0x0037, B:11:0x003f, B:13:0x0042, B:15:0x0046, B:17:0x0052, B:19:0x0055, B:23:0x0062, B:29:0x0071, B:30:0x007d, B:34:0x0098, B:60:0x00a8, B:64:0x00b4, B:65:0x00be, B:47:0x00c8, B:50:0x00cf, B:37:0x00d4, B:39:0x00df, B:71:0x00e6, B:75:0x00f0, B:78:0x00fc, B:79:0x0102, B:81:0x010b, B:6:0x002c), top: B:98:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00d4 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x009f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00fc A[Catch: all -> 0x0129, TryCatch #0 {all -> 0x0129, blocks: (B:99:0x000e, B:102:0x0013, B:104:0x0017, B:106:0x0024, B:9:0x0037, B:11:0x003f, B:13:0x0042, B:15:0x0046, B:17:0x0052, B:19:0x0055, B:23:0x0062, B:29:0x0071, B:30:0x007d, B:34:0x0098, B:60:0x00a8, B:64:0x00b4, B:65:0x00be, B:47:0x00c8, B:50:0x00cf, B:37:0x00d4, B:39:0x00df, B:71:0x00e6, B:75:0x00f0, B:78:0x00fc, B:79:0x0102, B:81:0x010b, B:6:0x002c), top: B:98:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x010b A[Catch: all -> 0x0129, TRY_LEAVE, TryCatch #0 {all -> 0x0129, blocks: (B:99:0x000e, B:102:0x0013, B:104:0x0017, B:106:0x0024, B:9:0x0037, B:11:0x003f, B:13:0x0042, B:15:0x0046, B:17:0x0052, B:19:0x0055, B:23:0x0062, B:29:0x0071, B:30:0x007d, B:34:0x0098, B:60:0x00a8, B:64:0x00b4, B:65:0x00be, B:47:0x00c8, B:50:0x00cf, B:37:0x00d4, B:39:0x00df, B:71:0x00e6, B:75:0x00f0, B:78:0x00fc, B:79:0x0102, B:81:0x010b, B:6:0x002c), top: B:98:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0117  */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    java.lang.CharSequence m4474h(java.lang.CharSequence r11, int r12, int r13, int r14, boolean r15) {
        /*
            Method dump skipped, instructions count: 306
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.C0855h.m4474h(java.lang.CharSequence, int, int, int, boolean):java.lang.CharSequence");
    }
}
