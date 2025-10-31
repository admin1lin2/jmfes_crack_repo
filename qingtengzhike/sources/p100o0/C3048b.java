package p100o0;

import android.graphics.drawable.Drawable;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.InterfaceC0130a;
import kotlin.jvm.internal.C2706h;

/* renamed from: o0.b */
/* loaded from: classes.dex */
public final class C3048b extends AbstractC3047a {

    /* renamed from: f */
    private final AppCompatActivity f13177f;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public C3048b(androidx.appcompat.app.AppCompatActivity r3, p100o0.C3049c r4) {
        /*
            r2 = this;
            java.lang.String r0 = "activity"
            kotlin.jvm.internal.C2706h.m14205f(r3, r0)
            java.lang.String r0 = "configuration"
            kotlin.jvm.internal.C2706h.m14205f(r4, r0)
            androidx.appcompat.app.a r0 = r3.m311c0()
            if (r0 == 0) goto L1f
            android.content.Context r0 = r0.mo422b()
            java.lang.String r1 = "checkNotNull(activity.dr… }.actionBarThemedContext"
            kotlin.jvm.internal.C2706h.m14204e(r0, r1)
            r2.<init>(r0, r4)
            r2.f13177f = r3
            return
        L1f:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r0 = "Activity "
            r4.append(r0)
            r4.append(r3)
            java.lang.String r3 = " does not have an DrawerToggleDelegate set"
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r3 = r3.toString()
            r4.<init>(r3)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: p100o0.C3048b.<init>(androidx.appcompat.app.AppCompatActivity, o0.c):void");
    }

    @Override // p100o0.AbstractC3047a
    /* renamed from: c */
    protected void mo15288c(Drawable drawable, int i6) {
        ActionBar m312d0 = this.f13177f.m312d0();
        if (m312d0 == null) {
            throw new IllegalStateException(("Activity " + this.f13177f + " does not have an ActionBar set via setSupportActionBar()").toString());
        }
        C2706h.m14204e(m312d0, "checkNotNull(activity.su…ortActionBar()\"\n        }");
        m312d0.mo266s(drawable != null);
        InterfaceC0130a m311c0 = this.f13177f.m311c0();
        if (m311c0 != null) {
            C2706h.m14204e(m311c0, "checkNotNull(activity.dr…leDelegate set\"\n        }");
            m311c0.mo421a(drawable, i6);
        } else {
            throw new IllegalStateException(("Activity " + this.f13177f + " does not have an DrawerToggleDelegate set").toString());
        }
    }

    @Override // p100o0.AbstractC3047a
    /* renamed from: d */
    protected void mo15289d(CharSequence charSequence) {
        ActionBar m312d0 = this.f13177f.m312d0();
        if (m312d0 != null) {
            C2706h.m14204e(m312d0, "checkNotNull(activity.su…ortActionBar()\"\n        }");
            m312d0.mo270w(charSequence);
        } else {
            throw new IllegalStateException(("Activity " + this.f13177f + " does not have an ActionBar set via setSupportActionBar()").toString());
        }
    }
}
