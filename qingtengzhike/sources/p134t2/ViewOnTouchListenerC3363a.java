package p134t2;

import android.R;
import android.app.Dialog;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;

/* renamed from: t2.a */
/* loaded from: classes.dex */
public class ViewOnTouchListenerC3363a implements View.OnTouchListener {

    /* renamed from: c */
    private final Dialog f14291c;

    /* renamed from: f */
    private final int f14292f;

    /* renamed from: g */
    private final int f14293g;

    /* renamed from: h */
    private final int f14294h;

    public ViewOnTouchListenerC3363a(Dialog dialog, Rect rect) {
        this.f14291c = dialog;
        this.f14292f = rect.left;
        this.f14293g = rect.top;
        this.f14294h = ViewConfiguration.get(dialog.getContext()).getScaledWindowTouchSlop();
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        View findViewById = view.findViewById(R.id.content);
        int left = this.f14292f + findViewById.getLeft();
        int width = findViewById.getWidth() + left;
        if (new RectF(left, this.f14293g + findViewById.getTop(), width, findViewById.getHeight() + r3).contains(motionEvent.getX(), motionEvent.getY())) {
            return false;
        }
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        if (motionEvent.getAction() == 1) {
            obtain.setAction(4);
        }
        if (Build.VERSION.SDK_INT < 28) {
            obtain.setAction(0);
            int i6 = this.f14294h;
            obtain.setLocation((-i6) - 1, (-i6) - 1);
        }
        view.performClick();
        return this.f14291c.onTouchEvent(obtain);
    }
}
