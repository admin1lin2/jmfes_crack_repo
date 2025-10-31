package androidx.core.view.accessibility;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.view.View;

/* renamed from: androidx.core.view.accessibility.a */
/* loaded from: classes.dex */
public final class C0629a extends ClickableSpan {

    /* renamed from: c */
    private final int f3342c;

    /* renamed from: f */
    private final C0634c0 f3343f;

    /* renamed from: g */
    private final int f3344g;

    public C0629a(int i6, C0634c0 c0634c0, int i7) {
        this.f3342c = i6;
        this.f3343f = c0634c0;
        this.f3344g = i7;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        Bundle bundle = new Bundle();
        bundle.putInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", this.f3342c);
        this.f3343f.m3443R(this.f3344g, bundle);
    }
}
