package p103o3;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.jmfes.digitalpen.R;
import p144v0.C3426a;

/* renamed from: o3.b */
/* loaded from: classes.dex */
public final class C3060b {

    /* renamed from: a */
    private final LinearLayout f13194a;

    /* renamed from: b */
    public final Button f13195b;

    /* renamed from: c */
    public final ImageView f13196c;

    /* renamed from: d */
    public final EditText f13197d;

    /* renamed from: e */
    public final EditText f13198e;

    /* renamed from: f */
    public final LinearLayout f13199f;

    /* renamed from: g */
    public final ConstraintLayout f13200g;

    /* renamed from: h */
    public final BottomNavigationView f13201h;

    private C3060b(LinearLayout linearLayout, Button button, ImageView imageView, EditText editText, EditText editText2, LinearLayout linearLayout2, ConstraintLayout constraintLayout, BottomNavigationView bottomNavigationView) {
        this.f13194a = linearLayout;
        this.f13195b = button;
        this.f13196c = imageView;
        this.f13197d = editText;
        this.f13198e = editText2;
        this.f13199f = linearLayout2;
        this.f13200g = constraintLayout;
        this.f13201h = bottomNavigationView;
    }

    /* renamed from: a */
    public static C3060b m15309a(View view) {
        int i6 = R.id.btn_login;
        Button button = (Button) C3426a.m16978a(view, R.id.btn_login);
        if (button != null) {
            i6 = R.id.imageView2;
            ImageView imageView = (ImageView) C3426a.m16978a(view, R.id.imageView2);
            if (imageView != null) {
                i6 = R.id.input_password;
                EditText editText = (EditText) C3426a.m16978a(view, R.id.input_password);
                if (editText != null) {
                    i6 = R.id.input_username;
                    EditText editText2 = (EditText) C3426a.m16978a(view, R.id.input_username);
                    if (editText2 != null) {
                        i6 = R.id.layout_login;
                        LinearLayout linearLayout = (LinearLayout) C3426a.m16978a(view, R.id.layout_login);
                        if (linearLayout != null) {
                            i6 = R.id.main_container;
                            ConstraintLayout constraintLayout = (ConstraintLayout) C3426a.m16978a(view, R.id.main_container);
                            if (constraintLayout != null) {
                                i6 = R.id.nav_view;
                                BottomNavigationView bottomNavigationView = (BottomNavigationView) C3426a.m16978a(view, R.id.nav_view);
                                if (bottomNavigationView != null) {
                                    return new C3060b((LinearLayout) view, button, imageView, editText, editText2, linearLayout, constraintLayout, bottomNavigationView);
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
    public static C3060b m15310c(LayoutInflater layoutInflater) {
        return m15311d(layoutInflater, null, false);
    }

    /* renamed from: d */
    public static C3060b m15311d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z5) {
        View inflate = layoutInflater.inflate(R.layout.activity_main, viewGroup, false);
        if (z5) {
            viewGroup.addView(inflate);
        }
        return m15309a(inflate);
    }

    /* renamed from: b */
    public LinearLayout m15312b() {
        return this.f13194a;
    }
}
