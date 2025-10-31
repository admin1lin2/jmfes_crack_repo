package kotlinx.coroutines.internal;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlinx.coroutines.C2847l;

/* renamed from: kotlinx.coroutines.internal.c */
/* loaded from: classes.dex */
public abstract class AbstractC2813c<T> extends AbstractC2835u {

    /* renamed from: a */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f12610a = AtomicReferenceFieldUpdater.newUpdater(AbstractC2813c.class, Object.class, "_consensus");
    private volatile /* synthetic */ Object _consensus = C2811b.f12607a;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.coroutines.internal.AbstractC2835u
    /* renamed from: a */
    public AbstractC2813c<?> mo14631a() {
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.coroutines.internal.AbstractC2835u
    /* renamed from: c */
    public final Object mo14632c(Object obj) {
        Object obj2 = this._consensus;
        if (obj2 == C2811b.f12607a) {
            obj2 = m14633e(mo14635g(obj));
        }
        mo14609d(obj, obj2);
        return obj2;
    }

    /* renamed from: d */
    public abstract void mo14609d(T t5, Object obj);

    /* renamed from: e */
    public final Object m14633e(Object obj) {
        Object obj2 = this._consensus;
        Object obj3 = C2811b.f12607a;
        return obj2 != obj3 ? obj2 : C2847l.m14743a(f12610a, this, obj3, obj) ? obj : this._consensus;
    }

    /* renamed from: f */
    public long m14634f() {
        return 0L;
    }

    /* renamed from: g */
    public abstract Object mo14635g(T t5);
}
