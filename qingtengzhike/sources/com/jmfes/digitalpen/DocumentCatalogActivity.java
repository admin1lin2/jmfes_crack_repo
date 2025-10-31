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
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.GridView;
import android.widget.ListAdapter;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import com.google.gson.C1906d;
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
public class DocumentCatalogActivity extends AppCompatActivity implements View.OnClickListener {

    /* renamed from: R */
    public static final C3115w f9700R = C3115w.m15887e("application/json; charset=utf-8");

    /* renamed from: D */
    private Context f9702D;

    /* renamed from: F */
    private FrameLayout f9704F;

    /* renamed from: G */
    private String f9705G;

    /* renamed from: J */
    private String f9708J;

    /* renamed from: M */
    List<DocumentBean> f9711M;

    /* renamed from: N */
    GridView f9712N;

    /* renamed from: O */
    C2265e0 f9713O;

    /* renamed from: P */
    ArrayList<HashMap<String, Object>> f9714P;

    /* renamed from: C */
    private SimpleDateFormat f9701C = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.CHINA);

    /* renamed from: E */
    private boolean f9703E = true;

    /* renamed from: H */
    private C2294t f9706H = C2294t.m12374d();

    /* renamed from: I */
    final C3116x f9707I = new C3116x();

    /* renamed from: K */
    KeyguardManager f9709K = null;

    /* renamed from: L */
    private KeyguardManager.KeyguardLock f9710L = null;

    /* renamed from: Q */
    private List<DocumentBean> f9715Q = new ArrayList();

    /* renamed from: com.jmfes.digitalpen.DocumentCatalogActivity$a */
    class C2014a implements InterfaceC3082f {

        /* renamed from: com.jmfes.digitalpen.DocumentCatalogActivity$a$a */
        class a extends C2621a<List<DocumentBean>> {
            a() {
            }
        }

        /* renamed from: com.jmfes.digitalpen.DocumentCatalogActivity$a$b */
        class b implements Runnable {

            /* renamed from: c */
            final /* synthetic */ C3075a0 f9718c;

            /* renamed from: f */
            final /* synthetic */ Integer f9719f;

            /* renamed from: com.jmfes.digitalpen.DocumentCatalogActivity$a$b$a */
            class a implements AdapterView.OnItemClickListener {
                a() {
                }

                @Override // android.widget.AdapterView.OnItemClickListener
                public void onItemClick(AdapterView<?> adapterView, View view, int i6, long j6) {
                    DocumentCatalogActivity.this.f9713O.m12307a(i6);
                    DocumentCatalogActivity.this.f9713O.notifyDataSetChanged();
                    Intent intent = new Intent(DocumentCatalogActivity.this.f9702D, (Class<?>) DocumentCatalogActivity.this.f9714P.get(i6).get("dest"));
                    Bundle bundle = new Bundle();
                    bundle.putString("subjectname", (String) DocumentCatalogActivity.this.f9714P.get(i6).get("subjectname"));
                    intent.putExtras(bundle);
                    DocumentCatalogActivity.this.startActivity(intent);
                }
            }

            b(C3075a0 c3075a0, Integer num) {
                this.f9718c = c3075a0;
                this.f9719f = num;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (200 == this.f9718c.m15387j() && 200 == this.f9719f.intValue()) {
                    for (int i6 = 0; i6 < DocumentCatalogActivity.this.f9711M.size(); i6++) {
                        String subjectname = DocumentCatalogActivity.this.f9711M.get(i6).getSubjectname();
                        Integer counts = DocumentCatalogActivity.this.f9711M.get(i6).getCounts();
                        for (int i7 = 0; i7 < DocumentCatalogActivity.this.f9714P.size(); i7++) {
                            if (subjectname.equals((String) DocumentCatalogActivity.this.f9714P.get(i7).get("subjectname"))) {
                                String str = "[" + counts.toString() + "]";
                                if (counts.intValue() > 9999) {
                                    str = "[9999+]";
                                }
                                DocumentCatalogActivity.this.f9714P.get(i7).put("text", str);
                                DocumentCatalogActivity.this.f9714P.get(i7).put("dest", DocumentCatalogTeacherActivity.class);
                            }
                        }
                    }
                    DocumentCatalogActivity documentCatalogActivity = DocumentCatalogActivity.this;
                    DocumentCatalogActivity documentCatalogActivity2 = DocumentCatalogActivity.this;
                    documentCatalogActivity.f9713O = new C2265e0(documentCatalogActivity2.f9714P, documentCatalogActivity2.f9702D);
                    DocumentCatalogActivity documentCatalogActivity3 = DocumentCatalogActivity.this;
                    documentCatalogActivity3.f9712N.setAdapter((ListAdapter) documentCatalogActivity3.f9713O);
                    DocumentCatalogActivity.this.f9712N.setOnItemClickListener(new a());
                }
            }
        }

        C2014a() {
        }

        @Override // okhttp3.InterfaceC3082f
        /* renamed from: a */
        public void mo11529a(InterfaceC3081e interfaceC3081e, C3075a0 c3075a0) {
            try {
                String m15415l = c3075a0.m15383c().m15415l();
                Log.d("DocumentListA_tag", "respStr: " + m15415l);
                Integer num = (Integer) new JSONObject(m15415l).get("code");
                DocumentCatalogActivity.this.f9711M = (List) new C1906d().m11014i(new JSONObject(m15415l).getJSONObject("data").getJSONArray("list").toString(), new a().m13922e());
                DocumentCatalogActivity.this.runOnUiThread(new b(c3075a0, num));
            } catch (JSONException unused) {
            }
        }

        @Override // okhttp3.InterfaceC3082f
        /* renamed from: b */
        public void mo11530b(InterfaceC3081e interfaceC3081e, IOException iOException) {
        }
    }

    /* renamed from: o0 */
    private void m11636o0() {
        String account = this.f9706H.m12385k().getAccount();
        if (account == "" || account == null) {
            return;
        }
        Log.i("DocumentListA_tag", "current thread is " + Thread.currentThread().getName());
        C1906d c1906d = new C1906d();
        HashMap hashMap = new HashMap();
        hashMap.put("maincode", account);
        String m11022r = c1906d.m11022r(hashMap);
        Log.d("DocumentListA_tag", "formdata: " + m11022r);
        this.f9705G = this.f9706H.m12384j();
        this.f9707I.m15917u(new C3117y.a().m15971h("https://www.jmfes.com//document/getSubjectDocuments").m15964a("Authorization", "bearer " + this.f9705G).m15969f(AbstractC3118z.m15973c(m11022r, f9700R)).m15965b()).mo15439f(new C2014a());
    }

    /* renamed from: p0 */
    private void m11637p0() {
        this.f9704F = (FrameLayout) findViewById(R.id.layout_debugging);
        this.f9712N = (GridView) findViewById(R.id.gridView);
        this.f9714P = new ArrayList<HashMap<String, Object>>() { // from class: com.jmfes.digitalpen.DocumentCatalogActivity.1
            {
                add(new HashMap<String, Object>() { // from class: com.jmfes.digitalpen.DocumentCatalogActivity.1.1
                    {
                        put("image", Integer.valueOf(R.drawable.yuwen));
                        put("subjectname", "语文");
                    }
                });
                add(new HashMap<String, Object>() { // from class: com.jmfes.digitalpen.DocumentCatalogActivity.1.2
                    {
                        put("image", Integer.valueOf(R.drawable.shuxue));
                        put("subjectname", "数学");
                    }
                });
                add(new HashMap<String, Object>() { // from class: com.jmfes.digitalpen.DocumentCatalogActivity.1.3
                    {
                        put("image", Integer.valueOf(R.drawable.yingyu));
                        put("subjectname", "英语");
                    }
                });
                add(new HashMap<String, Object>() { // from class: com.jmfes.digitalpen.DocumentCatalogActivity.1.4
                    {
                        put("image", Integer.valueOf(R.drawable.zhengzhi));
                        put("subjectname", "政治");
                    }
                });
                add(new HashMap<String, Object>() { // from class: com.jmfes.digitalpen.DocumentCatalogActivity.1.5
                    {
                        put("image", Integer.valueOf(R.drawable.lishi));
                        put("subjectname", "历史");
                    }
                });
                add(new HashMap<String, Object>() { // from class: com.jmfes.digitalpen.DocumentCatalogActivity.1.6
                    {
                        put("image", Integer.valueOf(R.drawable.dili));
                        put("subjectname", "地理");
                    }
                });
                add(new HashMap<String, Object>() { // from class: com.jmfes.digitalpen.DocumentCatalogActivity.1.7
                    {
                        put("image", Integer.valueOf(R.drawable.wuli));
                        put("subjectname", "物理");
                    }
                });
                add(new HashMap<String, Object>() { // from class: com.jmfes.digitalpen.DocumentCatalogActivity.1.8
                    {
                        put("image", Integer.valueOf(R.drawable.huaxue));
                        put("subjectname", "化学");
                    }
                });
                add(new HashMap<String, Object>() { // from class: com.jmfes.digitalpen.DocumentCatalogActivity.1.9
                    {
                        put("image", Integer.valueOf(R.drawable.shengwu));
                        put("subjectname", "生物");
                    }
                });
                add(new HashMap<String, Object>() { // from class: com.jmfes.digitalpen.DocumentCatalogActivity.1.10
                    {
                        put("image", Integer.valueOf(R.drawable.eyu));
                        put("subjectname", "俄语");
                    }
                });
                add(new HashMap<String, Object>() { // from class: com.jmfes.digitalpen.DocumentCatalogActivity.1.11
                    {
                        put("image", Integer.valueOf(R.drawable.riyu));
                        put("subjectname", "日语");
                    }
                });
            }
        };
        C2265e0 c2265e0 = new C2265e0(this.f9714P, this.f9702D);
        this.f9713O = c2265e0;
        this.f9712N.setAdapter((ListAdapter) c2265e0);
        try {
            m11636o0();
        } catch (Exception e6) {
            Log.e("DocumentListA_tag", e6.getMessage());
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        view.getId();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f9702D = this;
        setContentView(R.layout.document_catalog);
        m11637p0();
        this.f9708J = "阶段复习";
        ActionBar m312d0 = m312d0();
        if (m312d0 != null) {
            m312d0.mo270w(this.f9708J);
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
        if (this.f9706H.m12379e().booleanValue()) {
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
