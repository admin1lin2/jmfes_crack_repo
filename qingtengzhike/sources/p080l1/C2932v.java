package p080l1;

import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.InterfaceC1400d;
import p045g1.C2470d;
import p080l1.InterfaceC2924n;
import p163y1.C3487b;

/* renamed from: l1.v */
/* loaded from: classes.dex */
public class C2932v<Model> implements InterfaceC2924n<Model, Model> {

    /* renamed from: a */
    private static final C2932v<?> f12849a = new C2932v<>();

    /* renamed from: l1.v$a */
    public static class a<Model> implements InterfaceC2925o<Model, Model> {

        /* renamed from: a */
        private static final a<?> f12850a = new a<>();

        @Deprecated
        public a() {
        }

        /* renamed from: b */
        public static <T> a<T> m15045b() {
            return (a<T>) f12850a;
        }

        @Override // p080l1.InterfaceC2925o
        /* renamed from: a */
        public InterfaceC2924n<Model, Model> mo14972a(C2928r c2928r) {
            return C2932v.m15044c();
        }
    }

    /* renamed from: l1.v$b */
    private static class b<Model> implements InterfaceC1400d<Model> {

        /* renamed from: c */
        private final Model f12851c;

        b(Model model) {
            this.f12851c = model;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC1400d
        /* renamed from: a */
        public Class<Model> mo7734a() {
            return (Class<Model>) this.f12851c.getClass();
        }

        @Override // com.bumptech.glide.load.data.InterfaceC1400d
        /* renamed from: b */
        public void mo7739b() {
        }

        @Override // com.bumptech.glide.load.data.InterfaceC1400d
        public void cancel() {
        }

        @Override // com.bumptech.glide.load.data.InterfaceC1400d
        /* renamed from: e */
        public DataSource mo7742e() {
            return DataSource.LOCAL;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC1400d
        /* renamed from: f */
        public void mo7743f(Priority priority, InterfaceC1400d.a<? super Model> aVar) {
            aVar.mo7748d(this.f12851c);
        }
    }

    @Deprecated
    public C2932v() {
    }

    /* renamed from: c */
    public static <T> C2932v<T> m15044c() {
        return (C2932v<T>) f12849a;
    }

    @Override // p080l1.InterfaceC2924n
    /* renamed from: a */
    public InterfaceC2924n.a<Model> mo14967a(Model model, int i6, int i7, C2470d c2470d) {
        return new InterfaceC2924n.a<>(new C3487b(model), new b(model));
    }

    @Override // p080l1.InterfaceC2924n
    /* renamed from: b */
    public boolean mo14968b(Model model) {
        return true;
    }
}
