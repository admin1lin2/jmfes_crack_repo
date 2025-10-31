package com.jmfes.digitalpen.p021ui.login;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.C0976d0;
import androidx.lifecycle.InterfaceC0998t;
import com.jmfes.digitalpen.R;
import p103o3.C3059a;

/* loaded from: classes.dex */
public class LoginActivity extends AppCompatActivity {

    /* renamed from: C */
    private C2321d f11129C;

    /* renamed from: D */
    private C3059a f11130D;

    /* renamed from: com.jmfes.digitalpen.ui.login.LoginActivity$a */
    class C2313a implements InterfaceC0998t<C2319b> {

        /* renamed from: a */
        final /* synthetic */ Button f11131a;

        /* renamed from: b */
        final /* synthetic */ EditText f11132b;

        /* renamed from: c */
        final /* synthetic */ EditText f11133c;

        C2313a(Button button, EditText editText, EditText editText2) {
            this.f11131a = button;
            this.f11132b = editText;
            this.f11133c = editText2;
        }

        @Override // androidx.lifecycle.InterfaceC0998t
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo4961a(C2319b c2319b) {
            if (c2319b == null) {
                return;
            }
            this.f11131a.setEnabled(c2319b.m12427c());
            if (c2319b.m12426b() != null) {
                this.f11132b.setError(LoginActivity.this.getString(c2319b.m12426b().intValue()));
            }
            if (c2319b.m12425a() != null) {
                this.f11133c.setError(LoginActivity.this.getString(c2319b.m12425a().intValue()));
            }
        }
    }

    /* renamed from: com.jmfes.digitalpen.ui.login.LoginActivity$b */
    class C2314b implements InterfaceC0998t<C2320c> {

        /* renamed from: a */
        final /* synthetic */ ProgressBar f11135a;

        C2314b(ProgressBar progressBar) {
            this.f11135a = progressBar;
        }

        @Override // androidx.lifecycle.InterfaceC0998t
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo4961a(C2320c c2320c) {
            if (c2320c == null) {
                return;
            }
            this.f11135a.setVisibility(8);
            if (c2320c.m12428a() != null) {
                LoginActivity.this.m12420q0(c2320c.m12428a());
            }
            if (c2320c.m12429b() != null) {
                LoginActivity.this.m12421r0(c2320c.m12429b());
            }
            LoginActivity.this.setResult(-1);
            LoginActivity.this.finish();
        }
    }

    /* renamed from: com.jmfes.digitalpen.ui.login.LoginActivity$c */
    class C2315c implements TextWatcher {

        /* renamed from: c */
        final /* synthetic */ EditText f11137c;

        /* renamed from: f */
        final /* synthetic */ EditText f11138f;

        C2315c(EditText editText, EditText editText2) {
            this.f11137c = editText;
            this.f11138f = editText2;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            LoginActivity.this.f11129C.m12435l(this.f11137c.getText().toString(), this.f11138f.getText().toString());
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i6, int i7, int i8) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i6, int i7, int i8) {
        }
    }

    /* renamed from: com.jmfes.digitalpen.ui.login.LoginActivity$d */
    class C2316d implements TextView.OnEditorActionListener {

        /* renamed from: a */
        final /* synthetic */ EditText f11140a;

        /* renamed from: b */
        final /* synthetic */ EditText f11141b;

        C2316d(EditText editText, EditText editText2) {
            this.f11140a = editText;
            this.f11141b = editText2;
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView textView, int i6, KeyEvent keyEvent) {
            if (i6 != 6) {
                return false;
            }
            LoginActivity.this.f11129C.m12434k(this.f11140a.getText().toString(), this.f11141b.getText().toString());
            return false;
        }
    }

    /* renamed from: com.jmfes.digitalpen.ui.login.LoginActivity$e */
    class ViewOnClickListenerC2317e implements View.OnClickListener {

        /* renamed from: c */
        final /* synthetic */ ProgressBar f11143c;

        /* renamed from: f */
        final /* synthetic */ EditText f11144f;

        /* renamed from: g */
        final /* synthetic */ EditText f11145g;

        ViewOnClickListenerC2317e(ProgressBar progressBar, EditText editText, EditText editText2) {
            this.f11143c = progressBar;
            this.f11144f = editText;
            this.f11145g = editText2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.f11143c.setVisibility(0);
            LoginActivity.this.f11129C.m12434k(this.f11144f.getText().toString(), this.f11145g.getText().toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: q0 */
    public void m12420q0(Integer num) {
        Toast.makeText(getApplicationContext(), num.intValue(), 0).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: r0 */
    public void m12421r0(C2318a c2318a) {
        Toast.makeText(getApplicationContext(), getString(R.string.welcome) + c2318a.m12424a(), 1).show();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        C3059a m15306c = C3059a.m15306c(getLayoutInflater());
        this.f11130D = m15306c;
        setContentView(m15306c.m15308b());
        C2321d c2321d = (C2321d) new C0976d0(this, new C2322e()).m5288a(C2321d.class);
        this.f11129C = c2321d;
        C3059a c3059a = this.f11130D;
        EditText editText = c3059a.f13193f;
        EditText editText2 = c3059a.f13192e;
        Button button = c3059a.f13191d;
        ProgressBar progressBar = c3059a.f13190c;
        c2321d.m12432g().m5230e(this, new C2313a(button, editText, editText2));
        this.f11129C.m12433h().m5230e(this, new C2314b(progressBar));
        C2315c c2315c = new C2315c(editText, editText2);
        editText.addTextChangedListener(c2315c);
        editText2.addTextChangedListener(c2315c);
        editText2.setOnEditorActionListener(new C2316d(editText, editText2));
        button.setOnClickListener(new ViewOnClickListenerC2317e(progressBar, editText, editText2));
    }
}
