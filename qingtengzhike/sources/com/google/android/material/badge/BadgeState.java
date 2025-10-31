package com.google.android.material.badge;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import com.google.android.material.internal.C1690a0;
import java.util.Locale;
import p004a3.C0014d;
import p004a3.C0015e;
import p088m2.C2971e;
import p088m2.C2976j;
import p088m2.C2977k;
import p088m2.C2978l;
import p088m2.C2979m;
import p140u2.C3380d;

/* loaded from: classes.dex */
public final class BadgeState {

    /* renamed from: a */
    private final State f7065a;

    /* renamed from: b */
    private final State f7066b;

    /* renamed from: c */
    final float f7067c;

    /* renamed from: d */
    final float f7068d;

    /* renamed from: e */
    final float f7069e;

    public static final class State implements Parcelable {
        public static final Parcelable.Creator<State> CREATOR = new C1540a();

        /* renamed from: c */
        private int f7070c;

        /* renamed from: f */
        private Integer f7071f;

        /* renamed from: g */
        private Integer f7072g;

        /* renamed from: h */
        private int f7073h;

        /* renamed from: i */
        private int f7074i;

        /* renamed from: j */
        private int f7075j;

        /* renamed from: k */
        private Locale f7076k;

        /* renamed from: l */
        private CharSequence f7077l;

        /* renamed from: m */
        private int f7078m;

        /* renamed from: n */
        private int f7079n;

        /* renamed from: o */
        private Integer f7080o;

        /* renamed from: p */
        private Boolean f7081p;

        /* renamed from: q */
        private Integer f7082q;

        /* renamed from: r */
        private Integer f7083r;

        /* renamed from: s */
        private Integer f7084s;

        /* renamed from: t */
        private Integer f7085t;

        /* renamed from: u */
        private Integer f7086u;

        /* renamed from: v */
        private Integer f7087v;

        /* renamed from: com.google.android.material.badge.BadgeState$State$a */
        class C1540a implements Parcelable.Creator<State> {
            C1540a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public State createFromParcel(Parcel parcel) {
                return new State(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public State[] newArray(int i6) {
                return new State[i6];
            }
        }

        public State() {
            this.f7073h = 255;
            this.f7074i = -2;
            this.f7075j = -2;
            this.f7081p = Boolean.TRUE;
        }

        State(Parcel parcel) {
            this.f7073h = 255;
            this.f7074i = -2;
            this.f7075j = -2;
            this.f7081p = Boolean.TRUE;
            this.f7070c = parcel.readInt();
            this.f7071f = (Integer) parcel.readSerializable();
            this.f7072g = (Integer) parcel.readSerializable();
            this.f7073h = parcel.readInt();
            this.f7074i = parcel.readInt();
            this.f7075j = parcel.readInt();
            this.f7077l = parcel.readString();
            this.f7078m = parcel.readInt();
            this.f7080o = (Integer) parcel.readSerializable();
            this.f7082q = (Integer) parcel.readSerializable();
            this.f7083r = (Integer) parcel.readSerializable();
            this.f7084s = (Integer) parcel.readSerializable();
            this.f7085t = (Integer) parcel.readSerializable();
            this.f7086u = (Integer) parcel.readSerializable();
            this.f7087v = (Integer) parcel.readSerializable();
            this.f7081p = (Boolean) parcel.readSerializable();
            this.f7076k = (Locale) parcel.readSerializable();
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i6) {
            parcel.writeInt(this.f7070c);
            parcel.writeSerializable(this.f7071f);
            parcel.writeSerializable(this.f7072g);
            parcel.writeInt(this.f7073h);
            parcel.writeInt(this.f7074i);
            parcel.writeInt(this.f7075j);
            CharSequence charSequence = this.f7077l;
            parcel.writeString(charSequence == null ? null : charSequence.toString());
            parcel.writeInt(this.f7078m);
            parcel.writeSerializable(this.f7080o);
            parcel.writeSerializable(this.f7082q);
            parcel.writeSerializable(this.f7083r);
            parcel.writeSerializable(this.f7084s);
            parcel.writeSerializable(this.f7085t);
            parcel.writeSerializable(this.f7086u);
            parcel.writeSerializable(this.f7087v);
            parcel.writeSerializable(this.f7081p);
            parcel.writeSerializable(this.f7076k);
        }
    }

