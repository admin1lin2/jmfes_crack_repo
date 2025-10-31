package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import androidx.core.util.C0618d;
import com.google.android.material.internal.C1702i;
import com.google.android.material.textfield.TextInputLayout;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import p004a3.C0012b;
import p088m2.C2969c;
import p088m2.C2971e;
import p088m2.C2973g;
import p088m2.C2975i;
import p088m2.C2977k;

/* loaded from: classes.dex */
public class RangeDateSelector implements DateSelector<C0618d<Long, Long>> {
    public static final Parcelable.Creator<RangeDateSelector> CREATOR = new C1630c();

    /* renamed from: c */
    private CharSequence f7612c;

    /* renamed from: f */
    private String f7613f;

    /* renamed from: g */
    private final String f7614g = " ";

    /* renamed from: h */
    private Long f7615h = null;

    /* renamed from: i */
    private Long f7616i = null;

    /* renamed from: j */
    private Long f7617j = null;

    /* renamed from: k */
    private Long f7618k = null;

    /* renamed from: l */
    private SimpleDateFormat f7619l;

    /* renamed from: com.google.android.material.datepicker.RangeDateSelector$a */
    class C1628a extends AbstractC1637e {

        /* renamed from: k */
        final /* synthetic */ TextInputLayout f7620k;

        /* renamed from: l */
        final /* synthetic */ TextInputLayout f7621l;

        /* renamed from: m */
        final /* synthetic */ AbstractC1648p f7622m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C1628a(String str, DateFormat dateFormat, TextInputLayout textInputLayout, CalendarConstraints calendarConstraints, TextInputLayout textInputLayout2, TextInputLayout textInputLayout3, AbstractC1648p abstractC1648p) {
            super(str, dateFormat, textInputLayout, calendarConstraints);
            this.f7620k = textInputLayout2;
            this.f7621l = textInputLayout3;
            this.f7622m = abstractC1648p;
        }

        @Override // com.google.android.material.datepicker.AbstractC1637e
        /* renamed from: f */
        void mo9311f() {
            RangeDateSelector.this.f7617j = null;
            RangeDateSelector.this.m9309v(this.f7620k, this.f7621l, this.f7622m);
        }

        @Override // com.google.android.material.datepicker.AbstractC1637e
        /* renamed from: g */
        void mo9312g(Long l6) {
            RangeDateSelector.this.f7617j = l6;
            RangeDateSelector.this.m9309v(this.f7620k, this.f7621l, this.f7622m);
        }
    }

    /* renamed from: com.google.android.material.datepicker.RangeDateSelector$b */
    class C1629b extends AbstractC1637e {

        /* renamed from: k */
        final /* synthetic */ TextInputLayout f7624k;

        /* renamed from: l */
        final /* synthetic */ TextInputLayout f7625l;

        /* renamed from: m */
        final /* synthetic */ AbstractC1648p f7626m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C1629b(String str, DateFormat dateFormat, TextInputLayout textInputLayout, CalendarConstraints calendarConstraints, TextInputLayout textInputLayout2, TextInputLayout textInputLayout3, AbstractC1648p abstractC1648p) {
            super(str, dateFormat, textInputLayout, calendarConstraints);
            this.f7624k = textInputLayout2;
            this.f7625l = textInputLayout3;
            this.f7626m = abstractC1648p;
        }

        @Override // com.google.android.material.datepicker.AbstractC1637e
        /* renamed from: f */
        void mo9311f() {
            RangeDateSelector.this.f7618k = null;
            RangeDateSelector.this.m9309v(this.f7624k, this.f7625l, this.f7626m);
        }

        @Override // com.google.android.material.datepicker.AbstractC1637e
        /* renamed from: g */
        void mo9312g(Long l6) {
            RangeDateSelector.this.f7618k = l6;
            RangeDateSelector.this.m9309v(this.f7624k, this.f7625l, this.f7626m);
        }
    }

    /* renamed from: com.google.android.material.datepicker.RangeDateSelector$c */
    class C1630c implements Parcelable.Creator<RangeDateSelector> {
        C1630c() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public RangeDateSelector createFromParcel(Parcel parcel) {
            RangeDateSelector rangeDateSelector = new RangeDateSelector();
            rangeDateSelector.f7615h = (Long) parcel.readValue(Long.class.getClassLoader());
            rangeDateSelector.f7616i = (Long) parcel.readValue(Long.class.getClassLoader());
            return rangeDateSelector;
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public RangeDateSelector[] newArray(int i6) {
            return new RangeDateSelector[i6];
        }
    }

