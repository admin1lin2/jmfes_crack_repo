package androidx.activity.result;

import androidx.activity.result.AbstractC0096c;
import androidx.lifecycle.InterfaceC0990l;
import androidx.lifecycle.InterfaceC0992n;
import androidx.lifecycle.Lifecycle;
import p007b.AbstractC1328a;

/* loaded from: classes.dex */
class ActivityResultRegistry$1 implements InterfaceC0990l {

    /* renamed from: c */
    final /* synthetic */ String f221c;

    /* renamed from: f */
    final /* synthetic */ InterfaceC0094a f222f;

    /* renamed from: g */
    final /* synthetic */ AbstractC1328a f223g;

    /* renamed from: h */
    final /* synthetic */ AbstractC0096c f224h;

    @Override // androidx.lifecycle.InterfaceC0990l
    /* renamed from: d */
    public void mo217d(InterfaceC0992n interfaceC0992n, Lifecycle.Event event) {
        if (!Lifecycle.Event.ON_START.equals(event)) {
            if (Lifecycle.Event.ON_STOP.equals(event)) {
                this.f224h.f234f.remove(this.f221c);
                return;
            } else {
                if (Lifecycle.Event.ON_DESTROY.equals(event)) {
                    this.f224h.m252i(this.f221c);
                    return;
                }
                return;
            }
        }
        this.f224h.f234f.put(this.f221c, new AbstractC0096c.b<>(this.f222f, this.f223g));
        if (this.f224h.f235g.containsKey(this.f221c)) {
            Object obj = this.f224h.f235g.get(this.f221c);
            this.f224h.f235g.remove(this.f221c);
            this.f222f.mo242a(obj);
        }
        ActivityResult activityResult = (ActivityResult) this.f224h.f236h.getParcelable(this.f221c);
        if (activityResult != null) {
            this.f224h.f236h.remove(this.f221c);
            this.f222f.mo242a(this.f223g.mo4840a(activityResult.m237m(), activityResult.m236f()));
        }
    }
}
