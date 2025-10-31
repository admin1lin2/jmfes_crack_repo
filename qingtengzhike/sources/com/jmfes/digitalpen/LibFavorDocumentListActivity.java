package com.jmfes.digitalpen;

import android.app.ActivityManager;
import android.app.KeyguardManager;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.gson.C1906d;
import com.jmfes.digitalpen.C2288q;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import okhttp3.AbstractC3118z;
import okhttp3.C3075a0;
import okhttp3.C3115w;
import okhttp3.C3116x;
import okhttp3.C3117y;
import okhttp3.InterfaceC3081e;
import okhttp3.InterfaceC3082f;
import org.json.JSONException;
import org.json.JSONObject;
import p075k3.C2621a;

/* loaded from: classes.dex */
public class LibFavorDocumentListActivity extends AppCompatActivity implements View.OnClickListener {

    /* renamed from: T */
    public static final C3115w f10000T = C3115w.m15887e("application/json; charset=utf-8");

    /* renamed from: D */
    private Context f10002D;

    /* renamed from: F */
    private C2288q f10004F;

    /* renamed from: G */
    private RecyclerView f10005G;

    /* renamed from: H */
    private String f10006H;

    /* renamed from: R */
    List<DocumentBean> f10016R;

    /* renamed from: C */
    private SimpleDateFormat f10001C = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.CHINA);

    /* renamed from: E */
    private boolean f10003E = true;

    /* renamed from: I */
    private C2294t f10007I = C2294t.m12374d();

    /* renamed from: J */
    final C3116x f10008J = new C3116x();

    /* renamed from: K */
    private ArrayList<String> f10009K = new ArrayList<>();

    /* renamed from: L */
    private ArrayList<String> f10010L = new ArrayList<>();

    /* renamed from: M */
    private ArrayList<String> f10011M = new ArrayList<>();

    /* renamed from: N */
    private ArrayList<String> f10012N = new ArrayList<>();

    /* renamed from: O */
    private ArrayList<String> f10013O = new ArrayList<>();

    /* renamed from: P */
    KeyguardManager f10014P = null;

    /* renamed from: Q */
    private KeyguardManager.KeyguardLock f10015Q = null;

    /* renamed from: S */
    private List<DocumentBean> f10017S = new ArrayList();

    /* renamed from: com.jmfes.digitalpen.LibFavorDocumentListActivity$a */
    class C2068a implements CompoundButton.OnCheckedChangeListener {

        /* renamed from: a */
        final /* synthetic */ CheckBox f10018a;

        C2068a(CheckBox checkBox) {
            this.f10018a = checkBox;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z5) {
            ArrayList arrayList = LibFavorDocumentListActivity.this.f10011M;
            if (z5) {
                arrayList.add(this.f10018a.getText().toString());
            } else {
                arrayList.remove(this.f10018a.getText().toString());
            }
            try {
                LibFavorDocumentListActivity.this.m11729t0();
            } catch (IOException unused) {
            }
        }
    }

    /* renamed from: com.jmfes.digitalpen.LibFavorDocumentListActivity$a0 */
    class C2069a0 implements CompoundButton.OnCheckedChangeListener {

        /* renamed from: a */
        final /* synthetic */ CheckBox f10020a;

        C2069a0(CheckBox checkBox) {
            this.f10020a = checkBox;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z5) {
            ArrayList arrayList = LibFavorDocumentListActivity.this.f10011M;
            if (z5) {
                arrayList.add(this.f10020a.getText().toString());
            } else {
                arrayList.remove(this.f10020a.getText().toString());
            }
            try {
                LibFavorDocumentListActivity.this.m11729t0();
            } catch (IOException unused) {
            }
        }
    }

    /* renamed from: com.jmfes.digitalpen.LibFavorDocumentListActivity$b */
    class C2070b implements CompoundButton.OnCheckedChangeListener {

        /* renamed from: a */
        final /* synthetic */ CheckBox f10022a;

        C2070b(CheckBox checkBox) {
            this.f10022a = checkBox;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z5) {
            ArrayList arrayList = LibFavorDocumentListActivity.this.f10011M;
            if (z5) {
                arrayList.add(this.f10022a.getText().toString());
            } else {
                arrayList.remove(this.f10022a.getText().toString());
            }
            try {
                LibFavorDocumentListActivity.this.m11729t0();
            } catch (IOException unused) {
            }
        }
    }

    /* renamed from: com.jmfes.digitalpen.LibFavorDocumentListActivity$c */
    class C2071c implements CompoundButton.OnCheckedChangeListener {

        /* renamed from: a */
        final /* synthetic */ CheckBox f10024a;

        C2071c(CheckBox checkBox) {
            this.f10024a = checkBox;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z5) {
            ArrayList arrayList = LibFavorDocumentListActivity.this.f10011M;
            if (z5) {
                arrayList.add(this.f10024a.getText().toString());
            } else {
                arrayList.remove(this.f10024a.getText().toString());
            }
            try {
                LibFavorDocumentListActivity.this.m11729t0();
            } catch (IOException unused) {
            }
        }
    }

    /* renamed from: com.jmfes.digitalpen.LibFavorDocumentListActivity$d */
    class C2072d implements CompoundButton.OnCheckedChangeListener {

        /* renamed from: a */
        final /* synthetic */ CheckBox f10026a;

        C2072d(CheckBox checkBox) {
            this.f10026a = checkBox;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z5) {
            ArrayList arrayList = LibFavorDocumentListActivity.this.f10011M;
            if (z5) {
                arrayList.add(this.f10026a.getText().toString());
            } else {
                arrayList.remove(this.f10026a.getText().toString());
            }
            try {
                LibFavorDocumentListActivity.this.m11729t0();
            } catch (IOException unused) {
            }
        }
    }

    /* renamed from: com.jmfes.digitalpen.LibFavorDocumentListActivity$e */
    class C2073e implements CompoundButton.OnCheckedChangeListener {

        /* renamed from: a */
        final /* synthetic */ CheckBox f10028a;

        C2073e(CheckBox checkBox) {
            this.f10028a = checkBox;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z5) {
            ArrayList arrayList = LibFavorDocumentListActivity.this.f10011M;
            if (z5) {
                arrayList.add(this.f10028a.getText().toString());
            } else {
                arrayList.remove(this.f10028a.getText().toString());
            }
            try {
                LibFavorDocumentListActivity.this.m11729t0();
            } catch (IOException unused) {
            }
        }
    }

    /* renamed from: com.jmfes.digitalpen.LibFavorDocumentListActivity$f */
    class C2074f implements CompoundButton.OnCheckedChangeListener {

        /* renamed from: a */
        final /* synthetic */ CheckBox f10030a;

        C2074f(CheckBox checkBox) {
            this.f10030a = checkBox;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z5) {
            ArrayList arrayList = LibFavorDocumentListActivity.this.f10011M;
            if (z5) {
                arrayList.add(this.f10030a.getText().toString());
            } else {
                arrayList.remove(this.f10030a.getText().toString());
            }
            try {
                LibFavorDocumentListActivity.this.m11729t0();
            } catch (IOException unused) {
            }
        }
    }

    /* renamed from: com.jmfes.digitalpen.LibFavorDocumentListActivity$g */
    class C2075g implements CompoundButton.OnCheckedChangeListener {

        /* renamed from: a */
        final /* synthetic */ CheckBox f10032a;

        C2075g(CheckBox checkBox) {
            this.f10032a = checkBox;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z5) {
            ArrayList arrayList = LibFavorDocumentListActivity.this.f10009K;
            if (z5) {
                arrayList.add(this.f10032a.getText().toString());
            } else {
                arrayList.remove(this.f10032a.getText().toString());
            }
            try {
                LibFavorDocumentListActivity.this.m11729t0();
            } catch (IOException unused) {
            }
        }
    }

    /* renamed from: com.jmfes.digitalpen.LibFavorDocumentListActivity$h */
    class C2076h implements CompoundButton.OnCheckedChangeListener {

        /* renamed from: a */
        final /* synthetic */ CheckBox f10034a;

        C2076h(CheckBox checkBox) {
            this.f10034a = checkBox;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z5) {
            ArrayList arrayList = LibFavorDocumentListActivity.this.f10009K;
            if (z5) {
                arrayList.add(this.f10034a.getText().toString());
            } else {
                arrayList.remove(this.f10034a.getText().toString());
            }
            try {
                LibFavorDocumentListActivity.this.m11729t0();
            } catch (IOException unused) {
            }
        }
    }

    /* renamed from: com.jmfes.digitalpen.LibFavorDocumentListActivity$i */
    class C2077i implements CompoundButton.OnCheckedChangeListener {

        /* renamed from: a */
        final /* synthetic */ CheckBox f10036a;

        C2077i(CheckBox checkBox) {
            this.f10036a = checkBox;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z5) {
            ArrayList arrayList = LibFavorDocumentListActivity.this.f10009K;
            if (z5) {
                arrayList.add(this.f10036a.getText().toString());
            } else {
                arrayList.remove(this.f10036a.getText().toString());
            }
            try {
                LibFavorDocumentListActivity.this.m11729t0();
            } catch (IOException unused) {
            }
        }
    }

    /* renamed from: com.jmfes.digitalpen.LibFavorDocumentListActivity$j */
    class C2078j implements CompoundButton.OnCheckedChangeListener {

        /* renamed from: a */
        final /* synthetic */ CheckBox f10038a;

        C2078j(CheckBox checkBox) {
            this.f10038a = checkBox;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z5) {
            ArrayList arrayList = LibFavorDocumentListActivity.this.f10009K;
            if (z5) {
                arrayList.add(this.f10038a.getText().toString());
            } else {
                arrayList.remove(this.f10038a.getText().toString());
            }
            try {
                LibFavorDocumentListActivity.this.m11729t0();
            } catch (IOException unused) {
            }
        }
    }

    /* renamed from: com.jmfes.digitalpen.LibFavorDocumentListActivity$k */
    class C2079k implements InterfaceC3082f {

        /* renamed from: com.jmfes.digitalpen.LibFavorDocumentListActivity$k$a */
        class a extends C2621a<List<DocumentBean>> {
            a() {
            }
        }

        /* renamed from: com.jmfes.digitalpen.LibFavorDocumentListActivity$k$b */
        class b implements Runnable {

            /* renamed from: c */
            final /* synthetic */ C3075a0 f10042c;

            /* renamed from: f */
            final /* synthetic */ Integer f10043f;

            b(C3075a0 c3075a0, Integer num) {
                this.f10042c = c3075a0;
                this.f10043f = num;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (200 == this.f10042c.m15387j() && 200 == this.f10043f.intValue()) {
                    LibFavorDocumentListActivity.this.f10004F.m12353D();
                    LibFavorDocumentListActivity.this.f10004F.m12352C(LibFavorDocumentListActivity.this.f10016R);
                    LibFavorDocumentListActivity.this.f10005G.m5976i1(0);
                }
            }
        }

        C2079k() {
        }

        @Override // okhttp3.InterfaceC3082f
        /* renamed from: a */
        public void mo11529a(InterfaceC3081e interfaceC3081e, C3075a0 c3075a0) {
            try {
                String m15415l = c3075a0.m15383c().m15415l();
                Log.d("LibFavDocumentList_tag", "respStr: " + m15415l);
                Integer num = (Integer) new JSONObject(m15415l).get("code");
                LibFavorDocumentListActivity.this.f10016R = (List) new C1906d().m11014i(new JSONObject(m15415l).getJSONObject("data").getJSONArray("list").toString(), new a().m13922e());
                LibFavorDocumentListActivity.this.runOnUiThread(new b(c3075a0, num));
            } catch (JSONException unused) {
            }
        }

        @Override // okhttp3.InterfaceC3082f
        /* renamed from: b */
        public void mo11530b(InterfaceC3081e interfaceC3081e, IOException iOException) {
        }
    }

    /* renamed from: com.jmfes.digitalpen.LibFavorDocumentListActivity$l */
    class C2080l implements CompoundButton.OnCheckedChangeListener {

        /* renamed from: a */
        final /* synthetic */ CheckBox f10045a;

        C2080l(CheckBox checkBox) {
            this.f10045a = checkBox;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z5) {
            ArrayList arrayList = LibFavorDocumentListActivity.this.f10009K;
            if (z5) {
                arrayList.add(this.f10045a.getText().toString());
            } else {
                arrayList.remove(this.f10045a.getText().toString());
            }
            try {
                LibFavorDocumentListActivity.this.m11729t0();
            } catch (IOException unused) {
            }
        }
    }

    /* renamed from: com.jmfes.digitalpen.LibFavorDocumentListActivity$m */
    class C2081m implements CompoundButton.OnCheckedChangeListener {

        /* renamed from: a */
        final /* synthetic */ CheckBox f10047a;

        C2081m(CheckBox checkBox) {
            this.f10047a = checkBox;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z5) {
            ArrayList arrayList = LibFavorDocumentListActivity.this.f10009K;
            if (z5) {
                arrayList.add(this.f10047a.getText().toString());
            } else {
                arrayList.remove(this.f10047a.getText().toString());
            }
            try {
                LibFavorDocumentListActivity.this.m11729t0();
            } catch (IOException unused) {
            }
        }
    }

    /* renamed from: com.jmfes.digitalpen.LibFavorDocumentListActivity$n */
    class C2082n implements CompoundButton.OnCheckedChangeListener {

        /* renamed from: a */
        final /* synthetic */ CheckBox f10049a;

        C2082n(CheckBox checkBox) {
            this.f10049a = checkBox;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z5) {
            ArrayList arrayList = LibFavorDocumentListActivity.this.f10009K;
            if (z5) {
                arrayList.add(this.f10049a.getText().toString());
            } else {
                arrayList.remove(this.f10049a.getText().toString());
            }
            try {
                LibFavorDocumentListActivity.this.m11729t0();
            } catch (IOException unused) {
            }
        }
    }

    /* renamed from: com.jmfes.digitalpen.LibFavorDocumentListActivity$o */
    class C2083o implements CompoundButton.OnCheckedChangeListener {

        /* renamed from: a */
        final /* synthetic */ CheckBox f10051a;

        C2083o(CheckBox checkBox) {
            this.f10051a = checkBox;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z5) {
            ArrayList arrayList = LibFavorDocumentListActivity.this.f10009K;
            if (z5) {
                arrayList.add(this.f10051a.getText().toString());
            } else {
                arrayList.remove(this.f10051a.getText().toString());
            }
            try {
                LibFavorDocumentListActivity.this.m11729t0();
            } catch (IOException unused) {
            }
        }
    }

    /* renamed from: com.jmfes.digitalpen.LibFavorDocumentListActivity$p */
    class C2084p implements CompoundButton.OnCheckedChangeListener {

        /* renamed from: a */
        final /* synthetic */ CheckBox f10053a;

        C2084p(CheckBox checkBox) {
            this.f10053a = checkBox;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z5) {
            ArrayList arrayList = LibFavorDocumentListActivity.this.f10009K;
            if (z5) {
                arrayList.add(this.f10053a.getText().toString());
            } else {
                arrayList.remove(this.f10053a.getText().toString());
            }
            try {
                LibFavorDocumentListActivity.this.m11729t0();
            } catch (IOException unused) {
            }
        }
    }

    /* renamed from: com.jmfes.digitalpen.LibFavorDocumentListActivity$q */
    class C2085q implements CompoundButton.OnCheckedChangeListener {

        /* renamed from: a */
        final /* synthetic */ CheckBox f10055a;

        C2085q(CheckBox checkBox) {
            this.f10055a = checkBox;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z5) {
            ArrayList arrayList = LibFavorDocumentListActivity.this.f10009K;
            if (z5) {
                arrayList.add(this.f10055a.getText().toString());
            } else {
                arrayList.remove(this.f10055a.getText().toString());
            }
            try {
                LibFavorDocumentListActivity.this.m11729t0();
            } catch (IOException unused) {
            }
        }
    }

    /* renamed from: com.jmfes.digitalpen.LibFavorDocumentListActivity$r */
    class C2086r implements CompoundButton.OnCheckedChangeListener {

        /* renamed from: a */
        final /* synthetic */ CheckBox f10057a;

        C2086r(CheckBox checkBox) {
            this.f10057a = checkBox;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z5) {
            ArrayList arrayList = LibFavorDocumentListActivity.this.f10009K;
            if (z5) {
                arrayList.add(this.f10057a.getText().toString());
            } else {
                arrayList.remove(this.f10057a.getText().toString());
            }
            try {
                LibFavorDocumentListActivity.this.m11729t0();
            } catch (IOException unused) {
            }
        }
    }

    /* renamed from: com.jmfes.digitalpen.LibFavorDocumentListActivity$s */
    class C2087s implements CompoundButton.OnCheckedChangeListener {

        /* renamed from: a */
        final /* synthetic */ CheckBox f10059a;

        C2087s(CheckBox checkBox) {
            this.f10059a = checkBox;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z5) {
            ArrayList arrayList = LibFavorDocumentListActivity.this.f10009K;
            if (z5) {
                arrayList.add(this.f10059a.getText().toString());
            } else {
                arrayList.remove(this.f10059a.getText().toString());
            }
            try {
                LibFavorDocumentListActivity.this.m11729t0();
            } catch (IOException unused) {
            }
        }
    }

    /* renamed from: com.jmfes.digitalpen.LibFavorDocumentListActivity$t */
    class C2088t implements C2288q.c {

        /* renamed from: com.jmfes.digitalpen.LibFavorDocumentListActivity$t$a */
        class a extends C2621a<List<PdfFileBean>> {
            a() {
            }
        }

        C2088t() {
        }

        @Override // com.jmfes.digitalpen.C2288q.c
        /* renamed from: a */
        public void mo11648a(DocumentBean documentBean) {
            Log.d("LibFavDocumentList_tag", documentBean.toString());
            Intent intent = new Intent(LibFavorDocumentListActivity.this, (Class<?>) PdfGraffitiActivity.class);
            Bundle bundle = new Bundle();
            bundle.putInt("index", 1);
            try {
                Log.d("LibFavDocumentList_tag", "documentBean.getFiles: " + documentBean.getFiles());
                List<PdfFileBean> list = (List) new C1906d().m11014i(documentBean.getFiles(), new a().m13922e());
                Log.d("LibFavDocumentList_tag", "pdfFileBeans: " + list.size());
                Log.d("LibFavDocumentList_tag", "pdfFileBeans: " + list.get(0).toString());
                Log.d("LibFavDocumentList_tag", "pdfFileBeans: " + list.get(0).getName());
                C2294t.m12374d().m12390p(list);
                String url = list.get(0).getUrl();
                String name = list.get(0).getName();
                bundle.putString("pdfUrl", url);
                bundle.putString("pdfName", name);
            } catch (Exception unused) {
            }
            Log.d("DOCLIST:", bundle.getString("pdfUrl") + "|22222");
            intent.putExtras(bundle);
            LibFavorDocumentListActivity.this.startActivity(intent);
        }
    }

    /* renamed from: com.jmfes.digitalpen.LibFavorDocumentListActivity$u */
    class C2089u implements CompoundButton.OnCheckedChangeListener {

        /* renamed from: a */
        final /* synthetic */ CheckBox f10063a;

        C2089u(CheckBox checkBox) {
            this.f10063a = checkBox;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z5) {
            ArrayList arrayList = LibFavorDocumentListActivity.this.f10013O;
            if (z5) {
                arrayList.add(this.f10063a.getText().toString());
            } else {
                arrayList.remove(this.f10063a.getText().toString());
            }
            try {
                LibFavorDocumentListActivity.this.m11729t0();
            } catch (IOException unused) {
            }
        }
    }

    /* renamed from: com.jmfes.digitalpen.LibFavorDocumentListActivity$v */
    class C2090v implements CompoundButton.OnCheckedChangeListener {

        /* renamed from: a */
        final /* synthetic */ CheckBox f10065a;

        C2090v(CheckBox checkBox) {
            this.f10065a = checkBox;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z5) {
            ArrayList arrayList = LibFavorDocumentListActivity.this.f10013O;
            if (z5) {
                arrayList.add(this.f10065a.getText().toString());
            } else {
                arrayList.remove(this.f10065a.getText().toString());
            }
            try {
                LibFavorDocumentListActivity.this.m11729t0();
            } catch (IOException unused) {
            }
        }
    }

    /* renamed from: com.jmfes.digitalpen.LibFavorDocumentListActivity$w */
    class C2091w implements CompoundButton.OnCheckedChangeListener {

        /* renamed from: a */
        final /* synthetic */ CheckBox f10067a;

        C2091w(CheckBox checkBox) {
            this.f10067a = checkBox;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z5) {
            ArrayList arrayList = LibFavorDocumentListActivity.this.f10013O;
            if (z5) {
                arrayList.add(this.f10067a.getText().toString());
            } else {
                arrayList.remove(this.f10067a.getText().toString());
            }
            try {
                LibFavorDocumentListActivity.this.m11729t0();
            } catch (IOException unused) {
            }
        }
    }

    /* renamed from: com.jmfes.digitalpen.LibFavorDocumentListActivity$x */
    class C2092x implements CompoundButton.OnCheckedChangeListener {

        /* renamed from: a */
        final /* synthetic */ CheckBox f10069a;

        C2092x(CheckBox checkBox) {
            this.f10069a = checkBox;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z5) {
            ArrayList arrayList = LibFavorDocumentListActivity.this.f10013O;
            if (z5) {
                arrayList.add(this.f10069a.getText().toString());
            } else {
                arrayList.remove(this.f10069a.getText().toString());
            }
            try {
                LibFavorDocumentListActivity.this.m11729t0();
            } catch (IOException unused) {
            }
        }
    }

    /* renamed from: com.jmfes.digitalpen.LibFavorDocumentListActivity$y */
    class C2093y implements CompoundButton.OnCheckedChangeListener {

        /* renamed from: a */
        final /* synthetic */ CheckBox f10071a;

        C2093y(CheckBox checkBox) {
            this.f10071a = checkBox;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z5) {
            ArrayList arrayList = LibFavorDocumentListActivity.this.f10013O;
            if (z5) {
                arrayList.add(this.f10071a.getText().toString());
            } else {
                arrayList.remove(this.f10071a.getText().toString());
            }
            try {
                LibFavorDocumentListActivity.this.m11729t0();
            } catch (IOException unused) {
            }
        }
    }

    /* renamed from: com.jmfes.digitalpen.LibFavorDocumentListActivity$z */
    class C2094z implements CompoundButton.OnCheckedChangeListener {

        /* renamed from: a */
        final /* synthetic */ CheckBox f10073a;

        C2094z(CheckBox checkBox) {
            this.f10073a = checkBox;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z5) {
            ArrayList arrayList = LibFavorDocumentListActivity.this.f10013O;
            if (z5) {
                arrayList.add(this.f10073a.getText().toString());
            } else {
                arrayList.remove(this.f10073a.getText().toString());
            }
            try {
                LibFavorDocumentListActivity.this.m11729t0();
            } catch (IOException unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: t0 */
    public void m11729t0() {
        String account = this.f10007I.m12385k().getAccount();
        if (account == "" || account == null) {
            return;
        }
        Log.i("LibFavDocumentList_tag", "current thread is " + Thread.currentThread().getName());
        C1906d c1906d = new C1906d();
        HashMap hashMap = new HashMap();
        hashMap.put("attribute1", this.f10009K);
        hashMap.put("attribute5", this.f10011M);
        hashMap.put("attribute7", this.f10012N);
        hashMap.put("attribute8", this.f10013O);
        String m11022r = c1906d.m11022r(hashMap);
        Log.d("LibFavDocumentList_tag", "formdata: " + m11022r);
        this.f10006H = this.f10007I.m12384j();
        this.f10008J.m15917u(new C3117y.a().m15971h("https://www.jmfes.com//library/getLibFavDocument").m15964a("Authorization", "bearer " + this.f10006H).m15969f(AbstractC3118z.m15973c(m11022r, f10000T)).m15965b()).mo15439f(new C2079k());
    }

    /* renamed from: u0 */
    private void m11730u0() {
        CheckBox checkBox = (CheckBox) findViewById(R.id.teacher1);
        checkBox.setOnCheckedChangeListener(new C2089u(checkBox));
        CheckBox checkBox2 = (CheckBox) findViewById(R.id.teacher2);
        checkBox2.setOnCheckedChangeListener(new C2090v(checkBox2));
        CheckBox checkBox3 = (CheckBox) findViewById(R.id.teacher3);
        checkBox3.setOnCheckedChangeListener(new C2091w(checkBox3));
        CheckBox checkBox4 = (CheckBox) findViewById(R.id.teacher4);
        checkBox4.setOnCheckedChangeListener(new C2092x(checkBox4));
        CheckBox checkBox5 = (CheckBox) findViewById(R.id.teacher5);
        checkBox5.setOnCheckedChangeListener(new C2093y(checkBox5));
        CheckBox checkBox6 = (CheckBox) findViewById(R.id.teacher6);
        checkBox6.setOnCheckedChangeListener(new C2094z(checkBox6));
        CheckBox checkBox7 = (CheckBox) findViewById(R.id.grade6);
        checkBox7.setOnCheckedChangeListener(new C2069a0(checkBox7));
        CheckBox checkBox8 = (CheckBox) findViewById(R.id.grade7);
        checkBox8.setOnCheckedChangeListener(new C2068a(checkBox8));
        CheckBox checkBox9 = (CheckBox) findViewById(R.id.grade8);
        checkBox9.setOnCheckedChangeListener(new C2070b(checkBox9));
        CheckBox checkBox10 = (CheckBox) findViewById(R.id.grade9);
        checkBox10.setOnCheckedChangeListener(new C2071c(checkBox10));
        CheckBox checkBox11 = (CheckBox) findViewById(R.id.grade10);
        checkBox11.setOnCheckedChangeListener(new C2072d(checkBox11));
        CheckBox checkBox12 = (CheckBox) findViewById(R.id.grade11);
        checkBox12.setOnCheckedChangeListener(new C2073e(checkBox12));
        CheckBox checkBox13 = (CheckBox) findViewById(R.id.grade12);
        checkBox13.setOnCheckedChangeListener(new C2074f(checkBox13));
        CheckBox checkBox14 = (CheckBox) findViewById(R.id.yuwen);
        checkBox14.setOnCheckedChangeListener(new C2075g(checkBox14));
        CheckBox checkBox15 = (CheckBox) findViewById(R.id.shuxue);
        checkBox15.setOnCheckedChangeListener(new C2076h(checkBox15));
        CheckBox checkBox16 = (CheckBox) findViewById(R.id.yingyu);
        checkBox16.setOnCheckedChangeListener(new C2077i(checkBox16));
        CheckBox checkBox17 = (CheckBox) findViewById(R.id.riyu);
        checkBox17.setOnCheckedChangeListener(new C2078j(checkBox17));
        CheckBox checkBox18 = (CheckBox) findViewById(R.id.eyu);
        checkBox18.setOnCheckedChangeListener(new C2080l(checkBox18));
        CheckBox checkBox19 = (CheckBox) findViewById(R.id.lishi);
        checkBox19.setOnCheckedChangeListener(new C2081m(checkBox19));
        CheckBox checkBox20 = (CheckBox) findViewById(R.id.dili);
        checkBox20.setOnCheckedChangeListener(new C2082n(checkBox20));
        CheckBox checkBox21 = (CheckBox) findViewById(R.id.zhengzhi);
        checkBox21.setOnCheckedChangeListener(new C2083o(checkBox21));
        CheckBox checkBox22 = (CheckBox) findViewById(R.id.daofa);
        checkBox22.setOnCheckedChangeListener(new C2084p(checkBox22));
        CheckBox checkBox23 = (CheckBox) findViewById(R.id.shengwu);
        checkBox23.setOnCheckedChangeListener(new C2085q(checkBox23));
        CheckBox checkBox24 = (CheckBox) findViewById(R.id.wuli);
        checkBox24.setOnCheckedChangeListener(new C2086r(checkBox24));
        CheckBox checkBox25 = (CheckBox) findViewById(R.id.huaxue);
        checkBox25.setOnCheckedChangeListener(new C2087s(checkBox25));
        this.f10005G = (RecyclerView) findViewById(R.id.toDoList1);
        this.f10005G.setLayoutManager(new LinearLayoutManager(this.f10002D, 1, false));
        C2288q c2288q = new C2288q();
        this.f10004F = c2288q;
        this.f10005G.setAdapter(c2288q);
        this.f10004F.m12356G(new C2088t());
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        view.getId();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.lib_fav_document_list);
        this.f10002D = this;
        this.f10012N.add("名师工作坊");
        m11730u0();
        getIntent().getExtras();
        ActionBar m312d0 = m312d0();
        if (m312d0 != null) {
            m312d0.mo270w("名师工作坊");
        }
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.toolbarback, menu);
        return true;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        Log.d("LibFavDocumentList_tag", "onDestroy: MainActivity");
        super.onDestroy();
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        int itemId = menuItem.getItemId();
        if (itemId == 16908332) {
            onBackPressed();
            return true;
        }
        if (itemId != R.id.linkpen) {
            return true;
        }
        startActivity(new Intent(this, (Class<?>) MainPenActivity.class));
        return true;
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        if (this.f10007I.m12379e().booleanValue()) {
            ((ActivityManager) getApplicationContext().getSystemService("activity")).moveTaskToFront(getTaskId(), 0);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onRequestPermissionsResult(int i6, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i6, strArr, iArr);
        if (i6 == 1 && iArr.length > 0 && iArr[0] == 0) {
            Log.d("permissions", "PERMISSION_GRANTED");
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
    }
}