    BadgeState(Context context, int i6, int i7, int i8, State state) {
        int i9;
        Integer valueOf;
        Locale locale;
        Locale.Category category;
        State state2 = new State();
        this.f7066b = state2;
        state = state == null ? new State() : state;
        if (i6 != 0) {
            state.f7070c = i6;
        }
        TypedArray m8518a = m8518a(context, state.f7070c, i7, i8);
        Resources resources = context.getResources();
        this.f7067c = m8518a.getDimensionPixelSize(C2979m.Badge_badgeRadius, resources.getDimensionPixelSize(C2971e.mtrl_badge_radius));
        this.f7069e = m8518a.getDimensionPixelSize(C2979m.Badge_badgeWidePadding, resources.getDimensionPixelSize(C2971e.mtrl_badge_long_text_horizontal_padding));
        this.f7068d = m8518a.getDimensionPixelSize(C2979m.Badge_badgeWithTextRadius, resources.getDimensionPixelSize(C2971e.mtrl_badge_with_text_radius));
        state2.f7073h = state.f7073h == -2 ? 255 : state.f7073h;
        state2.f7077l = state.f7077l == null ? context.getString(C2977k.mtrl_badge_numberless_content_description) : state.f7077l;
        state2.f7078m = state.f7078m == 0 ? C2976j.mtrl_badge_content_description : state.f7078m;
        state2.f7079n = state.f7079n == 0 ? C2977k.mtrl_exceed_max_badge_number_content_description : state.f7079n;
        state2.f7081p = Boolean.valueOf(state.f7081p == null || state.f7081p.booleanValue());
        state2.f7075j = state.f7075j == -2 ? m8518a.getInt(C2979m.Badge_maxCharacterCount, 4) : state.f7075j;
        if (state.f7074i != -2) {
            i9 = state.f7074i;
        } else {
            int i10 = C2979m.Badge_number;
            i9 = m8518a.hasValue(i10) ? m8518a.getInt(i10, 0) : -1;
        }
        state2.f7074i = i9;
        state2.f7071f = Integer.valueOf(state.f7071f == null ? m8519u(context, m8518a, C2979m.Badge_backgroundColor) : state.f7071f.intValue());
        if (state.f7072g != null) {
            valueOf = state.f7072g;
        } else {
            int i11 = C2979m.Badge_badgeTextColor;
            valueOf = Integer.valueOf(m8518a.hasValue(i11) ? m8519u(context, m8518a, i11) : new C0015e(context, C2978l.TextAppearance_MaterialComponents_Badge).m121i().getDefaultColor());
        }
        state2.f7072g = valueOf;
        state2.f7080o = Integer.valueOf(state.f7080o == null ? m8518a.getInt(C2979m.Badge_badgeGravity, 8388661) : state.f7080o.intValue());
        state2.f7082q = Integer.valueOf(state.f7082q == null ? m8518a.getDimensionPixelOffset(C2979m.Badge_horizontalOffset, 0) : state.f7082q.intValue());
        state2.f7083r = Integer.valueOf(state.f7083r == null ? m8518a.getDimensionPixelOffset(C2979m.Badge_verticalOffset, 0) : state.f7083r.intValue());
        state2.f7084s = Integer.valueOf(state.f7084s == null ? m8518a.getDimensionPixelOffset(C2979m.Badge_horizontalOffsetWithText, state2.f7082q.intValue()) : state.f7084s.intValue());
        state2.f7085t = Integer.valueOf(state.f7085t == null ? m8518a.getDimensionPixelOffset(C2979m.Badge_verticalOffsetWithText, state2.f7083r.intValue()) : state.f7085t.intValue());
        state2.f7086u = Integer.valueOf(state.f7086u == null ? 0 : state.f7086u.intValue());
        state2.f7087v = Integer.valueOf(state.f7087v != null ? state.f7087v.intValue() : 0);
        m8518a.recycle();
        if (state.f7076k != null) {
            locale = state.f7076k;
        } else if (Build.VERSION.SDK_INT >= 24) {
            category = Locale.Category.FORMAT;
            locale = Locale.getDefault(category);
        } else {
            locale = Locale.getDefault();
        }
        state2.f7076k = locale;
        this.f7065a = state;
    }

    /* renamed from: a */
    private TypedArray m8518a(Context context, int i6, int i7, int i8) {
        AttributeSet attributeSet;
        int i9;
        if (i6 != 0) {
            AttributeSet m16902g = C3380d.m16902g(context, i6, "badge");
            i9 = m16902g.getStyleAttribute();
            attributeSet = m16902g;
        } else {
            attributeSet = null;
            i9 = 0;
        }
        return C1690a0.m9678i(context, attributeSet, C2979m.Badge, i7, i9 == 0 ? i8 : i9, new int[0]);
    }

    /* renamed from: u */
    private static int m8519u(Context context, TypedArray typedArray, int i6) {
        return C0014d.m102a(context, typedArray, i6).getDefaultColor();
    }

    /* renamed from: b */
    int m8520b() {
        return this.f7066b.f7086u.intValue();
    }

    /* renamed from: c */
    int m8521c() {
        return this.f7066b.f7087v.intValue();
    }

    /* renamed from: d */
    int m8522d() {
        return this.f7066b.f7073h;
    }

    /* renamed from: e */
    int m8523e() {
        return this.f7066b.f7071f.intValue();
    }

    /* renamed from: f */
    int m8524f() {
        return this.f7066b.f7080o.intValue();
    }

    /* renamed from: g */
    int m8525g() {
        return this.f7066b.f7072g.intValue();
    }

    /* renamed from: h */
    int m8526h() {
        return this.f7066b.f7079n;
    }

    /* renamed from: i */
    CharSequence m8527i() {
        return this.f7066b.f7077l;
    }

    /* renamed from: j */
    int m8528j() {
        return this.f7066b.f7078m;
    }

    /* renamed from: k */
    int m8529k() {
        return this.f7066b.f7084s.intValue();
    }

    /* renamed from: l */
    int m8530l() {
        return this.f7066b.f7082q.intValue();
    }

    /* renamed from: m */
    int m8531m() {
        return this.f7066b.f7075j;
    }

    /* renamed from: n */
    int m8532n() {
        return this.f7066b.f7074i;
    }

    /* renamed from: o */
    Locale m8533o() {
        return this.f7066b.f7076k;
    }

    /* renamed from: p */
    State m8534p() {
        return this.f7065a;
    }

    /* renamed from: q */
    int m8535q() {
        return this.f7066b.f7085t.intValue();
    }

    /* renamed from: r */
    int m8536r() {
        return this.f7066b.f7083r.intValue();
    }

    /* renamed from: s */
    boolean m8537s() {
        return this.f7066b.f7074i != -1;
    }

    /* renamed from: t */
    boolean m8538t() {
        return this.f7066b.f7081p.booleanValue();
    }

    /* renamed from: v */
    void m8539v(int i6) {
        this.f7065a.f7073h = i6;
        this.f7066b.f7073h = i6;
    }
}
