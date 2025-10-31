package p103o3;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.GridView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.jmfes.digitalpen.R;
import p144v0.C3426a;

/* renamed from: o3.c */
/* loaded from: classes.dex */
public final class C3061c {

    /* renamed from: a */
    private final ConstraintLayout f13202a;

    /* renamed from: b */
    public final Button f13203b;

    /* renamed from: c */
    public final Button f13204c;

    /* renamed from: d */
    public final Button f13205d;

    /* renamed from: e */
    public final Button f13206e;

    /* renamed from: f */
    public final Button f13207f;

    /* renamed from: g */
    public final Button f13208g;

    /* renamed from: h */
    public final GridView f13209h;

    /* renamed from: i */
    public final FrameLayout f13210i;

    /* renamed from: j */
    public final TextView f13211j;

    private C3061c(ConstraintLayout constraintLayout, Button button, Button button2, Button button3, Button button4, Button button5, Button button6, GridView gridView, FrameLayout frameLayout, TextView textView) {
        this.f13202a = constraintLayout;
        this.f13203b = button;
        this.f13204c = button2;
        this.f13205d = button3;
        this.f13206e = button4;
        this.f13207f = button5;
        this.f13208g = button6;
        this.f13209h = gridView;
        this.f13210i = frameLayout;
        this.f13211j = textView;
    }

    /* renamed from: a */
    public static C3061c m15313a(View view) {
        int i6 = R.id.btn_day_ex1;
        Button button = (Button) C3426a.m16978a(view, R.id.btn_day_ex1);
        if (button != null) {
            i6 = R.id.btn_day_ex2;
            Button button2 = (Button) C3426a.m16978a(view, R.id.btn_day_ex2);
            if (button2 != null) {
                i6 = R.id.btn_month_ex1;
                Button button3 = (Button) C3426a.m16978a(view, R.id.btn_month_ex1);
                if (button3 != null) {
                    i6 = R.id.btn_month_ex2;
                    Button button4 = (Button) C3426a.m16978a(view, R.id.btn_month_ex2);
                    if (button4 != null) {
                        i6 = R.id.btn_week_ex1;
                        Button button5 = (Button) C3426a.m16978a(view, R.id.btn_week_ex1);
                        if (button5 != null) {
                            i6 = R.id.btn_week_ex2;
                            Button button6 = (Button) C3426a.m16978a(view, R.id.btn_week_ex2);
                            if (button6 != null) {
                                i6 = R.id.gridView;
                                GridView gridView = (GridView) C3426a.m16978a(view, R.id.gridView);
                                if (gridView != null) {
                                    i6 = R.id.layout_dashboard;
                                    FrameLayout frameLayout = (FrameLayout) C3426a.m16978a(view, R.id.layout_dashboard);
                                    if (frameLayout != null) {
                                        i6 = R.id.text_dashboard;
                                        TextView textView = (TextView) C3426a.m16978a(view, R.id.text_dashboard);
                                        if (textView != null) {
                                            return new C3061c((ConstraintLayout) view, button, button2, button3, button4, button5, button6, gridView, frameLayout, textView);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i6)));
    }

    /* renamed from: c */
    public static C3061c m15314c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z5) {
        View inflate = layoutInflater.inflate(R.layout.fragment_dashboard, viewGroup, false);
        if (z5) {
            viewGroup.addView(inflate);
        }
        return m15313a(inflate);
    }

    /* renamed from: b */
    public ConstraintLayout m15315b() {
        return this.f13202a;
    }
}
