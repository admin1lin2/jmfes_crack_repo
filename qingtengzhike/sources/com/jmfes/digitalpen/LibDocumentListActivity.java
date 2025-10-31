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
public class LibDocumentListActivity extends AppCompatActivity implements View.OnClickListener {

    /* renamed from: R */
    public static final C3115w f9939R = C3115w.m15887e("application/json; charset=utf-8");

    /* renamed from: D */
    private Context f9941D;

    /* renamed from: F */
    private C2288q f9943F;

    /* renamed from: G */
    private RecyclerView f9944G;

    /* renamed from: H */
    private String f9945H;

    /* renamed from: P */
    List<DocumentBean> f9953P;

    /* renamed from: C */
    private SimpleDateFormat f9940C = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.CHINA);

    /* renamed from: E */
    private boolean f9942E = true;

    /* renamed from: I */
    private C2294t f9946I = C2294t.m12374d();

    /* renamed from: J */
    final C3116x f9947J = new C3116x();

    /* renamed from: K */
    private ArrayList<String> f9948K = new ArrayList<>();

    /* renamed from: L */
    private ArrayList<String> f9949L = new ArrayList<>();

    /* renamed from: M */
    private ArrayList<String> f9950M = new ArrayList<>();

    /* renamed from: N */
    KeyguardManager f9951N = null;

    /* renamed from: O */
    private KeyguardManager.KeyguardLock f9952O = null;

    /* renamed from: Q */
    private List<DocumentBean> f9954Q = new ArrayList();

    /* renamed from: com.jmfes.digitalpen.LibDocumentListActivity$a */
    class C2047a implements CompoundButton.OnCheckedChangeListener {

        /* renamed from: a */
        final /* synthetic */ CheckBox f9955a;

        C2047a(CheckBox checkBox) {
            this.f9955a = checkBox;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z5) {
            ArrayList arrayList = LibDocumentListActivity.this.f9948K;
            if (z5) {
                arrayList.add(this.f9955a.getText().toString());
            } else {
                arrayList.remove(this.f9955a.getText().toString());
            }
            try {
                LibDocumentListActivity.this.m11721s0();
            } catch (IOException unused) {
            }
        }
    }

    /* renamed from: com.jmfes.digitalpen.LibDocumentListActivity$b */
    class C2048b implements CompoundButton.OnCheckedChangeListener {

        /* renamed from: a */
        final /* synthetic */ CheckBox f9957a;

        C2048b(CheckBox checkBox) {
            this.f9957a = checkBox;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z5) {
            ArrayList arrayList = LibDocumentListActivity.this.f9948K;
            if (z5) {
                arrayList.add(this.f9957a.getText().toString());
            } else {
                arrayList.remove(this.f9957a.getText().toString());
            }
            try {
                LibDocumentListActivity.this.m11721s0();
            } catch (IOException unused) {
            }
        }
    }

    /* renamed from: com.jmfes.digitalpen.LibDocumentListActivity$c */
    class C2049c implements CompoundButton.OnCheckedChangeListener {

        /* renamed from: a */
        final /* synthetic */ CheckBox f9959a;

        C2049c(CheckBox checkBox) {
            this.f9959a = checkBox;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z5) {
            ArrayList arrayList = LibDocumentListActivity.this.f9948K;
            if (z5) {
                arrayList.add(this.f9959a.getText().toString());
            } else {
                arrayList.remove(this.f9959a.getText().toString());
            }
            try {
                LibDocumentListActivity.this.m11721s0();
            } catch (IOException unused) {
            }
        }
    }

    /* renamed from: com.jmfes.digitalpen.LibDocumentListActivity$d */
    class C2050d implements CompoundButton.OnCheckedChangeListener {

        /* renamed from: a */
        final /* synthetic */ CheckBox f9961a;

        C2050d(CheckBox checkBox) {
            this.f9961a = checkBox;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z5) {
            ArrayList arrayList = LibDocumentListActivity.this.f9948K;
            if (z5) {
                arrayList.add(this.f9961a.getText().toString());
            } else {
                arrayList.remove(this.f9961a.getText().toString());
            }
            try {
                LibDocumentListActivity.this.m11721s0();
            } catch (IOException unused) {
            }
        }
    }

    /* renamed from: com.jmfes.digitalpen.LibDocumentListActivity$e */
    class C2051e implements CompoundButton.OnCheckedChangeListener {

        /* renamed from: a */
        final /* synthetic */ CheckBox f9963a;

        C2051e(CheckBox checkBox) {
            this.f9963a = checkBox;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z5) {
            ArrayList arrayList = LibDocumentListActivity.this.f9948K;
            if (z5) {
                arrayList.add(this.f9963a.getText().toString());
            } else {
                arrayList.remove(this.f9963a.getText().toString());
            }
            try {
                LibDocumentListActivity.this.m11721s0();
            } catch (IOException unused) {
            }
        }
    }

    /* renamed from: com.jmfes.digitalpen.LibDocumentListActivity$f */
    class C2052f implements CompoundButton.OnCheckedChangeListener {

        /* renamed from: a */
        final /* synthetic */ CheckBox f9965a;

        C2052f(CheckBox checkBox) {
            this.f9965a = checkBox;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z5) {
            ArrayList arrayList = LibDocumentListActivity.this.f9948K;
            if (z5) {
                arrayList.add(this.f9965a.getText().toString());
            } else {
                arrayList.remove(this.f9965a.getText().toString());
            }
            try {
                LibDocumentListActivity.this.m11721s0();
            } catch (IOException unused) {
            }
        }
    }

    /* renamed from: com.jmfes.digitalpen.LibDocumentListActivity$g */
    class C2053g implements CompoundButton.OnCheckedChangeListener {

        /* renamed from: a */
        final /* synthetic */ CheckBox f9967a;

        C2053g(CheckBox checkBox) {
            this.f9967a = checkBox;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z5) {
            ArrayList arrayList = LibDocumentListActivity.this.f9948K;
            if (z5) {
                arrayList.add(this.f9967a.getText().toString());
            } else {
                arrayList.remove(this.f9967a.getText().toString());
            }
            try {
                LibDocumentListActivity.this.m11721s0();
            } catch (IOException unused) {
            }
        }
    }

    /* renamed from: com.jmfes.digitalpen.LibDocumentListActivity$h */
    class C2054h implements CompoundButton.OnCheckedChangeListener {

        /* renamed from: a */
        final /* synthetic */ CheckBox f9969a;

        C2054h(CheckBox checkBox) {
            this.f9969a = checkBox;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z5) {
            ArrayList arrayList = LibDocumentListActivity.this.f9948K;
            if (z5) {
                arrayList.add(this.f9969a.getText().toString());
            } else {
                arrayList.remove(this.f9969a.getText().toString());
            }
            try {
                LibDocumentListActivity.this.m11721s0();
            } catch (IOException unused) {
            }
        }
    }

    /* renamed from: com.jmfes.digitalpen.LibDocumentListActivity$i */
    class C2055i implements CompoundButton.OnCheckedChangeListener {

        /* renamed from: a */
        final /* synthetic */ CheckBox f9971a;

        C2055i(CheckBox checkBox) {
            this.f9971a = checkBox;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z5) {
            ArrayList arrayList = LibDocumentListActivity.this.f9948K;
            if (z5) {
                arrayList.add(this.f9971a.getText().toString());
            } else {
                arrayList.remove(this.f9971a.getText().toString());
            }
            try {
                LibDocumentListActivity.this.m11721s0();
            } catch (IOException unused) {
            }
        }
    }

    /* renamed from: com.jmfes.digitalpen.LibDocumentListActivity$j */
    class C2056j implements CompoundButton.OnCheckedChangeListener {

        /* renamed from: a */
        final /* synthetic */ CheckBox f9973a;

        C2056j(CheckBox checkBox) {
            this.f9973a = checkBox;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z5) {
            ArrayList arrayList = LibDocumentListActivity.this.f9948K;
            if (z5) {
                arrayList.add(this.f9973a.getText().toString());
            } else {
                arrayList.remove(this.f9973a.getText().toString());
            }
            try {
                LibDocumentListActivity.this.m11721s0();
            } catch (IOException unused) {
            }
        }
    }

    /* renamed from: com.jmfes.digitalpen.LibDocumentListActivity$k */
    class C2057k implements InterfaceC3082f {

        /* renamed from: com.jmfes.digitalpen.LibDocumentListActivity$k$a */
        class a extends C2621a<List<DocumentBean>> {
            a() {
            }
        }

        /* renamed from: com.jmfes.digitalpen.LibDocumentListActivity$k$b */
        class b implements Runnable {

            /* renamed from: c */
            final /* synthetic */ C3075a0 f9977c;

            /* renamed from: f */
            final /* synthetic */ Integer f9978f;

            b(C3075a0 c3075a0, Integer num) {
                this.f9977c = c3075a0;
                this.f9978f = num;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (200 == this.f9977c.m15387j() && 200 == this.f9978f.intValue()) {
                    LibDocumentListActivity.this.f9943F.m12353D();
                    LibDocumentListActivity.this.f9943F.m12352C(LibDocumentListActivity.this.f9953P);
                    LibDocumentListActivity.this.f9944G.m5976i1(0);
                }
            }
        }

        C2057k() {
        }

        @Override // okhttp3.InterfaceC3082f
        /* renamed from: a */
        public void mo11529a(InterfaceC3081e interfaceC3081e, C3075a0 c3075a0) {
            try {
                String m15415l = c3075a0.m15383c().m15415l();
                Log.d("LibDocumentList_tag", "respStr: " + m15415l);
                Integer num = (Integer) new JSONObject(m15415l).get("code");
                LibDocumentListActivity.this.f9953P = (List) new C1906d().m11014i(new JSONObject(m15415l).getJSONObject("data").getJSONArray("list").toString(), new a().m13922e());
                LibDocumentListActivity.this.runOnUiThread(new b(c3075a0, num));
            } catch (JSONException unused) {
            }
        }

        @Override // okhttp3.InterfaceC3082f
        /* renamed from: b */
        public void mo11530b(InterfaceC3081e interfaceC3081e, IOException iOException) {
        }
    }

    /* renamed from: com.jmfes.digitalpen.LibDocumentListActivity$l */
    class C2058l implements CompoundButton.OnCheckedChangeListener {

        /* renamed from: a */
        final /* synthetic */ CheckBox f9980a;

        C2058l(CheckBox checkBox) {
            this.f9980a = checkBox;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z5) {
            ArrayList arrayList = LibDocumentListActivity.this.f9948K;
            if (z5) {
                arrayList.add(this.f9980a.getText().toString());
            } else {
                arrayList.remove(this.f9980a.getText().toString());
            }
            try {
                LibDocumentListActivity.this.m11721s0();
            } catch (IOException unused) {
            }
        }
    }

    /* renamed from: com.jmfes.digitalpen.LibDocumentListActivity$m */
    class C2059m implements CompoundButton.OnCheckedChangeListener {

        /* renamed from: a */
        final /* synthetic */ CheckBox f9982a;

        C2059m(CheckBox checkBox) {
            this.f9982a = checkBox;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z5) {
            ArrayList arrayList = LibDocumentListActivity.this.f9948K;
            if (z5) {
                arrayList.add(this.f9982a.getText().toString());
            } else {
                arrayList.remove(this.f9982a.getText().toString());
            }
            try {
                LibDocumentListActivity.this.m11721s0();
            } catch (IOException unused) {
            }
        }
    }

    /* renamed from: com.jmfes.digitalpen.LibDocumentListActivity$n */
    class C2060n implements C2288q.c {

        /* renamed from: com.jmfes.digitalpen.LibDocumentListActivity$n$a */
        class a extends C2621a<List<PdfFileBean>> {
            a() {
            }
        }

        C2060n() {
        }

        @Override // com.jmfes.digitalpen.C2288q.c
        /* renamed from: a */
        public void mo11648a(DocumentBean documentBean) {
            Log.d("LibDocumentList_tag", documentBean.toString());
            Intent intent = new Intent(LibDocumentListActivity.this, (Class<?>) PdfGraffitiActivity.class);
            Bundle bundle = new Bundle();
            bundle.putInt("index", 1);
            try {
                Log.d("LibDocumentList_tag", "documentBean.getFiles: " + documentBean.getFiles());
                List<PdfFileBean> list = (List) new C1906d().m11014i(documentBean.getFiles(), new a().m13922e());
                Log.d("LibDocumentList_tag", "pdfFileBeans: " + list.size());
                Log.d("LibDocumentList_tag", "pdfFileBeans: " + list.get(0).toString());
                Log.d("LibDocumentList_tag", "pdfFileBeans: " + list.get(0).getName());
                C2294t.m12374d().m12390p(list);
                String url = list.get(0).getUrl();
                String name = list.get(0).getName();
                bundle.putString("pdfUrl", url);
                bundle.putString("pdfName", name);
            } catch (Exception unused) {
            }
            Log.d("DOCLIST:", bundle.getString("pdfUrl") + "|22222");
            intent.putExtras(bundle);
            LibDocumentListActivity.this.startActivity(intent);
        }
    }

    /* renamed from: com.jmfes.digitalpen.LibDocumentListActivity$o */
    class C2061o implements CompoundButton.OnCheckedChangeListener {

        /* renamed from: a */
        final /* synthetic */ CheckBox f9986a;

        C2061o(CheckBox checkBox) {
            this.f9986a = checkBox;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z5) {
            ArrayList arrayList = LibDocumentListActivity.this.f9950M;
            if (z5) {
                arrayList.add(this.f9986a.getText().toString());
            } else {
                arrayList.remove(this.f9986a.getText().toString());
            }
            try {
                LibDocumentListActivity.this.m11721s0();
            } catch (IOException unused) {
            }
        }
    }

    /* renamed from: com.jmfes.digitalpen.LibDocumentListActivity$p */
    class C2062p implements CompoundButton.OnCheckedChangeListener {

        /* renamed from: a */
        final /* synthetic */ CheckBox f9988a;

        C2062p(CheckBox checkBox) {
            this.f9988a = checkBox;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z5) {
            ArrayList arrayList = LibDocumentListActivity.this.f9950M;
            if (z5) {
                arrayList.add(this.f9988a.getText().toString());
            } else {
                arrayList.remove(this.f9988a.getText().toString());
            }
            try {
                LibDocumentListActivity.this.m11721s0();
            } catch (IOException unused) {
            }
        }
    }

    /* renamed from: com.jmfes.digitalpen.LibDocumentListActivity$q */
    class C2063q implements CompoundButton.OnCheckedChangeListener {

        /* renamed from: a */
        final /* synthetic */ CheckBox f9990a;

        C2063q(CheckBox checkBox) {
            this.f9990a = checkBox;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z5) {
            ArrayList arrayList = LibDocumentListActivity.this.f9950M;
            if (z5) {
                arrayList.add(this.f9990a.getText().toString());
            } else {
                arrayList.remove(this.f9990a.getText().toString());
            }
            try {
                LibDocumentListActivity.this.m11721s0();
            } catch (IOException unused) {
            }
        }
    }

    /* renamed from: com.jmfes.digitalpen.LibDocumentListActivity$r */
    class C2064r implements CompoundButton.OnCheckedChangeListener {

        /* renamed from: a */
        final /* synthetic */ CheckBox f9992a;

        C2064r(CheckBox checkBox) {
            this.f9992a = checkBox;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z5) {
            ArrayList arrayList = LibDocumentListActivity.this.f9950M;
            if (z5) {
                arrayList.add(this.f9992a.getText().toString());
            } else {
                arrayList.remove(this.f9992a.getText().toString());
            }
            try {
                LibDocumentListActivity.this.m11721s0();
            } catch (IOException unused) {
            }
        }
    }

    /* renamed from: com.jmfes.digitalpen.LibDocumentListActivity$s */
    class C2065s implements CompoundButton.OnCheckedChangeListener {

        /* renamed from: a */
        final /* synthetic */ CheckBox f9994a;

        C2065s(CheckBox checkBox) {
            this.f9994a = checkBox;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z5) {
            ArrayList arrayList = LibDocumentListActivity.this.f9950M;
            if (z5) {
                arrayList.add(this.f9994a.getText().toString());
            } else {
                arrayList.remove(this.f9994a.getText().toString());
            }
            try {
                LibDocumentListActivity.this.m11721s0();
            } catch (IOException unused) {
            }
        }
    }

    /* renamed from: com.jmfes.digitalpen.LibDocumentListActivity$t */
    class C2066t implements CompoundButton.OnCheckedChangeListener {

        /* renamed from: a */
        final /* synthetic */ CheckBox f9996a;

        C2066t(CheckBox checkBox) {
            this.f9996a = checkBox;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z5) {
            ArrayList arrayList = LibDocumentListActivity.this.f9950M;
            if (z5) {
                arrayList.add(this.f9996a.getText().toString());
            } else {
                arrayList.remove(this.f9996a.getText().toString());
            }
            try {
                LibDocumentListActivity.this.m11721s0();
            } catch (IOException unused) {
            }
        }
    }

    /* renamed from: com.jmfes.digitalpen.LibDocumentListActivity$u */
    class C2067u implements CompoundButton.OnCheckedChangeListener {

        /* renamed from: a */
        final /* synthetic */ CheckBox f9998a;

        C2067u(CheckBox checkBox) {
            this.f9998a = checkBox;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z5) {
            ArrayList arrayList = LibDocumentListActivity.this.f9950M;
            if (z5) {
                arrayList.add(this.f9998a.getText().toString());
            } else {
                arrayList.remove(this.f9998a.getText().toString());
            }
            try {
                LibDocumentListActivity.this.m11721s0();
            } catch (IOException unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: s0 */
    public void m11721s0() {
        String account = this.f9946I.m12385k().getAccount();
        if (account == "" || account == null) {
            return;
        }
        Log.i("LibDocumentList_tag", "current thread is " + Thread.currentThread().getName());
        C1906d c1906d = new C1906d();
        HashMap hashMap = new HashMap();
        hashMap.put("attribute1", this.f9948K);
        hashMap.put("attribute2", this.f9949L);
        hashMap.put("attribute5", this.f9950M);
        String m11022r = c1906d.m11022r(hashMap);
        Log.d("LibDocumentList_tag", "formdata: " + m11022r);
        this.f9945H = this.f9946I.m12384j();
        this.f9947J.m15917u(new C3117y.a().m15971h("https://www.jmfes.com//library/getLibBibeiDocument").m15964a("Authorization", "bearer " + this.f9945H).m15969f(AbstractC3118z.m15973c(m11022r, f9939R)).m15965b()).mo15439f(new C2057k());
    }

    /* renamed from: t0 */
    private void m11722t0() {
        CheckBox checkBox = (CheckBox) findViewById(R.id.grade6);
        checkBox.setOnCheckedChangeListener(new C2061o(checkBox));
        CheckBox checkBox2 = (CheckBox) findViewById(R.id.grade7);
        checkBox2.setOnCheckedChangeListener(new C2062p(checkBox2));
        CheckBox checkBox3 = (CheckBox) findViewById(R.id.grade8);
        checkBox3.setOnCheckedChangeListener(new C2063q(checkBox3));
        CheckBox checkBox4 = (CheckBox) findViewById(R.id.grade9);
        checkBox4.setOnCheckedChangeListener(new C2064r(checkBox4));
        CheckBox checkBox5 = (CheckBox) findViewById(R.id.grade10);
        checkBox5.setOnCheckedChangeListener(new C2065s(checkBox5));
        CheckBox checkBox6 = (CheckBox) findViewById(R.id.grade11);
        checkBox6.setOnCheckedChangeListener(new C2066t(checkBox6));
        CheckBox checkBox7 = (CheckBox) findViewById(R.id.grade12);
        checkBox7.setOnCheckedChangeListener(new C2067u(checkBox7));
        CheckBox checkBox8 = (CheckBox) findViewById(R.id.yuwen);
        checkBox8.setOnCheckedChangeListener(new C2047a(checkBox8));
        CheckBox checkBox9 = (CheckBox) findViewById(R.id.shuxue);
        checkBox9.setOnCheckedChangeListener(new C2048b(checkBox9));
        CheckBox checkBox10 = (CheckBox) findViewById(R.id.yingyu);
        checkBox10.setOnCheckedChangeListener(new C2049c(checkBox10));
        CheckBox checkBox11 = (CheckBox) findViewById(R.id.riyu);
        checkBox11.setOnCheckedChangeListener(new C2050d(checkBox11));
        CheckBox checkBox12 = (CheckBox) findViewById(R.id.eyu);
        checkBox12.setOnCheckedChangeListener(new C2051e(checkBox12));
        CheckBox checkBox13 = (CheckBox) findViewById(R.id.lishi);
        checkBox13.setOnCheckedChangeListener(new C2052f(checkBox13));
        CheckBox checkBox14 = (CheckBox) findViewById(R.id.dili);
        checkBox14.setOnCheckedChangeListener(new C2053g(checkBox14));
        CheckBox checkBox15 = (CheckBox) findViewById(R.id.zhengzhi);
        checkBox15.setOnCheckedChangeListener(new C2054h(checkBox15));
        CheckBox checkBox16 = (CheckBox) findViewById(R.id.daofa);
        checkBox16.setOnCheckedChangeListener(new C2055i(checkBox16));
        CheckBox checkBox17 = (CheckBox) findViewById(R.id.shengwu);
        checkBox17.setOnCheckedChangeListener(new C2056j(checkBox17));
        CheckBox checkBox18 = (CheckBox) findViewById(R.id.wuli);
        checkBox18.setOnCheckedChangeListener(new C2058l(checkBox18));
        CheckBox checkBox19 = (CheckBox) findViewById(R.id.huaxue);
        checkBox19.setOnCheckedChangeListener(new C2059m(checkBox19));
        this.f9944G = (RecyclerView) findViewById(R.id.toDoList1);
        this.f9944G.setLayoutManager(new LinearLayoutManager(this.f9941D, 1, false));
        C2288q c2288q = new C2288q();
        this.f9943F = c2288q;
        this.f9944G.setAdapter(c2288q);
        this.f9943F.m12356G(new C2060n());
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        view.getId();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.lib_document_list);
        this.f9941D = this;
        this.f9949L.add("必备知识");
        m11722t0();
        getIntent().getExtras();
        ActionBar m312d0 = m312d0();
        if (m312d0 != null) {
            m312d0.mo270w("必备知识");
        }
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.toolbarback, menu);
        return true;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        Log.d("LibDocumentList_tag", "onDestroy: MainActivity");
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
        if (this.f9946I.m12379e().booleanValue()) {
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
