package p029e;

import android.annotation.SuppressLint;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.StateSet;
import p029e.C2398b;

@SuppressLint({"RestrictedAPI"})
/* renamed from: e.e */
/* loaded from: classes.dex */
class C2401e extends C2398b {

    /* renamed from: q */
    private a f11686q;

    /* renamed from: r */
    private boolean f11687r;

    /* renamed from: e.e$a */
    static class a extends C2398b.d {

        /* renamed from: J */
        int[][] f11688J;

        a(a aVar, C2401e c2401e, Resources resources) {
            super(aVar, c2401e, resources);
            if (aVar != null) {
                this.f11688J = aVar.f11688J;
            } else {
                this.f11688J = new int[m13080f()][];
            }
        }

        /* renamed from: A */
        int m13106A(int[] iArr) {
            int[][] iArr2 = this.f11688J;
            int m13082h = m13082h();
            for (int i6 = 0; i6 < m13082h; i6++) {
                if (StateSet.stateSetMatches(iArr2[i6], iArr)) {
                    return i6;
                }
            }
            return -1;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            return new C2401e(this, null);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            return new C2401e(this, resources);
        }

        @Override // p029e.C2398b.d
        /* renamed from: o */
        public void mo13089o(int i6, int i7) {
            super.mo13089o(i6, i7);
            int[][] iArr = new int[i7][];
            System.arraycopy(this.f11688J, 0, iArr, 0, i6);
            this.f11688J = iArr;
        }

        @Override // p029e.C2398b.d
        /* renamed from: r */
        void mo13057r() {
            int[][] iArr = this.f11688J;
            int[][] iArr2 = new int[iArr.length][];
            for (int length = iArr.length - 1; length >= 0; length--) {
                int[] iArr3 = this.f11688J[length];
                iArr2[length] = iArr3 != null ? (int[]) iArr3.clone() : null;
            }
            this.f11688J = iArr2;
        }

        /* renamed from: z */
        int m13107z(int[] iArr, Drawable drawable) {
            int m13076a = m13076a(drawable);
            this.f11688J[m13076a] = iArr;
            return m13076a;
        }
    }

    C2401e(a aVar) {
        if (aVar != null) {
            mo13043h(aVar);
        }
    }

    C2401e(a aVar, Resources resources) {
        mo13043h(new a(aVar, this, resources));
        onStateChange(getState());
    }

    @Override // p029e.C2398b, android.graphics.drawable.Drawable
    public void applyTheme(Resources.Theme theme) {
        super.applyTheme(theme);
        onStateChange(getState());
    }

    @Override // p029e.C2398b
    /* renamed from: h */
    void mo13043h(C2398b.d dVar) {
        super.mo13043h(dVar);
        if (dVar instanceof a) {
            this.f11686q = (a) dVar;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // p029e.C2398b
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public a mo13042b() {
        return new a(this.f11686q, this, null);
    }

    /* renamed from: k */
    int[] m13105k(AttributeSet attributeSet) {
        int attributeCount = attributeSet.getAttributeCount();
        int[] iArr = new int[attributeCount];
        int i6 = 0;
        for (int i7 = 0; i7 < attributeCount; i7++) {
            int attributeNameResource = attributeSet.getAttributeNameResource(i7);
            if (attributeNameResource != 0 && attributeNameResource != 16842960 && attributeNameResource != 16843161) {
                int i8 = i6 + 1;
                if (!attributeSet.getAttributeBooleanValue(i7, false)) {
                    attributeNameResource = -attributeNameResource;
                }
                iArr[i6] = attributeNameResource;
                i6 = i8;
            }
        }
        return StateSet.trimStateSet(iArr, i6);
    }

    @Override // p029e.C2398b, android.graphics.drawable.Drawable
    public Drawable mutate() {
        if (!this.f11687r && super.mutate() == this) {
            this.f11686q.mo13057r();
            this.f11687r = true;
        }
        return this;
    }

    @Override // p029e.C2398b, android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        boolean onStateChange = super.onStateChange(iArr);
        int m13106A = this.f11686q.m13106A(iArr);
        if (m13106A < 0) {
            m13106A = this.f11686q.m13106A(StateSet.WILD_CARD);
        }
        return m13067g(m13106A) || onStateChange;
    }
}
