package p025d2;

import android.view.GestureDetector;
import android.view.MotionEvent;
import com.contrarywind.view.WheelView;

/* renamed from: d2.a */
/* loaded from: classes.dex */
public final class C2356a extends GestureDetector.SimpleOnGestureListener {

    /* renamed from: c */
    private final WheelView f11410c;

    public C2356a(WheelView wheelView) {
        this.f11410c = wheelView;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f6, float f7) {
        this.f11410c.m8207r(f7);
        return true;
    }
}
