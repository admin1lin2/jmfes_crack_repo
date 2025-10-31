package kotlinx.coroutines;

/* renamed from: kotlinx.coroutines.r0 */
/* loaded from: classes.dex */
final class C2866r0 implements InterfaceC2761b1 {

    /* renamed from: c */
    private final boolean f12689c;

    public C2866r0(boolean z5) {
        this.f12689c = z5;
    }

    @Override // kotlinx.coroutines.InterfaceC2761b1
    /* renamed from: f */
    public C2864q1 mo14468f() {
        return null;
    }

    @Override // kotlinx.coroutines.InterfaceC2761b1
    public boolean isActive() {
        return this.f12689c;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Empty{");
        sb.append(isActive() ? "Active" : "New");
        sb.append('}');
        return sb.toString();
    }
}
