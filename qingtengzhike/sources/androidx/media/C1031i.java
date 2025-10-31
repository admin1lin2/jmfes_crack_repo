package androidx.media;

import android.text.TextUtils;
import androidx.core.util.C0617c;

/* renamed from: androidx.media.i */
/* loaded from: classes.dex */
class C1031i implements InterfaceC1028f {

    /* renamed from: a */
    private String f4504a;

    /* renamed from: b */
    private int f4505b;

    /* renamed from: c */
    private int f4506c;

    C1031i(String str, int i6, int i7) {
        this.f4504a = str;
        this.f4505b = i6;
        this.f4506c = i7;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1031i)) {
            return false;
        }
        C1031i c1031i = (C1031i) obj;
        return TextUtils.equals(this.f4504a, c1031i.f4504a) && this.f4505b == c1031i.f4505b && this.f4506c == c1031i.f4506c;
    }

    public int hashCode() {
        return C0617c.m3350b(this.f4504a, Integer.valueOf(this.f4505b), Integer.valueOf(this.f4506c));
    }
}
