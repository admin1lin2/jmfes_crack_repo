package p103o3;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.jmfes.digitalpen.R;
import p144v0.C3426a;

/* renamed from: o3.a */
/* loaded from: classes.dex */
public final class C3059a {

    /* renamed from: a */
    private final ConstraintLayout f13188a;

    /* renamed from: b */
    public final ConstraintLayout f13189b;

    /* renamed from: c */
    public final ProgressBar f13190c;

    /* renamed from: d */
    public final Button f13191d;

    /* renamed from: e */
    public final EditText f13192e;

    /* renamed from: f */
    public final EditText f13193f;

    private C3059a(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ProgressBar progressBar, Button button, EditText editText, EditText editText2) {
        this.f13188a = constraintLayout;
        this.f13189b = constraintLayout2;
        this.f13190c = progressBar;
        this.f13191d = button;
        this.f13192e = editText;
        this.f13193f = editText2;
    }

    /* renamed from: a */
    public static C3059a m15305a(View view) {
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        int i6 = R.id.loading;
        ProgressBar progressBar = (ProgressBar) C3426a.m16978a(view, R.id.loading);
        if (progressBar != null) {
            i6 = R.id.login;
            Button button = (Button) C3426a.m16978a(view, R.id.login);
            if (button != null) {
                i6 = R.id.password;
                EditText editText = (EditText) C3426a.m16978a(view, R.id.password);
                if (editText != null) {
                    i6 = R.id.username;
                    EditText editText2 = (EditText) C3426a.m16978a(view, R.id.username);
                    if (editText2 != null) {
                        return new C3059a(constraintLayout, constraintLayout, progressBar, button, editText, editText2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i6)));
    }

    /* renamed from: c */
    public static C3059a m15306c(LayoutInflater layoutInflater) {
        return m15307d(layoutInflater, null, false);
    }

    /* renamed from: d */
    public static C3059a m15307d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z5) {
        View inflate = layoutInflater.inflate(R.layout.activity_login, viewGroup, false);
        if (z5) {
            viewGroup.addView(inflate);
        }
        return m15305a(inflate);
    }

    /* renamed from: b */
    public ConstraintLayout m15308b() {
        return this.f13188a;
    }
}
