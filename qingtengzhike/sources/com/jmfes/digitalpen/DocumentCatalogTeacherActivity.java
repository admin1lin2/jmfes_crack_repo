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
public class DocumentCatalogTeacherActivity extends AppCompatActivity implements View.OnClickListener {

    /* renamed from: R */
    public static final C3115w f9722R = C3115w.m15887e("application/json; charset=utf-8");

    /* renamed from: D */
    private Context f9724D;

    /* renamed from: F */
    private FrameLayout f9726F;

    /* renamed from: G */
    private String f9727G;

    /* renamed from: L */
    List<DocumentBean> f9732L;

    /* renamed from: M */
    String f9733M;

    /* renamed from: N */
    GridView f9734N;

    /* renamed from: O */
    C2265e0 f9735O;

    /* renamed from: P */
    ArrayList<HashMap<String, Object>> f9736P;

    /* renamed from: C */
    private SimpleDateFormat f9723C = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.CHINA);

    /* renamed from: E */
    private boolean f9725E = true;

    /* renamed from: H */
    private C2294t f9728H = C2294t.m12374d();

    /* renamed from: I */
    final C3116x f9729I = new C3116x();

    /* renamed from: J */
    KeyguardManager f9730J = null;

    /* renamed from: K */
    private KeyguardManager.KeyguardLock f9731K = null;

    /* renamed from: Q */
    private List<DocumentBean> f9737Q = new ArrayList();

    /* renamed from: com.jmfes.digitalpen.DocumentCatalogTeacherActivity$1 */
    class C20151 implements InterfaceC3082f {

        /* renamed from: com.jmfes.digitalpen.DocumentCatalogTeacherActivity$1$a */
        class a extends C2621a<List<DocumentBean>> {
            a() {
            }
        }

        C20151() {
        }

        @Override // okhttp3.InterfaceC3082f
        /* renamed from: a */
        public void mo11529a(InterfaceC3081e interfaceC3081e, final C3075a0 c3075a0) {
            try {
                String m15415l = c3075a0.m15383c().m15415l();
                Log.d("DocumentCataTeacher", "respStr: " + m15415l);
                final Integer num = (Integer) new JSONObject(m15415l).get("code");
                DocumentCatalogTeacherActivity.this.f9732L = (List) new C1906d().m11014i(new JSONObject(m15415l).getJSONObject("data").getJSONArray("list").toString(), new a().m13922e());
                DocumentCatalogTeacherActivity.this.runOnUiThread(new Runnable() { // from class: com.jmfes.digitalpen.DocumentCatalogTeacherActivity.1.2

                    /* renamed from: com.jmfes.digitalpen.DocumentCatalogTeacherActivity$1$2$a */
                    class a implements AdapterView.OnItemClickListener {
                        a() {
                        }

                        @Override // android.widget.AdapterView.OnItemClickListener
                        public void onItemClick(AdapterView<?> adapterView, View view, int i6, long j6) {
                            DocumentCatalogTeacherActivity.this.f9735O.m12307a(i6);
                            DocumentCatalogTeacherActivity.this.f9735O.notifyDataSetChanged();
                            Intent intent = new Intent(DocumentCatalogTeacherActivity.this.f9724D, (Class<?>) DocumentCatalogTeacherActivity.this.f9736P.get(i6).get("dest"));
                            Bundle bundle = new Bundle();
                            bundle.putString("updateby", (String) DocumentCatalogTeacherActivity.this.f9736P.get(i6).get("updateby"));
                            bundle.putString("teachername", (String) DocumentCatalogTeacherActivity.this.f9736P.get(i6).get("teachername"));
                            intent.putExtras(bundle);
                            DocumentCatalogTeacherActivity.this.startActivity(intent);
                        }
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        if (200 == c3075a0.m15387j() && 200 == num.intValue()) {
                            DocumentCatalogTeacherActivity.this.f9736P = new ArrayList<HashMap<String, Object>>() { // from class: com.jmfes.digitalpen.DocumentCatalogTeacherActivity.1.2.1
                            };
                            for (int i6 = 0; i6 < DocumentCatalogTeacherActivity.this.f9732L.size(); i6++) {
                                DocumentCatalogTeacherActivity.this.f9732L.get(i6).getSubjectname();
                                String teachername = DocumentCatalogTeacherActivity.this.f9732L.get(i6).getTeachername();
                                DocumentCatalogTeacherActivity.this.f9736P.add(new HashMap<String, Object>(teachername, DocumentCatalogTeacherActivity.this.f9732L.get(i6).getMaincode(), teachername + "[" + DocumentCatalogTeacherActivity.this.f9732L.get(i6).getCounts().toString() + "]") { // from class: com.jmfes.digitalpen.DocumentCatalogTeacherActivity.1.2.2
                                    final /* synthetic */ String val$teachername;
                                    final /* synthetic */ String val$text;
                                    final /* synthetic */ String val$updateby;

                                    {
                                        this.val$teachername = teachername;
                                        this.val$updateby = r4;
                                        this.val$text = r5;
                                        put("image", Integer.valueOf(R.drawable.folder));
                                        put("teachername", teachername + "");
                                        put("updateby", r4 + "");
                                        put("text", r5);
                                        put("dest", DocumentListActivity.class);
                                    }
                                });
                            }
                            DocumentCatalogTeacherActivity documentCatalogTeacherActivity = DocumentCatalogTeacherActivity.this;
                            DocumentCatalogTeacherActivity documentCatalogTeacherActivity2 = DocumentCatalogTeacherActivity.this;
                            documentCatalogTeacherActivity.f9735O = new C2265e0(documentCatalogTeacherActivity2.f9736P, documentCatalogTeacherActivity2.f9724D);
                            DocumentCatalogTeacherActivity documentCatalogTeacherActivity3 = DocumentCatalogTeacherActivity.this;
                            documentCatalogTeacherActivity3.f9734N.setAdapter((ListAdapter) documentCatalogTeacherActivity3.f9735O);
                            DocumentCatalogTeacherActivity.this.f9734N.setOnItemClickListener(new a());
                        }
                    }
                });
            } catch (JSONException unused) {
            }
        }

        @Override // okhttp3.InterfaceC3082f
        /* renamed from: b */
        public void mo11530b(InterfaceC3081e interfaceC3081e, IOException iOException) {
        }
    }

    /* renamed from: o0 */
    private void m11639o0() {
        String account = this.f9728H.m12385k().getAccount();
        if (account == "" || account == null) {
            return;
        }
        Log.i("DocumentCataTeacher", "current thread is " + Thread.currentThread().getName());
        C1906d c1906d = new C1906d();
        HashMap hashMap = new HashMap();
        hashMap.put("maincode", account);
        hashMap.put("subjectname", this.f9733M);
        String m11022r = c1906d.m11022r(hashMap);
        Log.d("DocumentCataTeacher", "formdata: " + m11022r);
        this.f9727G = this.f9728H.m12384j();
        this.f9729I.m15917u(new C3117y.a().m15971h("https://www.jmfes.com//document/getTeacherDocuments").m15964a("Authorization", "bearer " + this.f9727G).m15969f(AbstractC3118z.m15973c(m11022r, f9722R)).m15965b()).mo15439f(new C20151());
    }

    /* renamed from: p0 */
    private void m11640p0() {
        this.f9726F = (FrameLayout) findViewById(R.id.layout_debugging);
        this.f9734N = (GridView) findViewById(R.id.gridView);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        view.getId();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f9724D = this;
        setContentView(R.layout.document_teacher_folder);
        m11640p0();
        this.f9733M = getIntent().getExtras().getString("subjectname");
        ActionBar m312d0 = m312d0();
        if (m312d0 != null) {
            m312d0.mo270w(this.f9733M);
        }
        try {
            m11639o0();
        } catch (Exception e6) {
            Log.e("DocumentCataTeacher", e6.getMessage());
        }
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.toolbarback, menu);
        return true;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        Log.d("DocumentCataTeacher", "onDestroy: MainActivity");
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
        if (this.f9728H.m12379e().booleanValue()) {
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
