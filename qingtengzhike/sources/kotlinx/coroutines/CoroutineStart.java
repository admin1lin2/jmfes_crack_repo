package kotlinx.coroutines;

import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.C2683e;
import kotlin.coroutines.InterfaceC2681c;
import p097n4.InterfaceC3031l;
import p097n4.InterfaceC3035p;
import p148v4.C3438a;
import p148v4.C3439b;

/* loaded from: classes.dex */
public enum CoroutineStart {
    DEFAULT,
    LAZY,
    ATOMIC,
    UNDISPATCHED;

    /* renamed from: kotlinx.coroutines.CoroutineStart$a */
    public /* synthetic */ class C2753a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f12524a;

        static {
            int[] iArr = new int[CoroutineStart.values().length];
            iArr[CoroutineStart.DEFAULT.ordinal()] = 1;
            iArr[CoroutineStart.ATOMIC.ordinal()] = 2;
            iArr[CoroutineStart.UNDISPATCHED.ordinal()] = 3;
            iArr[CoroutineStart.LAZY.ordinal()] = 4;
            f12524a = iArr;
        }
    }

    public static /* synthetic */ void isLazy$annotations() {
    }

    public final <T> void invoke(InterfaceC3031l<? super InterfaceC2681c<? super T>, ? extends Object> interfaceC3031l, InterfaceC2681c<? super T> interfaceC2681c) {
        int i6 = C2753a.f12524a[ordinal()];
        if (i6 == 1) {
            C3438a.m17012c(interfaceC3031l, interfaceC2681c);
            return;
        }
        if (i6 == 2) {
            C2683e.m14166a(interfaceC3031l, interfaceC2681c);
        } else if (i6 == 3) {
            C3439b.m17015a(interfaceC3031l, interfaceC2681c);
        } else if (i6 != 4) {
            throw new NoWhenBranchMatchedException();
        }
    }

    public final <R, T> void invoke(InterfaceC3035p<? super R, ? super InterfaceC2681c<? super T>, ? extends Object> interfaceC3035p, R r5, InterfaceC2681c<? super T> interfaceC2681c) {
        int i6 = C2753a.f12524a[ordinal()];
        if (i6 == 1) {
            C3438a.m17014e(interfaceC3035p, r5, interfaceC2681c, null, 4, null);
            return;
        }
        if (i6 == 2) {
            C2683e.m14167b(interfaceC3035p, r5, interfaceC2681c);
        } else if (i6 == 3) {
            C3439b.m17016b(interfaceC3035p, r5, interfaceC2681c);
        } else if (i6 != 4) {
            throw new NoWhenBranchMatchedException();
        }
    }

    public final boolean isLazy() {
        return this == LAZY;
    }
}
