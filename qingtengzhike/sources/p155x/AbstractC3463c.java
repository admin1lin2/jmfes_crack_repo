package p155x;

import android.content.Context;
import android.database.Cursor;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* renamed from: x.c */
/* loaded from: classes.dex */
public abstract class AbstractC3463c extends AbstractC3461a {

    /* renamed from: m */
    private int f14425m;

    /* renamed from: n */
    private int f14426n;

    /* renamed from: o */
    private LayoutInflater f14427o;

    @Deprecated
    public AbstractC3463c(Context context, int i6, Cursor cursor, boolean z5) {
        super(context, cursor, z5);
        this.f14426n = i6;
        this.f14425m = i6;
        this.f14427o = (LayoutInflater) context.getSystemService("layout_inflater");
    }

    @Override // p155x.AbstractC3461a
    /* renamed from: f */
    public View mo17071f(Context context, Cursor cursor, ViewGroup viewGroup) {
        return this.f14427o.inflate(this.f14426n, viewGroup, false);
    }

    @Override // p155x.AbstractC3461a
    /* renamed from: g */
    public View mo1257g(Context context, Cursor cursor, ViewGroup viewGroup) {
        return this.f14427o.inflate(this.f14425m, viewGroup, false);
    }
}
