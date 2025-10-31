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
import android.widget.FrameLayout;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.gson.C1906d;
import com.jmfes.digitalpen.C2283n0;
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
public class WrongActivity extends AppCompatActivity implements View.OnClickListener {

    /* renamed from: R */
    public static final C3115w f10864R = C3115w.m15887e("application/json; charset=utf-8");

    /* renamed from: D */
    private Context f10866D;

    /* renamed from: F */
    private C2283n0 f10868F;

    /* renamed from: G */
    private FrameLayout f10869G;

    /* renamed from: H */
    private RecyclerView f10870H;

    /* renamed from: I */
    private String f10871I;

    /* renamed from: L */
    private String f10874L;

    /* renamed from: M */
    private String f10875M;

    /* renamed from: P */
    List<QuestionBean> f10878P;

    /* renamed from: C */
    private SimpleDateFormat f10865C = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.CHINA);

    /* renamed from: E */
    private boolean f10867E = true;

    /* renamed from: J */
    private C2294t f10872J = C2294t.m12374d();

    /* renamed from: K */
    final C3116x f10873K = new C3116x();

    /* renamed from: N */
    KeyguardManager f10876N = null;

    /* renamed from: O */
    private KeyguardManager.KeyguardLock f10877O = null;

    /* renamed from: Q */
    private List<QuestionBean> f10879Q = new ArrayList();

    /* renamed from: com.jmfes.digitalpen.WrongActivity$a */
    class C2254a implements InterfaceC3082f {

        /* renamed from: com.jmfes.digitalpen.WrongActivity$a$a */
        class a extends C2621a<List<QuestionBean>> {
            a() {
            }
        }

        /* renamed from: com.jmfes.digitalpen.WrongActivity$a$b */
        class b implements Runnable {

            /* renamed from: c */
            final /* synthetic */ C3075a0 f10882c;

            /* renamed from: f */
            final /* synthetic */ Integer f10883f;

            b(C3075a0 c3075a0, Integer num) {
                this.f10882c = c3075a0;
                this.f10883f = num;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (200 == this.f10882c.m15387j() && 200 == this.f10883f.intValue()) {
                    Log.d("WrongActivity_tag", "questionBeans: " + WrongActivity.this.f10878P.size());
                    for (int i6 = 0; i6 < WrongActivity.this.f10878P.size(); i6++) {
                        Log.d("WrongActivity_tag", "questionBean: " + WrongActivity.this.f10878P.get(i6).getCorrect_state());
                    }
                    WrongActivity.this.f10868F.m12338D();
                    WrongActivity.this.f10868F.m12337C(WrongActivity.this.f10878P);
                    WrongActivity.this.f10870H.m5976i1(0);
                }
            }
        }

        C2254a() {
        }

        @Override // okhttp3.InterfaceC3082f
        /* renamed from: a */
        public void mo11529a(InterfaceC3081e interfaceC3081e, C3075a0 c3075a0) {
            try {
                String m15415l = c3075a0.m15383c().m15415l();
                Integer num = (Integer) new JSONObject(m15415l).get("code");
                Log.d("WrongActivity_tag", "respStr: " + m15415l);
                WrongActivity.this.f10878P = (List) new C1906d().m11014i(new JSONObject(m15415l).getJSONObject("data").getJSONArray("list").toString(), new a().m13922e());
                WrongActivity.this.runOnUiThread(new b(c3075a0, num));
            } catch (JSONException unused) {
            }
        }

        @Override // okhttp3.InterfaceC3082f
        /* renamed from: b */
        public void mo11530b(InterfaceC3081e interfaceC3081e, IOException iOException) {
        }
    }

    /* renamed from: com.jmfes.digitalpen.WrongActivity$b */
    class C2255b implements C2283n0.c {
        C2255b() {
        }

        @Override // com.jmfes.digitalpen.C2283n0.c
        /* renamed from: a */
        public void mo11654a(QuestionBean questionBean) {
            Log.d("WrongActivity_tag", questionBean.toString());
            Intent intent = new Intent(WrongActivity.this, (Class<?>) DoneDetailActivity.class);
            WrongActivity.this.f10872J.m12385k().getAccount();
            Bundle bundle = new Bundle();
            WrongActivity.this.f10872J.m12391q(WrongActivity.this.f10878P);
            bundle.putInt("index", questionBean.getIndex().intValue());
            intent.putExtras(bundle);
            WrongActivity.this.startActivity(intent);
        }
    }

    /* renamed from: q0 */
    private void m12235q0() {
        String str = this.f10874L;
        if (str == "" || str == null) {
            return;
        }
        Log.i("WrongActivity_tag", "current thread is " + Thread.currentThread().getName());
        C1906d c1906d = new C1906d();
        HashMap hashMap = new HashMap();
        hashMap.put("maincode", this.f10874L);
        hashMap.put("courseid", this.f10875M);
        String m11022r = c1906d.m11022r(hashMap);
        Log.d("WrongActivity_tag", "formdata: " + m11022r);
        this.f10871I = this.f10872J.m12384j();
        this.f10873K.m15917u(new C3117y.a().m15971h("https://www.jmfes.com//api/getNoteBookDetail").m15964a("Authorization", "bearer " + this.f10871I).m15969f(AbstractC3118z.m15973c(m11022r, f10864R)).m15965b()).mo15439f(new C2254a());
    }

    /* renamed from: r0 */
    private void m12236r0() {
        this.f10869G = (FrameLayout) findViewById(R.id.layout_debugging);
        this.f10870H = (RecyclerView) findViewById(R.id.toDoList);
        this.f10870H.setLayoutManager(new LinearLayoutManager(this.f10866D, 1, false));
        C2283n0 c2283n0 = new C2283n0();
        this.f10868F = c2283n0;
        this.f10870H.setAdapter(c2283n0);
        this.f10868F.m12341G(new C2255b());
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        view.getId();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ActionBar m312d0 = m312d0();
        if (m312d0 != null) {
            m312d0.mo270w("错题列表");
        }
        setContentView(R.layout.activity_todo);
        m12236r0();
        this.f10866D = this;
        Bundle extras = getIntent().getExtras();
        this.f10874L = extras.getString("account");
        this.f10875M = extras.getString("courseid");
        try {
            m12235q0();
        } catch (IOException unused) {
        }
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.toolbarlinkpen, menu);
        return true;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        Log.d("WrongActivity_tag", "onDestroy: MainActivity");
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
        if (this.f10872J.m12379e().booleanValue()) {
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
            m12235q0();
        } catch (IOException unused) {
        }
    }
}
