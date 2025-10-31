package p124r4;

import java.util.NoSuchElementException;
import kotlin.collections.AbstractC2672w;

/* renamed from: r4.b */
/* loaded from: classes.dex */
public final class C3304b extends AbstractC2672w {

    /* renamed from: c */
    private final int f14164c;

    /* renamed from: f */
    private final int f14165f;

    /* renamed from: g */
    private boolean f14166g;

    /* renamed from: h */
    private int f14167h;

    public C3304b(int i6, int i7, int i8) {
        this.f14164c = i8;
        this.f14165f = i7;
        boolean z5 = true;
        if (i8 <= 0 ? i6 < i7 : i6 > i7) {
            z5 = false;
        }
        this.f14166g = z5;
        this.f14167h = z5 ? i6 : i7;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f14166g;
    }

    @Override // kotlin.collections.AbstractC2672w
    public int nextInt() {
        int i6 = this.f14167h;
        if (i6 != this.f14165f) {
            this.f14167h = this.f14164c + i6;
        } else {
            if (!this.f14166g) {
                throw new NoSuchElementException();
            }
            this.f14166g = false;
        }
        return i6;
    }
}