    /* renamed from: q */
    private void m9305q(TextInputLayout textInputLayout, TextInputLayout textInputLayout2) {
        if (textInputLayout.getError() != null && this.f7613f.contentEquals(textInputLayout.getError())) {
            textInputLayout.setError(null);
        }
        if (textInputLayout2.getError() == null || !" ".contentEquals(textInputLayout2.getError())) {
            return;
        }
        textInputLayout2.setError(null);
    }

    /* renamed from: s */
    private boolean m9306s(long j6, long j7) {
        return j6 <= j7;
    }

    /* renamed from: t */
    private void m9307t(TextInputLayout textInputLayout, TextInputLayout textInputLayout2) {
        textInputLayout.setError(this.f7613f);
        textInputLayout2.setError(" ");
    }

    /* renamed from: u */
    private void m9308u(TextInputLayout textInputLayout, TextInputLayout textInputLayout2) {
        this.f7612c = !TextUtils.isEmpty(textInputLayout.getError()) ? textInputLayout.getError() : !TextUtils.isEmpty(textInputLayout2.getError()) ? textInputLayout2.getError() : null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: v */
    public void m9309v(TextInputLayout textInputLayout, TextInputLayout textInputLayout2, AbstractC1648p<C0618d<Long, Long>> abstractC1648p) {
        Long l6 = this.f7617j;
        if (l6 == null || this.f7618k == null) {
            m9305q(textInputLayout, textInputLayout2);
        } else {
            if (m9306s(l6.longValue(), this.f7618k.longValue())) {
                this.f7615h = this.f7617j;
                this.f7616i = this.f7618k;
                abstractC1648p.mo9382b(mo9242i());
                m9308u(textInputLayout, textInputLayout2);
            }
            m9307t(textInputLayout, textInputLayout2);
        }
        abstractC1648p.mo9381a();
        m9308u(textInputLayout, textInputLayout2);
    }

    @Override // com.google.android.material.datepicker.DateSelector
    /* renamed from: a */
    public String mo9236a(Context context) {
        Resources resources = context.getResources();
        C0618d<String, String> m9337a = C1641i.m9337a(this.f7615h, this.f7616i);
        String str = m9337a.f3333a;
        String string = str == null ? resources.getString(C2977k.mtrl_picker_announce_current_selection_none) : str;
        String str2 = m9337a.f3334b;
        return resources.getString(C2977k.mtrl_picker_announce_current_range_selection, string, str2 == null ? resources.getString(C2977k.mtrl_picker_announce_current_selection_none) : str2);
    }

    @Override // com.google.android.material.datepicker.DateSelector
    /* renamed from: b */
    public String mo9237b(Context context) {
        Resources resources = context.getResources();
        Long l6 = this.f7615h;
        if (l6 == null && this.f7616i == null) {
            return resources.getString(C2977k.mtrl_picker_range_header_unselected);
        }
        Long l7 = this.f7616i;
        if (l7 == null) {
            return resources.getString(C2977k.mtrl_picker_range_header_only_start_selected, C1641i.m9339c(l6.longValue()));
        }
        if (l6 == null) {
            return resources.getString(C2977k.mtrl_picker_range_header_only_end_selected, C1641i.m9339c(l7.longValue()));
        }
        C0618d<String, String> m9337a = C1641i.m9337a(l6, l7);
        return resources.getString(C2977k.mtrl_picker_range_header_selected, m9337a.f3333a, m9337a.f3334b);
    }

    @Override // com.google.android.material.datepicker.DateSelector
    /* renamed from: c */
    public int mo9238c(Context context) {
        Resources resources = context.getResources();
        DisplayMetrics displayMetrics = resources.getDisplayMetrics();
        return C0012b.m98d(context, Math.min(displayMetrics.widthPixels, displayMetrics.heightPixels) > resources.getDimensionPixelSize(C2971e.mtrl_calendar_maximum_default_fullscreen_minor_axis) ? C2969c.materialCalendarTheme : C2969c.materialCalendarFullscreenTheme, C1643k.class.getCanonicalName());
    }

    @Override // com.google.android.material.datepicker.DateSelector
    /* renamed from: d */
    public Collection<C0618d<Long, Long>> mo9239d() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C0618d(this.f7615h, this.f7616i));
        return arrayList;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    /* renamed from: g */
    public boolean mo9240g() {
        Long l6 = this.f7615h;
        return (l6 == null || this.f7616i == null || !m9306s(l6.longValue(), this.f7616i.longValue())) ? false : true;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    /* renamed from: h */
    public Collection<Long> mo9241h() {
        ArrayList arrayList = new ArrayList();
        Long l6 = this.f7615h;
        if (l6 != null) {
            arrayList.add(l6);
        }
        Long l7 = this.f7616i;
        if (l7 != null) {
            arrayList.add(l7);
        }
        return arrayList;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    /* renamed from: j */
    public void mo9243j(long j6) {
        Long l6 = this.f7615h;
        if (l6 != null) {
            if (this.f7616i == null && m9306s(l6.longValue(), j6)) {
                this.f7616i = Long.valueOf(j6);
                return;
            }
            this.f7616i = null;
        }
        this.f7615h = Long.valueOf(j6);
    }

    @Override // com.google.android.material.datepicker.DateSelector
    /* renamed from: k */
    public View mo9244k(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle, CalendarConstraints calendarConstraints, AbstractC1648p<C0618d<Long, Long>> abstractC1648p) {
        View inflate = layoutInflater.inflate(C2975i.mtrl_picker_text_input_date_range, viewGroup, false);
        TextInputLayout textInputLayout = (TextInputLayout) inflate.findViewById(C2973g.mtrl_picker_text_input_range_start);
        TextInputLayout textInputLayout2 = (TextInputLayout) inflate.findViewById(C2973g.mtrl_picker_text_input_range_end);
        textInputLayout.setErrorAccessibilityLiveRegion(0);
        textInputLayout2.setErrorAccessibilityLiveRegion(0);
        EditText editText = textInputLayout.getEditText();
        EditText editText2 = textInputLayout2.getEditText();
        if (C1702i.m9814a()) {
            editText.setInputType(17);
            editText2.setInputType(17);
        }
        this.f7613f = inflate.getResources().getString(C2977k.mtrl_picker_invalid_range);
        SimpleDateFormat simpleDateFormat = this.f7619l;
        boolean z5 = simpleDateFormat != null;
        if (!z5) {
            simpleDateFormat = C1655w.m9422g();
        }
        SimpleDateFormat simpleDateFormat2 = simpleDateFormat;
        Long l6 = this.f7615h;
        if (l6 != null) {
            editText.setText(simpleDateFormat2.format(l6));
            this.f7617j = this.f7615h;
        }
        Long l7 = this.f7616i;
        if (l7 != null) {
            editText2.setText(simpleDateFormat2.format(l7));
            this.f7618k = this.f7616i;
        }
        String pattern = z5 ? simpleDateFormat2.toPattern() : C1655w.m9423h(inflate.getResources(), simpleDateFormat2);
        textInputLayout.setPlaceholderText(pattern);
        textInputLayout2.setPlaceholderText(pattern);
        editText.addTextChangedListener(new C1628a(pattern, simpleDateFormat2, textInputLayout, calendarConstraints, textInputLayout, textInputLayout2, abstractC1648p));
        editText2.addTextChangedListener(new C1629b(pattern, simpleDateFormat2, textInputLayout2, calendarConstraints, textInputLayout, textInputLayout2, abstractC1648p));
        C1639g.m9335b(editText, editText2);
        return inflate;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    /* renamed from: l */
    public String mo9245l() {
        if (TextUtils.isEmpty(this.f7612c)) {
            return null;
        }
        return this.f7612c.toString();
    }

    @Override // com.google.android.material.datepicker.DateSelector
    /* renamed from: r, reason: merged with bridge method [inline-methods] */
    public C0618d<Long, Long> mo9242i() {
        return new C0618d<>(this.f7615h, this.f7616i);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        parcel.writeValue(this.f7615h);
        parcel.writeValue(this.f7616i);
    }
}
