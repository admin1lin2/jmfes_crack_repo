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
import android.widget.RadioButton;
import android.widget.RadioGroup;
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
public class DocumentListActivity extends AppCompatActivity implements View.OnClickListener {

    /* renamed from: R */
    public static final C3115w f9744R = C3115w.m15887e("application/json; charset=utf-8");

    /* renamed from: D */
    private Context f9746D;

    /* renamed from: F */
    private C2288q f9748F;

    /* renamed from: G */
    private RecyclerView f9749G;

    /* renamed from: H */
    private String f9750H;

    /* renamed from: K */
    private String f9753K;

    /* renamed from: L */
    private String f9754L;

    /* renamed from: M */
    private String f9755M;

    /* renamed from: P */
    List<DocumentBean> f9758P;

    /* renamed from: C */
    private SimpleDateFormat f9745C = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.CHINA);

    /* renamed from: E */
    private boolean f9747E = true;

    /* renamed from: I */
    private C2294t f9751I = C2294t.m12374d();

    /* renamed from: J */
    final C3116x f9752J = new C3116x();

    /* renamed from: N */
    KeyguardManager f9756N = null;

    /* renamed from: O */
    private KeyguardManager.KeyguardLock f9757O = null;

    /* renamed from: Q */
    private List<DocumentBean> f9759Q = new ArrayList();

    /* renamed from: com.jmfes.digitalpen.DocumentListActivity$a */
    class C2016a implements InterfaceC3082f {

        /* renamed from: com.jmfes.digitalpen.DocumentListActivity$a$a */
        class a extends C2621a<List<DocumentBean>> {
            a() {
            }
        }

        /* renamed from: com.jmfes.digitalpen.DocumentListActivity$a$b */
        class b implements Runnable {

            /* renamed from: c */
            final /* synthetic */ C3075a0 f9762c;

            /* renamed from: f */
            final /* synthetic */ Integer f9763f;

            b(C3075a0 c3075a0, Integer num) {
                this.f9762c = c3075a0;
                this.f9763f = num;
            }

            @Override // java.lang.Runnable
            public void run() {
                RadioButton radioButton;
                String str;
                StringBuilder sb;
                if (200 == this.f9762c.m15387j() && 200 == this.f9763f.intValue()) {
                    for (int i6 = 0; i6 < DocumentListActivity.this.f9758P.size(); i6++) {
                        String gradename = DocumentListActivity.this.f9758P.get(i6).getGradename();
                        Integer counts = DocumentListActivity.this.f9758P.get(i6).getCounts();
                        String str2 = "[" + counts.toString() + "]";
                        if (counts.intValue() > 99) {
                            str2 = "[99+]";
                        }
                        String str3 = "七年级";
                        if (gradename.equals("七年级")) {
                            radioButton = (RadioButton) DocumentListActivity.this.findViewById(R.id.radioButton7);
                            sb = new StringBuilder();
                        } else {
                            str3 = "八年级";
                            if (gradename.equals("八年级")) {
                                radioButton = (RadioButton) DocumentListActivity.this.findViewById(R.id.radioButton8);
                                sb = new StringBuilder();
                            } else {
                                str3 = "九年级";
                                if (gradename.equals("九年级")) {
                                    radioButton = (RadioButton) DocumentListActivity.this.findViewById(R.id.radioButton9);
                                    sb = new StringBuilder();
                                } else {
                                    str3 = "高一";
                                    if (gradename.equals("高一")) {
                                        radioButton = (RadioButton) DocumentListActivity.this.findViewById(R.id.radioButton10);
                                        sb = new StringBuilder();
                                    } else {
                                        str3 = "高二";
                                        if (gradename.equals("高二")) {
                                            radioButton = (RadioButton) DocumentListActivity.this.findViewById(R.id.radioButton11);
                                            sb = new StringBuilder();
                                        } else {
                                            str3 = "高三";
                                            if (gradename.equals("高三")) {
                                                radioButton = (RadioButton) DocumentListActivity.this.findViewById(R.id.radioButton12);
                                                sb = new StringBuilder();
                                            } else {
                                                radioButton = (RadioButton) DocumentListActivity.this.findViewById(R.id.radioButton6);
                                                str = "六年级" + str2;
                                                radioButton.setText(str);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        sb.append(str3);
                        sb.append(str2);
                        str = sb.toString();
                        radioButton.setText(str);
                    }
                }
            }
        }

        C2016a() {
        }

        @Override // okhttp3.InterfaceC3082f
        /* renamed from: a */
        public void mo11529a(InterfaceC3081e interfaceC3081e, C3075a0 c3075a0) {
            try {
                String m15415l = c3075a0.m15383c().m15415l();
                Log.d("DocumentListA_tag", "respStr: " + m15415l);
                Integer num = (Integer) new JSONObject(m15415l).get("code");
                DocumentListActivity.this.f9758P = (List) new C1906d().m11014i(new JSONObject(m15415l).getJSONObject("data").getJSONArray("list").toString(), new a().m13922e());
                DocumentListActivity.this.runOnUiThread(new b(c3075a0, num));
            } catch (JSONException unused) {
            }
        }

        @Override // okhttp3.InterfaceC3082f
        /* renamed from: b */
        public void mo11530b(InterfaceC3081e interfaceC3081e, IOException iOException) {
        }
    }

    /* renamed from: com.jmfes.digitalpen.DocumentListActivity$b */
    class C2017b implements InterfaceC3082f {

        /* renamed from: com.jmfes.digitalpen.DocumentListActivity$b$a */
        class a extends C2621a<List<DocumentBean>> {
            a() {
            }
        }

        /* renamed from: com.jmfes.digitalpen.DocumentListActivity$b$b */
        class b implements Runnable {

            /* renamed from: c */
            final /* synthetic */ C3075a0 f9767c;

            /* renamed from: f */
            final /* synthetic */ Integer f9768f;

            b(C3075a0 c3075a0, Integer num) {
                this.f9767c = c3075a0;
                this.f9768f = num;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (200 == this.f9767c.m15387j() && 200 == this.f9768f.intValue()) {
                    DocumentListActivity.this.f9748F.m12353D();
                    DocumentListActivity.this.f9748F.m12352C(DocumentListActivity.this.f9758P);
                    DocumentListActivity.this.f9749G.m5976i1(0);
                }
            }
        }

        C2017b() {
        }

        @Override // okhttp3.InterfaceC3082f
        /* renamed from: a */
        public void mo11529a(InterfaceC3081e interfaceC3081e, C3075a0 c3075a0) {
            try {
                String m15415l = c3075a0.m15383c().m15415l();
                Log.d("DocumentListA_tag", "respStr: " + m15415l);
                Integer num = (Integer) new JSONObject(m15415l).get("code");
                DocumentListActivity.this.f9758P = (List) new C1906d().m11014i(new JSONObject(m15415l).getJSONObject("data").getJSONArray("list").toString(), new a().m13922e());
                DocumentListActivity.this.runOnUiThread(new b(c3075a0, num));
            } catch (JSONException unused) {
            }
        }

        @Override // okhttp3.InterfaceC3082f
        /* renamed from: b */
        public void mo11530b(InterfaceC3081e interfaceC3081e, IOException iOException) {
        }
    }

    /* renamed from: com.jmfes.digitalpen.DocumentListActivity$c */
    class C2018c implements RadioGroup.OnCheckedChangeListener {
        C2018c() {
        }

        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup radioGroup, int i6) {
            RadioButton radioButton = (RadioButton) DocumentListActivity.this.findViewById(i6);
            if (radioButton != null) {
                DocumentListActivity.this.f9754L = radioButton.getTag().toString();
                try {
                    DocumentListActivity.this.m11646s0();
                } catch (IOException unused) {
                }
            }
        }
    }

    /* renamed from: com.jmfes.digitalpen.DocumentListActivity$d */
    class C2019d implements C2288q.c {

        /* renamed from: com.jmfes.digitalpen.DocumentListActivity$d$a */
        class a extends C2621a<List<PdfFileBean>> {
            a() {
            }
        }

        C2019d() {
        }

        @Override // com.jmfes.digitalpen.C2288q.c
        /* renamed from: a */
        public void mo11648a(DocumentBean documentBean) {
            Log.d("DocumentListA_tag", documentBean.toString());
            Intent intent = new Intent(DocumentListActivity.this, (Class<?>) PdfGraffitiActivity.class);
            Bundle bundle = new Bundle();
            bundle.putInt("index", 1);
            try {
                Log.d("DocumentListA_tag", "documentBean.getFiles: " + documentBean.getFiles());
                List list = (List) new C1906d().m11014i(documentBean.getFiles(), new a().m13922e());
                Log.d("DocumentListA_tag", "pdfFileBeans: " + list.size());
                Log.d("DocumentListA_tag", "pdfFileBeans: " + ((PdfFileBean) list.get(0)).toString());
                Log.d("DocumentListA_tag", "pdfFileBeans: " + ((PdfFileBean) list.get(0)).getName());
                String url = ((PdfFileBean) list.get(0)).getUrl();
                String name = ((PdfFileBean) list.get(0)).getName();
                bundle.putString("pdfUrl", url);
                bundle.putString("pdfName", name);
            } catch (Exception unused) {
            }
            Log.d("DOCLIST:", bundle.getString("pdfUrl") + "|22222");
            intent.putExtras(bundle);
            DocumentListActivity.this.startActivity(intent);
        }
    }

    /* renamed from: r0 */
    private void m11645r0() {
        String account = this.f9751I.m12385k().getAccount();
        if (account == "" || account == null) {
            return;
        }
        Log.i("DocumentListA_tag", "current thread is " + Thread.currentThread().getName());
        C1906d c1906d = new C1906d();
        HashMap hashMap = new HashMap();
        hashMap.put("maincode", account);
        hashMap.put("updateby", this.f9753K);
        String m11022r = c1906d.m11022r(hashMap);
        Log.d("DocumentListA_tag", "formdata: " + m11022r);
        this.f9750H = this.f9751I.m12384j();
        this.f9752J.m15917u(new C3117y.a().m15971h("https://www.jmfes.com//document/getSubjectGradeDocuments").m15964a("Authorization", "bearer " + this.f9750H).m15969f(AbstractC3118z.m15973c(m11022r, f9744R)).m15965b()).mo15439f(new C2016a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: s0 */
    public void m11646s0() {
        String account = this.f9751I.m12385k().getAccount();
        if (account == "" || account == null) {
            return;
        }
        Log.i("DocumentListA_tag", "current thread is " + Thread.currentThread().getName());
        C1906d c1906d = new C1906d();
        HashMap hashMap = new HashMap();
        hashMap.put("maincode", account);
        hashMap.put("updateby", this.f9753K);
        hashMap.put("gradename", this.f9754L);
        String m11022r = c1906d.m11022r(hashMap);
        Log.d("DocumentListA_tag", "formdata: " + m11022r);
        this.f9750H = this.f9751I.m12384j();
        this.f9752J.m15917u(new C3117y.a().m15971h("https://www.jmfes.com//document/getDocument").m15964a("Authorization", "bearer " + this.f9750H).m15969f(AbstractC3118z.m15973c(m11022r, f9744R)).m15965b()).mo15439f(new C2017b());
    }

    /* renamed from: t0 */
    private void m11647t0() {
        ((RadioGroup) findViewById(R.id.radioGroup)).setOnCheckedChangeListener(new C2018c());
        this.f9749G = (RecyclerView) findViewById(R.id.toDoList1);
        this.f9749G.setLayoutManager(new LinearLayoutManager(this.f9746D, 1, false));
        C2288q c2288q = new C2288q();
        this.f9748F = c2288q;
        this.f9749G.setAdapter(c2288q);
        this.f9748F.m12356G(new C2019d());
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        view.getId();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.document_list);
        this.f9746D = this;
        m11647t0();
        Bundle extras = getIntent().getExtras();
        this.f9753K = extras.getString("updateby");
        this.f9755M = extras.getString("teachername");
        ActionBar m312d0 = m312d0();
        if (m312d0 != null) {
            m312d0.mo270w(this.f9755M);
        }
        try {
            m11645r0();
        } catch (Exception e6) {
            Log.e("DocumentListA_tag", e6.getMessage());
        }
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.toolbarback, menu);
        return true;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        Log.d("DocumentListA_tag", "onDestroy: MainActivity");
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
        if (this.f9751I.m12379e().booleanValue()) {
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
