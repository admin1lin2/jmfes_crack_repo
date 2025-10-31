package com.google.android.material.timepicker;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Checkable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.button.MaterialButtonToggleGroup;
import com.google.android.material.chip.Chip;
import p088m2.C2973g;
import p088m2.C2975i;

/* loaded from: classes.dex */
class TimePickerView extends ConstraintLayout {

    /* renamed from: C */
    private final Chip f9020C;

    /* renamed from: D */
    private final Chip f9021D;

    /* renamed from: E */
    private final ClockHandView f9022E;

    /* renamed from: F */
    private final ClockFaceView f9023F;

    /* renamed from: G */
    private final MaterialButtonToggleGroup f9024G;

    /* renamed from: H */
    private final View.OnClickListener f9025H;

    /* renamed from: com.google.android.material.timepicker.TimePickerView$a */
    class ViewOnClickListenerC1878a implements View.OnClickListener {
        ViewOnClickListenerC1878a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            TimePickerView.m10966B(TimePickerView.this);
        }
    }

    /* renamed from: com.google.android.material.timepicker.TimePickerView$b */
    class C1879b extends GestureDetector.SimpleOnGestureListener {
        C1879b() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent motionEvent) {
            TimePickerView.m10967C(TimePickerView.this);
            return false;
        }
    }

    /* renamed from: com.google.android.material.timepicker.TimePickerView$c */
    class ViewOnTouchListenerC1880c implements View.OnTouchListener {

        /* renamed from: c */
        final /* synthetic */ GestureDetector f9028c;

        ViewOnTouchListenerC1880c(GestureDetector gestureDetector) {
            this.f9028c = gestureDetector;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (((Checkable) view).isChecked()) {
                return this.f9028c.onTouchEvent(motionEvent);
            }
            return false;
        }
    }

    /* renamed from: com.google.android.material.timepicker.TimePickerView$d */
    interface InterfaceC1881d {
    }

    /* renamed from: com.google.android.material.timepicker.TimePickerView$e */
    interface InterfaceC1882e {
    }

    public TimePickerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TimePickerView(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        this.f9025H = new ViewOnClickListenerC1878a();
        LayoutInflater.from(context).inflate(C2975i.material_timepicker, this);
        this.f9023F = (ClockFaceView) findViewById(C2973g.material_clock_face);
        MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) findViewById(C2973g.material_clock_period_toggle);
        this.f9024G = materialButtonToggleGroup;
        materialButtonToggleGroup.m8863b(new MaterialButtonToggleGroup.InterfaceC1582d() { // from class: com.google.android.material.timepicker.e
            @Override // com.google.android.material.button.MaterialButtonToggleGroup.InterfaceC1582d
            /* renamed from: a */
            public final void mo8875a(MaterialButtonToggleGroup materialButtonToggleGroup2, int i7, boolean z5) {
                TimePickerView.this.m10968D(materialButtonToggleGroup2, i7, z5);
            }
        });
        this.f9020C = (Chip) findViewById(C2973g.material_minute_tv);
        this.f9021D = (Chip) findViewById(C2973g.material_hour_tv);
        this.f9022E = (ClockHandView) findViewById(C2973g.material_clock_hand);
        m10970F();
        m10969E();
    }

    /* renamed from: B */
    static /* synthetic */ InterfaceC1882e m10966B(TimePickerView timePickerView) {
        timePickerView.getClass();
        return null;
    }

    /* renamed from: C */
    static /* synthetic */ InterfaceC1881d m10967C(TimePickerView timePickerView) {
        timePickerView.getClass();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: D */
    public /* synthetic */ void m10968D(MaterialButtonToggleGroup materialButtonToggleGroup, int i6, boolean z5) {
    }

    /* renamed from: E */
    private void m10969E() {
        Chip chip = this.f9020C;
        int i6 = C2973g.selection_type;
        chip.setTag(i6, 12);
        this.f9021D.setTag(i6, 10);
        this.f9020C.setOnClickListener(this.f9025H);
        this.f9021D.setOnClickListener(this.f9025H);
        this.f9020C.setAccessibilityClassName("android.view.View");
        this.f9021D.setAccessibilityClassName("android.view.View");
    }

    @SuppressLint({"ClickableViewAccessibility"})
    /* renamed from: F */
    private void m10970F() {
        ViewOnTouchListenerC1880c viewOnTouchListenerC1880c = new ViewOnTouchListenerC1880c(new GestureDetector(getContext(), new C1879b()));
        this.f9020C.setOnTouchListener(viewOnTouchListenerC1880c);
        this.f9021D.setOnTouchListener(viewOnTouchListenerC1880c);
    }

    @Override // android.view.View
    protected void onVisibilityChanged(View view, int i6) {
        super.onVisibilityChanged(view, i6);
        if (view == this && i6 == 0) {
            this.f9021D.sendAccessibilityEvent(8);
        }
    }
}
