package kotlinx.coroutines.scheduling;

/* renamed from: kotlinx.coroutines.scheduling.b */
/* loaded from: classes.dex */
public final class C2875b extends C2878e {

    /* renamed from: l */
    public static final C2875b f12719l = new C2875b();

    private C2875b() {
        super(C2884k.f12731b, C2884k.f12732c, C2884k.f12733d, "DefaultDispatcher");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    public String toString() {
        return "Dispatchers.Default";
    }
}
