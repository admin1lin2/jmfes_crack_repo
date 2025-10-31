package p103o3;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.GridView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.jmfes.digitalpen.R;
import p144v0.C3426a;

/* renamed from: o3.d */
/* loaded from: classes.dex */
public final class C3062d {

    /* renamed from: a */
    private final ConstraintLayout f13212a;

    /* renamed from: b */
    public final Button f13213b;

    /* renamed from: c */
    public final GridView f13214c;

    /* renamed from: d */
    public final FrameLayout f13215d;

    /* renamed from: e */
    public final TextView f13216e;

    /* renamed from: f */
    public final RecyclerView f13217f;

    private C3062d(ConstraintLayout constraintLayout, Button button, GridView gridView, FrameLayout frameLayout, TextView textView, RecyclerView recyclerView) {
        this.f13212a = constraintLayout;
        this.f13213b = button;
        this.f13214c = gridView;
        this.f13215d = frameLayout;
        this.f13216e = textView;
        this.f13217f = recyclerView;
    }

    /* renamed from: a */
    public static C3062d m15316a(View view) {
        int i6 = R.id.btn_refresh_list;
        Button button = (Button) C3426a.m16978a(view, R.id.btn_refresh_list);
        if (button != null) {
            i6 = R.id.gridView;
            GridView gridView = (GridView) C3426a.m16978a(view, R.id.gridView);
            if (gridView != null) {
                i6 = R.id.layout_home;
                FrameLayout frameLayout = (FrameLayout) C3426a.m16978a(view, R.id.layout_home);
                if (frameLayout != null) {
                    i6 = R.id.text_home;
                    TextView textView = (TextView) C3426a.m16978a(view, R.id.text_home);
                    if (textView != null) {
                        i6 = R.id.toDoList;
                        RecyclerView recyclerView = (RecyclerView) C3426a.m16978a(view, R.id.toDoList);
                        if (recyclerView != null) {
                            return new C3062d((ConstraintLayout) view, button, gridView, frameLayout, textView, recyclerView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i6)));
    }

    /* renamed from: c */
    public static C3062d m15317c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z5) {
        View inflate = layoutInflater.inflate(R.layout.fragment_home, viewGroup, false);
        if (z5) {
            viewGroup.addView(inflate);
        }
        return m15316a(inflate);
    }

    /* renamed from: b */
    public ConstraintLayout m15318b() {
        return this.f13212a;
    }
}
