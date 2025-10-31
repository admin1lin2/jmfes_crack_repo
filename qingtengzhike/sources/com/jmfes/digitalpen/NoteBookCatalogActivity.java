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
public class NoteBookCatalogActivity extends AppCompatActivity implements View.OnClickListener {

    /* renamed from: R */
    public static final C3115w f10366R = C3115w.m15887e("application/json; charset=utf-8");

    /* renamed from: D */
    private Context f10368D;

    /* renamed from: F */
    private FrameLayout f10370F;

    /* renamed from: G */
    private String f10371G;

    /* renamed from: J */
    private String f10374J;

    /* renamed from: M */
    List<NoteBookBean> f10377M;

    /* renamed from: N */
    GridView f10378N;

    /* renamed from: O */
    C2265e0 f10379O;

    /* renamed from: P */
    ArrayList<HashMap<String, Object>> f10380P;

    /* renamed from: C */
    private SimpleDateFormat f10367C = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.CHINA);

    /* renamed from: E */
    private boolean f10369E = true;

    /* renamed from: H */
    private C2294t f10372H = C2294t.m12374d();

    /* renamed from: I */
    final C3116x f10373I = new C3116x();

    /* renamed from: K */
    KeyguardManager f10375K = null;

    /* renamed from: L */
    private KeyguardManager.KeyguardLock f10376L = null;

    /* renamed from: Q */
    private List<NoteBookBean> f10381Q = new ArrayList();

    /* renamed from: com.jmfes.digitalpen.NoteBookCatalogActivity$1 */
    class C21741 implements InterfaceC3082f {

        /* renamed from: com.jmfes.digitalpen.NoteBookCatalogActivity$1$a */
        class a extends C2621a<List<NoteBookBean>> {
            a() {
            }
        }

        C21741() {
        }

        @Override // okhttp3.InterfaceC3082f
        /* renamed from: a */
        public void mo11529a(InterfaceC3081e interfaceC3081e, final C3075a0 c3075a0) {
            try {
                String m15415l = c3075a0.m15383c().m15415l();
                Log.d("NoteBookCatalog_tag", "respStr: " + m15415l);
                final Integer num = (Integer) new JSONObject(m15415l).get("code");
                NoteBookCatalogActivity.this.f10377M = (List) new C1906d().m11014i(new JSONObject(m15415l).getJSONObject("data").getJSONArray("list").toString(), new a().m13922e());
                NoteBookCatalogActivity.this.runOnUiThread(new Runnable() { // from class: com.jmfes.digitalpen.NoteBookCatalogActivity.1.2

                    /* renamed from: com.jmfes.digitalpen.NoteBookCatalogActivity$1$2$a */
                    class a implements AdapterView.OnItemClickListener {
                        a() {
                        }

                        @Override // android.widget.AdapterView.OnItemClickListener
                        public void onItemClick(AdapterView<?> adapterView, View view, int i6, long j6) {
                            NoteBookCatalogActivity.this.f10379O.m12307a(i6);
                            NoteBookCatalogActivity.this.f10379O.notifyDataSetChanged();
                            Intent intent = new Intent(NoteBookCatalogActivity.this.f10368D, (Class<?>) NoteBookCatalogActivity.this.f10380P.get(i6).get("dest"));
                            Bundle bundle = new Bundle();
                            bundle.putString("account", (String) NoteBookCatalogActivity.this.f10380P.get(i6).get("updateby"));
                            bundle.putString("courseid", (String) NoteBookCatalogActivity.this.f10380P.get(i6).get("courseid"));
                            intent.putExtras(bundle);
                            try {
                                C2261c0.m12264a(C2294t.m12374d().m12385k().getAccount(), C2294t.m12374d().m12383i(), "错题回顾", "打开错题明细");
                            } catch (Exception e6) {
                                e6.printStackTrace();
                            }
                            NoteBookCatalogActivity.this.startActivity(intent);
                        }
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        if (200 == c3075a0.m15387j() && 200 == num.intValue()) {
                            NoteBookCatalogActivity.this.f10380P = new ArrayList<HashMap<String, Object>>() { // from class: com.jmfes.digitalpen.NoteBookCatalogActivity.1.2.1
                            };
                            for (int i6 = 0; i6 < NoteBookCatalogActivity.this.f10377M.size(); i6++) {
                                String coursename = NoteBookCatalogActivity.this.f10377M.get(i6).getCoursename();
                                Integer course_id = NoteBookCatalogActivity.this.f10377M.get(i6).getCourse_id();
                                NoteBookCatalogActivity.this.f10380P.add(new HashMap<String, Object>(coursename, NoteBookCatalogActivity.this.f10377M.get(i6).getMaincode(), course_id, coursename + "[" + NoteBookCatalogActivity.this.f10377M.get(i6).getCounts().toString() + "]") { // from class: com.jmfes.digitalpen.NoteBookCatalogActivity.1.2.2
                                    final /* synthetic */ Integer val$courseid;
                                    final /* synthetic */ String val$coursename;
                                    final /* synthetic */ String val$text;
                                    final /* synthetic */ String val$updateby;

                                    {
                                        this.val$coursename = coursename;
                                        this.val$updateby = r4;
                                        this.val$courseid = course_id;
                                        this.val$text = r6;
                                        put("image", Integer.valueOf(R.drawable.folder));
                                        put("teachername", coursename + "");
                                        put("updateby", r4 + "");
                                        put("courseid", course_id + "");
                                        put("text", r6);
                                        put("dest", WrongActivity.class);
                                    }
                                });
                            }
                            NoteBookCatalogActivity noteBookCatalogActivity = NoteBookCatalogActivity.this;
                            NoteBookCatalogActivity noteBookCatalogActivity2 = NoteBookCatalogActivity.this;
                            noteBookCatalogActivity.f10379O = new C2265e0(noteBookCatalogActivity2.f10380P, noteBookCatalogActivity2.f10368D);
                            NoteBookCatalogActivity noteBookCatalogActivity3 = NoteBookCatalogActivity.this;
                            noteBookCatalogActivity3.f10378N.setAdapter((ListAdapter) noteBookCatalogActivity3.f10379O);
                            NoteBookCatalogActivity.this.f10378N.setOnItemClickListener(new a());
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
    private void m11915o0() {
        String account = this.f10372H.m12385k().getAccount();
        if (account == "" || account == null) {
            return;
        }
        Log.i("NoteBookCatalog_tag", "current thread is " + Thread.currentThread().getName());
        C1906d c1906d = new C1906d();
        HashMap hashMap = new HashMap();
        hashMap.put("maincode", account);
        String m11022r = c1906d.m11022r(hashMap);
        Log.d("NoteBookCatalog_tag", "formdata: " + m11022r);
        this.f10371G = this.f10372H.m12384j();
        this.f10373I.m15917u(new C3117y.a().m15971h("https://www.jmfes.com//api/getNoteBookCatalogs").m15964a("Authorization", "bearer " + this.f10371G).m15969f(AbstractC3118z.m15973c(m11022r, f10366R)).m15965b()).mo15439f(new C21741());
    }

    /* renamed from: p0 */
    private void m11916p0() {
        this.f10370F = (FrameLayout) findViewById(R.id.layout_debugging);
        this.f10378N = (GridView) findViewById(R.id.gridView);
        try {
            m11915o0();
        } catch (Exception e6) {
            Log.e("NoteBookCatalog_tag", e6.getMessage());
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        view.getId();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f10368D = this;
        setContentView(R.layout.document_catalog);
        m11916p0();
        this.f10374J = "错题回顾";
        ActionBar m312d0 = m312d0();
        if (m312d0 != null) {
            m312d0.mo270w(this.f10374J);
        }
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.toolbarback, menu);
        return true;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        Log.d("NoteBookCatalog_tag", "onDestroy: MainActivity");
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
        if (this.f10372H.m12379e().booleanValue()) {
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
        try {
            C2261c0.m12264a(C2294t.m12374d().m12385k().getAccount(), C2294t.m12374d().m12383i(), "错题回顾", "进入页面");
        } catch (Exception e6) {
            e6.printStackTrace();
        }
    }
}
