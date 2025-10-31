package p142u4;

import kotlinx.coroutines.C2799g0;
import kotlinx.coroutines.C2853n;
import kotlinx.coroutines.channels.ClosedReceiveChannelException;
import kotlinx.coroutines.channels.ClosedSendChannelException;
import kotlinx.coroutines.internal.C2840z;
import kotlinx.coroutines.internal.LockFreeLinkedListNode;

/* renamed from: u4.i */
/* loaded from: classes.dex */
public final class C3416i<E> extends AbstractC3423p implements InterfaceC3421n<E> {

    /* renamed from: h */
    public final Throwable f14336h;

    @Override // p142u4.InterfaceC3421n
    /* renamed from: A, reason: merged with bridge method [inline-methods] */
    public C3416i<E> mo16971c() {
        return this;
    }

    @Override // p142u4.AbstractC3423p
    /* renamed from: B, reason: merged with bridge method [inline-methods] */
    public C3416i<E> mo16954x() {
        return this;
    }

    /* renamed from: C */
    public final Throwable m16969C() {
        Throwable th = this.f14336h;
        return th == null ? new ClosedReceiveChannelException("Channel was closed") : th;
    }

    /* renamed from: D */
    public final Throwable m16970D() {
        Throwable th = this.f14336h;
        return th == null ? new ClosedSendChannelException("Channel was closed") : th;
    }

    @Override // p142u4.InterfaceC3421n
    /* renamed from: b */
    public void mo16936b(E e6) {
    }

    @Override // p142u4.InterfaceC3421n
    /* renamed from: e */
    public C2840z mo16937e(E e6, LockFreeLinkedListNode.C2808b c2808b) {
        return C2853n.f12672a;
    }

    @Override // kotlinx.coroutines.internal.LockFreeLinkedListNode
    public String toString() {
        return "Closed@" + C2799g0.m14566b(this) + '[' + this.f14336h + ']';
    }

    @Override // p142u4.AbstractC3423p
    /* renamed from: w */
    public void mo16953w() {
    }

    @Override // p142u4.AbstractC3423p
    /* renamed from: y */
    public C2840z mo16955y(LockFreeLinkedListNode.C2808b c2808b) {
        return C2853n.f12672a;
    }
}
