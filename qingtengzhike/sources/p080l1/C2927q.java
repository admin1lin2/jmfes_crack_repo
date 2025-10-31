package p080l1;

import androidx.core.util.InterfaceC0619e;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.InterfaceC1400d;
import com.bumptech.glide.load.engine.GlideException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import p045g1.C2470d;
import p045g1.InterfaceC2468b;
import p080l1.InterfaceC2924n;
import p169z1.C3505j;

/* renamed from: l1.q */
/* loaded from: classes.dex */
class C2927q<Model, Data> implements InterfaceC2924n<Model, Data> {

    /* renamed from: a */
    private final List<InterfaceC2924n<Model, Data>> f12823a;

    /* renamed from: b */
    private final InterfaceC0619e<List<Throwable>> f12824b;

    /* renamed from: l1.q$a */
    static class a<Data> implements InterfaceC1400d<Data>, InterfaceC1400d.a<Data> {

        /* renamed from: c */
        private final List<InterfaceC1400d<Data>> f12825c;

        /* renamed from: f */
        private final InterfaceC0619e<List<Throwable>> f12826f;

        /* renamed from: g */
        private int f12827g;

        /* renamed from: h */
        private Priority f12828h;

        /* renamed from: i */
        private InterfaceC1400d.a<? super Data> f12829i;

        /* renamed from: j */
        private List<Throwable> f12830j;

        /* renamed from: k */
        private boolean f12831k;

        a(List<InterfaceC1400d<Data>> list, InterfaceC0619e<List<Throwable>> interfaceC0619e) {
            this.f12826f = interfaceC0619e;
            C3505j.m17336c(list);
            this.f12825c = list;
            this.f12827g = 0;
        }

        /* renamed from: g */
        private void m15025g() {
            if (this.f12831k) {
                return;
            }
            if (this.f12827g < this.f12825c.size() - 1) {
                this.f12827g++;
                mo7743f(this.f12828h, this.f12829i);
            } else {
                C3505j.m17337d(this.f12830j);
                this.f12829i.mo7747c(new GlideException("Fetch failed", new ArrayList(this.f12830j)));
            }
        }

        @Override // com.bumptech.glide.load.data.InterfaceC1400d
        /* renamed from: a */
        public Class<Data> mo7734a() {
            return this.f12825c.get(0).mo7734a();
        }

        @Override // com.bumptech.glide.load.data.InterfaceC1400d
        /* renamed from: b */
        public void mo7739b() {
            List<Throwable> list = this.f12830j;
            if (list != null) {
                this.f12826f.mo80a(list);
            }
            this.f12830j = null;
            Iterator<InterfaceC1400d<Data>> it = this.f12825c.iterator();
            while (it.hasNext()) {
                it.next().mo7739b();
            }
        }

        @Override // com.bumptech.glide.load.data.InterfaceC1400d.a
        /* renamed from: c */
        public void mo7747c(Exception exc) {
            ((List) C3505j.m17337d(this.f12830j)).add(exc);
            m15025g();
        }

        @Override // com.bumptech.glide.load.data.InterfaceC1400d
        public void cancel() {
            this.f12831k = true;
            Iterator<InterfaceC1400d<Data>> it = this.f12825c.iterator();
            while (it.hasNext()) {
                it.next().cancel();
            }
        }

        @Override // com.bumptech.glide.load.data.InterfaceC1400d.a
        /* renamed from: d */
        public void mo7748d(Data data) {
            if (data != null) {
                this.f12829i.mo7748d(data);
            } else {
                m15025g();
            }
        }

        @Override // com.bumptech.glide.load.data.InterfaceC1400d
        /* renamed from: e */
        public DataSource mo7742e() {
            return this.f12825c.get(0).mo7742e();
        }

        @Override // com.bumptech.glide.load.data.InterfaceC1400d
        /* renamed from: f */
        public void mo7743f(Priority priority, InterfaceC1400d.a<? super Data> aVar) {
            this.f12828h = priority;
            this.f12829i = aVar;
            this.f12830j = this.f12826f.mo81b();
            this.f12825c.get(this.f12827g).mo7743f(priority, this);
            if (this.f12831k) {
                cancel();
            }
        }
    }

    C2927q(List<InterfaceC2924n<Model, Data>> list, InterfaceC0619e<List<Throwable>> interfaceC0619e) {
        this.f12823a = list;
        this.f12824b = interfaceC0619e;
    }

    @Override // p080l1.InterfaceC2924n
    /* renamed from: a */
    public InterfaceC2924n.a<Data> mo14967a(Model model, int i6, int i7, C2470d c2470d) {
        InterfaceC2924n.a<Data> mo14967a;
        int size = this.f12823a.size();
        ArrayList arrayList = new ArrayList(size);
        InterfaceC2468b interfaceC2468b = null;
        for (int i8 = 0; i8 < size; i8++) {
            InterfaceC2924n<Model, Data> interfaceC2924n = this.f12823a.get(i8);
            if (interfaceC2924n.mo14968b(model) && (mo14967a = interfaceC2924n.mo14967a(model, i6, i7, c2470d)) != null) {
                interfaceC2468b = mo14967a.f12816a;
                arrayList.add(mo14967a.f12818c);
            }
        }
        if (arrayList.isEmpty() || interfaceC2468b == null) {
            return null;
        }
        return new InterfaceC2924n.a<>(interfaceC2468b, new a(arrayList, this.f12824b));
    }

    @Override // p080l1.InterfaceC2924n
    /* renamed from: b */
    public boolean mo14968b(Model model) {
        Iterator<InterfaceC2924n<Model, Data>> it = this.f12823a.iterator();
        while (it.hasNext()) {
            if (it.next().mo14968b(model)) {
                return true;
            }
        }
        return false;
    }

    public String toString() {
        return "MultiModelLoader{modelLoaders=" + Arrays.toString(this.f12823a.toArray()) + '}';
    }
}
