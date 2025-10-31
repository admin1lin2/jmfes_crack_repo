package p004a3;

import android.graphics.Typeface;

/* renamed from: a3.a */
/* loaded from: classes.dex */
public final class C0011a extends AbstractC0017g {

    /* renamed from: a */
    private final Typeface f124a;

    /* renamed from: b */
    private final a f125b;

    /* renamed from: c */
    private boolean f126c;

    /* renamed from: a3.a$a */
    public interface a {
        /* renamed from: a */
        void mo94a(Typeface typeface);
    }

    public C0011a(a aVar, Typeface typeface) {
        this.f124a = typeface;
        this.f125b = aVar;
    }

    /* renamed from: d */
    private void m90d(Typeface typeface) {
        if (this.f126c) {
            return;
        }
        this.f125b.mo94a(typeface);
    }

    @Override // p004a3.AbstractC0017g
    /* renamed from: a */
    public void mo91a(int i6) {
        m90d(this.f124a);
    }

    @Override // p004a3.AbstractC0017g
    /* renamed from: b */
    public void mo92b(Typeface typeface, boolean z5) {
        m90d(typeface);
    }

    /* renamed from: c */
    public void m93c() {
        this.f126c = true;
    }
}
