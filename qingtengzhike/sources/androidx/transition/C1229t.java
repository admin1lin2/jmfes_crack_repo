package androidx.transition;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* renamed from: androidx.transition.t */
/* loaded from: classes.dex */
public class C1229t {

    /* renamed from: b */
    public View f5597b;

    /* renamed from: a */
    public final Map<String, Object> f5596a = new HashMap();

    /* renamed from: c */
    final ArrayList<Transition> f5598c = new ArrayList<>();

    @Deprecated
    public C1229t() {
    }

    public C1229t(View view) {
        this.f5597b = view;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C1229t)) {
            return false;
        }
        C1229t c1229t = (C1229t) obj;
        return this.f5597b == c1229t.f5597b && this.f5596a.equals(c1229t.f5596a);
    }

    public int hashCode() {
        return (this.f5597b.hashCode() * 31) + this.f5596a.hashCode();
    }

    public String toString() {
        String str = (("TransitionValues@" + Integer.toHexString(hashCode()) + ":\n") + "    view = " + this.f5597b + "\n") + "    values:";
        for (String str2 : this.f5596a.keySet()) {
            str = str + "    " + str2 + ": " + this.f5596a.get(str2) + "\n";
        }
        return str;
    }
}
