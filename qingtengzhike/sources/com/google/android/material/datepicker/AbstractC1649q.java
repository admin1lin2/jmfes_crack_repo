package com.google.android.material.datepicker;

import androidx.fragment.app.Fragment;
import java.util.LinkedHashSet;

/* renamed from: com.google.android.material.datepicker.q */
/* loaded from: classes.dex */
abstract class AbstractC1649q<S> extends Fragment {

    /* renamed from: g0 */
    protected final LinkedHashSet<AbstractC1648p<S>> f7722g0 = new LinkedHashSet<>();

    AbstractC1649q() {
    }

    /* renamed from: F1 */
    boolean mo9272F1(AbstractC1648p<S> abstractC1648p) {
        return this.f7722g0.add(abstractC1648p);
    }

    /* renamed from: G1 */
    void m9409G1() {
        this.f7722g0.clear();
    }
}
