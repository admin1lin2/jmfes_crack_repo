package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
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
import p088m2.C2973g;
import p088m2.C2975i;
import p088m2.C2977k;

/* loaded from: classes.dex */
public class SingleDateSelector implements DateSelector<Long> {
    public static final Parcelable.Creator<SingleDateSelector> CREATOR = new C1632b();

    /* renamed from: c */
    private CharSequence f7628c;

    /* renamed from: f */
    private Long f7629f;

    /* renamed from: g */
    private SimpleDateFormat f7630g;

    /* renamed from: com.google.android.material.datepicker.SingleDateSelector$a */
    class C1631a extends AbstractC1637e {

        /* renamed from: k */
        final /* synthetic */ AbstractC1648p f7631k;

        /* renamed from: l */
        final /* synthetic */ TextInputLayout f7632l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C1631a(String str, DateFormat dateFormat, TextInputLayout textInputLayout, CalendarConstraints calendarConstraints, AbstractC1648p abstractC1648p, TextInputLayout textInputLayout2) {
            super(str, dateFormat, textInputLayout, calendarConstraints);
            this.f7631k = abstractC1648p;
            this.f7632l = textInputLayout2;
        }

        @Override // com.google.android.material.datepicker.AbstractC1637e
        /* renamed from: f */
        void mo9311f() {
            SingleDateSelector.this.f7628c = this.f7632l.getError();
            this.f7631k.mo9381a();
        }

        @Override // com.google.android.material.datepicker.AbstractC1637e
        /* renamed from: g */
        void mo9312g(Long l6) {
            if (l6 == null) {
                SingleDateSelector.this.m9318o();
            } else {
                SingleDateSelector.this.mo9243j(l6.longValue());
            }
            SingleDateSelector.this.f7628c = null;
            this.f7631k.mo9382b(SingleDateSelector.this.mo9242i());
        }
    }

    /* renamed from: com.google.android.material.datepicker.SingleDateSelector$b */
    class C1632b implements Parcelable.Creator<SingleDateSelector> {
        C1632b() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public SingleDateSelector createFromParcel(Parcel parcel) {
            SingleDateSelector singleDateSelector = new SingleDateSelector();
            singleDateSelector.f7629f = (Long) parcel.readValue(Long.class.getClassLoader());
            return singleDateSelector;
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public SingleDateSelector[] newArray(int i6) {
            return new SingleDateSelector[i6];
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: o */
    public void m9318o() {
        this.f7629f = null;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    /* renamed from: a */
    public String mo9236a(Context context) {
        Resources resources = context.getResources();
        Long l6 = this.f7629f;
        return resources.getString(C2977k.mtrl_picker_announce_current_selection, l6 == null ? resources.getString(C2977k.mtrl_picker_announce_current_selection_none) : C1641i.m9349m(l6.longValue()));
    }

    @Override // com.google.android.material.datepicker.DateSelector
    /* renamed from: b */
    public String mo9237b(Context context) {
        Resources resources = context.getResources();
        Long l6 = this.f7629f;
        if (l6 == null) {
            return resources.getString(C2977k.mtrl_picker_date_header_unselected);
        }
        return resources.getString(C2977k.mtrl_picker_date_header_selected, C1641i.m9349m(l6.longValue()));
    }

    @Override // com.google.android.material.datepicker.DateSelector
    /* renamed from: c */
    public int mo9238c(Context context) {
        return C0012b.m98d(context, C2969c.materialCalendarTheme, C1643k.class.getCanonicalName());
    }

    @Override // com.google.android.material.datepicker.DateSelector
    /* renamed from: d */
    public Collection<C0618d<Long, Long>> mo9239d() {
        return new ArrayList();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    /* renamed from: g */
    public boolean mo9240g() {
        return this.f7629f != null;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    /* renamed from: h */
    public Collection<Long> mo9241h() {
        ArrayList arrayList = new ArrayList();
        Long l6 = this.f7629f;
        if (l6 != null) {
            arrayList.add(l6);
        }
        return arrayList;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    /* renamed from: j */
    public void mo9243j(long j6) {
        this.f7629f = Long.valueOf(j6);
    }

    @Override // com.google.android.material.datepicker.DateSelector
    /* renamed from: k */
    public View mo9244k(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle, CalendarConstraints calendarConstraints, AbstractC1648p<Long> abstractC1648p) {
        View inflate = layoutInflater.inflate(C2975i.mtrl_picker_text_input_date, viewGroup, false);
        TextInputLayout textInputLayout = (TextInputLayout) inflate.findViewById(C2973g.mtrl_picker_text_input_date);
        textInputLayout.setErrorAccessibilityLiveRegion(0);
        EditText editText = textInputLayout.getEditText();
        if (C1702i.m9814a()) {
            editText.setInputType(17);
        }
        SimpleDateFormat simpleDateFormat = this.f7630g;
        boolean z5 = simpleDateFormat != null;
        if (!z5) {
            simpleDateFormat = C1655w.m9422g();
        }
        SimpleDateFormat simpleDateFormat2 = simpleDateFormat;
        String pattern = z5 ? simpleDateFormat2.toPattern() : C1655w.m9423h(inflate.getResources(), simpleDateFormat2);
        textInputLayout.setPlaceholderText(pattern);
        Long l6 = this.f7629f;
        if (l6 != null) {
            editText.setText(simpleDateFormat2.format(l6));
        }
        editText.addTextChangedListener(new C1631a(pattern, simpleDateFormat2, textInputLayout, calendarConstraints, abstractC1648p, textInputLayout));
        C1639g.m9335b(editText);
        return inflate;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    /* renamed from: l */
    public String mo9245l() {
        if (TextUtils.isEmpty(this.f7628c)) {
            return null;
        }
        return this.f7628c.toString();
    }

    @Override // com.google.android.material.datepicker.DateSelector
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public Long mo9242i() {
        return this.f7629f;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        parcel.writeValue(this.f7629f);
    }
}
